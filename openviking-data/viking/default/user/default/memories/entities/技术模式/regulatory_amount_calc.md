# 监管划转金额计算修复
淮安存量房 zhi2-web-admin 协议详情页监管划转金额计算的缺陷、计算约定与完成判定。

## 缺陷与修复约定
- 缺陷：全额监管切部分监管时 regulatoryAmount 未清空、watch 浅监听未触发重算，导致 transferAmount 错误。
- Bug 4928「部分监管时自行划转金额=合同金额−监管金额」2026-09-29 由提交 d76894666 修复、状态 closed；分支 huaian-all-cunliangfang-dev-v2.2 工作区干净、修复已在 HEAD。
- setregulatory 约定：val="2" 时监管金额=合同金额；全额切部分且 regulatoryAmount===contractAmount 时清空监管金额；随后调 moneyCalculation()。
- moneyCalculation 约定：按监管类型计算，"1"（部分）=合同金额−监管金额、"2"（全额）=0，数值以 ||0 兜底；getDetail() 后重算，监管金额框加 @input，禁用条件改为 !form.contractAmount || String(form.regulatoryType) !== '1'。
- watch 约定：字段级监听 form.contractAmount 与 form.regulatoryAmount，金额变化自动重算。

## 完成判定
- 三页统一按监管类型计算 + setregulatory 含 "1" 清空分支并调 moneyCalculation + 字段级 watch + 监管金额 @input + disabled 含监管类型 + getDetail 后重算；改后 build exit=0、不提交/推送/回写。
- 2026-12-11 确认：三页口径一致，bankConfirm/detail.vue 重复 moneyCalculation 已去重（保留 line 447、删除旧 line 481），完成判定全部满足。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "regulatory_amount_calc",
  "source_extraction_id": "8439fe1f45b04a459db3136c643db1eb",
  "version": 8,
  "memory_type": "entities"
}
-->