
- 使用 `$env:PYTHONIOENCODING='utf-8'` 和 `& 'C:\Program Files\Python310\python.exe' 'D:\repository\skills\deploy-env\selftest.py'` 运行 Python 自测。
- `selftest.py` 预期结果为 `portal/test -> port=8092 url=http://localhost:8092`、`fdc-v3/prod -> port=8104 url=http://localhost:8104`，以及最后一行 `SELFTEST PASS (2/2)`。
- 使用 `$env:PYTHONIOENCODING='utf-8'` 和 `& 'C:\Program Files\Python310\python.exe' 'D:\repository\skills\deploy-env\selftest_dashboard.py'` 运行看板检查。
- 预期看板结果为 `DASHBOARD SELFTEST PASS`，覆盖 0 字节文件识别、listen 解析、健康检查超时降级，以及两个端口都被占用时中止。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "user": "Owner",
  "topic": "selftest_workflow",
  "source_extraction_id": "4d8aa8ee0e8343f7b01c92abb7a2732b",
  "version": 1,
  "memory_type": "preferences"
}
-->