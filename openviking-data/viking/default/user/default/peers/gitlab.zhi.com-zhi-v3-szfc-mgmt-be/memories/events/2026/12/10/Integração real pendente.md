# Integração real pendente（记录）
Em 2026-12-10, ficou pendente executar a integração real dos endpoints 3.1–3.11 com dados reais para resolver o erro "请求失败" do index; respostas 400 com payload vazio foram consideradas validação de negócio, não defeito.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...7 |
8 | ## 原始目标
9 | 用户原话（逐字）：「同步开始前后端开发」
10 | 验收：后端 7 项编译通过 ✅ + 前端 12 页经验证门（截图/mock 相似度对比 100% 还原设计稿，navbar 默认栏）✅ + 3.1–3.11 接口联调。...
...
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: .....` 重测 3.3 verificationInfo / 3.5 detail / 3.10 certificate 到 200（无需 token）。此前 500 根因已消除。
20 | 2. **【P1｜真实 payload 串跑 3.1–3.11】** 空 payload 的 400 是业务校验非缺陷；用真实数据串起来解 index「请求失败」。
21 | 3. **【P2｜C 端 mine 深化 + 提交 + 回写禅道附图】** 后端 worktree `feature/story1546-cend` + 前端新仓 `D:/repository/苏州市区租赁一件事H5`；...
...
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...Nacos 为远程 `nacos.dev.zhi.com`（本机 8848 未监听，hop38 实测 127.0.0.1:8848 连接失败；以 bootstrap.yml 为准）。
44 | - 接口实调（hop35）：3.1/3.6/3.9=200；3.2/3.4/3.7/3.8/3.11=400 业务校验（空 payload，正常）；3.3/3.5/3.10=500（DB 缺列）——**hop38 已补列，尚未重测**。
45 | - 本跳新增：JDBC 直连补列 ✅ + 复查列定义 ✅；...
...
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...第 4 节清空则回报链路终止、不排程。
57 | 2. 用真实合同 id 重测 3.3 verificationInfo / 3.5 detail / 3.10 certificate 到 200（`curl -sS -X POST http://127.0.0.1:9213/leaseContract/c/...`，无需 token）；再真实 payload 串跑 3.1–3.11。
58 | 3. C 端 mine 深化 + 提交（后端 worktree + 前端新仓）+ 前端验证门出图→用户确认→回写禅道附图（免二次问）→最后清产物；...

<!-- MEMORY_FIELDS
{
  "event_name": "Integração real pendente",
  "goal": "Integrar endpoints",
  "summary": "Em 2026-12-10, ficou pendente executar a integração real dos endpoints 3.1–3.11 com dados reais para resolver o erro \"请求失败\" do index; respostas 400 com payload vazio foram consideradas validação de negócio, não defeito.",
  "ranges": "6,15-16,34-35,41-42",
  "source_extraction_id": "9ac2618a88644f28abd63bde0d4d8b5f",
  "version": 1,
  "memory_type": "events"
}
-->