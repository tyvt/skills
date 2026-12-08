- 展示操作过程时，agent-browser 没有原生录屏或 GIF，只能截静态 PNG；多帧用 `python zentao-analyzer/zentao_gif.py <帧目录> <out.gif> --fps 5 --width 900` 合成。
- `zentao_gif.py` stdout 为 `OK <abs>` 或 `ERR <reason>`。
- ffmpeg 路径取 `$ZENTAO_FFMPEG`，否则使用 `D:\ffmpeg-8.0.1-essentials_build\bin\ffmpeg.exe`。
- GIF 按图片内嵌为 `{id.gif}` 并自动循环播放；禅道评论中的 `<video>` 无先例，优先使用 GIF。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "tiany",
  "topic": "禅道GIF合成",
  "source_extraction_id": "3386b2b16ef9456aafced89677d47c6f",
  "version": 1,
  "memory_type": "preferences"
}
-->