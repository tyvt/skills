---
audit_status: valid
last_checked: 2026-11-29T07:47:46+08:00
verdict_note: 苏住房G flood/screen/components/HeatMapPanel.vue L274-318 clip-path/convertToPixel/zlevel=2 裁剪与 bug7043 注释均在，与记忆一致（记忆写303-317）。
---
# Zentao 缺陷 7043
苏州住房 flood 大屏热力图 Bug：选择“姑苏区（全区）”导致红色热度中心发生偏移并溢出到虎丘、相城和吴中；修正后的修复已于 2026-11-27 验证并交付。

## 工单
- 链接: http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7043; type=Page; severity=4.
- 由 lichandan 创建；最初分配给 tiany；当前状态 resolved/fixed，resolvedBy=tiany，assignedTo=lichandan。
- Product=79, project=141, execution=142.
- 用户选择了“将热力图裁剪到所选区域边界”，并要求 commit/push 以及 Zentao 回写。
- 2026-11-27，用户拒绝了 hop11，因为“热力图区域发生偏移，且不在姑苏区内”。

## 技术原因与修复
- `HeatMapPanel.vue` 使用 ECharts `type:'heatmap'`，参数为 `pointSize:46, blurSize:62`；热度以 canvas 矩形绘制，而不是行政多边形。
- `activeDistrict` 被传入但在 `render()` 中未使用，因此选择姑苏区仍会绘制整个城市并溢出到外部。
- 修复仅将 CSS `clip-path` polygon 应用于 zlevel=2 的 heat canvas，并通过 `convertToPixel` 使用所选区域的 GeoJSON；zlevel 分别是 geo=0、heat=2、effectScatter=3、label=4。
- 姑苏区只有一个 ring 且没有洞；实现支持 GeoJSON ring 方向，使用 nonzero fill 处理洞，并遍历所有 MultiPolygon outer rings。
- 最终原因：在大屏缩放比例下，`getBoundingClientRect`/DOM 比例缩放（`sx≈0.654`，`sy` 同样）被错误地应用到 `convertToPixel` 坐标上；修复移除了 sx/sy，直接使用 local 913-space 值。

## 验证与交付
- `HeatMapPanel.vue:303-317` 现在移除了 rect/sx/sy 缩放，并直接从 `convertToPixel` 构建 path，仍然只裁剪 zlevel=2；`common-errors.md:644-647` 记录了修正后的原因。
- 2026-11-27 的运行时验证：clipPath 第一个点 `M 417.82 373.76` 与 `convertToPixel` 第一个点 `[417.82, 373.76]` 匹配；修复前的值被缩放为 `M 273.11 244.31`。
- 热度中心 `[433.75, 407.47]` 位于同一 913-space 中，用户确认红色热度位于姑苏区内，没有溢出到相邻区域。
- 单文件 eslint 退出码为 0；`npm test` 退出码为 0；提交后重建的 `version.json` gitHash 为 `e6d52ed2c`，与 HEAD 匹配。
- 已验证 submodule commit/push `e6d52ed2` 和 parent gitlink/push `f01df272`；仅提交了 `common-errors.md` 和 `HeatMapPanel.vue`，其他人的 dirty `ScreenHeader.vue`、`particles.js` 和 `_review.json` 保持未改动。

## Zentao 更新与清理
- Hop11 曾错误推送 submodule `16c89c9ce` / parent `1bc6f80c`，并以错误的截图 fileID `24784` 设置为 resolved/fixed；这一点已在 hop14 中纠正。
- Zentao 更正评论 action `101243` 附加了新图片 fileID `24805`（地图缩放）和 `24806`（全屏），旧图片 `24784` 已撤回；状态保持 resolved/fixed，resolvedBy=tiany，assignedTo=lichandan。
- Commit 检查发现 ahead=0/behind=0；checkout 对齐后，parent gitlink 指向 `e6d52ed2`，remote parent 为 `f01df272`。
- 在图片同时存在于会话和 Zentao 中后，临时截图、`.task-state/` 和浏览器会话均已清理。
- 该链路已终止，没有待处理事项，也没有 next hop。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7043",
  "source_extraction_id": "8d1927630ae345d1939e4bb5146adec6",
  "version": 6,
  "memory_type": "entities"
}
-->