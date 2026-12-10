# Backend do Suzhufang（记录）


# Backend do Suzhufang
Repositório backend Java multi-módulo do Suzhufang citado durante a investigação da consulta de menus do painel administrativo.

## Estrutura
- O caminho raiz citado foi `D:\repository\苏住房后端`.
- Os módulos listados foram `common-flowable`, `common-framework`, `common-gateway`, `common-utils`, `data-property`, `logs`, `service-expand`, `worktrees`, `zhi2-autonomy`, `zhi2-benefit-api`, `zhi2-benefit-server`, `zhi2-credit`, `zhi2-evaluation`, `zhi2-external`, `zhi2-maintenance` e `zhi2-property`.

## Controller de Menu
- O controller fica em `D:\repository\苏住房后端\common-framework\common-framework-server\src\main\java\com\zhishu\system\menu\controller\SysMenuController.java`.
- A classe usa `@RequestMapping("/v2.0/system/menu")`, expõe `GET /list` com permissão `system:menu:list`, recebe `ZHI_PROJECT_ID` e `SysMenuQueryDto`, e chama `menuService.listByProjectId(projectId, queryDto)`.
- Em `/list`, se `parentId` for nulo e `menuName` estiver em branco, `parentId` é definido como `0L` para iniciar pelo nível superior.

## DTO de Consulta
- O DTO fica em `D:\repository\苏住房后端\common-framework\common-framework-server\src\main\java\com\zhishu\system\menu\domain\SysMenuQueryDto.java`.
- `SysMenuQueryDto` contém `parentId`, `menuId`, `menuName`, `menuTypes`, `busCode`, `visible`, `status`, `ifUseAuth`, `isMuluOrBusCodeNotEmpty`, `busCodeNotEmpty`, `homePage`, `iconColor`, `backgroundColor` e `picture`.
- Os comentários do DTO descrevem `menuTypes` como tipos `M` para diretório, `C` para menu e `F` para botão.
- Os comentários também indicam codificações `0`/`1` para `visible`, `status`, `ifUseAuth`, `isMuluOrBusCodeNotEmpty`, `busCodeNotEmpty` e `homePage`, além de `iconColor`, `backgroundColor` e `picture` como campos visuais.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "repositorio_backend",
  "name": "suzhufang_backend",
  "source_extraction_id": "c3d20bebddf6418c82bbc3e2864c501a",
  "version": 1,
  "memory_type": "entities"
}
-->