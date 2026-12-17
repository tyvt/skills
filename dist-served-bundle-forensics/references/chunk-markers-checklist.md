# dist 与浏览器 chunk 对照清单

## dist 内检索（PowerShell）

```powershell
$d = 'D:\path\to\dist\assets'
foreach ($pat in @('ensureLastColumnFlex', 'table_config_u__', 'zs-table-column--auto-width', 'extension')) {
  $hits = Select-String -Path (Join-Path $d '*.js') -Pattern $pat -SimpleMatch -List |
    Select-Object -ExpandProperty Filename
  "$pat -> $($hits -join ', ')"
}
```

页面级 chunk 定位示例：

```powershell
Get-ChildItem -LiteralPath $d -Filter '*stepHouseInfo*.js' |
  Select-Object Name, Length, LastWriteTime
```

语义片段截取（避免整文件进上下文）：

```powershell
$t = Get-Content -LiteralPath $f -Raw -Encoding UTF8
$i = $t.IndexOf('houseInfo')
$t.Substring([Math]::Max(0, $i - 160), [Math]::Min(320, $t.Length - [Math]::Max(0, $i - 160)))
```

## agent-browser eval 片段

**已加载资源（首选）**

```javascript
(() => {
  const r = performance.getEntriesByType('resource')
    .map(e => e.name)
    .filter(n => /stepHouseInfo|index-/.test(n));
  return r.map(n => n.split('/').pop()).join(',');
})()
```

**script 标签（入口）**

```javascript
JSON.stringify([...document.querySelectorAll('script[src]')].map(s => s.src.split('/').pop()))
```

## 破缓存

```text
agent-browser open 'http://localhost:8202/?t=1' --session <id>
agent-browser eval '(() => { location.reload(true); return "reloading"; })()' --session <id>
```

或使用带时间戳的 hash URL：`/?cb=<ts>#/<route>`。

## build-info 对照

- 读 `dist/index.html` 与服务端 HTML 的 `div#build-info`：`build-time`、`commit-id`。
- 在 `vite.config.js`（或等价）搜 `rev-parse`、`commitId` 注入逻辑。
- 列表对比：`build-time`、`dist` 目录 mtime、修复提交的 `git show -s --format=%ci`。
