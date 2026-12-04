# 禅道需求DBX回写
需求(story)回写不能走 zentao-resolve.mjs（硬编码 objectType='bug'），须走独立事务 SQL，动作多为 commented 并挂验证图。

## 正文与字段
- `zt_story` 无 `steps` 字段，需求正文在 `zt_storyspec.spec`；`zt_action.comment` 可能全空，勿只凭此判断（"后端接口变更在备注里"要查 spec）。
- `zt_story` 无 `project`/`execution` 列，需从既有 action 取。

## 回写案例
- 2026-12-02 story 1552（新库）：action=`commented`、严格 14 列 INSERT `zt_action` + UPDATE `zt_file` 挂载，product=`,35,`/project=141/execution=142 取原值、actor=tiany、`files=25391`（验证图 png 85715 bytes），复核 id=103715 后 commit；comment 用中文引号避开英文单引号转义。
- 2026-12-03 story 1473：product=`,60,`/project=200/execution=201 从既有 action 取；actor=tiany、`files=25667,25668`（企业注册协议/平台使用协议两张验证图）、action id=104758；需求变更=去掉"未配置回退内置默认文案"，子模块 SHA `f5adbacac`/父仓 `228d0f57d`。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "禅道需求DBX回写",
  "source_extraction_id": "d16b41a648cc445cb1092c0e5eb7b7db",
  "version": 1,
  "memory_type": "entities"
}
-->