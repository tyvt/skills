# 摘要
# SYS_FLOW_CONFIG
Tabela de configuração de fluxo de aprovação observada no banco do sistema.

## Colunas
- Chave e negócio: `FLOW_CONFIG_ID` (`INT`) e `BUS_CODE` (`VARCHAR`).
- APIs e fluxo: `SUBMIT_API`, `APPROVAL_API`, `PROC_DEF_ID` e `FLOW_NAME` (`VARCHAR`).
- Organização e auditoria: `DEPT_ID` (`BIGINT`), `DEPT_NAME`, `CREATE_USER`, `CREATE_TIME`, `UPDATE_USER` e `UPDATE_TIME`, com `CREATE_TIME` e `UPDATE_TIME` do tipo `TIMESTAMP`.

## Consultas
- A consulta de colunas retornou 12 colunas em `SYS_FLOW_CONFIG`.
- Uma consulta por `BUS_CODE`, `SUBMIT_API`, `APPROVAL_API`, `PROC_DEF_ID`, `FLOW_NAME` e `DEPT_ID` não retornou linhas em 2026-12-08.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->