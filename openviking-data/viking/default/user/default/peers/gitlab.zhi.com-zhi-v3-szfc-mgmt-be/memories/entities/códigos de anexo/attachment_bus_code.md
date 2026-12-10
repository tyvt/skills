# AttachmentBusCode.java（实体记录）
Classe de constantes em `common-api/src/main/java/com/zhishu/commonApi/file/api/attachment/constant/AttachmentBusCode.java` que define códigos de negócio para anexos de registro imobiliário.

## Códigos de locação
- `LEASE_COMPANY_RECORD = "zljgxx"`, `LEASE_REGISTER = "030300"`, `LEASE_COMPANY_CHANGE = "zljgbgxq"` e `LEASE_OPENING = "030310"` mapeiam empresas de locação, registro, alteração e abertura.
- `LEASE_PERSONNEL = "zlcyryba"` é o código de pessoal de locação mantido após a convergência de requisitos de 2026-10-12; `LEASE_PERSONNEL_CHANGE = "zlcyrybg"` também aparece no arquivo, mas o comentário indica que apenas `LEASE_PERSONNEL` deve ser mantido.
- `LEASE_CONTRACT_OPERATOR_AUTH = "zljghtsq"` representa a autorização do operador do contrato; 公司授权委托书 foi incorporada ao pacote de registro, com configuração opcional e validação rigorosa pelo backend pelo nome da configuração no envio do operador.
- `LEASE_CONTRACT_ENTRY = "zlhtlr"` é usado para entrada de contrato de locação; `LEASE_CONTRACT_RECORD = "zlhtba"` é usado para registro de contrato de locação.

## Anexos e requisitos
- Entrada de contrato exige certificado de propriedade, documento do proprietário, contrato de locação residencial e outros materiais; registro exige pedido de registro, procuração de gestão de ativos, declaração de co-proprietário e os mesmos documentos.
- Pessoal de locação usa `busId = personnelRecordId`, diferenciando registro e alteração pelo `busCode`; itens de configuração usam o mesmo nome do código de registro.
- Comentários de anexos incluem `企业备案申请--资质信息`, `企业备案--资质信息` e `开发企业从业人员备案--要件附件（身份证正反面）`.
- `T_APPENDIX_CONFIG` não passa por changelog; em cada ambiente é mantida manualmente na página de anexos, no menu `从业人员备案` (`BUS_CODE=cyryba`).

## Outros registros
- `fzjgba` identifica anexos de registro de filial de agência, com `busId = agencyBranchId`.
- Anexos de registro de projeto atendem `zhi3-prefund /prefund/projectDelivery/add` e a STORY #1123 【房产】交付备案申请; anexos de registro de empresa atendem `/company/companyApply/add`.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "códigos de anexo",
  "name": "attachment_bus_code",
  "source_extraction_id": "b374c1592e904148b38efba2b3a18028",
  "version": 1,
  "memory_type": "entities"
}
-->