# 离屏 Qt 中文方块修复
Qt offscreen 平台运行 GUI selftest 时字体库为空会导致中文渲染成方块，设置字体目录并选用中文字体可修复。

## 问题根因
- offscreen 平台默认不加载系统字体目录，字体查询结果为 TOTAL 0。
- 未加载到中文字体时，GUI 截图和日志面板中的中文显示为方块。
- 系统字体目录 C:/Windows/Fonts 下存在 Microsoft YaHei、SimHei 等中文字体。
- 无 QApplication 时查询字体库会崩溃，必须先创建 QApplication 再查询。

## 解决方案
- 在 main() 中、selftest 前设置 QT_QPA_FONTDIR=C:/Windows/Fonts，使离屏环境加载系统字体。
- 创建 QApplication 后通过字体数据库选择可用中文字体族。
- 关键改动位于 app_gui.py:28/95/351。
- 使用 py_compile、重跑 --selftest 和截图判读复核修复结果。

## 验证与归属
- 设置字体目录后字体库达到 187 个，包含 Microsoft YaHei 和 SimHei。
- 最终截图中文全部可读，时间戳为 20261203-150033。
- 所属项目：Dota2Helper；涉及文件：app_gui.py；验证日期：2026-12-03。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "qt_font_fix",
  "source_extraction_id": "81f65101dce24876929124d99e2e797b",
  "version": 1,
  "memory_type": "entities"
}
-->