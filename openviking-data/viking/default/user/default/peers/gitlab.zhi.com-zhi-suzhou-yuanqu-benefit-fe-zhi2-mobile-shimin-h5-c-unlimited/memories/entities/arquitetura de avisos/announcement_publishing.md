# Publicação de Avisos no estate-manage（记录）
O sistema estate-manage publica avisos (公告) somente pela API interna addFinishedMsg do serviço system; o MsgController do property apenas consulta e marca como lido.

## Pontos de Entrada
- O MsgController do property (`/v2.0/property/msg`) expõe só `/page` (GET, consulta) e `/read` (POST, marcar como lido); não há endpoint de escrita.
- O SysMsgController G-end (`/v2.0/system/msg`) gerencia avisos com `@RequiresPermissions`; endpoints vistos: `/page`, `/pageByRegion`, `/getLast`, `/export`.
- A única escrita de avisos é `addFinishedMsg` da API Feign `RemoteNoticeService` do serviço system (`@RequestMapping("/api/msg")` + `@PostMapping("/addFinishedMsg")`), sem anotação de permissão.
- A API Feign é interna (chamada por nome de serviço) e não é exposta ao gateway frontend; `system/msg/page` pertence ao SysMsgController G-end, não a essa API.

## Observações de Ambiente (2026-12-08)
- `/api/v2.0/system/msg/page` responde 200 com total=2536 pelo gateway 192.168.1.30; `property/msg/page` do frontend retorna 44 avisos reais, indicando serviços remotos ativos.
- Todas as variantes de caminho testadas para `addFinishedMsg` pelo gateway retornaram 404: `/system/msg/addFinishedMsg`, `/add`, `/publish`, `/addFinished` e `/property/msg/addFinishedMsg`.
- `/api/v2.0/system/msg/listByStage` retornou 400 (erro de negócio) e `/api/v2.0/system/notice/list` retornou 404.
- Localmente só os jars autonomy e maintenance estavam rodando (modelo em `run-autonomy.cmd`); property e system não estavam iniciados.

## Direção de Escrita
- `addFinishedMsg` insere uma linha em sys_msg com msgUrl; a abordagem considerada mais confiável foi chamá-la diretamente no jar do serviço system, mas ele está remoto (atrás de 192.168.1.30).
- Alternativa levantada: usar um endpoint add/publish do SysMsgController G-end, que exige token G-end com as permissões correspondentes.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "Arquitetura de Avisos",
  "name": "announcement_publishing",
  "source_extraction_id": "0caa76b8c6ff44828ccd80e6635da951",
  "version": 1,
  "memory_type": "entities"
}
-->