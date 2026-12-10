# LeaseContractCendController（实体记录）
É o controlador C-end dos fluxos de contrato de locação no módulo zhi3-presale.

## Identidade e escopo
- Caminho: zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract\controller\LeaseContractCendController.java; @RequestMapping("/leaseContract/c").
- Alinha as interfaces C-end 3.1–3.11 do documento story1546-C端接口设计.md; foi atribuído a zhishu em 2026-12-09.
- Suporta apenas pessoas físicas, sem empresa/código de crédito, e isola dados pelo usuário logado via APPLICANT_USER_ID.

## Endpoints
- POST /user/loginByTicket troca ticket 苏服办 por login local; era stub, TODO B4 para validação real e emissão de token, retornando apenas currentUserId.
- POST /propertyRightVerification faz verificação de propriedade e cria registro com BIZ_STATE=0.
- POST /verificationInfo obtém dados de verificação/criação por id.
- POST /extensionSave, documentado como 3.11 延续登记, recebe LeaseContractExtensionSaveDto validado e retorna JsonResult.success(leaseContractService.extensionSave(dto)).

## Estados e progresso
- Em 2026-12-09, inspeção estática encontrou que endpoints 3.2–3.11 não tinham gate de login; só 3.1 chamava currentUserId(), um stub que retornava null.
- statusLabel mapeia bizState=2 ou approveState=2 para 已备案, approveState entre 3 e 9 para 已驳回, bizState=1 para 审核中 e o restante para 待提交.
- buildProgress gera quatro nós: 提交申请 sempre 已完成; 系统受理 已完成 se bizState 1 ou 2; 区县审核 已完成 com approveState=2, 处理中 se approveState não nulo e não 0; 备案完成 已完成 somente com approveState=2.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "controlador Java",
  "name": "lease_contract_cend",
  "source_extraction_id": "edb18236561e499992f88e011e0b589c",
  "version": 1,
  "memory_type": "entities"
}
-->