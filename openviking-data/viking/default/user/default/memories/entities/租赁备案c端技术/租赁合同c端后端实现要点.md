# 租赁合同C端后端实现要点（story1546 cend worktree）
Story1546 C端租赁合同备案后端 worktree `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend` 的 Service/Controller 实现与 2026-12-12 暂存单排查。

## 文件位置
- 后端 worktree 根 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend`。
- Service：`zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/service/impl/LeaseContractServiceImpl.java`。
- Controller：`zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/controller/LeaseContractCendController.java`。

## mine 隔离逻辑
- `mine(CendMineQueryDto)` 在 Service :1895；隔离键 applicantUserId 取登录态 `SecurityUtils.isLogin()`→`LoginInfo.getUserId()`（:1903-1906），异常时置 null（:1908-1909）。
- :1912-1924 P0①兜底：applicantUserId 为空则直接返回空（counts 四态 0、空 list、total=0），防无归属（NULL applicantType）单据泄漏到 C端 mine。
- 正常路径用 `mineBaseWrapper(applicantUserId, bizState)`（:1966-1975）做 count/分页；四态口径：已备案 > 已驳回 > 审核中 > 待提交。
- Controller `/mine`:185、`/verificationInfo`:144、`/coOwner/save`:250，`currentUserId()` 在 :72。

## save 与建档
- `save(LeaseContractSaveDto)` 在 :726：leaseContractId 为空报「主数据ID不能为空,请先完成产权核验」；非 PENDING_SUBMIT+REJECT 报「当前状态不可编辑」。
- property 暂存分支（:740-747）：仅 applicantType 非空时 `updateById` 补 applicantType 后 return id，不写 applicantUserId、不触发全量校验/要件校验。
- 建档（propertyRightVerification）落库（:244-263）：channel=WINDOW:252、applicantType:254、applicantUserId:256、bizState=PENDING_SUBMIT:257、entryContractCode=ZLLR+yyyyMMdd+4位流水:259。
- Controller `/propertyRightVerification`(:134-138，尤其 :136-137) 与 `/save`(:158-161) 均由 `currentUserId()` 注入 applicantUserId 字符串。

## 待提交为0排查（2026-12-12）
- 2026-12-12 浏览器登录态调 `/leaseContract/c/mine` 返回 code=200、counts 四态全 0、list 空、total="0"。
- 2026-12-12 DB 取证 PASS：已用 DB 查 lease_contract 暂存记录 applicantUserId/BIZ_STATE/applicantType，mine 查不到单的根因已证实；不要再用无 token 的原生 fetch 调 mine。禁止简单删除 mine 的 applicantUserId 过滤，否则破坏 Story1546 P0①隔离并放行 17 行 NULL applicantType 单据。

<!-- MEMORY_FIELDS
{
  "category": "租赁备案C端技术",
  "name": "租赁合同C端后端实现要点",
  "source_extraction_id": "4934fcd7d7334a7ebe82e5211524e01f",
  "version": 2,
  "memory_type": "entities"
}
-->