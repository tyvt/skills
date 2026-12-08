- agent-browser 无原生录屏/GIF，只能截静态 PNG；多帧用 `python zentao-analyzer/zentao_gif.py <帧目录> <out.gif> --fps 5 --width 900` 合成，stdout `OK <abs>`/`ERR <reason>`。
- ffmpeg 路径取 `$ZENTAO_FFMPEG` 或 `D:\ffmpeg-8.0.1-essentials_build\bin\ffmpeg.exe`。
- GIF 按图片内嵌 `{id.gif}`、自动循环播放；禅道评论 `<video>` 无先例，优先 GIF。
- 上传用 `python zentao-analyzer/zentao_upload.py <本地png/gif>`，stdout `OK <fileID> <ext>`；加 `--object-type bug --object-id <id>` 走回退直挂。
- 实测契约（新禅道实例）：`POST /api.php/v1/files` multipart 字段名 `imgFile`（不是 `file`，否则 400「文件格式不在规定范围内」）+ `uid`，Header `Token`；返回 `{"id":"23497","url":"..."}`。
- 通道 A 失败且带 `--object-type/--object-id` 时回退 `POST /api.php/v1/attachments`。
- PNG/GIF 均实测上传成功；上传后 DB `zt_file` 生成 `objectType='' objectID=0` 的行。
- comment 内嵌格式：`<img src="{<fileID>.<ext>}" alt="index.php?m=file&amp;f=read&amp;t=<ext>&amp;fileID=<fileID>" />`（DB 实证 4398 条，0 条直链）。
- `zentao-resolve.mjs <bugId> --attach "23494:png,23178:gif"` 自动生成标签、把 `files` 列写成逗号分隔 fileID，并 `UPDATE zt_file SET objectType='bug',objectID=<bugId>`；`files` 列格式为逗号分隔 fileID（如 `22907,22908,22909`）。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "user": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited",
  "topic": "禅道附件上传与GIF合成",
  "source_extraction_id": "c267a4e7f74e49b99d25767d249a0fe4",
  "version": 1,
  "memory_type": "preferences"
}
-->