# story1546租赁备案C端
苏州市房地产检测V3后端与苏州市区租赁一件事H5前端的前后端同步开发任务，聚焦租赁备案C端接口3.1–3.11。

## 目标与状态
- 用户目标原话「同步开始前后端开发」；验收＝后端7项编译✅ + 前端12页验证门（截图/mock相似度100%还原设计稿，navbar默认栏）✅ + 3.1–3.11接口联调
- 编译与验证门均已完成；残余＝C端mine四态统计深化（LeaseContractCendController.java:137-149空壳桩，counts全0/list空，按APPLICANT_USER_ID隔离）+ 提交 + 回写禅道附图
- chain_id=story1546-fe-be-dev，不设maxHops，终止只看第4节清空+第9节目标达成

## 仓库与分支
- 后端主仓 D:\repository\苏州市房地产检测V3后端仓库；worktree D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend
- 后端分支 feature/story1546-cend，基于 dev HEAD 3fa8caf0a1ef
- 前端新仓 D:/repository/苏州市区租赁一件事H5，前端API src/api/leaseContract.js（P='/leaseContract/c'）
- DBX连接 d4e4e9b7-06e4-4487-b8bf-4c4270255c61（房地产监测V3，dameng），schema ZHISHU_PRESALE，表T_LEASE_CONTRACT（主键LEASE_CONTRACT_ID，列APPLICANT_TYPE已存在）

## 用户确认决策与流程
- scope=前后端同步；applicantType=先查库（已补APPLICANT_TYPE列）；SSO=先mock后补；DDL已打通
- 禅道任务免二次问：用户确认验证通过＝提交推送+回写都做，明示暂不提交除外
- 改项目代码前须走 dsh-plan-gate（计划审核+用户确认）
- 前端验证门：截图→自检→同条正文present+正斜杠内嵌→用户确认→提交/回写→最后清产物

## 环境与已知坑
- C端3.1–3.11无需token直连（request.js:8-30不带Authorization）；部署nginx 8202，后端直连9213
- dbx_query/dbx_execute_batch/dbx_execute_and_show 执行DDL全报SQL_BLOCKED，补列须走JDBC通道
- 本机无达梦客户端disql；8848无Nacos监听（用远程域名/bootstrap.yml）
- 读.env触发CREDENTIAL_DENIED；PowerShell $_ 被MSYS bash展开；skill参数名name、ops_glob的pattern为数组
- 真实合同id 2109628820558536706（已备案）；hop41新建草稿id 2130823810067054593（BIZ_STATE=0）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "项目",
  "name": "story1546租赁备案C端",
  "source_extraction_id": "deb7f26506de4c7faf80f7792cc8a085",
  "version": 1,
  "memory_type": "entities"
}
-->