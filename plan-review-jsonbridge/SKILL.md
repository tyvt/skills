---
name: plan-review-jsonbridge
description: 本技能在需要把实施计划过 orchestrator-gate、调用 jsonbridge 或 orchestrate 的 plan_review 审核并回填 verdict/approved_sha256/审批字段时使用；触发词包括写计划、计划审核、plan_review、jsonbridge、todo_write。
whenToUse: 适用于编码/样式/模板改动首次落盘前、审核意见修订重审、跨会话审核绑定、意见乱码或人工确认后进入可执行状态；不负责业务实现本身。
---

# 计划审核与审批回填

## Steps

1. 写或改计划前先 `todo_write`：列写并送审计划 in_progress、取证修订重审/确认回填/实施/验证 pending；被 gate 拒则补 todo 后重试。frontmatter 至少 status: draft、human_confirmed: false、risk、review_override、session: session-<id>、title。
2. 不猜路径：搜索 langgraph-orchestrator 并确认 `<命中>/src/jsonbridge.py`；存在则 python 直调，stdin JSON 含 op=plan_review、plan_path、session_id、workdir、context；不要 pwsh 套壳；后台 job 用 job_output(wait=true)。
3. 脚本缺失或 pwsh ENOENT 时改 `orchestrate(op=plan_review, plan_path=session-<id>.md, workdir, context)`，不得跳过送审。plan_path 只用相对计划根路径，禁止传 plan 标题；标题 reject 后仅用 plan_path 重送。
4. 记录 verdict、score、P0/P1/P2、plan_sha256、approved_sha256、approved_version；sha 原值复制。乱码用 python UTF-8 写临时 JSON 再 read。非 pass 或 P0>0 不改业务代码。
5. 每条 P1/P2 先 Select-String/read 源码取证，写真风险/误报 | 文件:行号或实测输出 | 修订动作或不改依据；误报给证伪依据。只把真风险写进计划；每次改正文重算 plan_sha256 并重送审，pass 且 P0=0 前不改代码，报告每轮 score。
6. 按 plan-gate canonical 去 BOM、CRLF→LF、剔除审批结论字段后 planSha；与 _review.json 比对，stale 则重送审。跨会话用当前 session_id 对同一正文重跑，确认 pass/stale=false，不改正文。
7. ask_user_question 确认后，才回填 status: approved、human_confirmed: true、approved_sha256/version 原值、review_verdict/score；确认前禁止手写。
8. 最后跑 gate：warn 且 rounds>2 非拦截，block/stale 回到重审；回报通道、verdict、score、P0、SHA 和 P1/P2 结论。

## Pitfalls

- 漏 todo_write 会被 gate 拒；补 todo 后重试。
- 标题不是计划正文；必须 plan_path 让审核器读文件。
- 旧通道失效改 orchestrate，不能跳过审批；乱码不可猜。
- P1/P2 需行号或实测输出；正文改后旧 sha 失效，审批字段不能绕门禁。

## Verification

- 首写前已有 todo_write；最终请求不含 plan 标题。
- 最后一轮 pass、P0=0，P1/P2 有证据与真风险/误报结论。
- SHA 与 _review.json/gate 一致，跨会话 pass/stale=false。
- 用户确认后原值回填并报告通道、verdict、score、P0、轮次、SHA；任一不满足不得改代码。
