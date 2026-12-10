# 禅道 Analyzer
Zentao Analyzer is a Zentao workflow toolkit linked from C:/Users/Administrator/.dsh/skills/zentao-analyzer/ to D:\repository\skills\zentao-analyzer.
## Attachment Storage
- Attachments are stored under D:\禅道附件\<type>\<id>\, or ~/禅道附件 on non-Windows systems; ZENTAO_ATTACH_ROOT can override the root.
- Attachments are no longer stored in the project directory; each object directory has an _index.json with sha1, size, and title.
- Duplicate downloads reuse local files when size and sha1 match; --fast checks only size.
- Mapping: bug→bug\, task→task\, story/requirement→story\, and all other types to _other\<type or unknown>\<id>\.
## Download Contract
- Query the file list with DBX: SELECT id,title,pathname,size FROM zt_file WHERE objectType='bug' AND objectID=<bugID> ORDER BY id;
- Download with python zentao-analyzer/zentao_file.py --object-type bug --object-id 6576 --titles "22802:fix.gif,22805:x.png" 22802 22805 or with --sync-object 22802,22805.
- stdout is OK <abs>, CACHE_HIT <abs>, or ERR <reason>; the absolute path can be passed to analyze_image.
- Tokens use POST http://zentao-biz.zhi.com/api.php/v1/tokens with body {account,password}; downloads use GET /api.php/v1/files/<fileID> with Token header, not /download.
- Credentials live in credentials.py; do not ask the user, use bare Invoke-WebRequest, or read internal URLs with vision. zt_user.password is md5(cleartext), so use an account with plaintext and do not use DB LOAD_FILE.
## Upload and Evidence
- Multi-frame GIFs use python zentao-analyzer/zentao_gif.py <frame_dir> <out.gif> --fps 5 --width 900; ffmpeg comes from $ZENTAO_FFMPEG or D:\ffmpeg-8.0.1-essentials_build\bin\ffmpeg.exe.
- Upload uses python zentao-analyzer/zentao_upload.py <file> and can attach with --object-type bug --object-id 6576; stdout is OK <fileID> <ext>.
- Upload uses POST /api.php/v1/tokens and POST /api.php/v1/files with multipart field imgFile plus uid and Token header; using file yields HTTP 400.
- PNG and GIF uploads were tested on 2026-11-19; uploaded rows initially have objectType='' and objectID=0.
- Comment image format is <img src="{<fileID>.<ext>}" alt="index.php?m=file&amp;f=read&amp;t=<ext>&amp;fileID=<fileID>" />; zentao-resolve.mjs <bugId> --attach fileID:ext generates tags, writes comma-separated fileIDs to files, and attaches rows.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "zentao_skill",
  "name": "zentao_analyzer",
  "source_extraction_id": "4e2ead22757244178b4035f08226b86e",
  "version": 1,
  "memory_type": "entities"
}
-->