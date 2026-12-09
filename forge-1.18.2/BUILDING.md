# Light-Trail

源码来源：light_trail_mod_1.18.2_new.rar

用 JDK 17，从当前版本目录运行 Gradle Wrapper。构建配置以 build.gradle 为准。

Forge：net.minecraftforge:forge:1.18.2-40.2.21

从授权渠道获取依赖，并将以下版本放到本目录的 libs 文件夹。
EF1.18.jar, WOM1.18.jar

构建脚本中的本地依赖声明

    implementation fg.deobf("libs:EF1.18:1.0.0")
    implementation fg.deobf("libs:WOM1.18:1.0.0")

源备份未包含 mcreator.gradle。现有构建脚本在本地提供该文件时加载它；原 MCreator 工作区及其自定义配置仍需从原始工程恢复。
