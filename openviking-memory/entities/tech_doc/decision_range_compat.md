# Compatibilidade de criptografia na consulta de intervalo de decisão（记录）
Investigação de 2026-12-09 no repositório estate-manage sobre a consulta de `decisionPlayerIdNumber` quando o login traz texto claro e o banco guarda ciphertext SM4.

## Contexto e objetivo
- Objetivo: corrigir a busca do próprio intervalo de decisão para aceitar o número de documento tanto em claro quanto cifrado.
- O `idNumber` da sessão de login é texto claro (`320205199001010015`); `t_decision_response` guarda SM4 em maiúsculas.
- `DecisionResponse.java:59-61` define `private String decisionPlayerIdNumber` com `@ApiModelProperty`/`@Excel` "决策人证件号".

## Mecanismo de criptografia
- `EncryptionInterceptor.java:88-127` (common-utils) criptografa só campos de entidade anotados com `@EncryptField`, não parâmetros `eq` do wrapper; é seguro consultar com condições em claro e cifrado juntas.
- `DataEncryptionServiceImpl` usa `SM4_KEY = "4F425BF621DD02D7077ED76DB9BE25E5"`, converte ID de 15 para 18 dígitos quando válido, escolhe AES ou SM4 e retorna o valor original se `encryptionEnabled=false`.
- `EncryptionInterceptor:96` retorna cedo quando `isAlreadyEncrypted=true` sem inspecionar o valor; esse mecanismo e seus riscos já estão em `bug7194_root_cause`.

## Padrões reutilizáveis
- `APPDecisionServiceImpl.java:539` (em `selectOptionH5V2`, :532-541): `encryptionService.encrypt(ctUserIdNumber, EncryptionAlgorithm.SM4).toUpperCase()`, após checar `isEncryptionEnabled()`.
- `OwnerCandidateApplyServiceImpl.java:516`: padrão de compatibilidade `equals(texto claro) || equals(encrypt(texto claro, SM4))`.
- Outras chamadas `encrypt(..., SM4)`: `APPDecisionServiceImpl:1296`, `DecisionResponseServiceImpl:199`, `OwnerCommitteeCandidateServiceImpl:281`, `OwnerCommitteeMemberServiceImpl:284`, `SuggestWeightRangeServiceImpl:246`.

## Caminho principal e plano
- `DecisionPlayerServiceImpl.java:52-57`: `listByIdNumberAndDecisionId` faz `decisionPlayer.setIdNumber(idNumber)` (consulta por entidade em claro) e chama `selectTMfDecisionPlayerList`; precisa cobrir também o caminho cifrado.
- Esse método é chamado por `APPDecisionServiceImpl:1007` e `DecisionResponseServiceImpl:187` (versão v1).
- Em 2026-12-09 o plano `D:\plan\estate-manage\self-decision-range-compat-20261209.md` foi aberto, mas a gravação foi bloqueada pelo gate até listar tarefas e rodar a compilação de linha de base.

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "decision_range_compat",
  "source_extraction_id": "2cacfc69e0d94b429ad09c66bcd77f9c",
  "version": 1,
  "memory_type": "entities"
}
-->