# story1546前后端开发链路
这是苏州市房地产检测V3仓库 story1546 C 端前后端同步开发的交接链路，当前处于第 6 跳。

## 链路状态
- chain_id=`story1546-fe-be-dev`，hop=6、maxHops=10；未完成项非空且 hop<10，链路继续并排 hop7。
- 与 `story1546-cend-plan`（纯实施计划文档链路）不同，本链路做实际前后端开发。
- 原始目标：同步开始前后端开发；验收=后端 B1–B5 编译通过、前端 12 页经「设计稿 100% 还原」验证门通过、3.1–3.11 接口联调。
- 后端分支 feature/story1546-cend 基于 dev HEAD 3fa8caf0a1ef；applicantType 先查库（无字段已补 DDL）；SSO 先 mock 后补。

## 当前返工
- 2026-12-09 用户判定 F5 验证门不通过，逐字「UI和设计稿差异太大」，要求全 12 页按设计稿代码 100% 还原、截图对比相似度、逐页重做后重新验证；用户未确认前禁提交/推送/回写。
- P0：设计稿 17 份 HTML 在 C:\Users\Administrator\Downloads\C端租赁\C端租赁\{1,2,3,4,5,_1.._12}\code.html；逐页移植 body/style/tailwind config 进 vue，保留 hop3 的 api/pinia 接线。
- 技术验证：Tailwind Play CDN 对 SPA 动态注入 DOM 生效（动态插入 bg-light-primary text-white 渲染正确），方案=index.html 注入 CDN+config+fonts + body HTML→vue template。
- 计划 session-20261209-fe-be-dev.md 批准版仅覆盖「骨架还原」，本次升级须重出增量计划+plan_review+人工确认（dsh-plan-gate 硬门）。

## 已完成不重跑
- 后端 mvn -pl zhi3-presale compile EXIT=0（hop2）；前端 npm install 477 包 + build:h5 改前改后 EXIT=0（hop3）。
- F4 语义骨架 12 页 + 页面数核对（12 路由/12 vue）+ dist 完整（hop3）。
- F5 部署 suzhou-lease-h5/local 注册 8202，nginx -t OK + reload，HTTP 8202=200（hop5）。
- F5 截图 12 页拼图已 present + 正斜杠内嵌（hop5）。

## 验证门与坑
- 验证门：build:h5 → agent-browser 逐页截图 → 拼图 present+内嵌 → ask_user_question 确认 → 提交/回写禅道（附图）→ 清产物；图确认前禁删。
- 联调（门通过后）：注入 VITE_BASE_API，登录→核验→暂存→回填→提交→证明下载（3.1–3.11）；C 端 mine 空统计/progress 4 节点 Controller 轻量拼装。
- gen_nginx_sites.ps1 须用 pwsh 7（pwsh -File）；PowerShell 5.1 读无 BOM UTF-8 会 GBK 乱码致 here-string 解析失败；注册表垃圾端口 127 勿删。
- agent-browser 用原生 exe D:/nvm/nodejs/node_modules/agent-browser/bin/agent-browser-win32-x64.exe，多命令同一 shell 串行且不外包 timeout，否则截图空白；设计稿 _7≈402KB 勿整读。
- 不重做否决项：单位承租/出租、统一社会信用代码、房屋归属发起人校验、企业档案分支、管理端接口、_9 单位页；_review.json、RegulatorProjectBuildMapper.xml 勿动。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "项目交接链路",
  "name": "story1546前后端开发链路",
  "source_extraction_id": "6093cd16018e40019fbe916545ce6403",
  "version": 1,
  "memory_type": "entities"
}
-->