# 禅道缺陷 7303 首页图表趋势缺少坐标值与图例颜色
禅道缺陷 7303：苏住房防汛 C 端首页「报事报修-图表走势」缺少横纵坐标数值与图例颜色标记，2026-12-07 打开并指派给 tiany，目前仍为 active 处理中。

## 基本信息
- 禅道链接 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7303；标题「【苏住房】首页：图表趋势缺少」。
- 状态 active，severity=4，type=Page，resolution 为空，openedBuild=trunk。
- openedBy=lichandan、assignedTo=tiany；product=9、project=141、execution=142。
- 2026-12-07 10:58:15 由 lichandan opened 并 assigned。

## 问题现象
- steps 原文：首页图表趋势缺少横坐标的值、纵坐标的值，说明中也缺少颜色，需要有，并附「期望」对照图。
- 实际截图（file 25980）：横坐标无数值/标签/刻度、整段空白；纵坐标无数字，仅三条灰色水平虚线网格线；图例「本月新增工单」「已完成工单」「未完成工单」三个文字标签无颜色标记。
- 实际页面：区块「报事报修」，标签「历史累计/当月数据/图表走势」（选中图表走势）；图表含蓝色柱、橙色线与绿色线；红色箭头指向坐标空白与图例缺色处。
- 期望截图（file 25979）：横坐标「X月」7月-12月灰色标签加浅灰零基线，纵坐标整数刻度 0/1/2 配虚线网格；图例蓝色圆点「本月新增工单数」、橙色≈「本月已完结工单数」、红色≈「本月未完结工单数」，橙红为平滑曲线、蓝色为柱；页面区块「马上办」、单位「(件)」、标签「报修/报事」。

## 附件与进展
- 附件 file 25979、25980（均 image.png）挂于 bug 7303，已下载到 D:/禅道附件/bug/7303/（file25979_image.png、file25980_image.png）。
- 会话已取得 bug 详情与两张截图的 analyze_image 描述，并开始定位部署信息与图表代码；尚未修复、验证或回写。


<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7303",
  "source_extraction_id": "1ab0a95cf75840bab9c01cb53f67b425",
  "version": 1,
  "memory_type": "entities"
}
-->