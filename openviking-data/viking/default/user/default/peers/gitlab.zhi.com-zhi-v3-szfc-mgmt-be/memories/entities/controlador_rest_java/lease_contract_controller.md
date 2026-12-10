# LeaseContractCendController（实体记录）
É o controlador REST que expõe operações C-end para contratos de locação.

## Endpoints
- O método extensionSave(@RequestBody @Validated LeaseContractExtensionSaveDto dto) fica em LeaseContractCendController.java:241.
- `POST /extensionSave` chama `leaseContractService.extensionSave(dto)` e retorna `JsonResult.success(...)` com o ID do contrato criado (linhas 240-243).

## Status e progresso
- `statusLabel(bizState, approveState)` mapeia bizState "2" ou approveState "2" para "已备案", approveState [3-9] para "已驳回", bizState "1" para "审核中" e o padrão para "待提交" (linhas 246-257).
- `buildProgress(bizState, approveState)` gera os nós "提交申请", "系统受理", "区县审核" e "备案完成", usando bizState e approveState para marcar "已完成", "处理中" ou "待办理" (linhas 260-275).
- `node(name, state)` preenche `CendProgressNode` com nodeName e state (linhas 279-282).


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->