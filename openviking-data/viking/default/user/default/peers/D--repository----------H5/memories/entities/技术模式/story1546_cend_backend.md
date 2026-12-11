# Story1546 C端租赁备案后端实现
Story1546 C端租赁合同备案在苏州市房地产检测V3后端仓库的 zhi3-presale 子仓实现。

## 范围与控制器
- worktree 路径：D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend（zhi3-presale 子仓）。
- 控制器 LeaseContractCendController 前缀 /leaseContract/c，独立于管理端、不挂 @RequiresPermissions，从登录态取当前用户并按 APPLICANT_USER_ID 隔离，仅支持个人（无企业/信用代码）。
- 端点对齐 story1546-C端接口设计.md 3.1–3.11，@author zhishu，@date 2026-12-09。

## 端点与状态
- 关键端点：/user/loginByTicket、/propertyRightVerification、/verificationInfo、/save、/detail、/mine、/submit，以及承租方/出租方 list/add/update/delete。
- 实现状态：loginByTicket 待凭据到位后补真实 ticket 校验与令牌签发（TODO B4）。
- mine 暂返回空壳统计，待按 APPLICANT_USER_ID 做完整统计与筛选（B2 深化）。

## DTO与页面
- C端 DTO/VO 位于 contract/domain/cend 包：CendLoginVo、CendLoginByTicketDto、CendVerificationVo、CendMineQueryDto、CendMineItemVo、CendMineVo、CendProgressNode、CendDetailVo、CendCertificateVo。
- CendMineVo.java（工作树 D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend）实现 Story1546 3.6「C 端我的备案首页」四态统计+列表：counts（Map<String,Integer>，四态为待提交/审核中/已备案/已驳回）、list（List<CendMineItemVo> 申请列表）、total（Long 总条数）；@author zhishu，@date 2026-12-09。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "技术模式",
  "name": "story1546_cend_backend",
  "source_extraction_id": "6aab201f317d4d8893bb8a4d07d15bd0",
  "version": 1,
  "memory_type": "entities"
}
-->