# 禅道 bug 复测未通过
2026-12-03，测试反馈禅道 bug 7213（右侧表格“楼幢”列内容空）和 7215（左侧树节点文字标签全空）复测仍不通过；两个 bug 当天均由 tiany 标记 resolved，属于新一轮复测失败。
# 2026-12-03 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7215#app=execution
http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7213#app=execution
测试反馈这2个bug还是不行
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 两个 bug 今天都由 tiany（当前用户）标记 resolved，测试复测不通过。7213 备注明确提到"从园区 bugfix 6387 同步"。备注被截断了，我分段读全文并查附件。
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 两个 bug 现象确认了：7213 是右侧表格"楼幢"列内容空，7215 是左侧树节点文字标签全空。两者备注都提到"从园区同步"。我先解析登录密码、加载探索子代理方式，并读"园区同步代码"相关记忆。

<!-- MEMORY_FIELDS
{
  "event_name": "禅道 bug 复测未通过",
  "goal": "bug 复测失败",
  "summary": "2026-12-03，测试反馈禅道 bug 7213（右侧表格“楼幢”列内容空）和 7215（左侧树节点文字标签全空）复测仍不通过；两个 bug 当天均由 tiany 标记 resolved，属于新一轮复测失败。",
  "ranges": "0,24,39",
  "source_extraction_id": "1fd749391592427bafdeabb833be2686",
  "version": 1,
  "memory_type": "events"
}
-->