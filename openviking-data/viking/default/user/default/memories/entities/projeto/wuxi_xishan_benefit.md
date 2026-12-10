# Implantação Wuxi Xishan Benefit (estate-manage)（记录）


# Implantação Wuxi Xishan Benefit (estate-manage)
Backend estate-manage da plataforma de gestão imobiliária de benefícios de Wuxi Xishan, com o serviço local zhi2-autonomy.

## Identidade
- Código-base estate-manage em `D:\repository\estate-manage`; serviço `zhi2-autonomy` na porta 9606 e host 192.168.1.129.
- Namespace Nacos `wuxi-xishan-benefit` (config e discovery), grupo DEFAULT_GROUP.
- Domínio dev `http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com`.
- API de listagem: `/api/v2.0/autonomy/AppDecision/listDecisionView`, com `decisionId=2130548898501509120` no teste.

## Inicialização local
- Falha anterior: credencial Nacos ausente; o padrão `Nacos_qSMhGU8iktWi2TZx` era inválido, gerando 403, config vazia e datasource ausente.
- O namespace padrão `zscloud` estava errado; trocar para `wuxi-xishan-benefit` permitiu iniciar de uma vez.
- A credencial Nacos fica em `{{ov_privacy:default:viking://~/privacy/credential/nacos-taicang-dev#/values/password}}`.
- Sem mexer no Redis: hosts `127.0.0.1 redis` e portproxy `6379→192.168.1.100:16379` mantidos; o problema não era Redis.

## Diagnóstico de 401
- `无效的Token` no gateway remoto e no 9606 local indica sessão de login do token expirada no servidor, não código ou rota.
- O gateway remoto encaminha `/api/v2.0/*` para `172.10.6.1:8080` (header `x-proxy-url`), não para o 9606 local.
- Sem token retorna `令牌不能为空`; token falso retorna 500.
- A validação ocorre em `SecurityUtils.getLoginInfo()` (SecurityUtils.java:68), com login injetado por `HeaderInterceptor.java:34`.


<!-- MEMORY_FIELDS
{
  "category": "Projeto",
  "name": "wuxi_xishan_benefit",
  "source_extraction_id": "7f07fd04da754c429edc8d719551fdce",
  "version": 1,
  "memory_type": "entities"
}
-->