# Reteste pendente dos endpoints（记录）
Em 2026-12-10, ficou pendente repetir com um identificador de contrato real os endpoints 3.3 verificationInfo, 3.5 detail e 3.10 certificate em POST http://127.0.0.1:9213/leaseContract/c/... até retorno 200; a causa anterior de 500 por coluna ausente foi removida.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...后端编译主仓、G1/G2、hop10–13 移植、hop18–24 各项。
17 |
18 | ## 未完成（按优先级）
19 | 1. **【P0｜重测 3.3/3.5/3.10】** 补列已完成，用真实合同 id 直连 `POST http://127.0.0.1:9213/leaseContract/c/...` 重测 3.3 verificationInfo / 3.5 detail / 3.10 certificate 到 200（无需 token）。此前 500 根因已消除。
20 | 2. **【P1｜真实 payload 串跑 3.1–3.11】** 空 payload 的 400 是业务校验非缺陷；用真实数据串起来解 index「请求失败」。
21 | 3. **【P2｜C 端 mine 深化 + 提交 + 回写禅道附图】** 后端 worktree `feature/story1546-cend` + 前端新仓 `D:/repository/苏州市区租赁一件事H5`；...
...
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...3.2/3.4/3.7/3.8/3.11=400 业务校验（空 payload，正常）；3.3/3.5/3.10=500（DB 缺列）——**hop38 已补列，尚未重测**。
45 | - 本跳新增：JDBC 直连补列 ✅ + 复查列定义 ✅；未重测 3.3/3.5/3.10、未提交、未回写禅道（成本触顶，留待 hop39）。
46 |
47 | ## 已知坑与禁止重做
48 | - **勿再试 dbx_query / dbx_execute_batch / dbx_execute_and_show 执行 DDL**：全部报 `SQL_BLOCKED: High-risk SQL is disabled in DBX MCP settings`；...
...
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...第 4 节清空则回报链路终止、不排程。
57 | 2. 用真实合同 id 重测 3.3 verificationInfo / 3.5 detail / 3.10 certificate 到 200（`curl -sS -X POST http://127.0.0.1:9213/leaseContract/c/...`，无需 token）；再真实 payload 串跑 3.1–3.11。
58 | 3. C 端 mine 深化 + 提交（后端 worktree + 前端新仓）+ 前端验证门出图→用户确认→回写禅道附图（免二次问）→最后清产物；...

<!-- MEMORY_FIELDS
{
  "event_name": "Reteste pendente dos endpoints",
  "goal": "Planejar retestes",
  "summary": "Em 2026-12-10, ficou pendente repetir com um identificador de contrato real os endpoints 3.3 verificationInfo, 3.5 detail e 3.10 certificate em POST http://127.0.0.1:9213/leaseContract/c/... até retorno 200; a causa anterior de 500 por coluna ausente foi removida.",
  "ranges": "14-16,35-36,41-42",
  "source_extraction_id": "9ac2618a88644f28abd63bde0d4d8b5f",
  "version": 1,
  "memory_type": "events"
}
-->