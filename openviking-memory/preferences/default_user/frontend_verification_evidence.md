- 前端任务或 bug 回写时，在禅道评论中包含 agent-browser 验证截图或 GIF；没有证据不得回写。
- 采集多张 PNG 帧，用 `python zentao-analyzer/zentao_gif.py <frame_dir> <out.gif> --fps 5` 配合 `D:\ffmpeg-8.0.1-essentials_build\bin\ffmpeg.exe` 转成 GIF。
- 禅道评论优先用内嵌 GIF 而非视频，因为禅道评论中尚无 `<video>` 标签的既定先例。
- 用 `python zentao-analyzer/zentao_upload.py <path>` 上传截图或 GIF，使用已验证的 `/api.php/v1/files` 端点、multipart 字段 `imgFile`、`uid` 以及 Token 头。
- 收集返回的文件 ID 和扩展名，先向用户展示证据并获得确认，再上传并回写，且仅在回写落库后清理本地产物。
- 上传失败时停下来说明，不要静默继续。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->