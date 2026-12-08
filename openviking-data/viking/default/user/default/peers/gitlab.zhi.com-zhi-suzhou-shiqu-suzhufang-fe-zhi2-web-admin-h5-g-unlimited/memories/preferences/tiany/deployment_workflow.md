- Builds frontend changes into `dist` before deploying; does not start local dev servers (`npm run dev`, Vite, webpack serve, `next dev`).
- Deploys through the local nginx UI: updates an existing site's root to the project `dist`, or adds a new site when none exists.
- Uses the nginx-deployed site for E2E and integration testing, never a dev server.
- Does not substitute `serve`, `live-server`, `http-server`, or `python -m http.server` for the nginx UI.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "tiany",
  "topic": "deployment_workflow",
  "source_extraction_id": "56b476afd81847f5bfbcc4e007039af5",
  "version": 1,
  "memory_type": "preferences"
}
-->