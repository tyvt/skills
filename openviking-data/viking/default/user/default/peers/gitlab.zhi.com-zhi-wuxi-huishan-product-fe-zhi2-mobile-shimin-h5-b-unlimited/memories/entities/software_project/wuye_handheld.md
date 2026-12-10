# wuye-handheld property handheld app（记录）
Vue-based property management handheld application stored at D:/repository/物业手持B端.

## Identity
- Deployment registry display name: 物业手持B端.
- Deployment registry project key: wuye-handheld; deploy_env query_env.py expects project value 物业手持B端.
- Deployment registry aliases/tags: 物业手持端 and main-suzhufang.
- Source repository path: D:/repository/物业手持B端.
- Uses Vue with uni-app style components such as ZsUploader.

## Deployment
- Local environment: port 8180, frontend http://localhost:8180, backend gateway http://127.0.0.1:8080.
- Test environment: port 8182, frontend http://localhost:8182, backend gateway http://unlimited.c.h5.query.mobile.v2.suzhufang.shiqu.suzhou.test.zhishusz.com.
- Login user for both local and test environments: 601117997.
- Passwords are referenced through deploy_env privacy references and must be resolved at runtime through OpenViking/ov_privacy; query_env.py does not return plaintext passwords.
- Test environment API base path /api/v2.0 and region code 320513.

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "wuye_handheld",
  "source_extraction_id": "94f00ecd45e8403f833bb6681aa9a247",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->