- Does not start local frontend development servers such as npm run dev, Vite, webpack serve, or next dev.
- Builds the project first and produces a dist directory before any deployment.
- Deploys through the local nginx UI, updating an existing site's root to dist or creating a new site when none exists.
- Runs E2E and integration checks against the nginx-deployed site rather than a development server.
- Avoids serve, live-server, http-server, and python -m http.server as substitutes for the nginx UI.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "user": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "topic": "frontend_deployment",
  "source_extraction_id": "851547e8198d441f9730dc7b8adb1232",
  "version": 1,
  "memory_type": "preferences"
}
-->