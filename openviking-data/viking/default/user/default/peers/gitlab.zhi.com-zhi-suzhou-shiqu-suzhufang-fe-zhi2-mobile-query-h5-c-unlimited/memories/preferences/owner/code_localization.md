
- 定位页面前，先用 analyze_image 从截图抽取数字、菜单名或 tab 标签等标识符，然后直接 grep 该标识符，而不是猜接口名。
- 用菜单/按钮文字对照路由定位页面：通过 SYS_MENU.menuFilePath 或 openviking search "<menu name>" 并映射到 src/views/<path>；不要按方法名猜。
- 改动后只在目标模块内 grep 旧接口路径；避免全 src grep。
- 若 grep 结果超过 20 条，只保留文件列表，不要把完整文件内容回灌。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "user": "Owner",
  "topic": "code_localization",
  "source_extraction_id": "bfe6180222a2431d996e2c272e81f632",
  "version": 1,
  "memory_type": "preferences"
}
-->