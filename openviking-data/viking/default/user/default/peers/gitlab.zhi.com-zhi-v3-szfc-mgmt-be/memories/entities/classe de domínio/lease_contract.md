# LeaseContract.java（实体记录）
Classe de domínio em `zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/domain/LeaseContract.java` que mapeia a tabela `t_lease_contract` de registro de contratos de locação.

## Identificação
- A classe estende `BaseApprovalDO`; `leaseContractId` usa `@TableId("lease_contract_id", IdType.ASSIGN_ID)`.
- `entryContractCode` é o número de entrada do contrato; `recordContractCode` é gerado quando a aprovação passa.
- `companyRecordId` registra a empresa no envio da empresa; registro pela janela e pelo lado individual ficam vazios.

## Imóvel e proprietário
- `regionCode` é código administrativo `320xxx`, derivado do valor do dicionário `administrativeArea`, e é usado como parâmetro da consulta imobiliária.
- `administrativeArea` usa o dicionário `ECONOMIC_INSTITUTIONS_REGION`; o frontend envia `dictValue` e listas/detalhes renderizam a partir dele.
- `obligeeCardType` usa `real_estate_certType`; `buildingType` usa `building_structure`.
- `obligeeCardNo`, `realEstateOwnershipCertNo`, `houseAddress`, `houseArea`, `designPurpose`, `propertyOwner`, `idType` e `idNumber` armazenam certidão, imóvel e documento do proprietário.

## Contrato
- `signDate`, `leaseStartDate` e `leaseEndDate` usam `yyyy-MM-dd`; `channel` usa `lease_contract_channel`, com `0` para 窗口登记, `1` para 苏住房 e `2` para 苏服办.
- `leaseMouths`, `monthlyRent` e `contractAmount` registram meses, aluguel mensal e aluguel total calculado pelo backend como aluguel mensal multiplicado pelos meses.
- `paymentMethodPay` e `paymentMethodLock` registram pagamento `付` e depósito `押` em meses; `leaseType` usa `lease_type`, com `0` 整租, `1` 分租, `2` 集宿 e `3` 按床位, estando desativado para uso atual.
- `rentalArea`, `remark` e `recordCertSite` armazenam área alugada, observações e caminho do PDF de comprovação gerado após aprovação; falha deixa o caminho vazio.

## Validação imobiliária
- `hasCoOwner` indica 共有人 (`0` não, `1` sim), é mantido na página de entrada e exige o anexo `共有人同意出租证明`; isso está associado a 禅道2555.
- `bdcVerifyData` guarda o JSON bruto da consulta imobiliária de terceiros, com `fwlist` de imóveis e `cqrlist` de titulares; a ação de verificação não repete a chamada externa.
- `bdcVerifyTime` registra a hora da verificação externa no envio do registro, com formato `yyyy-MM-dd HH:mm:ss`; esses campos são associados a 禅道2555.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "classe de domínio",
  "name": "lease_contract",
  "source_extraction_id": "b374c1592e904148b38efba2b3a18028",
  "version": 1,
  "memory_type": "entities"
}
-->