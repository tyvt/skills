# 物业手持B端
物业手持B端 is a Vue frontend project for Suzhou housing property handheld B-end users, and the code-change repository for ZenTao bug 7106.

## Code and branches
- Repository path: D:/repository/物业手持B端; branch main-suzhufang.
- Community announcement list frontend: announcement/index.vue; line 156 publish-unit fallback chain ends with `|| '发布单位'` (literal text).
- Frontend publish-unit chain already reads item.publishUnit; the real company name requires backend passthrough of that field.
- Back navigation calls /property/backlog/statistics, which returns 404.

## Relations to other repositories
- Bug 7106 also requires changing 苏住房后端 (SysMsgListVo inside the common-framework submodule); full-stack scope was user-authorized.
- The current session cwd was D:/repository/苏住房G, but 苏住房G serves only as scheduling context; code location and edits follow 物业手持B端.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "frontend_project",
  "name": "物业手持B端",
  "source_extraction_id": "c16ae4cdbbe34c6c913b3bb7040aeb30",
  "version": 1,
  "memory_type": "entities"
}
-->