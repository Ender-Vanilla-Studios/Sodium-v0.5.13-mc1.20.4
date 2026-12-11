$ErrorActionPreference='Stop'
$g = 'C:/Users/Mirik9724/.gradle/caches'
$java = 'F:/Program/jdk/AmC-17/bin/java.exe'
$cp = @(
 "$g/modules-2/files-2.1/net.fabricmc/tiny-remapper/0.10.4/1a36cbf58694950061b5bdf4c45de46b2014baf5/tiny-remapper-0.10.4.jar",
 "$g/modules-2/files-2.1/org.ow2.asm/asm/9.6/aa205cf0a06dbd8e04ece91c0b37c3f5d567546a/asm-9.6.jar",
 "$g/modules-2/files-2.1/org.ow2.asm/asm-tree/9.6/c0cdda9d211e965d2a4448aa3fd86110f2f8c2de/asm-tree-9.6.jar",
 "$g/modules-2/files-2.1/org.ow2.asm/asm-commons/9.6/f1a9e5508eff490744144565c47326c8648be309/asm-commons-9.6.jar",
 "$g/modules-2/files-2.1/org.ow2.asm/asm-util/9.6/f77caf84eb93786a749b2baa40865b9613e3eaee/asm-util-9.6.jar",
 "$g/modules-2/files-2.1/org.ow2.asm/asm-analysis/9.6/9ce6c7b174bd997fc2552dff47964546bd5a5ec3/asm-analysis-9.6.jar",
 "$g/modules-2/files-2.1/net.fabricmc/mapping-io/0.6.1/b0f2885e17e383777f02e74e4c9b5d3a3a0f21be/mapping-io-0.6.1.jar",
 "$g/modules-2/files-2.1/net.fabricmc/tiny-mappings-parser/0.3.0+build.17/2f10540a290e382a7cd35c16ec3900046a4e252/tiny-mappings-parser-0.3.0+build.17.jar"
) -join ';'
$mappings = "$g/fabric-loom/1.20.4/net.fabricmc.yarn.1_20_4.1.20.4+build.3-v2/mappings.tiny"
$mc = "$g/fabric-loom/minecraftMaven/net/minecraft/minecraft-merged-intermediary/1.20.4-net.fabricmc.yarn.1_20_4.1.20.4+build.3-v2/minecraft-merged-intermediary-1.20.4-net.fabricmc.yarn.1_20_4.1.20.4+build.3-v2.jar"
$loader = "$g/modules-2/files-2.1/net.fabricmc/fabric-loader/0.15.6/2b6b8b0f6d842b6891f7c9b8b66f2aed12bc2619/fabric-loader-0.15.6.jar"
$ourjar = 'C:/Users/Mirik9724/Downloads/Sodium-v0.5.13-mc1.20.4/build/libs/sodium-fabric-0.5.13-snapshot+mc1.20.4-local.jar'
$mods = 'C:/Users/Mirik9724/AppData/Roaming/.minecraft/mods'
$out = 'C:/Users/Mirik9724/.minimax/sessions/mvs_f819521b5a8e40fb803204b5aeff8ca3/workspace'
$jobs = @(
  @{in="$mods/reeses_sodium_options-1.7.2+mc1.20.4-build.102.jar"; out="$out/reeses-named.jar"},
  @{in="$mods/sodium-extra-0.5.4+mc1.20.4-build.116.jar"; out="$out/sodium-extra-named.jar"},
  @{in="$mods/modmenu-9.2.0.jar"; out="$out/modmenu-named.jar"}
)
foreach ($j in $jobs) {
  & $java -cp $cp net.fabricmc.tinyremapper.Main $j.in $j.out $mappings intermediary named $mc $loader $ourjar 2>&1 | Select-Object -Last 8
  "EXIT=$LASTEXITCODE :: $($j.out)"
}
