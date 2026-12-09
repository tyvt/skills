# Suzhou Housing C Local nginx Deployment
The Suzhou Housing C (zhi2-mobile-shimin) local H5 is served by nginx on port 8185, and nginx must be started with D:/nginx as its prefix so the config loads correctly.

## Deployment Registry
- The deployment board's full state uses project key `suzhufang-c` for 苏住房C: local port 8185 at `http://localhost:8185/`, test port 8187 at `http://localhost:8187/`.
- 苏住房G is registered as `suzhufang-g`: local port 8165 at `http://localhost:8165/`, test port 8167 at `http://localhost:8167/`.
- `query_env.py` reported "未找到 project='苏住房C' env='local' 的环境记录" and likewise failed for aliases `suzhu` and `suzhufang-c` although the sqlite full state contains those records; the assistant tentatively explained the script matches by display_name rather than project_key.

## nginx Configuration
- Local site config is `D:/nginx/conf/env-sites/苏住房C端-local.conf`, headed by `project=苏住房C端 env=local port=8185 gateway=http://127.0.0.1:8080`.
- It contains `listen 8185` and `root "D:/repository/苏住房C/zhi2-mobile-shimin/dist"`.
- On 2026-12-09 port 8185 returned HTTP 000 (nginx not running), while the dist directory `D:/repository/苏住房C/dist` was timestamped 2026-12-09 09:18:29 +0800.

## Startup
- The nginx executable exists at `D:/nginx/nginx.exe`.
- Running the config test from `D:\repository\苏住房C` failed because nginx could not open `logs/error.log` and `D:\repository\苏住房C\conf\nginx.conf`; run with `-p D:/nginx` from the nginx directory instead.
- With that prefix, `D:/nginx/conf/nginx.conf` syntax test succeeded.
- Foreground start blocked; after 120000ms it was moved to background job `bash-4c7b051874904c2c` ("用正确prefix启动nginx并测端口").


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited",
  "category": "deployment_environment",
  "name": "suzhufang_c_env",
  "source_extraction_id": "e9547812562a49e09c24cda95eeed3e5",
  "version": 1,
  "memory_type": "entities"
}
-->