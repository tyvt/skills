---
decision_id: -B--0de6b754-bug_fix
source_repo: 物业手持B端
commit_sha: 0de6b754aa24b20bc30a6da6045bf803aca7bfff
created: 2026-12-03
dedup_key: bug_fix:134c588dbbbdcb6b
memory_type: bug_fix
---

# fix(login): 门户免登与退出回跳修复



- document.referrer 在 onMounted 最前无条件记录门户地址，避免换票失败时丢失
- checkingTicket 门控首屏登录卡，票据校验期间不闪登录页
- 退出登录统一 redirectAfterLogout 读门户地址整页回跳

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->