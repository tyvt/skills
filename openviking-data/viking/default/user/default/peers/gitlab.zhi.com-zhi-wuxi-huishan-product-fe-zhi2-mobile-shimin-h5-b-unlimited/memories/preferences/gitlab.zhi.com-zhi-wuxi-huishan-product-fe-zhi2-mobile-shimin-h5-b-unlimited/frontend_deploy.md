- Does not start local frontend development servers such as `npm run dev`, Vite, webpack serve, or `next dev`.
- Builds first and produces `dist` after code changes.
- Deploys through the local nginx UI: update an existing site root to the project `dist`, or add a new site if none exists.
- Uses the nginx-deployed site for E2E and integration testing, not a dev server.
- Does not substitute `serve`, `live-server`, `http-server`, or `python -m http.server` for the nginx UI.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "user": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "topic": "frontend_deploy",
  "source_extraction_id": "6f7d4624afe74dd9a4572d8e6e54c2f4",
  "version": 1,
  "memory_type": "preferences"
}
-->