# 我的备案 mine 逻辑
记录 Story1546 C 端 3.6 我的备案在 LeaseContractServiceImpl 中的隔离键、四态统计、分页映射与状态标签实现。

## 入口与隔离
- `LeaseContractServiceImpl.java` L1884-1948 `mine` 与 L1940-1949 `mineBaseWrapper` 是本次排查的隔离根因位置。
- `LeaseContractCendController.java:65-71 currentUserId()` 从登录态 token 解析 applicantUserId；`currentUserId()` 取真实登录用户 ID。
- pageNum/pageSize 为 null 或 <1 时取 1/10，最大值裁剪到 200；bizState 取自 dto。
- applicantUserId 取自登录态：SecurityUtils.isLogin 后读 LoginInfo.getUserId 并转字符串；无登录态（SSO 未接管/mock）或异常均为 null，用户要求 null 时 mine 不得放行全库，改返回空列表或 401。
- mineBaseWrapper 仅在 StrUtil.isNotBlank(applicantUserId) 时 eq APPLICANT_USER_ID，仅在 StrUtil.isNotBlank(bizState) 时 eq bizState；1942 行 null 不过滤是 17 行无归属单据漏出的根因，需改 mine 文件本身而非仅前端筛选。

## 四态统计与分页
- 四态口径与 CendController.statusLabel 一致：已备案优先 > 已驳回 > 审核中 > 待提交。
- total=count(base)；finished=base 且 bizState=2 或 approveState=2；rejected=base 且 approveState in 3-9 且 bizState!=2 或 null；auditing=base 且 bizState=1 且 approveState null 或 notIn 2-9；待提交=max(0,total-finished-rejected-auditing)。
- page=this.page(new Page<>(pageNum,pageSize), base)；每条实体映射 CendMineItemVo：leaseContractId、houseAddress、statusLabel(mineStatusLabel)、applicantType、applyDate=createTime、leasePeriod=leaseMouths+"个月"、recordContractCode。
- 返回 CendMineVo，包含 counts、list、total。

## 状态标签
- mineStatusLabel L1951-1961：bizState=2 或 approveState=2 → 已备案；approveState 匹配 [3-9] → 已驳回；bizState=1 → 审核中；否则待提交。

## 修复约束
- 2026-12-11 用户明确：无 applicantUserId 请求 mine 返回空/401，17 行无归属单据不得出现在 C 端列表；不得用前端筛选替代后端隔离。

<!-- MEMORY_FIELDS
{
  "category": "租赁H5环境",
  "name": "lease_mine_logic",
  "source_extraction_id": "6fd1c50a40dd43aa8b071820a0faef53",
  "version": 3,
  "memory_type": "entities"
}
-->