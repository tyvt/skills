# Summary
On 2026-12-09, the user reported a bug in the Suzhou Real Estate Integrated Service Platform's 用款计划备案 (fund plan filing) detail page under Presale Fund Bank Supervision. After deleting the 2号楼 row from the 高层（7层以上）毛坯 sub-table of project 1102验证小区 (监管项目 1102验证小区(2)), clicking the blue +选择 button opened the 选择楼幢 dialog where 2号楼 was visible and could be checked, but after clicking 确认 the dialog closed and the sub-table still showed 共 0 条记录 — the selected building data did not persist. Earlier screenshots showed the 选择楼幢 dialog with 暂无数据. The assistant began investigating AppropriateTable.vue's setData/handleAdd/handleDelete logic but completed no fix in this session.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: 根据截图，页面情况如下：

**页面定位**
- 顶部平台导航显示“Suzhou Real Estate Integrated Service Platform”（苏州房地产综合服务平台），菜单项包括“Home”“Developer Management”“Project Management”“Place Name Management”“Place Name Approval”“Price Filing”“Presale Fund Bank Supervision”“Presale Permit”“Ready Sale Filing”“Housing Fund Supervision”“Contract Online Signing”“Delivery”，右上角有“Return to Home Page”和用户图标。
- 二级页签（历史访问）有：“撥付節點配置”“用款計劃備案”“用款計劃”“用款計劃”“監管資金申請”“項目全生命週期”“數智分析”“代码生成”“基礎配置”“参数設置”“合同繳款”“合同繳款”“進度節點”。
- 左侧菜单在“Presale Fund Bank Supervision”下，包含“Supervision Bank”“Supervision Agreement”“Fund Deposit”“Project Progress”“Risk Management”“Fund Release”；“Fund Release”子项为“用款計劃備案”“用款計劃变更”“保函備案”“保函替換資金申請”“保函替換資金申請变更”“非監管資金申請”“非監管用款申請撤銷”“重点用款申請”“監管資金申請”“監管資金申請撤銷”。当前“用款計劃備案”以蓝色高亮选中。
- 主内容区标题为“用款計劃”，其下有“基本信息”区块。

**按钮文案**
- “基本信息”右上角：“返回”“编辑”“提交”“流程查看”。
- 弹窗底部：“取消”“确定”，其中“确定”为蓝色高亮。

**弹窗内容**
- 居中弹窗标题为“選擇樓幢”。
- 表格列头：复选框列（无标签）、“樓幢号”“監管面积(㎡)”“建筑面积(㎡)”。
- 表格无任何楼幢数据行，显示“暂无数据”。

**背景主表与可见内容**
- 弹窗后方主表仅部分可见，列头可见“之一”“初始节点”，右侧有“编辑”“選擇”“删除”按钮。
- 页面背景有水印“管理員11 2024年02月01日”；右侧边缘有蓝色悬浮按钮（白色箭头图标）。

**操作现象**
- 在“用款計劃”详情页点击选择楼幢后弹出“選擇樓幢”窗口，但楼幢列表为空（“暂无数据”），无法从中勾选楼幢；弹窗遮挡了主表，主表内容不完整。
- 截图中未见明确的错误提示文字或红色报错高亮，唯一高亮是左侧菜单“用款計劃備案”和弹窗“确定”按钮。
- 无法从截图中确认是否已点击“确定”或之后出现异常，只能看出选择楼幢列表无数据这一现象。
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: PNG 显示「選擇樓幢」弹窗**暂无数据**。让我看 gif 动画的完整操作过程。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: **逐帧操作过程（据录屏可见内容）：**

1. **初始页面**
   - 系统：苏州市房地产综合服务平台。
   - 位置：预售资金银行监管 → 用款计划备案 → 详情页。
   - 基本信息区显示项目名称“1102验证小区”，监管项目“1102验证小区(2)”。
   - 下方页签为“高层（7层以上）毛坯”，子表中有 1 条记录：序号 1，楼幢号“2号楼”。

2. **勾选并删除**
   - 勾选序号 1（2号楼）左侧复选框。
   - 点击子表右上角红色“删除”按钮。
   - 删除后该行消失，子表下方显示“共 0 条记录”。

3. **打开“选择楼幢”弹窗**
   - 点击子表右上角蓝色“+ 选择”按钮。
   - 页面中心弹出标题为“选择楼幢”的对话框。

4. **弹窗内数据与勾选**
   - 弹窗列表中有数据，第一行显示“2号楼”（即刚被删除的那条）。
   - 点击“2号楼”左侧选择框后可以勾选，复选框呈选中（打钩）状态。
   - 点击弹窗右下角蓝色“确认”按钮。

5. **确认后结果（Bug 表现）**
   - 弹窗关闭，返回用款计划页面。
   - 子表区域仍显示“共 0 条记录”，列表为空。
   - 即：弹窗中可见已删除的“2号楼”且能勾选、能确认，但勾选的数据未能落地回子表。
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: 现象明确：**删除成功，但再次「选择楼幢」勾选并确认后，子表仍为空（数据未落地）**。现在查部署面板拿复现地址，并读上轮修复的记忆与当前代码。

<!-- MEMORY_FIELDS
{
  "event_name": "building_selection_lost",
  "goal": "Track fund plan building bug",
  "summary": "On 2026-12-09, the user reported a bug in the Suzhou Real Estate Integrated Service Platform's 用款计划备案 (fund plan filing) detail page under Presale Fund Bank Supervision. After deleting the 2号楼 row from the 高层（7层以上）毛坯 sub-table of project 1102验证小区 (监管项目 1102验证小区(2)), clicking the blue +选择 button opened the 选择楼幢 dialog where 2号楼 was visible and could be checked, but after clicking 确认 the dialog closed and the sub-table still showed 共 0 条记录 — the selected building data did not persist. Earlier screenshots showed the 选择楼幢 dialog with 暂无数据. The assistant began investigating AppropriateTable.vue's setData/handleAdd/handleDelete logic but completed no fix in this session.",
  "ranges": "1-15",
  "source_extraction_id": "d27ad720798a405db83af39522cdffa5",
  "version": 1,
  "memory_type": "events"
}
-->