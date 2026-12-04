# 登录验证码识别可靠性问题
禅道 task3014-visitlog 链式任务的 hop12 中，登录验证码经多方法识别出现冲突、答案未定，未提交登录并交接下一跳重取裁决。

## 识别冲突
- vision 识别报 `4`，本地 OCR 脚本 `solve-cap-inline.mjs` 5/5 全票报 `3`，蓝通道分离放大图肉眼像斜体 `3?2`，三路证据互相冲突
- hop10 曾出现 OCR 5/5 全票仍被判错，众数结果不可全信
- 验证码图片约 160x60 且蓝色字符模糊，需蓝色通道分离提取后再裁决
- 因答案未定，hop12 未提交登录、未进入详情，UV 1→2 未达成

## 处理方法
- 验证码 dataURL 先落为本地 jpg 再识别，勿直接传 dataURL 给识别工具
- dataURL 标记为 gif 但内容头是 `/9j/`（实为 JPEG），去引号与前缀后解码为 jpg（头 ffd8ffe0）
- 验证码错误会刷新并浪费机会，提交前必须多方法交叉裁决

## 任务背景
- 禅道 #3014/story 1558 验收目标：G 详情纯前端 UV=2（同一 bizId `2104459757774024706`）、C 端仅埋点不展示阅读数、service-expand 经网关可路由 visitLog 且本地可代理
- hop12 交接文档为 `D:/plan/苏住房防汛C端/HANDOFF-CHAIN-task3014-visitlog-hop12-20261202-1708.md`，并排程 hop13（17:09:14 投递、new_once 新会话）
- 浏览器会话 `task3014h9-4382d7d38d88` 仍在，账密已填、弹窗已关、验证码框为空


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "captcha_recognition_reliability",
  "source_extraction_id": "d830052d03494dfcbe35ab9c6bec09f7",
  "version": 1,
  "memory_type": "entities"
}
-->