# OpenViking 记忆全量中文化提案
2026-12-10 起草 OpenViking 全量记忆中文化并同步 skills 快照的提案（状态 draft、human_confirmed=false、risk=medium、review_override=false）。此前一轮翻译仅覆盖 235 个去重 URI，而 DSH Web OpenViking Studio 读取服务端全量 viking:// 树约 6000 文件、44 个 peer 子树，仍有大量重复副本及英文/葡语 H1 标题与 abstract；381 个文件无中文（234 entities / 84 events / 61 preferences）。计划通过 1933 API 递归全量扫描、按 peer/目录分批（每批≤20）翻译并保留 frontmatter、代码块、路径、标识符，先试点写回再全量逐 URI 写回，并刷新 skills 下 openviking-memory/ 与 openviking-data/ 快照；验收要求复扫 FOREIGN=0 且抽样标题、正文、abstract 均为中文。本轮无源码改动，未执行构建。
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...13: 2026-12-10 已做一轮翻译，但只覆盖 235 个去重 URI。DSH Web 的 OpenViking Studio 文件系统浏览器读的是服务端全量 `viking://` 树（约 6000 文件、44 个 peer 子树），大量重复副本、H1 标题与 abstract 仍是英/葡语。需按全量口径重扫、翻译、写回，并把 skills 下快照同步到同一状态。
14:
15: ## 二、现状与证据
16: - E1 `profile-inject.mjs:463-464` 注入根为 `viking://user/${space}/memories` + peer 子树；`:135-151` 列表只取 `abstract` 截 200 字。
17: - E2 `viking://user/default/peers/github.com-tyvt-skills/memories/events/2026/12/10/foreign_memory_scan.md`：6000 文件中 381 无中文（234 entities / 84 events / 61 preferences）。
18: - E3 同目录 `entity_translation_scope.md` 仅 234 entities 纳入；`final_writeback_completed.md` 写回 log=235。
19: - E4 实测 `.../gitlab...zhi3.../entities/tool/agent_browser.md` 仍全英文（9 份副本抽查 4 份均英文）；`viking://user/default/memories/entities/program/openviking.md` 标题 `# OpenViking Memory Server` 英文、正文中文。
20: - E5 `viking://user` 仅 `default` 一个 space；`viking://user/default/peers` 有 44 个 peer 子树。
21: - E6 `D:\repository\skills\scripts\snapshot-openviking-memory.mjs`、`snapshot-openviking-data.mjs`、`openviking-memory\`、`openviking-data\` 均存在（Test-Path 全 True）。
22: - E7 本轮无源码改动，构建基线未执行（原因：仅 OpenViking 记忆与快照数据写回）。
23:
24: ## 三、实施方案
25: | 步骤 | 落点 | 改动 | 验证 |
26: |---|---|---|---|
27: | 1 | `$env:TEMP` 临时脚本 | 走 1933 API 递归列 `viking://user/default/...` 全部 `.md`（含 44 peer），导出 URI/标题/abstract/正文与汉字检测；不写项目目录 | 清单落 TEMP 并计数 |
28: | 2 | 同上 | 口径：标题(H1)/正文/abstract 任一无汉字即外文；按 peer/目录分批 ≤20 | 待翻清单 |
29: | 3 | orchestrate op=full 并行分批 | 翻译保留 frontmatter、代码块、路径、标识符；H1 与 abstract 一并中文化 | 批次产物 JSON |
30: | 4 | 试点 1 篇 | MCP write 写回后 read + ls 验证正文/标题/abstract；abstract 不刷新则走服务端重索引再放量 | 试点通过 |
31: | 5 | 全量写回 | 逐 URI write，失败换形态重试一次，记录成功/失败 | 写回日志 |
32: | 6 | `scripts/snapshot-openviking-memory.mjs`、`snapshot-openviking-data.mjs` | 刷新 `openviking-memory/`、`openviking-data/`；抽样比对线上与备份一致 | 抽样 diff |
33: | 7 | 复扫脚本 | 0 外文；插件浏览器抽查 | 验收报告 |
34:
35: ## 四、验证计划
36: - 复扫脚本输出 `FOREIGN=0`（标题/正文/abstract 三字段均计入）。
37: - `mcp__openviking__read` 抽样 3 篇（own / peer gitlab / peer github），标题与正文均中文；`ls` 抽样 abstract 中文。
38: - 备份对账：抽样 3 篇线上正文与 `openviking-memory/` 对应文件一致；`git -C D:\repository\skills status --short` 限定备份目录。
39: - 未执行构建：本轮无源码改动，仅记忆与快照数据写回。
40:

(End of file - total 40 lines)
</content>

<!-- MEMORY_FIELDS
{
  "event_name": "OpenViking 记忆全量中文化提案",
  "goal": "规划全量翻译写回",
  "summary": "2026-12-10 起草 OpenViking 全量记忆中文化并同步 skills 快照的提案（状态 draft、human_confirmed=false、risk=medium、review_override=false）。此前一轮翻译仅覆盖 235 个去重 URI，而 DSH Web OpenViking Studio 读取服务端全量 viking:// 树约 6000 文件、44 个 peer 子树，仍有大量重复副本及英文/葡语 H1 标题与 abstract；381 个文件无中文（234 entities / 84 events / 61 preferences）。计划通过 1933 API 递归全量扫描、按 peer/目录分批（每批≤20）翻译并保留 frontmatter、代码块、路径、标识符，先试点写回再全量逐 URI 写回，并刷新 skills 下 openviking-memory/ 与 openviking-data/ 快照；验收要求复扫 FOREIGN=0 且抽样标题、正文、abstract 均为中文。本轮无源码改动，未执行构建。",
  "ranges": "3-18",
  "source_extraction_id": "760709aa777c4ff88759511cfebefd69",
  "version": 1,
  "memory_type": "events"
}
-->