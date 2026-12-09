# zhi3-presale
Serviço de pré-venda no repositório backend de inspeção imobiliária de Suzhou V3, baseado em Spring Boot e Nacos.

## Descrição
- zhi3-presale é o serviço de negócio de pré-venda fornecido pelo módulo zhi3-presale do repositório 苏州市房地产检测V3后端仓库.
- O título da documentação de interface Springdoc é "预售业务服务接口文档（zhi3-presale）", com knife4j habilitado.

## Configuração
- A porta do servidor Tomcat é 9213 e o profile ativo é dev.
- Usa Nacos como centro de registro e configuração, endereço nacos.dev.zhi.com, usuário nacos.
- O namespace do Nacos é suzhou-shiqu-fangchanzonghe e o formato dos arquivos de configuração é yml.
- As configurações compartilhadas incluem application, shared-druid, shared-redis, shared-seata, frontend-config e zhi3-presale.

## Descoberta de Arquitetura
- As rotas do gateway ficam na configuração compartilhada application.yml do Nacos, não em arquivos locais.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "serviço de software",
  "name": "zhi3_presale",
  "source_extraction_id": "ca69dbaed5294e349a826f8cc5b57fdd",
  "version": 1,
  "memory_type": "entities"
}
-->