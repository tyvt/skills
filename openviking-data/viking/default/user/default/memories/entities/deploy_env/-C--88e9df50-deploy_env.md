---
decision_id: -C--88e9df50-deploy_env
source_repo: 苏住房防汛C端
commit_sha: 88e9df50ec69fc385eadcc0ae6a9106e8f8e4ab8
created: 2026-11-12
dedup_key: deploy_env:c174790b32c8a67f
memory_type: deploy_env
---

# fix(product-walkthrough): 修复管理端APP产品走查14条问题



首页: 通知公告去图标、详情去发布单位、banner改2张轮播不跳转
个人中心: 名称统一为我的、去掉个人设置
工作台: 记录页导航标题显示应用名、搜索图标放大
学习园地/新闻公告: 去发布人信息
物业检查: 行政区划改联级选择、物业管理区域下拉修复、检查信息卡/频次/异常情况仅街镇展示
区县检查: 物业服务企业名兜底、图片相对路径修复、整改完成时间用replyTime保存、暂存允许不逐条填、查看整改通知书直接打开PDF
防汛检查: fillOptions解析修复(JSON数组字符串误按逗号切分)

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->