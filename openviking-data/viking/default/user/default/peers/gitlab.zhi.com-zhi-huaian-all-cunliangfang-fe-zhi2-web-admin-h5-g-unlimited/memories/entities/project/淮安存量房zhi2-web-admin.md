# 淮安存量房 zhi2-web-admin
淮安存量房业务的前端后台项目，用于预售资金监管等业务的缺陷修复与调试。

## 项目信息
- 本地代码路径为 `D:\repository\淮安存量房\zhi2-web-admin`；预售协议调试文件为 `src/views/v1/presale/stock/agreement/detail.vue`
- GitLab 项目标识为 `gitlab.zhi.com-zhi-huaian-all-cunliangfang-fe-zhi2-web-admin-h5-g-unlimited`
- `.env` 中 `VITE_APP_PROXY_ADDRESS` 为 `http://unlimited.g.h5.admin.web.v2.cunliangfang.all.huaian.dev.zhi.com`

## 部署环境
- 部署面板（registry）没有“淮安存量房”条目，查询 project='cunliangfang' env='uat' 返回“未找到环境记录”
- 2026-12-11 尝试用 agent-browser 访问该 dev 地址复现，被 net::ERR_BLOCKED_BY_CLIENT 阻止
- 业务库中查询 SYS_DICT_DATA 字典表失败（无效的表或视图名）

## 监管类型计算现状
- 2026-12-11 代码分析：detail.vue 用 `@change="setregulatory"` 处理监管类型下拉，@input/@blur 调 moneyCalculation，但没有对 form.regulatoryType 的 watch
- 监管金额输入 disabled 条件为 `!form.contractAmount || String(form.regulatoryType) !== '1'`
- 兄弟项目 bankConfirm/detail.vue 也用到 setregulatory 和 moneyCalculation
- 2026-12-11 会话开始时已有修复提交 `d76894666`
- 2026-12-11 确认：本轮监管划转金额修复的真实 bug 页面是 `src/views/v1/presale/stock/agreementMortgage/detail.vue`（带押过户协议签售），非此前以为的 agreement/detail.vue

## 本轮修复进展
- 2026-12-11 交接链 bug4928资金监管类型切换计算续接至 hop=2（maxHops=10）；计划 session-9c20bc30 已 approved、基线 build exit=0。
- 2026-12-11 三页（agreementMortgage/bankConfirm/comprehensiveQuery detail.vue）已按基准口径补齐联动；bankConfirm/detail.vue 重复的 moneyCalculation 已去重：删除旧 line 481 简单相减版、保留 line 447 基准口径版，现仅一处定义；用户明示跳过实机验证、仅改代码、不提交不推送不回写禅道。
- 已知坑：达梦 Dameng_w6zs 仅 19 张表、无 sys_dict_data；禅道 zt_bug 无 version 列、zt_file 无 filePath 列（正确列 pathname/title/extension）。
- 构建须 orchestrate op:full execution，裸 npm run build 被 orchestrator-gate 拒；.vue 不做 node --check。
- 2026-12-11 改后 build 经 orchestrate op:full 执行成功 exit=0；首调报 INVALID_EXECUTION（结构化执行需绝对 workdir、安全 program/args，shell 元字符须走授权流程），加载 tool-call-hygiene skill 后重试成功。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "淮安存量房zhi2-web-admin",
  "source_extraction_id": "8439fe1f45b04a459db3136c643db1eb",
  "peer_id": "gitlab.zhi.com-zhi-huaian-all-cunliangfang-fe-zhi2-web-admin-h5-g-unlimited",
  "version": 5,
  "memory_type": "entities"
}
-->