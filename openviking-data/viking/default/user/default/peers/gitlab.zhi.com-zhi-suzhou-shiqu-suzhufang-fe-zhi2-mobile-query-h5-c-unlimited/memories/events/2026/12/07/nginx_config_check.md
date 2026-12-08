# Summary
On 2026-12-07, inspection of local nginx files showed 防汛C端-test.conf listening on 8162 and 防汛C端.conf.bak-evalmock listening on 8161, both with root D:/repository/苏住房防汛C端/dist. File comments described the old 8103/default_server conflict with 昆山物管.conf and a move from port 8103 toward port 8095.
# 2026-12-07 (Monday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
防汛C端-test.conf
防汛C端.conf
防汛C端.conf.bak-evalmock
6:# listen 8103 server_name localhost）抢占，且 default_server 会让所有其它 Host
9:    listen 8162;
11:    root "D:/repository/苏住房防汛C端/dist";

[exit code: 0]
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
6:# listen 8103 server_name localhost）抢占，且 default_server 会让所有其它 Host
9:    listen 8161;
11:    root "D:/repository/苏住房防汛C端/dist";
--- test conf full head ---
# 苏住房防汛C端（uni-app H5）本地 nginx 部署
# 构建产物：D:/repository/苏住房防汛C端/dist（npm run test / uni build -m test --outDir ./dist）
# 由 nginx.conf 的 include conf.d/*.conf 自动加载，无需改动主配置。
#
# 端口说明：原用 8103 + default_server，与 sites-enabled/昆山物管.conf（昆山G，
# listen 8103 server_name localhost）抢占，且 default_server 会让所有其它 Host
# 的 8103 请求都落到本服务上，影响昆山项目。故改到空闲端口 8095 并去掉 default_server。
server {
    listen 8162;
    server_name localhost;
    root "D:/repository/苏住房防汛C端/dist";
    index index.html;
    charset utf-8;

    # 静态资源长缓存，index.html 强制不走缓存，避免发版后 chunk 404
    location ~* \.(js|css|png|jpg|jpeg|gif|ico|svg|woff|woff2|ttf|eot|map)$ {
        expires 7d;
        add_header Cache-Control "public" always;
        access_log off;
        try_files $uri =404;

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "nginx_config_check",
  "goal": "Verify local nginx config",
  "summary": "On 2026-12-07, inspection of local nginx files showed 防汛C端-test.conf listening on 8162 and 防汛C端.conf.bak-evalmock listening on 8161, both with root D:/repository/苏住房防汛C端/dist. File comments described the old 8103/default_server conflict with 昆山物管.conf and a move from port 8103 toward port 8095.",
  "ranges": "1-11",
  "source_extraction_id": "64924b1d6520442eb69562805882b2b7",
  "version": 1,
  "memory_type": "events"
}
-->