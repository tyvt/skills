
# zhi3 UAT nginx rewrite 与同步踩坑
针对 UAT 真机验证路径的可复用修复：nginx 剥离了 /api/v3.0 前缀，网关返回 405。

## 根因与修复
- 网关要求保留 /api/v3.0 前缀（200）；nginx 把它重写成 /v3.0（405）。
- gen_nginx_sites.ps1 v2.0 处理器已采用恒等重写；v3.0 用了旧的剥离写法。
- 修复 gen_nginx_sites.ps1:76-80，把 v3.0 改为保留前缀的恒等重写，再通过规定的 sync 脚本收敛。
- 不要运行注册表 prune 脚本：fdc-v3 有本地记录行，但 UAT 有意使用可达的远程网关。

## sync.ps1 踩坑
- load_registry() 返回 3 个值，而 sync.ps1 只解包 2 个——既有 bug，已在 :51/:108 做窄修复。
- sync.ps1 使用 -AsHashtable（PS6+）；要用 pwsh 运行，不要用 Windows PowerShell 5.1。
- 探测失败时同步会回滚，但回滚只恢复 sites-enabled、不恢复 env-sites，所以新 conf 仍然生效；无关站点上的探测失败是暂时的。
- 验证：curl localhost:8103/api/v3.0/code 与 getInfo 均为 200；nginx -t 通过。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "technical_pattern",
  "name": "zhi3_nginx_rewrite",
  "source_extraction_id": "f4dfbca852d94ce59128ee1cf190b00f",
  "version": 1,
  "memory_type": "entities"
}
-->