# 禅道Bug附件回写
Bug resolved 回写要同时改状态、写动作和备注证据，补图时须把附件挂到对象与操作记录。

## 状态回写
- bug：UPDATE `zt_bug` 置 resolved/fixed，INSERT 一条 resolved 动作；备注含根因、修复方案、验证数据、提交号与发布 tag。
- product 取 bug 自身 product；INSERT `zt_action` 补 files=''、extra、read=0、efforted=0、vision='rnd'。
- `zentao-resolve.mjs` 默认生成 bug/resolved 流程，会执行 UPDATE `zt_bug` 并改状态；`--attach` 可生成带已上传图片附件的事务。

## 补证据与附件
- 已 closed 的 bug 只需补证据时追加 `action='commented'` 带图备注，不改 status、不再插 resolved；skill 强制先读现有 comment 全文判断是否已覆盖，避免重复/误写。
- 回写 comment 硬约束：必须附验证截图，未附图不得回写；用户明确选择文字回写并承担附图例外责任时可文字回写（2026-12-04 bug 7252/7253 即按用户明确选择文字回写、未附截图）。
- #6965 既有 15:15 resolved 是失败态 81d7b7262，本次成功态 9e6e91424。
- 截图上传后 comment 可内嵌图片标签；task 2961 fileID=24621、ext=png，标签为 `<img src="{24621.png}" alt="..." />`。
- 2026-12-02 bug 7174：用 `zentao_upload.py` 上传 fileID=25473（勿用 `zentao_file.py`，无参即 404），补事务更新 `zt_file` 挂 `bug/7174` 与 `zt_action.files`/`comment`，内嵌 `{25473.png}`；`zt_bug` status=resolved、resolution=fixed、action=104018。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "禅道Bug附件回写",
  "source_extraction_id": "d16b41a648cc445cb1092c0e5eb7b7db",
  "version": 2,
  "memory_type": "entities"
}
-->