# 记录 文档：@xbzbing/dsh-git-panel

---
audit_status: valid
last_checked: 2026-11-28T02:32:12+08:00
verdict_note: 插件目录 C-\Users\Administrator\.dsh\profiles\web\node_modules\@xbzbing\dsh-git-panel 及 locale/de.json 实机存在，描述属实。
---
# @xbzbing/dsh-git-panel
一个 DSH（DeepSeek Harness）插件，安装于 C:\Users\Administrator\.dsh\profiles\web\node_modules\@xbzbing\dsh-git-panel。

## 描述
- 为 web profile 提供 git panel 功能的 DSH 插件
- 位于 .dsh 下 web profile 的 node_modules 中

## 关键事实
- package.json 的 exports map 包含子路径 `./locale/de.json`
- 截至 2026-11-09，locale 文件 `locale/de.json` 在磁盘上存在
- 2026-11-09 曾针对该子路径报告元数据加载错误 ERR_PACKAGE_PATH_NOT_EXPORTED
- 助手怀疑是陈旧的 DSH 宿主进程模块缓存，在 14:31:35 包更新之前加载

## 关系
- 由导入 locale 子路径的 DSH 宿主插件 metadata loader 使用
- 属于用户 deepseek-harness-default-workspace 的 web profile 环境的一部分

<!-- MEMORY_FIELDS
{
  "category": "plugin",
  "name": "dsh_git_panel",
  "source_extraction_id": "7670a2c7a66142e191d3b0e7ad226ab9",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "plugin",
  "name": "dsh_git_panel",
  "source_extraction_id": "7670a2c7a66142e191d3b0e7ad226ab9",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "plugin",
  "name": "dsh_git_panel",
  "source_extraction_id": "7670a2c7a66142e191d3b0e7ad226ab9",
  "version": 1,
  "memory_type": "entities"
}
-->