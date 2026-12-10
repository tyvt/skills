- For frontend task or bug writeback, include agent-browser validation screenshots or GIFs in the Zentao comment; do not write back without evidence.
- Capture multiple PNG frames and convert them to a GIF with `python zentao-analyzer/zentao_gif.py <frame_dir> <out.gif> --fps 5` using `D:\ffmpeg-8.0.1-essentials_build\bin\ffmpeg.exe`.
- Prefer embedded GIFs over video for Zentao comments because there is no established precedent for `<video>` tags in Zentao comments.
- Upload screenshots or GIFs with `python zentao-analyzer/zentao_upload.py <path>` using the tested `/api.php/v1/files` endpoint, multipart field `imgFile`, `uid`, and a Token header.
- Collect returned file IDs and extensions, show evidence to the user and get confirmation before uploading and writing back, then clean local artifacts only after the writeback is stored.
- Stop and explain upload failures instead of silently continuing.


<!-- MEMORY_FIELDS
{
  "user": "Default User",
  "topic": "frontend_verification_evidence",
  "source_extraction_id": "4a4a1bb3532e4fef98132e327109731a",
  "version": 1,
  "memory_type": "preferences"
}
-->