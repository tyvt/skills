# 禅道 Bug 7354
禅道缺陷 7354 是统计详情一级行展开/收起首屏不可见问题，2026-12-11 通过 DBX 新禅道事务生成并执行 resolved/fixed 回写序列。

## 基本信息
- 查询时 status=active、assignedTo=tiany、openedBy=lichandan、product=50、project=141、execution=142、resolution 为空。
- 回写目标 status=resolved、resolution=fixed、resolvedBuild=trunk、resolvedBy=tiany、assignedTo=lichandan、lastEditedBy=tiany。
- 回写序列使用 connection_name="新禅道"；zt_action 严格 14 列，files 使用 26749，`read` 使用反引号。

## 根因与修复
- 根因：统计详情一级行「展开/收起」放在横向滚动区域最右侧，区域列多时首屏不可见，测试认为无展开收起。
- 修复：将展开/收起移入左侧 sticky「工作内容」列（stats.vue）；详情页保持无折叠逻辑。
- 提交：`09b4020` dev。

## 验证与附件
- 验证：防汛C端 local 8150，agent-browser 登录后打开统计详情，一级「基础信息」首列可见「收起」，点击可切换「展开」。
- zt_action 写入参数为 actor=tiany、action=resolved、extra=fixed、files=26749、`read`=0、efforted=0、vision=rnd；comment 内嵌 `{26749.png}`。
- zt_file 26749 挂载到 bug 7354，objectType=bug、objectID=7354、addedBy=tiany。
- 执行输出显示多条 SQL 为 1 row(s) affected，其中 UPDATE 返回 Rows matched:1 Changed:1。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "zentao_bug",
  "name": "zentao_bug_7354",
  "source_extraction_id": "c8061f21bf3a4a9dbc627a0843c9470c",
  "version": 1,
  "memory_type": "entities"
}
-->