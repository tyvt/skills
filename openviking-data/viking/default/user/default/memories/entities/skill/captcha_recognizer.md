# captcha-recognizer
DSH captcha-recognition skill (solve-captcha.mjs) used for handheld automated login, paired with owner-bound private-credential resolution for the password.

## Credentials and captcha
- Private credentials such as the password must be resolved with the full owner-bound URI; the shorthand form returns INVALID_ARGUMENT (confirmed 2026-12-01).
- Captcha images are captured with the proven selector+jpeg form; the captcha is an arithmetic expression (e.g. "1×7=?").

## Gateway and models
- Vision gateway was healthy; on 2026-12-01 the model list changed to auto/hy4flash-free, while the solver default auto/deepseek-v4.1-flash still exists.

## Known issues
- On 2026-12-01 solve-captcha.mjs silently exited (exit=0, no output), a regression from the hop16 success; suspected cause is the trailing CLI guard mismatching on Windows paths.
- The handoff document section 8 lists three troubleshooting paths: call the gateway directly via curl, call normalizeAnswer, or temporarily patch the guard.

<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "captcha_recognizer",
  "source_extraction_id": "d68d18a9ec90425687c514156dd5a013",
  "version": 1,
  "memory_type": "entities"
}
-->