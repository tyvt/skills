# tool-call-hygiene 技能
github.com-tyvt-skills 的工具调用卫生与自愈技能，把工具错误归因为模型行为或契约违反，并按自愈表修正写法、换本质不同的方案。

## 基本原则
- 绝大多数工具错误源于模型行为或契约违反，不是 harness bug。
- 出错先查自愈表修正，重试一次仍失败就换本质不同的方案，绝不原样重复坏调用。
- agent-guard 已自动兜底工具名、参数形状、PowerShell 语法和供应商失败；自愈表只列插件覆盖不到的错误码。

## 高频错误自愈
- FS_NOT_OBSERVED：改/写已存在文件前先 read；新建文件不需先读。
- FS_STALE_VERSION：文件在 read 后被改时重读并 rebase，不要原样重试 old_string。
- FS_EDIT_NOT_FOUND / FS_AMBIGUOUS_EDIT：用唯一且完整的片段做 old_string，或加上下文、用 replace_all。
- FS_NOT_FOUND / FS_NOT_TEXT：先 glob 校验路径；图片用 read_image，非 UTF-8 源码用 pwsh 的 Get-Content -Encoding。
- INVALID_ARGS 且 arguments 为空：长上下文退化信号，连续 2 次立即收尾换会话或压缩上下文，不要继续刷重试。
- SEARCH_FAILED / WEB_*：换关键词或换 URL，WEB_BLOCKED_URL 是被拦截的域名。
- DBX_TOOL_ERROR（达梦无效表/列名）：先查 ALL_TABLES / ALL_TAB_COLUMNS，dbx_describe_table 返回 No columns found 不算列清单。
- INVALID_ARGUMENT（OpenViking detail）：detail 不能配 mode=list。

## 执行与检索边界
- TOOL_TIMEOUT：拆小命令、加 timeoutMs 或 run_in_background 再 job_output；session_search 超时先缩小范围，不原样重试。
- token-guard 输出被截断时，按提示用 p0_log_read 窄读（约 2000 字符/40 行），不要重试同一大输出。
- pwsh 调用必须同时提供 description 和 command 两个字符串参数，缺少会报 invalid arguments。
- 真正执行本地命令/构建/检索必须用 orchestrate op:"full"；op:"tool" 只做纯文本加工；全仓或大目录检索禁止宿主直跑。
- glob 禁止扫描工作区根或受保护容器本身，path 填具体子目录；未定目录先用 openviking search 定位；grep 过滤字段用 include 而不是 glob。
- 本会话首次探索前必须派 dsh-explore 只读子代理（未知根/跨模块/批量≥3），主控只收 ≤30 行结论并局部读。

<!-- MEMORY_FIELDS
{
  "category": "工作流",
  "name": "tool_call_hygiene",
  "source_extraction_id": "d2e9b8d8916c4ac58b5d519e47180c0e",
  "peer_id": "github.com-tyvt-skills",
  "version": 3,
  "memory_type": "entities"
}
-->