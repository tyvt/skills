# 字典查询接口实现
苏州市房地产检测V3后端仓库 common-framework 模块中按字典类型查询字典数据的接口实现。

## 控制器
- `SysDictDataController.java` 路径 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\common-framework\src\main\java\com\zhishu\system\dictData\controller\SysDictDataController.java`；注入 `SysDictDataService dictDataService` 与 `@Autowired SysDictTypeService dictTypeService`。
- `listByType(@RequestBody SysDictDataPageQuery sysDictDataPageQuery)`：带 `@Operation(description="根据字典类型查询字典数据信息")`、`@PostMapping(value="/listByType")`，无权限注解。
- listByType 调用 `dictTypeService.listByType(sysDictDataPageQuery.getDictType())`；结果为 null 时新建空 `ArrayList<SysDictData>`，最终返回 `JsonResult.success(data)`。
- 另有 `POST /page` 查询字典列表接口，带 `@RequiresPermissions(value="system:dictData:list")`。

## 服务层
- `SysDictTypeServiceImpl.java` 路径 `...\common-framework\src\main\java\com\zhishu\system\dictType\service\impl\SysDictTypeServiceImpl.java`；`listByType(String dictType)` 调用 `dictDataMapper.selectDictDataByType(dictType)`。
- 若 `CollUtil.isNotEmpty(dictDatas)` 则调用 `DictUtils.setDictCache(dictType, dictDatas)` 并返回列表，否则返回 null。

## Mapper SQL
- `SysDictDataMapper.xml` 在 resources 与 target/classes 下均有；`selectDictDataByType` 的 parameterType 为 `com.zhishu.commonApi.system.api.dictData.domain.SysDictData`，resultMap 为 `SysDictDataResult`，使用 `<include refid="selectDictDataVo"/>`。
- `selectDictDataByType` 的 WHERE 为 `status = '0' and dict_type = #{dictType} order by dict_sort asc`。
- `selectDictDataByTypeByDictLabel` 返回 `java.lang.String`：`select dict_value from sys_dict_data where status = '0'`，并含 `<if test="dictType != null and dictType != ''">` 条件。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "后端字典模块",
  "name": "dict_query_implementation",
  "source_extraction_id": "6d9d010dc4a0405a95c63f06d7fa8783",
  "version": 1,
  "memory_type": "entities"
}
-->