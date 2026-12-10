# identificativo progetto budget（记录）
Durante la sessione del 2026-12-08, il piano precisava che l'msgUrl per budget/consuntivo doveva prendere projectId da publicityInfo.getRelBusinessId(), non da relBusinessCode; per il consuntivo estimate relBusinessCode restava l'identificativo della domanda e la logica原有 doveva rimanere invariata.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...D:\plan\园区V2H5\zt1497-msgurl-select-apply-2026120

[...]

lBusinessId 关联 → 预算/决算 msgUrl 的 projectId 必须取 `publicityInfo.getRelBusinessId()`，不能用 relBusinessCode；概算仍用 relBusinessCode 作申请编号，保持原样。
[Notice: Match starts at D:\plan\园区V2H5\zt1497-msgurl-select-apply-20261208-1115.md:39;...

<!-- MEMORY_FIELDS
{
  "event_name": "identificativo progetto budget",
  "goal": "regola progetto budget",
  "summary": "Durante la sessione del 2026-12-08, il piano precisava che l'msgUrl per budget/consuntivo doveva prendere projectId da publicityInfo.getRelBusinessId(), non da relBusinessCode; per il consuntivo estimate relBusinessCode restava l'identificativo della domanda e la logica原有 doveva rimanere invariata.",
  "ranges": "20-21",
  "source_extraction_id": "77ea723421d642deae2fa3f3eaba23ee",
  "version": 1,
  "memory_type": "events"
}
-->