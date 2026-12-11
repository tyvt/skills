# 禅道回写证据上传与时序
禅道回写中前端验证证据的准备、上传与落库时序，涉及截图/GIF 与 `zentao_gif.py`、`zentao_upload.py` 脚本。

## 证据要求
- 自 2026-11-19，前端 UI/页面/样式/交互回写 comment 必须贴 agent-browser 验证截图或 GIF，禁止无证据空回写。
- GIF 按图片内嵌、自动播放，优先于 video，禅道评论 `<video>` 无先例。

## 生成与上传
- GIF 用 `python zentao-analyzer/zentao_gif.py <帧目录> <out.gif> --fps 5` 合成；本机 ffmpeg 为 `D:\ffmpeg-8.0.1-essentials_build\bin\ffmpeg.exe`。
- 上传用 `python zentao-analyzer/zentao_upload.py <png或gif路径>`，标准输出为 `OK <fileID> <ext>`；`POST /api.php/v1/files` 使用 multipart 字段 `imgFile`（不是 `file`）、`uid` 和 Token 头，返回 `{id,url}`，多文件逐个调用。

## 时序
- 先向用户展示证据，取得确认，再上传并回写落库，最后清理本地产物；上传失败（`ERR`）必须停下说明，禁止静默略过。


<!-- MEMORY_FIELDS
{
  "category": "工作流",
  "name": "zentao_evidence_upload",
  "source_extraction_id": "bb6ea6c0a81842b0a306d25b2b414a6f",
  "version": 1,
  "memory_type": "entities"
}
-->