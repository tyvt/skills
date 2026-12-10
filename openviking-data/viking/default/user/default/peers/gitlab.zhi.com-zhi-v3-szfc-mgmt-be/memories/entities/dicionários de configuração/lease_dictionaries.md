# Dicionários de locação（记录）
Valores de dicionário usados por contratos de locação no sistema.

## Canais
- `lease_contract_channel`: `0` 窗口登记, padrão, com `LIST_CLASS = info` e observação `后台创建默认渠道`; `1` 苏住房, com `LIST_CLASS = primary`; `2` 苏服办, com `LIST_CLASS = success`.
- Os registros de `lease_contract_channel` foram criados por `system` em 2026-10-12 10:22:41 e têm `STATUS = 0`.

## Tipos de locação
- `lease_type`: `0` 整租, padrão, com `LIST_CLASS = primary` e `STATUS = 0`; `1` 分租, com `LIST_CLASS = info` e `STATUS = 0`; `2` 集宿, com `LIST_CLASS = warning` e `STATUS = 1`; `3` 按床位, com `LIST_CLASS = danger` e `STATUS = 1`.
- Os registros de `lease_type` foram criados por `system` em 2026-10-12 10:22:54; `分租` foi atualizado em 2026-11-05 14:28:40, e `集宿` e `按床位` em 2026-11-05 14:28:43.

## Localização
- `COMMON-FRAMEWORK-PORTAL` contém `JIMU_DICT`, `JIMU_DICT_ITEM`, `SYS_DICT_DATA` e `SYS_DICT_TYPE`.
- `COMMON_FRAMEWORK` contém `JIMU_DICT`, `JIMU_DICT_ITEM`, `SYS_DICT_DATA`, `SYS_DICT_TYPE`, `SYS_DICT_DATA_BAK_20260901` e `SYS_DICT_TYPE_BAK_20260901`.
- `ZHISHU_PORTAL` contém `T_PORTAL_DICT_DATA` e `T_PORTAL_DICT_TYPE`.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "dicionários de configuração",
  "name": "lease_dictionaries",
  "source_extraction_id": "b374c1592e904148b38efba2b3a18028",
  "version": 1,
  "memory_type": "entities"
}
-->