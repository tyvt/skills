---
decision_id: estate-manage-v3/common-api-067db5b1-config
source_repo: estate-manage-v3/common-api
commit_sha: 067db5b1b60dc6b485aa2ad0ec9452f34c6fb804
created: 2026-03-19
dedup_key: config:fcfcefd74e3589b9
memory_type: config
---

# refactor(commonApi): 调整包结构并新增支付宝订单码支付相关类



- 修改支付宝APP支付相关类的导入路径，统一使用commonApi包路径
- 新增支付宝订单码支付相关请求响应类，包括查询、关闭订单和支付请求
- 新增支付宝订单码支付相关的DTO类，完善支付功能域模型
- 调整附件配置相关类的导入路径，优化包引用结构
- 新增应用数据分析异步执行器配置类
- 修改银行接口相关类的基础类导入路径，统一使用commonApi包路径

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->