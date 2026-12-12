# zentao-upload.py
zentao-upload.py 是 DSH zentao-analyzer 技能下把本地图片或 GIF 上传到新禅道并返回 fileID 的本地脚本。

## 用法与输出
- 脚本位于 `D:\repository\skills\zentao-analyzer\zentao_upload.py`，复用 `zentao_file.py` 的 `credentials.resolve()`/`base()` 鉴权，全程 stdlib，无第三方依赖。
- 用法为 `python zentao_upload.py <local_path> [--uid <uid>]` 或 `python zentao_upload.py <local_path> --object-type bug --object-id 6576`。
- stdout 单行：`OK <fileID> <ext>` 表示成功，`ERR <reason>` 表示失败且退出码非 0。
- 凭据只读自 `credentials.py`，不进入会话。

## 上传通道
- 通道 A：`POST /api.php/v1/files`，multipart 传 uid + file，Token header，返回 `{id,url}`。
- 通道 B：A 失败且提供 object 时回退 `POST /api.php/v1/attachments`，用 objectType/objectID 直挂。
- 两通道都失败则 ERR，禁止静默略过；Token 通过 `POST /api.php/v1/tokens` 获取。

## 实践记录
- 2026-12-11 上传 `C:\Users\Administrator\AppData\Local\Temp\zentao7496-perms-fix-20261211-113800.png` 时曾因参数解析报 `unrecognized arguments`，随后成功返回 `OK 26798 png`。
- 该 fileID 26798 用于禅道 Bug 7496 回写备注中的内嵌图片 `{26798.png}`。


<!-- MEMORY_FIELDS
{
  "category": "工具",
  "name": "zentao_upload",
  "source_extraction_id": "ee57eabde43b4ae4bd2a036058d45de2",
  "version": 1,
  "memory_type": "entities"
}
-->