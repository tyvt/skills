# 摘要
# common-framework
common-framework is the backend repository used for Suzhufang menu query changes.

## Description
- The repository remote was moved from `zhishu/common-framework.git` to `zhishu/basic-module/common-framework.git`; GitLab reported this during a push on 2026-12-10.
- Menu query work touched `SysMenuController.java`, `SysMenuQueryDto.java`, and `SysMenuServiceImpl.java` under `common-framework-server/src/main/java/com/zhishu/system/menu`.
- `bootstrap.yml` and `SysMsgListVo.java` were treated as non-target local changes and preserved during the menu query work.

## Menu Query Capability
- The backend SysMenu query supports permission-character search through `perms`, implemented as Controller fallback, DTO `perms` field, and Service `like` query.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "software_project",
  "name": "common_framework",
  "source_extraction_id": "8d48c9ec5c6648e98d6d5fbefa6d5972",
  "version": 1,
  "memory_type": "entities"
}
-->