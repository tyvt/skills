# Correção de compatibilidade do certificado（记录）
O usuário confirmou a alteração do método selfDecisionRangeIds para ser compatível com números de identificação armazenados tanto em texto claro quanto criptografados, solicitando que a modificação fosse realizada e testada automaticamente.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: 确认改动，改完自测，需要兼容加密和不加密的情况
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 确认：改 `selfDecisionRangeIds`，兼容明文与加密两种证件号存储。动手前先按规则取"加密口径"这个事实（计划前置事实清单），并查写入侧用的加密工具。

<!-- MEMORY_FIELDS
{
  "event_name": "Correção de compatibilidade do certificado",
  "goal": "Corrigir a verificação do certificado",
  "summary": "O usuário confirmou a alteração do método selfDecisionRangeIds para ser compatível com números de identificação armazenados tanto em texto claro quanto criptografados, solicitando que a modificação fosse realizada e testada automaticamente.",
  "ranges": "46-47",
  "source_extraction_id": "5abe8979a6a84959b77697a97072b052",
  "version": 1,
  "memory_type": "events"
}
-->