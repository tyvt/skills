# HANDOFF-CHAIN-deploy-dashboard-credentials-hop4-20261125-0931（实体记录）
这是 deploy dashboard credentials 任务的 hop4 九节链式交接文档，写于 2026-11-25，当时 hop3 session 已达到成本上限。

## 链元数据
- 路径：D:/plan/skills/HANDOFF-CHAIN-deploy-dashboard-credentials-hop4-20261125-0931.md
- chain_id=deploy-dashboard-credentials, hop=3 已关闭, next hop=4；maxHops 未设置，因此链会继续，直到未完成项全部清除。
- 下一个 hop 计划为 schedule-77997f80…，将于 2026-11-25 09:31:28 触发，target=new_once。
- hop3 只执行了 read-only 检查，因此未更改生产代码或 DB，也未在 live dashboard 旁留下半迁移的 DB。

## 目标与验收
- 原始目标：deploy dashboard 的账号/密码条目消失了；回填所有历史凭据（许多记录在过往对话中）并持久化到数据库中。
- 验收：dashboard 显示每个历史账号及对应密码，plaintext password 持久化到 DB，selftest 通过，agent-browser 在本机验证并截图且由用户确认。

## 带入 hop4 的已验证状态
- Plan gate 已批准（approved_sha256 4dc7e3…d39af，status approved/human_confirmed）；hop1 inventory、3 个 privacy plaintexts 已解码和 DB inventory 已完成。
- DB：34 行 env 和 2 行 account；两张表都没有 plaintext password 列；10 个 slash-style 不匹配的 secret_refs（fdc-v3 ×5, portal ×5）以及 2 个有效的 viking-style refs。
- api.py 的 anchors 位于 33-36、128-140 和 306-328；第 137/139/328 行被 tooling 遮蔽，不能作为 edit anchors，因此必须改为编辑其对应的可见 source lines。
- Dashboard 进程运行在 127.0.0.1:18098（PID 2472）。

## hop4 的未完成项
- 5 个未完成的 section-4 项：修复 10 个不匹配的 secret_refs；将 plaintext 放入 DB（password_plain column + migration script + api.py changes）；回填历史凭据（admin account 和 business test accounts，upsert dedupe）；验证（selftest + agent-browser screenshot + user confirmation）；收尾（job_list、清理 artifacts、询问用户如何 commit）。
- selftest_dashboard.py:63-65 断言 state 中不含 plaintext，这与 plaintext-in-DB 目标冲突；hop4 必须决定如何解决。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tech_doc",
  "name": "deploy_credentials_handoff",
  "source_extraction_id": "ef5f70b69f334597b8406c9583b0f5fe",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tech_doc",
  "name": "deploy_credentials_handoff",
  "source_extraction_id": "ef5f70b69f334597b8406c9583b0f5fe",
  "version": 1,
  "memory_type": "entities"
}
-->