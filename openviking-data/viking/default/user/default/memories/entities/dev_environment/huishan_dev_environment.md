# Huishan Dev Environment（记录）
The Huishan Phase II G local and production environments serve the property-service frontend and its validation backend.

## Local Environment
- Local nginx site `惠山二期G.conf` listened on `http://localhost:8119` until 2026-11-24, then moved to 8120 with reload HTTP 200, a company dev gateway backend, and served `dist`; captcha samples were 2026-11-24 `4*5=20` and 2026-11-25 `9/9=1`; homepage showed "Huishan District" and "Todo Items".
- Port 8120 serves Huishan Phase 2G from `D:/repository/惠山二期G/dist`; port 8167 belongs to Suzhufang G (`suzhufang-g` / test), not Huishan Phase 2G.
- On 2026-12-09, `query_env.py huishan-g dev` returned "未找到 project='huishan-g' env='dev' 的环境记录" and the 35-row deploy board had no Huishan Phase II G entry; only Huishan C-end local 8095/dev 8096 and dev gateway `http://unlimited.c.h5.shimin.mobile.v2.product.huishan.wuxi.dev.zhi.com` remained, so the previously recorded dev 8120 slot was invalid.
- The old `惠山二期G.conf` was still in nginx sites-enabled; `D:/repository/惠山二期G/dist` had been rebuilt/refreshed; `D:\repository\惠山二期G\zhi2-web-admin\dist` did not exist.

## Production Environment
- Production `http://www.hsqhoafunds.cn:5777/` returned HTTP 200; HTTPS on 5777 failed with an SSL protocol error, so only HTTP was usable.
- Login used admin plus a graphic captcha; OCR reading "0" was unreliable, so the image should be viewed directly.

<!-- MEMORY_FIELDS
{
  "category": "dev_environment",
  "name": "huishan_dev_environment",
  "source_extraction_id": "748827b492384189b6c34f2f0a091299",
  "version": 1,
  "memory_type": "entities"
}
-->