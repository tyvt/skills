# PyInstaller 在 Python 3.10.0 下依赖分析崩溃修复
Python 3.10.0 的 dis._unpack_opargs 已知 bug 会让 PyInstaller 6.22.3 在依赖分析阶段抛出 IndexError: tuple index out of range。

## 问题根因
- 构建失败表现为 IndexError: tuple index out of range，发生在 PyInstaller 6.22.3 分析依赖阶段。
- 根因是 Python 3.10.0 的 dis.py 中 _unpack_opargs 在无参数 opcode 时未重置 extended_arg。
- 该问题对应 PyInstaller issue #6301，属于 Python 3.10.0 与 PyInstaller 的经典兼容问题。
- stderr 被截断后通过 spill 文件定位，traceback 为纯内部栈且未显示触发模块名。

## 解决方案
- 不修改系统标准库，避免越权并防止影响其他程序。
- 新增 build_exe.py 作为构建包装脚本，在调用 PyInstaller 前 monkeypatch dis._unpack_opargs。
- 包装脚本补齐 extended_arg 重置逻辑后再执行打包。
- build_windows.bat 与 README.md 改为走包装脚本，并说明 config.toml 随 exe 分发。

## 验证与归属
- 重跑构建后输出 Build complete! 且 exit 0。
- 产物 dist/Dota2Helper.exe 为 80MB，dist/config.toml 已补齐。
- exe 离屏自检输出 GUI_SELFTEST_OK，证明打包产物可运行。
- 所属项目：Dota2Helper；验证日期：2026-12-03。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "pyinstaller_dis_patch",
  "source_extraction_id": "81f65101dce24876929124d99e2e797b",
  "version": 1,
  "memory_type": "entities"
}
-->