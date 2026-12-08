# zhi2-mobile-shimin-h5-b-unlimited
The zhi2-mobile-shimin-h5-b-unlimited repository is the Huishan product B-end property handheld H5 project at `D:\repository\物业手持B端`, served locally on port 8182.

## Repository And Environment
- GitLab remote is `gitlab.zhi.com/zhi/wuxi/huishan/product/fe/zhi2-mobile-shimin-h5-b-unlimited.git`; pushing `main-suzhufang` produced a redirect to that path, and the working branch was `main-suzhufang`.
- The local app homepage route was `#/pages/home/index` at `http://localhost:8182/`; deploy-env maps project `wuye-handheld`（物业手持B端）to local port 8180 (`http://localhost:8180`) and test port 8182 (`http://localhost:8182`) with `login_user` 601117997; `shouchi-b` is not a valid project key.

## Base Configuration
- `src/env/mp.js` sets `H5_BASE` to `http://unlimited.c.h5.query.mobile.v2.suzhufang.shiqu.suzhou.test.zhishusz.com`; its comment says workbench business entries jump to the sibling flood-control H5 `/pages/*` route and append `from=handheld` for H5-side filter/button trimming.
- `src/api/index.js` sets H5 `BASE` with `resolveAssetUrl(import.meta.env.VITE_APP_API_BASE_URL)`; MP-WEIXIN imports `BASE_URL` from `@/env/mp.js` and sets `BASE` to `${BASE_URL}/api/v2.0`; develop active `BASE_URL`/`IMAGE_BASE` were `http://unlimited.g.h5.admin.web.v2.product.unlimited.unlimited.dev.zhi.com`, and trial active values were `https://www.ylzhwy.com:19002`.

<!-- MEMORY_FIELDS
{
  "category": "code_repository",
  "name": "zhi2_mobile_shimin_h5_b_unlimited",
  "source_extraction_id": "7f476dadfb494d329dedc6613a546cdb",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "version": 9,
  "memory_type": "entities"
}
-->