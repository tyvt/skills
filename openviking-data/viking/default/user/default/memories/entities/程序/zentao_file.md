# 禅道附件下载脚本 zentao_file.py
位于 D:\repository\skills\zentao-analyzer\zentao_file.py，通过禅道 REST v1 下载附件/截图并带本地对象目录缓存，可绕开 Web 强制改密。

## 用法
- 缓存模式（推荐）：python zentao_file.py --object-type bug --object-id 6576 <fileID> [<fileID2> ...] [--fast]，也可用 --sync-object 22802,22805。
- 兼容旧模式（不推荐）：python zentao_file.py <fileID> [output_path]。
- fileID 先用 DBX 查（脚本不直连 DB）：SELECT id,title,pathname,size FROM zt_file WHERE objectType='bug' AND objectID=<bugID> ORDER BY id。

## 缓存与输出
- 缓存目录默认为 D:\禅道附件\<类型>\<id>\（Windows）或 ~/禅道附件/（其它平台），可用环境变量 ZENTAO_ATTACH_ROOT 覆盖。
- 每对象目录有 _index.json 记录 sha1/size/title；重复下载时 size+sha1 命中则复用本地文件，不发 HTTP。
- 类型映射：bug→bug、task→task、story→story、requirement→story，其余归入 _other/<type>。
- stdout 契约（绝对路径单行）：OK <abs_path> 表示下载成功、CACHE_HIT <abs_path> 表示本地命中、ERR <reason> 表示失败且退出码非 0。
- 独立运行时默认账号 tiany，base 为 http://zentao-biz.zhi.com。

<!-- MEMORY_FIELDS
{
  "category": "程序",
  "name": "zentao_file",
  "source_extraction_id": "957be623f4d84e7dbdf1ad4c6e9a3f3b",
  "version": 1,
  "memory_type": "entities"
}
-->