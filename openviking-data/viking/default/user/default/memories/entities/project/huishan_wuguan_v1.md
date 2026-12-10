
# 惠山物管 V1 前端
无锡惠山物业管理后台 H5 前端项目，通过 nginx 本地提供访问，包含业主决策投票路由。

## 身份
- GitLab 项目：gitlab.zhi.com-zhi-wuxi-huishan-wuguan-fe-zhi1-web-admin-h5-g-unlimited。
- 2026-11-26T17:49:44+08:00，审计判定为 VALID，因为在惠山 V1 代码中找到了 hasOnlineDecisionPush、isMaintainDecision、OwnerDecision 和 owner。
- 决策详情路由为 /jcgl/yzjc/ownerDecision/owner（名称 OwnerDecision/owner，第二段 owner）；新增表单为 /jcgl/yzjc/ownerDecision/owner/add?formMode=add。

## 本地部署
- 本地 nginx 站点 惠山物管V1.conf 在 http://localhost:8100/ 提供 D:\repository\惠山物管V1\dist，并代理 prod-api；登录使用管理员账号加图形算术验证码（2026-11-24 示例：8-5=?，答案为 3）。
- 登录后端路由为 /prod-api/code（base64 图片验证码）和 /prod-api/auth/login；AES 使用默认配置。
- 部署面板最初没有惠山物管 V1 条目，但任务 3127 验证期间 HTTP 登录成功，token 被注入到 agent-browser 会话中。


<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "huishan_wuguan_v1",
  "source_extraction_id": "fc9e45ccda38450abdf9467aa5d12bec",
  "version": 6,
  "memory_type": "entities"
}
-->