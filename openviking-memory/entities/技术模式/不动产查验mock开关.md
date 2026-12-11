# 不动产查验Mock开关
`BdcVerificationClient.java` 位于 `zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract\third`，记录不动产查验接口的 mock 开关与假数据。

## 开关配置
- 第 44 行注释：不动产查验 mock 开关为 nacos 配置 `leaseContract.bdc.mock-enabled`，注释称默认 false。
- 第 48-49 行使用 `@Value("${leaseContract.bdc.mock-enabled:true}")` 注入 `private boolean mockEnabled;`，注解默认 true。
- 第 75-76 行 mock 分支：接口暂未打通且 mockEnabled 为 true 时跳过真实 HTTP 调用，按入参构造可走通业务链路的假数据。

## Mock结果
- 第 138 行构造 mock 查验结果（mock 开关开启时使用）；第 144 行日志提示 mock 开关已开启。
- 第 148 行 `result.setMsg("mock 查验通过")`。
- 第 149 行规定是否有抵押 0-无 1-有，mock 固定无抵押，保证核验可走通。
- 第 154 行示例坐落为 `苏州市姑苏区示例路 100 号(mock)`。


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "不动产查验Mock开关",
  "source_extraction_id": "bb74b6b79a8b426888427fd5cd2b760e",
  "version": 1,
  "memory_type": "entities"
}
-->