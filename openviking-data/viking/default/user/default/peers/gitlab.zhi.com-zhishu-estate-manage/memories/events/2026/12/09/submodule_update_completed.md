# Summary
On 2026-12-09 during Pipeline #25047, the build job ran on gitlab-runner 16.9.0 (656c1943), zhishu-runner Cazb4xxP (system ID r_F1ksuTk5wX7U), a Shell bash executor on host 54c1ea907a93, and git fetch depth 50; it checked out commit 092601d4 as detached HEAD for develop/v2.6.2 and updated submodules to c87a7e0ad3be70880cf3fb5535cce43907e13f60 for common-flowable, d0a6841375caca82e02cd09d1a7e3f64fee488c5 for common-framework, 02d450045305c3216b0de3a4c9c029b3e5e64d3b for common-gateway, 7068865bf4e950daef23ee58d0e2bebc64b31262 for common-utils, 117268048e957ec45c28ca066684e0d538c17d84 for data-property, ebcaebd7d7060f99d5d02b24e32ab8158d190076 for service-expand, a69ebd6ed9693b9af21c57344c69ba70863e9888 for zhi2-benefit-api, dbc1e5839280cb9b1550e527355ca437de2dd1a4 for zhi2-benefit-server, 1d0d61a7a092a6a33e65934975a036e73ac86e99 for zhi2-credit, d8b17ebd1cdb1d213d81c455c41c474e593bf1fd for zhi2-evaluation, cd7decf40110321d97e453ef8d18a429ad5522af for zhi2-external, f8804020f68a59e785a6bd53376c53a6979b3636 for zhi2-maintenance, and 1f283a68a52e1f77c2c2555261626363d4d769dd for zhi2-property; the logged zhi2-autonomy HEAD was 38d71a9b.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...zhi.com/zhishu/estate-manage/-/jobs/27200
Running with gitlab-runner 16.9.0 (656c1943)
  on zhishu-runner Cazb4xxP, system ID: r_F1ksuTk5wX7U
Using Shell (bash) executor...
Running on 54c1ea907a93...
Fetching changes with git depth set to 50...
Reinitialized existing Git repository in /home/gitlab-runner/builds/Cazb4xxP/0/zhishu/estate-manage/.git/
Checking out 092601d4 as detached HEAD (ref is develop/v2.6.2)...
Removing 1
Removing bootstraps.lst
Removing develop-v2.6.2.tar.gz
Removing log-mvn-clean.txt
Removing log-mvn-package.txt
Removing log-submodule-update.txt
Removing target/

Updating/initializing submodules recursively with git depth set to 50...
Synchronizing submodule url for 'common-flowable'
Synchronizing submodule url for 'common-framework'
Synchronizing submodule url for 'common-gateway'
Synchronizing submodule url for 'common-utils'
Synchronizing submodule url for 'data-property'
Synchronizing submodule url for 'service-expand'
Synchronizing submodule url for 'zhi2-autonomy'
Synchronizing submodule url for 'zhi2-benefit-api'
Synchronizing submodule url for 'zhi2-benefit-server'
Synchronizing submodule url for 'zhi2-credit'
Synchronizing submodule url for 'zhi2-evaluation'
Synchronizing submodule url for 'zhi2-external'
Synchronizing submodule url for 'zhi2-maintenance'
Synchronizing submodule url for 'zhi2-property'
Entering 'common-flowable'
Removing common-flowable-api/target/
Removing common-flowable-server/target/
Entering 'common-framework'
Removing common-framework-api/target/
Removing common-framework-server/target/
Entering 'common-gateway'
Removing target/
Entering 'common-utils'
Removing target/
Entering 'data-property'
Removing data-property-api/target/
Removing data-property-server/target/
Entering 'service-expand'
Removing service-expand-api/target/
Removing service-expand-server/target/
Entering 'zhi2-autonomy'
Removing zhi2-autonomy-api/target/
Removing zhi2-autonomy-server/target/
Entering 'zhi2-benefit-api'
Removing target/
Entering 'zhi2-benefit-server'
Removing LOG_PATH_IS_UNDEFINED/
Removing target/
Entering 'zhi2-credit'
Removing zhi2-credit-api/target/
Removing zhi2-credit-server/target/
Entering 'zhi2-evaluation'
Removing zhi2-evaluation-api/target/
Removing zhi2-evaluation-server/target/
Entering 'zhi2-external'
Removing zhi2-external-api/target/
Removing zhi2-external-server/target/
Entering 'zhi2-maintenance'
Removing zhi2-maintenance-api/target/
Removing zhi2-maintenance-server/target/
Entering 'zhi2-property'
Removing zhi2-property-api/target/
Removing zhi2-property-server/target/
Entering 'common-flowable'
HEAD is now at 8fb515a task 766 【园区公共收益】苏州工业园区公共收益平台系统渗透测试漏洞修复
Entering 'common-framework'
HEAD is now at ae6df9de 5922 【V2.6.X】【安全漏洞】 [高危] 三方登录接口伪造openId签发令牌（认证绕过）
Entering 'common-gateway'
HEAD is now at 9b0f0fb task 766 【园区公共收益】苏州工业园区公共收益平台系统渗透测试漏洞修复
Entering 'common-utils'
HEAD is now at ab66f624 task 265 【园区公共收益】新增操作日志管理
Entering 'data-property'
HEAD is now at 96db43f9 1861 后端-更改机构注册备案信息存储方式并增加开户行信息
Entering 'service-expand'
HEAD is now at 09b32d73 1165 【物管-V2.6.X】榆林测试环境-业主自治-满意度调查-题目统计分析，当题目里包含单选非必填未填写时，G端查看就会报错服务器异常
Entering 'zhi2-autonomy'
HEAD is now at 38d71a9b fix(decision): 决策记录后端自查登录人范围，不依赖前端rangeId
Entering 'zhi2-benefit-api'
HEAD is now at 484cffc 新增根据小区查询管理主体
Entering 'zhi2-benefit-server'
HEAD is now at b340386e task 767 【园区公共收益】IAST-扫描漏洞修复
Entering 'zhi2-credit'
HEAD is now at d17ccd5 增加获取子模块聚合信息接口
Entering 'zhi2-evaluation'
HEAD is now at d86743a8 数据权限
Entering 'zhi2-external'
HEAD is now at 4800ddd0b http://zentao-biz.zhi.com/index.php?m=story&f=view&storyID=785 785 【无锡三资】小程序维修资金页面展示交易明细
Entering 'zhi2-maintenance'
HEAD is now at b95a6a44 bug 4253 【园区物管】审价费申请，提示了“结算款只能在结算阶段提支用” http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=4253
Entering 'zhi2-property'
HEAD is now at 797c6738a http://zentao-biz.zhi.com/index.php?m=task&f=view&taskID=1326
From http://gitlab.zhi.com/zhishu/basic-module/common-flowable
 * branch            c87a7e0ad3be70880cf3fb5535cce43907e13f60 -> FETCH_HEAD
