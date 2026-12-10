
# story1546 后端设计文档
本设计文档记录禅道 story1546 的后端设计决策与调整方案.

## 结构
- 第 9 章于 2026-12-09 追加.
- 在第 9 章编辑之前，文档有 175 行.
- 锚点：第 1 节在第 7 行，第 2 节在 14，第 3 节在 27（3.1 在 29、3.2 在 38、3.3 在 51、3.4 在 58），第 4 节 ER 在 62，第 5 节在 84，第 6 节在 92，第 8 节验证方案在 170.

## 已定稿决策
- 第 9 章敲定五项决策：房产核验可分期进行、C 端接口单独实现、房屋信息从外部接口回填、新增 applicantType、苏服办用户仅限个人.
- 七项带证据行号的后端调整项需要新工作：C 端 Controller 与登录、applicantType 传递、按 id 回填核验信息、固定的个人权利人分支，以及进度节点映射.
- 2026-12-09，用户要求为新增和变更的接口编写设计文档，清楚说明用途、输入与输出；助手先阅读了前端租赁 API 全景与后端 detail Vo 字段.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "design_document",
  "name": "story1546_design_doc",
  "source_extraction_id": "6857f536cf444409870db4778b7e1b6c",
  "version": 1,
  "memory_type": "entities"
}
-->