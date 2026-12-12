# 租赁备案首页 index.vue
`src/pages/leaseContract/index.vue` 是租赁合同备案 C 端首页，通过 `mine` 接口展示「我的备案申请」列表及四类状态计数。

## 列表加载
- 第 7 行从 `../../api/leaseContract` 引入 `mine`；第 10 行 `TAB_LABELS = ['待提交', '审核中', '已备案', '已驳回']`，第 11 行 `counts` 初始化四类各 0。
- 第 45-53 行 `fetchMineList({ pageNo, pageSize })` 调 `mine({ pageNum: pageNo, pageSize })`，首页按 `data.counts` 回填各类计数并返回 `data.list` 交 z-paging 渲染。
- 第 21-25 行 `applicantLabel(type)`：`'2'` 显示「我是承租方」，`'1'` 显示「我是出租方」，其余「—」。

## 列表项跳转
- 第 55-65 行 `openItem(item)` 取 `item.leaseContractId`：状态「待提交」时 `navigateTo` 到 `/pages/leaseContract/propertyVerify?id=${id}` 续填；其余按 `applicantType === '2'` 走 `detailTenantry`，否则 `detailLeaser`。
- 第 58-59 行注释说明待提交草稿回第一步续填（拉已核验产权信息回填），已办结单据走详情。

## 实机验证（2026-12-12）
- 暂存 toast 成功后首页仍显示「0 待提交」「我的备案申请：没有数据哦~」，列表查不到暂存记录，正排查 `mine` 加载逻辑与暂存 payload 的 applicantType 传递。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "代码文件",
  "name": "lease_contract_index",
  "source_extraction_id": "d824e34fba154c869de93bb19465456d",
  "version": 1,
  "memory_type": "entities"
}
-->