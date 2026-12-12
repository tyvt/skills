# zentao-analyzer
zentao-analyzer 用于禅道缺陷根因分析、证据收集、修复验证以及受控任务/缺陷回写和批量查询周报。

## 入口与环境
- 当前 SKILL.md 为 `D:\repository\skills\zentao-analyzer\SKILL.md`；正文只读，细节文件进入子场景才读，不整篇重读。
- 只操作新禅道 `http://zentao-biz.zhi.com`；查询/回写走 MCP `dbx` 连接名「新禅道」，老禅道库禁止写（ID 空间重叠）。
- 开工第一步读 `zt_action` 的 comment，后端接口变更写在备注里，不能只看 steps；token-guard 截断后用 `p0_log_read` 窄读（2000 字符/40 行）。
- 附件脚本需在仓库根 `D:\repository\skills` 执行，在 `D:\repository` 会找不到脚本；参考材料包括 `references/dbx.md` 与 `references/attach.md`。

## 定位与取证
- 截图先提取编号/菜单名/页签等页面标识，再直接 grep 标识定位；不要先绕接口名多步试错。
- 页面定位按菜单名/按钮文案反查路由（`SYS_MENU.menuFilePath` 或 `openviking search "<菜单名>"` 映射 `src/views/<path>`），禁止按方法名猜。
- 改完只在目标模块内 grep 旧接口路径；命中超过 20 条只取文件列表，不回灌全文。
- 工单 type=bug 且浏览器可复现时，在写修复计划前用 `agent-browser` 复现；地址先查部署配置再查项目 `.env`，不写死端口。

## 取数与修复
- 字段名、枚举或返回不确定时先查真实数据，拿到结果前不读业务代码、不推演字段。
- 信息不足时查父任务（`parent`）与 `zt_storyspec.spec`；跨项目用 `git log --grep`。
- 临时文件落项目外临时目录（Windows `$env:TEMP\zentao-<id>\`，其他 `${TMPDIR:-/tmp}/zentao-<id>/`），用户指定落点是硬约束，完工后删除。
- 修复先判项目：监测V3=`zhi3-web-admin-...`、门户=`zhi2-web-admin-...`，用 `.env`/`VITE_APP_PROXY_ADDRESS` 确认；本地站点监测V3 8098、门户 8099。
- 源码修改后只跑 `npx eslint <file>`，不要全量 lint；未跑构建必须写「未执行」，需要构建哈希时放在 commit 之后。

## 验证与回写
- 回写 bug 推荐 `D:\repository\skills\zentao-analyzer\zentao-resolve.mjs`；脚本只打印 mcp_gateway 序列（8 步）不代执行，需照抄且每步带 `connection_name`+`session_id`。
- 回写硬门（2026-11-19）：前端任务 comment 必须贴 `agent-browser` 验证证据；多帧截图用 `zentao_gif.py` 合成 GIF，用 `zentao_upload.py` 上传。
- 复现结论写入计划「现状与证据」，至少含现象、页面、组件、接口、证据路径五类字段；失败出口注明原因后走原流程，不阻断写计划。
- 看图默认用 `mcp__magpie-vision__analyze_image` 文字描述，不用 `read_image`；列宽/显隐/单字段不读截图。

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "zentao_analyzer",
  "source_extraction_id": "8917a184fdeb4e7cb4b0a96283f4c44c",
  "version": 30,
  "memory_type": "entities"
}
-->