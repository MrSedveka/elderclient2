param(
    [string]$ProjectRoot = (Get-Location).Path,
    [string]$AsmVersion = "9.7.1",
    [string]$GradleVersion = "8.10.2"
)

$ErrorActionPreference = "Stop"
Set-StrictMode -Version Latest

function Write-Step {
    param([string]$Message)
    Write-Host ""
    Write-Host "=== $Message ===" -ForegroundColor Cyan
}

$gradlew = Join-Path $ProjectRoot "gradlew.bat"
if (-not (Test-Path $gradlew)) {
    throw "gradlew.bat was not found in: $ProjectRoot"
}

$gradleCache = Join-Path $env:USERPROFILE ".gradle\caches"
$asmCacheRoot = Join-Path $gradleCache "modules-2\files-2.1\org.ow2.asm"
$downloadDir = Join-Path $env:TEMP "near-reality-asm-$AsmVersion"

$modules = @(
    "asm",
    "asm-util",
    "asm-tree",
    "asm-analysis",
    "asm-commons"
)

Write-Step "Stopping Gradle"
& $gradlew --stop | Out-Host

Write-Step "Downloading ASM $AsmVersion"
Remove-Item $downloadDir -Recurse -Force -ErrorAction SilentlyContinue
New-Item -Path $downloadDir -ItemType Directory -Force | Out-Null

$downloaded = @{}

foreach ($module in $modules) {
    $target = Join-Path $downloadDir "$module-$AsmVersion.jar"
    $url = "https://repo1.maven.org/maven2/org/ow2/asm/$module/$AsmVersion/$module-$AsmVersion.jar"

    Write-Host "Downloading $module..."
    Invoke-WebRequest -Uri $url -OutFile $target -UseBasicParsing

    $entry = & jar tf $target 2>$null
    if (-not $entry) {
        throw "Downloaded file is not a readable JAR: $target"
    }

    $downloaded[$module] = $target
}

Write-Step "Replacing every cached ASM 9.0 source artifact"

foreach ($module in $modules) {
    $moduleRoot = Join-Path $asmCacheRoot "$module\9.0"

    if (-not (Test-Path $moduleRoot)) {
        Write-Host "No cached $module 9.0 directory found; skipping."
        continue
    }

    $oldJars = Get-ChildItem $moduleRoot -Recurse -File -Filter "$module-9.0.jar"

    if (-not $oldJars) {
        Write-Host "No cached $module-9.0.jar found; skipping."
        continue
    }

    $replacement = $downloaded[$module]
    $replacementHash = (Get-FileHash $replacement -Algorithm SHA256).Hash

    foreach ($oldJar in $oldJars) {
        $backup = "$($oldJar.FullName).original-9.0"

        if (-not (Test-Path $backup)) {
            Copy-Item $oldJar.FullName $backup -Force
        }

        Copy-Item $replacement $oldJar.FullName -Force

        $actualHash = (Get-FileHash $oldJar.FullName -Algorithm SHA256).Hash
        if ($actualHash -ne $replacementHash) {
            throw "Hash mismatch after replacing: $($oldJar.FullName)"
        }

        Write-Host "Patched: $($oldJar.FullName)"
    }
}

Write-Step "Removing generated Gradle transform caches"
$transformCache = Join-Path $gradleCache "$GradleVersion\transforms"
$jarsCache = Join-Path $gradleCache "jars-9"

Remove-Item $transformCache -Recurse -Force -ErrorAction SilentlyContinue
Remove-Item $jarsCache -Recurse -Force -ErrorAction SilentlyContinue

Write-Step "Stopping Gradle again"
& $gradlew --stop | Out-Host

Write-Step "Recreating plugin transforms from patched ASM files"
Push-Location $ProjectRoot
try {
    & $gradlew :injected-client:tasks `
        --no-daemon `
        --offline `
        --console=plain | Out-Host

    if ($LASTEXITCODE -ne 0) {
        throw "Gradle could not recreate the plugin transforms."
    }
}
finally {
    Pop-Location
}

Write-Step "Verifying transformed ASM core copies"
$coreReplacement = $downloaded["asm"]
$coreHash = (Get-FileHash $coreReplacement -Algorithm SHA256).Hash

$runtimeAsmCopies = Get-ChildItem $gradleCache -Recurse -File -Filter "asm-9.0.jar" |
    Where-Object {
        $_.FullName -match "\\transforms\\" -or
        $_.FullName -match "\\jars-9\\"
    }

foreach ($runtimeJar in $runtimeAsmCopies) {
    $runtimeHash = (Get-FileHash $runtimeJar.FullName -Algorithm SHA256).Hash

    if ($runtimeHash -ne $coreHash) {
        Write-Host "Repairing regenerated ASM copy: $($runtimeJar.FullName)"
        Copy-Item $coreReplacement $runtimeJar.FullName -Force
    }
    else {
        Write-Host "Verified: $($runtimeJar.FullName)"
    }
}

Write-Step "Stopping Gradle before injection"
& $gradlew --stop | Out-Host

Write-Step "Running injected-client injection"
Push-Location $ProjectRoot
try {
    & $gradlew :injected-client:inject `
        --no-daemon `
        --offline `
        --no-build-cache `
        --rerun-tasks `
        --stacktrace

    if ($LASTEXITCODE -ne 0) {
        throw "Injection failed. Review the Gradle error printed above."
    }
}
finally {
    Pop-Location
}

Write-Host ""
Write-Host "Injection completed successfully." -ForegroundColor Green