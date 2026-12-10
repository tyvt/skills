# Modelo de Plano Técnico（记录）
É o template Markdown usado para planos técnicos e handoffs.

## Estrutura
- Arquivo D:\plan\TEMPLATE.md; front matter com status draft, human_confirmed false, risk low, review_override false e campos session e title.
- Contém as seções 一、前因后果, 二、已核验事实, 三、实施方案（分步）, 四、风险与回滚, 五、验证计划 e 六、范围.
- A seção 二、已核验事实 exige que cada item traga evidência "文件:行"; a implementação é uma tabela com colunas 步骤, 落点文件:函数, 改动 e 验证.

## Regras de validação
- A seção de verificação pede comandos de teste unitário, selftest, checagem estática e indica "未执行" quando não executados; também pede critérios quantitativos quando houver.
- Para tarefas frontend, exige validação real com agent-browser, evidência em vídeo/captura e confirmação do usuário antes de commit/push ou gravação no ZenTao.
- Perguntas de submissão não devem aparecer na rodada de confirmação do plano.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "modelo de documento",
  "name": "plano_template",
  "source_extraction_id": "edb18236561e499992f88e011e0b589c",
  "version": 1,
  "memory_type": "entities"
}
-->