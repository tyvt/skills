# AppendixConfigController 附件配置接口
控制层类 `AppendixConfigController` 类路径为 `@RequestMapping("/file/appendixConfig")`，提供附件配置查询与维护接口。

## 接口列表
- 提供 `/page`、`/listByBusCodeAndParam`、`/listByBusCode`、`/detail`、`/add`、`/update`、`/export`
- 可按 busCode 查配置以取得 appendixConfigId

## 方法与入参
- `/listByBusCode` 签名为 `listByBusCode(@RequestBody String busCode)`，入参是裸字符串 body，返回 `JsonResult<List<AppendixConfig>>`（结果含 `appendixConfigId`）
- `/listByBusCodeAndParam` 用 `@RequestParam(value = "busCode",required = false) String busCode` 与 `@RequestParam(value = "param",required = false) String param`
- `/page` 入参为 `AppendixConfigPageQuery`

## 配置视图
- `AppendixConfigVo` 字段含：`appendixConfigId`(Long)、`busCode`、`appendixConfigName`、`fileType`、`fileMaxAmount`、`uploadState`、`fileMaxSize` 等


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "appendix_config_controller",
  "source_extraction_id": "e5951c3d608f47b882aad31450c0dca3",
  "version": 1,
  "memory_type": "entities"
}
-->