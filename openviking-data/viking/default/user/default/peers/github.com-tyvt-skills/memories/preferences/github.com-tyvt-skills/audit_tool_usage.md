- OpenViking read 工具只接受 `viking://` URI；对 `select.json` 这类本地缓存文件，应改用本地文件查看器。
- 当校验脚本因输出被缓冲且仓库树被遍历两次而看似卡住时，用刷新输出和只做定向扫描的方式精简重写它，避免全树遍历。
- 当本地读取器或终端截断长索引时，用 Python 抽取紧凑的 uri/sha/title 索引，把完整 URI 列表写入缓存临时文件，并按窄索引区间分页读取正文。
- `ov grep <pattern> -u <uri>`：pattern 作为位置参数放在最前，目标 URI 必须用 -u/--uri 指定；`--pattern` 不是合法参数。
- `ov tree <uri> -l <层数> -n <条数> -L <层数>`：URI 是位置参数，不支持 -u；例如 `ov tree <uri> -l 128 -n 20 -L 2`。
- `ov overview <directory-uri>` 读取目录 L1 概览，可用 -o json 输出机器可读格式。

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_tool_usage",
  "source_extraction_id": "4c25876664e84aa69ad0027844493449",
  "peer_id": "github.com-tyvt-skills",
  "version": 3,
  "memory_type": "preferences"
}
-->