Submodule path 'common-flowable': checked out 'c87a7e0ad3be70880cf3fb5535cce43907e13f60'
From http://gitlab.zhi.com/zhishu/common-framework
 * branch              d0a6841375caca82e02cd09d1a7e3f64fee488c5 -> FETCH_HEAD
Submodule path 'common-framework': checked out 'd0a6841375caca82e02cd09d1a7e3f64fee488c5'
From http://gitlab.zhi.com/zhishu/basic-module/common-gateway
 * branch            02d450045305c3216b0de3a4c9c029b3e5e64d3b -> FETCH_HEAD
Submodule path 'common-gateway': checked out '02d450045305c3216b0de3a4c9c029b3e5e64d3b'
From http://gitlab.zhi.com/zhishu/basic-module/common-utils
 * branch              7068865bf4e950daef23ee58d0e2bebc64b31262 -> FETCH_HEAD
Submodule path 'common-utils': checked out '7068865bf4e950daef23ee58d0e2bebc64b31262'
From http://gitlab.zhi.com/zhishu/wuguan/data-property
 * branch              117268048e957ec45c28ca066684e0d538c17d84 -> FETCH_HEAD
Submodule path 'data-property': checked out '117268048e957ec45c28ca066684e0d538c17d84'
From http://gitlab.zhi.com/zhishu/wuguan/service-expand
 * branch              ebcaebd7d7060f99d5d02b24e32ab8158d190076 -> FETCH_HEAD
Submodule path 'service-expand': checked out 'ebcaebd7d7060f99d5d02b24e32ab8158d190076'
From http://gitlab.zhi.com/zhi/v2/be/zhi2-benefit-api
 * branch            a69ebd6ed9693b9af21c57344c69ba70863e9888 -> FETCH_HEAD
Submodule path 'zhi2-benefit-api': checked out 'a69ebd6ed9693b9af21c57344c69ba70863e9888'
From http://gitlab.zhi.com/zhi/v2/be/zhi2-benefit-server
 * branch              dbc1e5839280cb9b1550e527355ca437de2dd1a4 -> FETCH_HEAD
Submodule path 'zhi2-benefit-server': checked out 'dbc1e5839280cb9b1550e527355ca437de2dd1a4'
From http://gitlab.zhi.com/zhi/v2/be/zhi2-credit
 * branch            1d0d61a7a092a6a33e65934975a036e73ac86e99 -> FETCH_HEAD
Submodule path 'zhi2-credit': checked out '1d0d61a7a092a6a33e65934975a036e73ac86e99'
From http://gitlab.zhi.com/zhi/v2/be/zhi2-evaluation
 * branch              d8b17ebd1cdb1d213d81c455c41c474e593bf1fd -> FETCH_HEAD
