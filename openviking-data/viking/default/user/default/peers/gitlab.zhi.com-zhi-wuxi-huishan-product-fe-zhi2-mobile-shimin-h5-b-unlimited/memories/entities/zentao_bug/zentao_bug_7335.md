# 禅道缺陷 7335 退出后工作台仍可操作
ZenTao bug 7335（苏住房手持端工作台，退出登录后仍能操作功能项）于 2026-12-07 19:11:12 由 lichandan 提出，type=codeerror、severity=4、pri=1，当前 active 并指派 tiany。

## 工单信息
- 链接 `http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7335`
- 标题「【苏住房】工作台：退出后，仍能操作」；type=codeerror、severity=4、pri=1、status=active
- openedBy=lichandan，openedDate=2026-12-07 19:11:12；assignedTo=tiany，assignedDate=2026-12-07 19:11:12；deadline=2026-12-08
- project=141、product=36、execution=142、module=1416、story=1548
- zt_action 仅 opened(106565)、assigned(106566)，无备注或后端接口变更说明

## 复现与证据
- 步骤：退出后点返回页面、点工作台、点任意功能项（如报修工单）仍能操作；预期退出后不应可操作
- 附件 fileID=26128（image.png，addedBy=lichandan），已用 zentao_file.py 下载到本地缓存
- 截图为桌面浏览器打开的移动端 H5 工作台页，URL 含 `unlimited.b.h5.shimin.mobile.v2.suzhufang.shiqu.suzhou.test.zhishusz.com`（test 环境）
- 页面项目「昆山绿城玫瑰园」，处于「工作台」标签；功能含报修工单、报事工单、巡查填报、隐患上报、物业自查、汛中巡检等；底部导航为首页、工作台、统计概览、组织架构、我的


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "zentao_bug",
  "name": "zentao_bug_7335",
  "source_extraction_id": "a236a8cf718e425b89d197d6d76ce79c",
  "version": 1,
  "memory_type": "entities"
}
-->