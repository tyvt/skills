# 禅道 Bug 7085：用户管理列表页隐藏“查看明文”
禅道 Bug 7085 要求隐藏统一门户“应用对接→用户管理”列表页的“查看明文”按钮（脱敏防泄露），保留用户详情中的同名按钮；代码改动已完成，实机验证与提交回写待下一跳接续。

## 工单与需求
- 工单链接 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7085；type=codeerror，刚分派给 tiany，备注无后端变更。
- 需求：列表页隐藏“查看明文”入口（脱敏防泄露），用户详情的“查看明文”须保留。
- 产品 60=统一门户、模块 1369=统一门户；菜单“系统管理→应用对接→用户管理”，路由 #/portal/integrationUser，域名 ...fangdichan.shiqu.suzhou.dev.zhi.com。
- 步骤截图 {24884.png} 已下载到 D:\禅道附件\bug\7085\file24884_image.png，作为页面证据。

## 代码定位与改动
- 目标仓库为 D:\repository\门户（非苏住房G），前端在 zhi2-web-admin 子模块；目标文件 D:\repository\门户\zhi2-web-admin\src\views\portal\user\index.vue。
- 列表页按钮在 portal/user/index.vue:7，toggleDesensitize 方法在 :110-113；已删除模板按钮容器（第 5-8 行）与失效方法（第 109-113 行）。
- 详情抽屉按钮 portal/user/components/UserDetailDrawer.vue:49 保留不动，其 cardDesensitizeFlag 逻辑独立完整。
- listMixins.js:19 默认 desensitizeFlag='1'（脱敏），该文件无 data/computed 覆盖，隐藏按钮后列表天然保持脱敏。
- 分支 develop/v2.6.2-portal，保留原有 dirty 状态（父仓5/子模块1）。

## 验证与阻塞
- 计划经 plan_review PASS（78/100，0 阻断）并获用户确认；npm run build 通过（exit 0，仅 Sass 弃用告警）；grep 确认列表模块无残留、详情按钮完好。
- 实机验证受阻：公司 dev 域名被 agent-browser 报 ERR_BLOCKED_BY_CLIENT（新会话/unroute/新 namespace 等 4 次均无法绕过）；本机 8091 被 门户H5.conf（server_name localhost）抢占，实际返回“苏住房防台防汛”页面；已备临时静态服务器 127.0.0.1:18091 托管门户 dist 供 DOM 验证。
- 用户提供 dev 账号 admin/{{ov_privacy:default:viking://~/privacy/credential/deploy_env-portal-dev-admin#/values/password}} 并要求登记面板：project_key=portal、env=dev、port=8091、gateway=192.168.1.199:8081，密码以隐私引用 deploy_env-portal-dev-admin 存储，明文未入库。

## 交接与待办
- 成本 1.00M 触发 P0 硬交接；chain_id=bug7085-portal-user-remove-plaintext，hop=1/10，sessionId=2b47d376a1c9。
- 交接文档 D:/plan/苏住房G/HANDOFF-CHAIN-bug7085-portal-user-remove-plaintext-hop1-20261130-182938.md；下一跳 session-4d2ee298，18:30:10 投递（new_once）。
- 待办：实机截图 → 用户确认 → 提交推送 + 回写禅道附图 → 清理产物。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7085",
  "source_extraction_id": "8f9e8021706b40e08777ec66e1d20ee7",
  "version": 1,
  "memory_type": "entities"
}
-->