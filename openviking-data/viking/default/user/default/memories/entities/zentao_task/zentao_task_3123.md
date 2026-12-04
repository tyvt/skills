# 禅道任务 3123
禅道任务 3123（type=devel）：昆物通小程序物业合同附件支持单独下载（点击预览 + 右侧下载按钮双态）；2026-12-04 完成实机双态验证、提交推送与禅道回写，链路终止不排下一跳。

## 需求与来源
- 链接 http://zentao-biz.zhi.com/index.php?m=task&f=view&id=3123；标题「【昆山物管】昆物通小程序需支持附件单独下载」，任务 desc 为空、无评论，正文全在需求 1600。
- 需求 1600 描述在 `zt_storyspec`，含 2 张设计图；要求改造物业合同详情页：点文件名→在线预览，独立「下载」按钮→下载，按钮双态（下载 → 下载中 置灰+spinner），下载后触发本地预览。
- 与 2026-11-11 修复不同：那次让整行点击触发下载；本次拆成预览+下载两个入口。
- 所属项目 zhi1-mobile-shimin-h5-zhishu-c（昆山物管/昆物通），本地 nginx 8190，H5 请求 BASE_URL 为相对 `api`。

## 计划与实现
- 计划经 plan_review 通过（82 分、0 P0、3 条 P1：下载状态 try/finally 复位防永久置灰、`downloadingMap` 用文件 URL 作 key、验证时专门捕获双态截图），用户已确认实施。
- 改动 `src/pages_contract/detail.vue`（模板：文件名 onPreview + 独立下载按钮；脚本：reactive/onShow、downloadingMap、try/finally；CSS：下载按钮+spinner，移除未用的右箭头）与 `src/utils/index.js`（options.preview：预览时跳过小程序下载桥、走应用内在线预览：图片查看器/pdfjs 页）。
- 小程序中 `previewFileInH5` 无视 `download` 标志始终桥接下载，故在线预览需独立路径。
- H5 构建 `npm run build` exit 0（warning 为预存）；工作区原有 6 个脏文件与本任务无关，未纳入。

## 验证与截图
- 用 agent-browser network route mock 合同详情与附件接口渲染附件行；默认态截图 `detail-default-20261204-092902.png`（浅蓝「下载」按钮、无 spinner，匹配设计图1）。
- 「下载中」态曾因 3s 内跳系统下载页截图失败；根因 `downloadFileViaBrowser`（index.js:95-105）用 fetch→blob→`<a download>.click()` 触发真实下载跳页；用 eval 运行时拦截 `HTMLAnchorElement.prototype.click`（有 download 属性时不导航）+ 吞掉 3000ms `setTimeout`，使「下载中」态稳定停留（class 含 is-downloading、spinner、文本「下载中」）。
- 「下载中」态截图 `detail-downloading-20261204-093227.png`（47468 字节）analyze_image 自检通过；两图在 `$env:TEMP/zentao-3123/`，内嵌会话 + present 展示，用户经 ask_user_question 确认验证通过。

## 提交回写与收尾
- 2026-12-04 只提交两文件（detail.vue、index.js），commit `06c0a1f`，main 已推送、远程 SHA 一致、无夹带无关 dirty 文件；eslint 未安装跳过（构建 hop1 已 PASS exit 0）。
- 新禅道连接 `4027e274-2f63-49e6-8a8d-5f25eb1e6c5e`；DBX 事务回写 task 3123 status wait→done、finishedBy=assignedTo=openedBy=tiany，INSERT action 104930（comment 含双图内嵌、files=25686,25687），两图挂到 task 3123；默认态 fileID 25686、下载中态 fileID 25687；四项复核通过后 commit。
- 过程产物 `$TEMP/zentao-3123/` 连目录删除并复核、无遗留后台 job；链路终止不排 hop2。
- 2026-12-04 01:11-01:30 成本触顶（1.00M），此前写 9 节交接文档 `D:\plan\昆山市民\HANDOFF-CHAIN-zentao3123-fujian-download-hop1-20261204-092958.md` 并排下一跳 schedule-024df93e（hop1/10、new_once、DTSTART 09:30:41）；本次接续已完成全部待办。

<!-- MEMORY_FIELDS
{
  "category": "zentao_task",
  "name": "zentao_task_3123",
  "source_extraction_id": "bd92ba78093f4021a8273e2ac8bc31cc",
  "version": 2,
  "memory_type": "entities"
}
-->