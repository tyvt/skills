# OpenViking zh session overview 补丁
为 OpenViking 会话概览提供中文输出的补丁，收录于 skills 仓 dsh/patches/openviking-zh-session-overview/。

## 文件构成
- README.md：说明 ov.conf 写法、重启命令、升级检查表、与 %TEMP% 存量 sidecar 脚本关系。
- ov.conf.snippet.json：顶层 "output_language_override": "zh" 摘录。
- apply_session_overview_zh.py：对 live session.py 幂等打补丁，已打则输出 already_patched。
- generate_overview_method.md：中英模板对照，供上游块不匹配时手工合并。

## 用法与状态
- 复现步骤：在 ~/.openviking/ov.conf 加 output_language_override → 执行 python apply_session_overview_zh.py --apply → 重启 openviking-server。
- 已对 C:\Program Files\Python310\lib\site-packages\openviking\session\session.py 打补丁，输出 already_patched（共两次）。
- live ~/.openviking/ov.conf 顶层已含 "output_language_override": "zh"。
- 与 dsh/patches/openviking-embed-retry/README.md 互链（「相关补丁」交叉引用）。
- 改动位于 skills 仓，尚未提交/推送；如需入库执行 git -C D:\repository\skills status dsh/patches/ 后按习惯提交推送。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "软件补丁",
  "name": "zh_session_overview",
  "source_extraction_id": "f95a3b93c92949d2a2a595662fba661a",
  "version": 1,
  "memory_type": "entities"
}
-->