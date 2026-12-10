# story1546-fe-be-dev（实体记录）
Projeto de desenvolvimento sincronizado de frontend e backend para o sistema de fiscalização imobiliária V3 de Suzhou.
## Escopo
- Objetivo original do usuário: iniciar desenvolvimento frontend e backend em paralelo.
- Aceitação declarada: 7 itens do backend compilando, 12 páginas do frontend com capturas e comparação de mock, meta de 100% de fidelidade ao desenho e navbar padrão, e integração real dos endpoints 3.1–3.11.
- Branch backend confirmada: feature/story1546-cend, baseada no HEAD dev 3fa8caf0a1ef.
- O campo applicantType deve ser resolvido primeiro por consulta ao banco; SSO deve começar com mock e depois ser complementado.
## Ambiente
- Worktree do backend: D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend; repositório frontend: D:/repository/苏州市区租赁一件事H5; cwd é o repositório principal do backend.
- Deploy: porta 8202; backend C端 aponta diretamente para 9213 via .env VITE_BASE_API; não alterar nginx sem o painel.
- Banco Dameng: dameng.v2.fangchanzonghe.shiqu.suzhou.dev.zhi.com:5236, esquema ZHISHU_PRESALE, tabela T_LEASE_CONTRACT; a conta vem do Nacos remoto.
- Nacos: nacos.dev.zhi.com, namespace suzhou-shiqu-fangchanzonghe, dataId zhi3-presale.yml; 127.0.0.1:8848 não escuta, então não usar curl local nem salvar senhas no projeto.
## Restrições
- Não procurar auth/token: request.js não envia cabeçalho Authorization e o C端 não exige login.
- Não usar dbx_query, dbx_execute_batch ou dbx_execute_and_show para DDL; eles bloqueiam SQL de alto risco.
- Para DDL, usar o driver Dameng em C:/Users/Administrator/.m2/repository/com/dameng/DmJdbcDriver18/8.1.3.62/DmJdbcDriver18-8.1.3.62.jar com JDK D:/sdk/apps/temurin21-jdk/21.0.13-9.0/bin/.
- Mudanças futuras no código do projeto devem seguir o gate de planejamento dsh-plan-gate.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "Projeto de desenvolvimento",
  "name": "story1546_fe_be_dev",
  "source_extraction_id": "9ac2618a88644f28abd63bde0d4d8b5f",
  "version": 1,
  "memory_type": "entities"
}
-->