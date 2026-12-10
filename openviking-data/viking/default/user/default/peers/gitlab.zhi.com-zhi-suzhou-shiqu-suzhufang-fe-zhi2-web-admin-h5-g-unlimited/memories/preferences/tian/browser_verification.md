# 摘要
- For Suzhou housing dev browser verification, uses the dev gateway on port 8166 and deployment project key suzhufang-g rather than the Chinese display name.
- In PowerShell agent-browser commands, quotes @eN refs because unquoted refs are treated as splatting.
- For the login page, strips whitespace from button text before matching because the login button label contains an internal space.
- Triggers covered login buttons with JS eval().click() and waits 1-2 seconds for dialog fade-out before clicking close.
- For arithmetic captcha refill, selects the captcha input and sets its value with the JS native setter plus an input event.
- Uses captcha-recognizer/scripts/solve-captcha.mjs or vision for captcha solving rather than trusting the first screenshot.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "tian",
  "topic": "browser_verification",
  "source_extraction_id": "45df54fe1aac4f7b84112f40d9e1638c",
  "version": 1,
  "memory_type": "preferences"
}
-->