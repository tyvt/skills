- 凭据在 `credentials.py`（`resolve()`/`base()`），脚本内读取，不进会话。
- 不问用户、不裸 `Invoke-WebRequest`、不用 vision 读内部 URL。
- 取 Token：`POST http://zentao-biz.zhi.com/api.php/v1/tokens`，body `{account,password}`，取 HTTP 201 的 `token`。
- 下载文件：`GET /api.php/v1/files/<fileID>`，Header 名 `Token`，不要用带 `/download` 的端点；PNG/GIF 等魔数校验在脚本内做。
- 库里 `zt_user.password` 是 `md5(明文)`；只有 hash 就换有明文的账号，不要猜，也不要在 DB 容器 `LOAD_FILE`（DB 与 Web 是两个容器）。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "user": "Lead",
  "topic": "禅道API凭据与文件端点",
  "source_extraction_id": "debc0b28bfb940508fb20e41122b4f22",
  "version": 1,
  "memory_type": "preferences"
}
-->