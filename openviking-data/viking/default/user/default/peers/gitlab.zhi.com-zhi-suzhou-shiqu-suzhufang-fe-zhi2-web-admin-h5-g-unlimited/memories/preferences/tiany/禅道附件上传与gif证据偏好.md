- 展示操作过程时，agent-browser 没有原生录屏或 GIF，只能截静态 PNG；多帧用 `python zentao-analyzer/zentao_gif.py <帧目录> <out.gif> --fps 5 --width 900` 合成，stdout 为 `OK <abs>` 或 `ERR <reason>`。
- ffmpeg 路径取 `$ZENTAO_FFMPEG` 或 `D:\ffmpeg-8.0.1-essentials_build\bin\ffmpeg.exe`；GIF 按图片内嵌 `{id.gif}` 并自动循环播放，禅道评论没有 `<video>` 先例，优先用 GIF。
- 上传附件取 fileID 用 `python zentao-analyzer/zentao_upload.py <本地png/gif>`，stdout 为 `OK <fileID> <ext>`；需要回退通道直挂时加 `--object-type bug --object-id 6576`。
- 上传 token 复用 `credentials.py`，不问用户；上传文件用 `POST /api.php/v1/files`，multipart 字段名必须是 `imgFile` 而不是 `file`，并带 `uid` 和 Header `Token`；通道 A 失败且带对象参数时回退 `POST /api.php/v1/attachments`。
- PNG/GIF 均可上传成功；上传后 DB `zt_file` 会生成 `objectType='' objectID=0` 的行。
- 评论内嵌证据用 `<img src="{<fileID>.<ext>}" alt="index.php?m=file&amp;f=read&amp;t=<ext>&amp;fileID=<fileID>" />`；禅道 DB 实证 4398 条内嵌格式、0 条直链。
- 把 `fileID:ext` 传给 `zentao-resolve.mjs <bugId> --attach "23494:png,23178:gif"`，脚本生成标签、把 `files` 列写成逗号分隔 fileID，并 `UPDATE zt_file SET objectType='bug',objectID=<bugId>` 挂到 bug；files 列格式 DB 实证如 `22907,22908,22909`。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "tiany",
  "topic": "禅道附件上传与GIF证据偏好",
  "source_extraction_id": "12f3384facb4487bae1e7565c70aca35",
  "version": 1,
  "memory_type": "preferences"
}
-->