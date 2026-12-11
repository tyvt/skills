# 太仓G 前端（zhi1-web-admin）
zhi1-web-admin 是苏州太仓物管平台的前端子模块，覆盖注册/登录、版心加宽与父子模块交付清理；提交推送与版心交付明细分别见实体卡「zhi1 任务2334 提交推送与登录回退」和「zhi1 注册版心加宽交付」。

## 项目信息
- GitLab 路径 `gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited`，本地路径 `D:\repository\太仓G\zhi1-web-admin`。
- `package.json` 里的一个依赖安装脚本被改过，属于既存的用户未确认改动，必须保持不动。
- 部署注册表：太仓G 的项目 key 是 `2334-registration`（不是 `taicang-g`/`太仓G`），另一个项目 key 为 `太仓一网通办H5`；env `local` 的 port=127、port_base=127、dist_root=`D:/repository/太仓G/dist`、backend_gateway=`http://127.0.0.1:8080/prod-api/`、frontend_url=`http://localhost:127`，login_user 与 secret_ref 为空、password_resolved=false、secret_ref_path=null，解析备注「secret_ref 格式非法，未解析」。

## 任务关联
- 任务 2334 为企业注册流程优化；相关材料：`zhi1_任务2334`、`zhi1 登录注册验证码默认隐藏`、`zhi1 企业注册登录契约`、`zhi1 注册流程联调与 E2E 验证`、`zhi1 企业注册流程实施计划复审`（第 14 次复审）、`太仓物管后端`（分支/接口/Nacos）。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi1_web_admin",
  "source_extraction_ids": [
    "8b6e010b742341afbd2e7e365864bfc7",
    "90dab15087d2489ababfb0a53b711dad"
  ],
  "source_extraction_id": "d6fb0c613e764bd4bdd59a18b1b447e7",
  "version": 59,
  "memory_type": "entities"
}
-->