# uni-app H5 登录自动化技术要点
源自 uni-app H5 登录验证会话，记录 agent-browser 自动化验证登录时的事件触发、验证码提取、输入方式与命令行为要点。

## 填充与验证码
- 原生 `fill` 填充后 DOM input 有值但未触发 uni-app v-model `input` 事件，Vue data 仍为空，登录停留 `#/` 并提示"请输入用户名"；验证码等 Vue 受控输入须改用 `type` 键入。
- 验证码图为页面第 3 个 img，src 是 `data:image/jpeg;base64,...`；`find` 偶发返回 undefined，改用 `filter` 重试可稳定提取。
- 解码需先去掉 base64 前缀污染；有效图约 2966 字节 JPEG，用视觉模型多轮确认以降低误判。
- 验证码每次提交后会刷新（md5/uuid 变化），须取当前图并在同一轮判读+填写，禁用过期图答案。
- 图形验证码算式易被视觉模型误读（曾把「9-7」读成「8-7=1」，正确答案 2），须裁剪放大并以用户权威纠正为准。

## 浏览器命令行为
- agent-browser 命令执行后浏览器持有 stdout 使进程挂起，但结果已返回；用 `timeout` 包裹命令。
- 中途 kill job 会连带关闭浏览器进程导致下次重启，应保持浏览器在后台以便复用（无 "launched browser" 输出即复用成功）。
- Windows shell 把 `|` 当管道符，含管道的 eval 会失败；写门禁禁止为纯浏览器验证落地临时脚本，改用内联命令；本次以 heredoc 经 stdin 喂入 XHR patch 规避 `|`/`||` 引号问题。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "h5_login_automation",
  "source_extraction_id": "ba859ccb503847c390d4fd2842b34997",
  "version": 6,
  "memory_type": "entities"
}
-->