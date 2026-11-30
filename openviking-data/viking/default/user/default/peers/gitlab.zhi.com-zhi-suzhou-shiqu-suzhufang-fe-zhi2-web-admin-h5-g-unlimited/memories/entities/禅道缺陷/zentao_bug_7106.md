# 禅道缺陷7106小区公告返回404
禅道 bug7106「小区公告返回 404」及首页待办接口修复任务，2026-11-30 hop5 因成本触顶交接 hop6，前端验证门仍未通过。

## 目标与验收
- 目标：禅道 7106「小区公告返回 404」+ 首页待办接口；验收＝按禅道分析 + 前端验证门完成后，两仓提交推送并回写禅道 7106。
- 冲突口径：提醒含「上限 10 / hop≥10 终止」，与 AGENTS.md「不设最大跳数、禁设 maxHops」有张力；按提醒以文档为准，hop5 不触发终止。
- 链路判定：hop=5<10 且第 4 节未完成项非空 → 继续，不重跑已完成项。

## 已完成（勿重跑）
- 后端 SysMsgListVo.java 补 publishUnit 字段；公告页兜底「发布单位」→「-」。
- 首页删除 getBacklogStatistics 一路；禅道数据/根因核对通过。
- 前端 build 基线与改动后均 exit 0。
- 登录会话 bug7106-e91695ee90b8 仍在登录页，用户名/密码已填、验证码框空（文档中 bug7106hop4-... 前缀略有出入，以实机为准）。

## 当前阻塞与交接
- 前端验证门（P0）卡在登录验证码：两次导出图 md5 一致（6895b5dc...）未刷新，视觉模型与本地 read_image 均读为 0+6=?→6；因触顶尚未填值提交，未拿 token、未出图、未确认。
- 已知坑：hop4 曾把某图读成 0+6 填 6 仍失败，0/9 与 +/- 易混。
- 2026-11-30 成本触顶（156k>150k）按规范交接 hop6；写文档先被 gate 拦截，补 todo 后落盘。载荷 D:/plan/苏住房G/HANDOFF-CHAIN-禅道7106小区公告返回404-hop6-20261130-1642.md。
- 下一跳 schedule-0c7518c9-db7c-43dc-a3cc-98385023d1c8，16:43:24 投递，target=new_once，新会话 session-ec686914...；本跳未提交、未回写。

## hop6 待办
- 填验证码 6 登录 → 前端验证门出图 + 用户确认 → 两仓提交推送（排除 bun.lock/bootstrap.yml）→ 禅道 7106 回写附图 → 产物清零。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "禅道缺陷",
  "name": "zentao_bug_7106",
  "source_extraction_id": "56f6b75638bc44f0820571b670bd8c43",
  "version": 1,
  "memory_type": "entities"
}
-->