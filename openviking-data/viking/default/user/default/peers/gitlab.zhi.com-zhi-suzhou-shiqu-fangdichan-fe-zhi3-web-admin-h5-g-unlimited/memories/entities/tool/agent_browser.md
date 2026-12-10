# agent-browser（实体记录）


# agent-browser
agent-browser 是本机 zhi3 验证流程使用的浏览器自动化 CLI。

## 安装与配置
- CLI 版本是 agent-browser 0.43.0，会话中使用的可执行文件是 D:/nvm/nodejs/agent-browser.cmd。
- C:\Users\Administrator\.agent-browser\config.json 中 executablePath 设为 C:\Program Files (x86)\Microsoft\Edge\Application\msedge.exe，ignoreHttpsErrors 设为 true。
- Doctor 检查在 CLI 版本、home 与 state 目录、config JSON 以及 ffmpeg/libvpx/libx264 编码器上均通过；未设置加密密钥，也未设置外部浏览器供应商 API 密钥。

## 浏览器发现
- Doctor 报告未找到 Chrome 二进制文件，且 Chrome for Testing CDN 不可达，因此浏览器启动测试失败；已清理陈旧的 daemon 文件。
- 正在运行的浏览器进程追溯到 D:\ungoogled-chromium\App\chrome.exe。

## 使用约束
- 当 CLI 命令被拆分到父子 bash 任务中时，snapshot 命令会挂起、会话被卡死。
- 浏览器 daemon 会随父 bash 命令结束而退出；open、wait、snapshot 及后续步骤必须在同一次 bash 调用或同一个后台任务中完成。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "tool",
  "name": "agent_browser",
  "source_extraction_id": "95a68cbbd9cd4929882bb47936ead08a",
  "version": 1,
  "memory_type": "entities"
}
-->