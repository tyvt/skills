# 禅道 Bug 7343
禅道缺陷 7343 是太仓物管后台首页顶部菜单塌缩成一条横线的代码错误，截至 2026-12-08 仍为 active。

## 基本信息
- 标题：【太仓物管】菜单变成一条横线，刷新后恢复正常。
- 属性：type=codeerror、status=active，product=17、project=146、execution=147、module=403。
- 提单/指派：openedBy=gengxuefeng、openedDate=2026-12-08 09:28:24，assignedTo=tiany。

## 现象与证据
- 附件 file 26144（image.png）截图显示太仓市维修资金管理服务平台后台导航栏中部菜单项缺失，只剩细长白色横线，菜单区高度塌缩；bug 描述称刷新后恢复正常。
- zt_action 仅 opened 与 assigned 两条记录（均由 gengxuefeng 于 2026-12-08 09:28:24 操作），无 comment、无后端接口变更备注。
- 截图欢迎信息与水印显示登录用户为包思雨，日期 2026年12月08日。

## 定位信息
- 该 bug 尚处于复现与定位阶段，本会话未形成修复结论、未执行回写。
- 所在仓库为太仓G（含 zhi1-web-admin 子模块），分支 suzhou-taicang-wuguan-main-v1.26。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7343",
  "source_extraction_id": "5dbd5b0401c342079c63ea39e2438d32",
  "version": 1,
  "memory_type": "entities"
}
-->