Litematica-for-map-art
======================

努力打造专为地图画铺设的魔改litematica。

## 目前添加的功能有：
### 高亮手持方块
原理图渲染后，手持的方块会在原理图内高亮显示。快捷键可在 `视效-高亮手持方块` 内指定。高亮方块颜色可自定义，在 `颜色-手持方块高亮颜色` 内指定，默认 `#80FFAA00` ，实际推荐`#FF88FF00`。
注意：在投影文件尺寸较大时（如3\*3地图画，即384\*384格投影文件），切换手持方块会导致性能问题，不予修复。实际搭建过程中，建议按子区域单独显示投影，可以一定程度上缓解。

## 声明
本项目fork自 https://github.com/maruohon/litematica ，并同步了 https://github.com/sakura-ryoko/litematica/tree/LTS/26.2 的改动。在此基础上，为litematica模组添加了适用于地图画铺设的各项功能。项目仅作学习参考使用，不代表魔改已经得到masa本人的授权。请勿将本项目发布至 Modrinth 等平台。


[![](https://jitpack.io/v/sakura-ryoko/litematica.svg)](https://jitpack.io/#sakura-ryoko/litematica)

Litematica
==============
Litematica is a client-side Minecraft mod using LiteLoader.
It is more or less a re-creation of or a substitute for [Schematica](https://www.curseforge.com/minecraft/mc-mods/schematica),
for players who don't want to have Forge installed.
For compiled builds (= downloads), see https://www.curseforge.com/minecraft/mc-mods/litematica/files/all

Compiling
=========
* Clone the repository
* Open a command prompt/terminal to the repository directory
* run 'gradlew build'
* The built jar file will be in build/libs/
