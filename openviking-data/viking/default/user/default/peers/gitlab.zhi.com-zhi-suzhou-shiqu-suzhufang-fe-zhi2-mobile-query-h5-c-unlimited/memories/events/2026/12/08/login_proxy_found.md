# Summary
On 2026-12-08, investigation for the Suzhou housing flood-control C-end H5 project found that the direct gateway domain returns frontend HTML with HTTP 405 for POST login requests, so E2E login cannot use it directly. The working route is the local nginx reverse proxy on 127.0.0.1:8150 and 127.0.0.1:8161, where /api/ forwards to unlimited.c.h5.query.mobile.v2.suzhufang.shiqu.suzhou.dev.zhi.com; the older 8095 proxy pointed to backend 9211, which was down. The captcha endpoint /api/v2.0/code returns a base64 JPEG image recognizable by captcha-recognizer, and the login endpoint is /api/v2.0/security/auth/login.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: 网关域名返回前端 HTML 兜底（POST 405），直接打不通 API。记忆里 E2E 用本地 nginx 反代 8095（`/api-auth/`→9211）走 API 登录。先探这些本地端口是否还在。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
port 8095: HTTP 200
port 9211: HTTP 000
DOWN
port 9610: HTTP 000
DOWN
port 8150: HTTP 200
=== nginx sites with api-auth proxy ===

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: 8095 活着但后端 9211 down。关键要看 8150 dev 站点的 nginx 配置里 API 反代路径——那才是正确登录入口。一次调用取证。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
=== 8150 nginx conf ===
# 苏住房防汛C端（uni-app H5）本地 nginx 部署
# 构建产物：D:/repository/苏住房防汛C端/dist（npm run test / uni build -m test --outDir ./dist）
# 由 nginx.conf 的 include conf.d/*.conf 自动加载，无需改动主配置。
#
# 端口说明：原用 8103 + default_server，与 sites-enabled/昆山物管.conf（昆山G，
# listen 8103 server_name localhost）抢占，且 default_server 会让所有其它 Host
# 的 8103 请求都落到本服务上，影响昆山项目。故改到空闲端口 8095 并去掉 default_server。
server {
    listen 8161;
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
    }

    location = /index.html {
        expires -1;
        add_header Cache-Control "no-cache, no-store, must-revalidate";
    }

    # 反向代理：/api/ 转发苏住房 dev 网关（含登录 /v2.0/code、/v2.0/security/auth/login）
    location /api/ {
        proxy_pass http://unlimited.c.h5.query.mobile.v2.suzhufang.shiqu.suzhou.dev.zhi.com;
        proxy_http_version 1.1;
        proxy_set_header Host unlimited.c.h5.query.mobile.v2.suzhufang.shiqu.suzhou.dev.zhi.com;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
    }

    # uni-app H5 使用 hash 路由，回退到 index.html 即可
    location / {
        try_files $uri $uri/ /index.html;
    }
}

=== 8095 root ===
<!doctype html><html><head><link rel="stylesheet" href="/assets/uni.9dc726f6.css"><meta charset="UTF-8"/><script>var coverSupport = 'CSS' in window && typeof CSS.supports === 'function' && (CSS.supports('top: env(a)') ||
      CSS.supports('top: constant(a)'))
    document.write(
      '<meta name="viewport" content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, mi
[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: 关键发现：正确 API 代理是 `/api/` → `unlimited.c.h5.query.mobile.v2.suzhufang.shiqu.suzhou.dev.zhi.com`（我之前打错域名）。登录路径 `/api/v2.0/security/auth/login`。一次调用测代理连通性+验证码格式。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
=== http://127.0.0.1:8150 /api/v2.0/code ===
{"msg":"操作成功","code":200,"data":"/9j/4AAQSkZJRgABAgAAAQABAAD/2wBDAAgGBgcGBQgHBwcJCQgKDBQNDAsLDBkSEw8UHRofHh0aHBwgJC4nICIsIxwcKDcpLDAxNDQ0Hyc5PTgyPC4zNDL/2wBDAQkJCQwLDBgNDRgyIRwhMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjL/wAARCAA8AKADASIAAhEBAxEB/8QAHwAAAQUBAQEBAQEAAAAAAAAAAAECAwQFBgcICQoL/8QAtRAAAgEDAwIEAwUFBAQAAAF9AQIDAAQRBRIhMUEGE1FhByJxFDKBkaEII0KxwRVS0fAkM2Jyggk
=== http://127.0.0.1:8161 /api/v2.0/code ===
{"msg":"操作成功","code":200,"data":"/9j/4AAQSkZJRgABAgAAAQABAAD/2wBDAAgGBgcGBQgHBwcJCQgKDBQNDAsLDBkSEw8UHRofHh0aHBwgJC4nICIsIxwcKDcpLDAxNDQ0Hyc5PTgyPC4zNDL/2wBDAQkJCQwLDBgNDRgyIRwhMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjL/wAARCAA8AKADASIAAhEBAxEB/8QAHwAAAQUBAQEBAQEAAAAAAAAAAAECAwQFBgcICQoL/8QAtRAAAgEDAwIEAwUFBAQAAAF9AQIDAAQRBRIhMUEGE1FhByJxFDKBkaEII0KxwRVS0fAkM2Jyggk

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: API 反代通了，验证码是 base64 图片。用 captcha-recognizer 识别，然后走登录。先取完整验证码存图并识别。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
uuid= fb4400d592484364a955942e86e94021 imgBytes= 3166 keys= msg,code,data,captchaOnOff,uuid

[exit code: 0]
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: 7

<!-- MEMORY_FIELDS
{
  "event_name": "login_proxy_found",
  "goal": "Locate working E2E login API",
  "summary": "On 2026-12-08, investigation for the Suzhou housing flood-control C-end H5 project found that the direct gateway domain returns frontend HTML with HTTP 405 for POST login requests, so E2E login cannot use it directly. The working route is the local nginx reverse proxy on 127.0.0.1:8150 and 127.0.0.1:8161, where /api/ forwards to unlimited.c.h5.query.mobile.v2.suzhufang.shiqu.suzhou.dev.zhi.com; the older 8095 proxy pointed to backend 9211, which was down. The captcha endpoint /api/v2.0/code returns a base64 JPEG image recognizable by captcha-recognizer, and the login endpoint is /api/v2.0/security/auth/login.",
  "ranges": "58-85",
  "source_extraction_id": "99271044a24448bdab7ed095c8ed4889",
  "version": 1,
  "memory_type": "events"
}
-->