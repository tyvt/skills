- Do not start local frontend development servers, including `npm run dev`, Vite, webpack serve, or next dev.
- After changing frontend code, build first and produce `dist`.
- Use the local nginx UI for deployment: update an existing site root to the project `dist`, or add a new site when none exists.
- Use the nginx-deployed site for E2E and integration testing; do not connect to a dev server.
- Do not replace nginx UI with `serve`, `live-server`, `http-server`, or `python -m http.server`.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "user": "default",
  "topic": "frontend_deployment",
  "source_extraction_id": "95a68cbbd9cd4929882bb47936ead08a",
  "version": 1,
  "memory_type": "preferences"
}
-->