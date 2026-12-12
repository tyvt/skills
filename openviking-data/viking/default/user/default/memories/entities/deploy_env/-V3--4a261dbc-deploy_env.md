---
decision_id: -V3--4a261dbc-deploy_env
source_repo: 苏州市房地产检测V3后端仓库
commit_sha: 4a261dbcf180cc8b5efbc86e544ebaacb90fef45
created: 2026-11-09
dedup_key: deploy_env:2360f4c15ca611d5
memory_type: deploy_env
---

# http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=4647 4647 【苏州房地产】经纪机构管理-机构入网信息-企业状态变更，输入调整说明最大值500字符保存报错服务器异常



达梦 VARCHAR2 按字节计（500 汉字=1500 字节），补一条带前置校验的扩容脚本，
把 T_COMPANY_RECORD.ACCOUNT_STATE_REMARK 扩到 VARCHAR2(2000)（≈666 汉字），
列宽已达标的环境 MARK_RAN，可重复部署；未改任何业务代码。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->