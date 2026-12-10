
- 在 Windows 上调用读取中文文本的 Python 子进程前，设置 `$env:PYTHONIOENCODING='utf-8'`，因为默认 GBK 编码会导致输出乱码。
- 没有 `sqlite3` CLI；使用 `C:\Program Files\Python310\python.exe` 内置的 `sqlite3` 模块。
- `nginx` 不在 PATH 中（`Get-Command nginx` 返回 NOT_FOUND）；它安装在 `D:\nginx\nginx.exe`，版本 v1.27.0。
- 两个项目的 `deploy/nginx.conf` 文件都是没有 `http{}` 包装的 conf.d 片段，顶层 `upstream` 块是正常的；在 Windows 上直接 `nginx -c <Chinese path>` 会因中文路径和缺少 prefix 而失败。
- 已验证的 `nginx -t` 方法是：把 conf 复制到纯 ASCII 的 TEMP 路径，用 `http{}` 骨架包裹，然后运行 `nginx -p D:\nginx -c <wrap> -t`；两份副本都报告 `test is successful`，片段已生成，顶层 include 已写入。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "user": "Owner",
  "topic": "windows_tooling",
  "source_extraction_id": "4d8aa8ee0e8343f7b01c92abb7a2732b",
  "version": 1,
  "memory_type": "preferences"
}
-->