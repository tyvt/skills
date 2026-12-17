# nginx access.log 尾部读取（文件被占用）

当日志约数百 MB 且 nginx 持有写锁时，禁止整文件读入内存，也避免默认共享模式打开失败。

## 模板（PowerShell）

```powershell
$log = 'D:\nginx\logs\access.log'
$tailBytes = 60MB
$fs = New-Object System.IO.FileStream(
  $log,
  [System.IO.FileMode]::Open,
  [System.IO.FileAccess]::Read,
  [System.IO.FileShare]::ReadWrite
)
try {
  $len = $fs.Length
  $start = [Math]::Max(0, $len - $tailBytes)
  $null = $fs.Seek($start, [System.IO.FileMode]::Begin)
  $sr = New-Object System.IO.StreamReader($fs)
  while ($null -ne ($line = $sr.ReadLine())) {
    # 例：16/Dec/2026:14:46 且 GET /assets/*.js
    if ($line -match '16/Dec/2026:14:4[0-9]' -and $line -match 'GET /assets/[^\s]+\.js') {
      $line
    }
  }
} finally { $fs.Dispose() }
```

## stale chunk 判定

1. 构建当前 `dist/assets` 下所有 `*.js` 文件名为集合 `$cur`。
2. 从日志行用正则提取 `/assets/<name>.js`。
3. 若 `$name -notin $cur` → 记为 **stale**（曾服务、现 dist 已不存在）。

## UA 分类（should）

- Headless / 自动化：UA 含 `HeadlessChrome` 或与现代 Chrome 自动化相关的特征；Referer 为空且批量短间隔拉 chunk 时需警惕是 agent 而非用户。
- **真实浏览器**：普通 Chrome UA + 用户操作时间窗内的 `GET /` 或 `GET /index.html` 后的 entry js。

结论应写清：哪几条日志行支持「用户在某时刻加载了某 entry chunk」。
