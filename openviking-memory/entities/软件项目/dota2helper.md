# Dota2Helper 桌面助手
Dota2Helper 是围绕 Dota 2 辅助功能构建的桌面工具，目标包含 Windows 可执行程序与 Linux 构建脚本。

## 功能目标
- 原始目标包含 GSI 连接测试、OpenDota 数据更新入 SQLite、启动/停止/暂停控制，以及 Mock GSI 直接测试语音播报。
- 用户决定使用纯离线 Piper 方案并去掉 edge-tts；项目保持本地模拟，不启动 Dota2、不使用真实 GSI、不做内存读写/注入/OCR。
- README.md 已补充 GUI、打包、配置随 exe 分发、SQLite 缓存说明，并将 selftest 项数改为 5 项。

## 实现状态
- app_gui.py 含离屏中文字体修复与 GUI INFO 日志级别修复；build_exe.py 与 build_windows.bat 已改为通过构建包装脚本打包，并补齐 config.toml 随 exe 分发。
- 2026-12-03 hop6 后所有中文名词表数据已迁入 SQLite，静态 dota_names_zh.py 与一次性迁移脚本已删除；打包仅含 huayan 单音色，详见「Dota2Helper技术/数据与语音打包现状」。
- 清理过程只删除 build/ 与 __pycache__，保留 dist/；data/opendota.db 在 hop6 落库后保留。
- 本仓非 git，未提交推送。
- 2026-12-03 HeroBuild chain 后：页面英雄下拉改中文（按 id 取值，如「敌法师（#1）」），出装/分路/加点按所选英雄从 OpenDota 数据生成并落库三表（36/78/21 行）、来源 opendota_builds，运行时零联网；exe 18:21 再重建（488M），UI 门经用户确认通过，详见「workflow/dota2helperherobuild_chain」。

## 验证与归属
- Windows 构建产物为 dist/Dota2Helper.exe（2026-12-03 重建为 512206172 字节，约 489MB）并随附 dist/config.toml；Linux 仅提供 build_linux.sh。
- GUI selftest 截图路径为 C:/Users/Administrator/AppData/Local/Temp/dota2-helper-gui-20261203-150033.png，中文可读，日志含阵容锁定、TRIGGER/金币、TRIGGER/升级、[模拟GSI]。
- 打包后的 exe 离屏自检输出 GUI_SELFTEST_OK，证明打包产物可运行且字体修复已编入；py_compile 全部通过，两个后台构建任务均 completed。
- 所属项目：Dota2Helper；验证日期：2026-12-03；hop6 已完成 UI 门且无待定项，链路状态见「workflow/dota2helpergui_chain」。

<!-- MEMORY_FIELDS
{
  "category": "软件项目",
  "name": "dota2helper",
  "source_extraction_id": "25b6e2c1d88641e1abfaa55031ba3b88",
  "version": 8,
  "memory_type": "entities"
}
-->