Submodule path 'zhi2-evaluation': checked out 'd8b17ebd1cdb1d213d81c455c41c474e593bf1fd'
From http://gitlab.zhi.com/zhi/v2/be/zhi2-external
 * branch                cd7decf40110321d97e453ef8d18a429ad5522af -> FETCH_HEAD
Submodule path 'zhi2-external': checked out 'cd7decf40110321d97e453ef8d18a429ad5522af'
From http://gitlab.zhi.com/zhi/v2/be/zhi2-maintenance
 * branch              f8804020f68a59e785a6bd53376c53a6979b3636 -> FETCH_HEAD
Submodule path 'zhi2-maintenance': checked out 'f8804020f68a59e785a6bd53376c53a6979b3636'
From http://gitlab.zhi.com/zhi/v2/be/zhi2-property
 * branch                1f283a68a52e1f77c2c2555261626363d4d769dd -> FETCH_HEAD
Auto packing the repository in background for optimum performance.
See "git help gc" for manual housekeeping.
Submodule path 'zhi2-property': checked out '1f283a68a52e1f77c2c2555261626363d4d769dd'
Updated submodules
Synchronizing submodule url for 'common-flowable'
Synchronizing submodule url for 'common-framework'
Synchronizing submodule url for 'common-gateway'
Synchronizing submodule url for 'common-utils'
Synchronizing submodule url for 'data-property'
Synchronizing submodule url for 'service-expand'
Synchronizing submodule url for 'zhi2-autonomy'
Synchronizing submodule url for 'zhi2-benefit-api'
Synchronizing submodule url for 'zhi2-benefit-server'
Synchronizing submodule url for 'zhi2-credit'
Synchronizing submodule url for 'zhi2-evaluation'
Synchronizing submodule url for 'zhi2-external'
Synchronizing submodule url for 'zhi2-maintenance'
Synchronizing submodule url for 'zhi2-property'
Entering 'common-flowable'
Entering 'common-framework'
Entering 'common-gateway'
Entering 'common-utils'
Entering 'data-property'
Entering 'service-expand'
Entering 'zhi2-autonomy'
Entering 'zhi2-benefit-api'
Entering 'zhi2-benefit-server'
Entering 'zhi2-credit'
Entering 'zhi2-evaluation'
Entering 'zhi2-external'
Entering 'zhi2-maintenance'
Entering 'zhi2-property'
Entering 'common-flowable'
Entering 'common-framework'
Entering 'common-gateway'
Entering 'common-utils'
Entering 'data-property'
Entering 'service-expand'
Entering 'zhi2-autonomy'
Entering 'zhi2-benefit-api'
Entering 'zhi2-benefit-server'
Entering 'zhi2-credit'
Entering 'zhi2-evaluation'
Entering 'zhi2-external'
Entering 'zhi2-maintenance'
Entering 'zhi2-property'
$ /home/gitlab-runner/scripts/maven-v2.0.1-build.sh
Build Begin
NEXUS_DEPLOY_ENABLED
PROFILE zs
CI_COMMIT_TAG
GIT SUBMODULE FOREACH GIT CHECKOUT develop/v2.6.2 AND PULL...

<!-- MEMORY_FIELDS
{
  "event_name": "submodule_update_completed",
  "goal": "Record runner checkout",
  "summary": "On 2026-12-09 during Pipeline #25047, the build job ran on gitlab-runner 16.9.0 (656c1943), zhishu-runner Cazb4xxP (system ID r_F1ksuTk5wX7U), a Shell bash executor on host 54c1ea907a93, and git fetch depth 50; it checked out commit 092601d4 as detached HEAD for develop/v2.6.2 and updated submodules to c87a7e0ad3be70880cf3fb5535cce43907e13f60 for common-flowable, d0a6841375caca82e02cd09d1a7e3f64fee488c5 for common-framework, 02d450045305c3216b0de3a4c9c029b3e5e64d3b for common-gateway, 7068865bf4e950daef23ee58d0e2bebc64b31262 for common-utils, 117268048e957ec45c28ca066684e0d538c17d84 for data-property, ebcaebd7d7060f99d5d02b24e32ab8158d190076 for service-expand, a69ebd6ed9693b9af21c57344c69ba70863e9888 for zhi2-benefit-api, dbc1e5839280cb9b1550e527355ca437de2dd1a4 for zhi2-benefit-server, 1d0d61a7a092a6a33e65934975a036e73ac86e99 for zhi2-credit, d8b17ebd1cdb1d213d81c455c41c474e593bf1fd for zhi2-evaluation, cd7decf40110321d97e453ef8d18a429ad5522af for zhi2-external, f8804020f68a59e785a6bd53376c53a6979b3636 for zhi2-maintenance, and 1f283a68a52e1f77c2c2555261626363d4d769dd for zhi2-property; the logged zhi2-autonomy HEAD was 38d71a9b.",
  "ranges": "2-74",
  "source_extraction_id": "142f4d21639349729a671cd9d87e7432",
  "version": 1,
  "memory_type": "events"
}
-->