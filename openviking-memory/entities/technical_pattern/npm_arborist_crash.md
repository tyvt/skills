# npm subdirectory install crash (arborist defect)
CI installs in a workspace subdirectory crashed because npm 10.8.1 bundled arborist 7.5.3 mishandles empty targets for `file:` dependencies.

## Root Cause
- CI (gitlab-runner 16.9.0, Linux shell executor) crashed when running `npm install` in a workspace subdirectory: `Cannot set properties of null (setting 'dev')`, exit 1.
- Running installation from the repository root succeeded with `added 888 packages`, exit 0.
- The bug is in npm 10.8.1's arborist 7.5.3 `calc-dep-flags.js:34`, which has no guard for `node.target`; a workspace member with a `file:` dependency makes `target` null, so assigning `dev` throws a TypeError.
- The trigger requires both conditions: a workspace member contains a `file:` dependency and `npm install` is run in the subdirectory.
- Arborist 8.0.0 fixed it with `if (node.target == null) return`, corresponding to npm >= 10.9.2.

## Solution
- Workaround: run installation from the repository root; the `install-dependencies` script was changed to run `npm install -f` at the root, and separate subdirectory installs are no longer used.
- Root fix: pin CI npm to >= 10.9.2 and schedule a change to the Node/npm version in `nodejs-build.sh`.
- Delivery must state that the workaround is not a root fix; the CI npm upgrade remains a separate todo, and a green build must not hide the version defect.
- Verification chain: BEFORE subdirectory `npm@10.8.1 install` always errored with exit 1; AFTER root `npm@10.8.1 install -f --ignore-scripts` succeeded with exit 0 and `added 888 packages`.

## Verification and Attribution
- `--ignore-scripts` only bypassed a local Windows sandbox EFTYPE that blocked downloaded executables; it was unrelated to CI Linux, and the core conclusion was that tree building no longer crashed.
- Root-cause verification: arborist 7.5.3 `calc-dep-flags.js:34` lacks a guard for `node.target.dev`; arborist 8.0.0 added `if (node.target == null) return`; trigger was `file:` dependency plus subdirectory `npm install`.
- Evidence source: session `d023d1a8` (baseline `4517ee2`) where the user posted gitlab-runner 16.9.0 CI logs (checkout `4f66fec7`, ref `develop/v2.6.1-jiangyin`, recursive submodule init of `zhi2-web-admin`, then build failure) and requested "first close the loop, then commit and push code."
- Involved file: `package.json`; project: Jiangyin Public Revenue (`zhi2-web-admin` submodule); source session: `d023d1a8-6f33-4a10-bf34-117c953af3f2`; code baseline: `4517ee2`.
- A 2026-11-26 audit was valid: Jiangyin Public Revenue `package.json` in the parent/child repos contained `install-dependencies - npm install -f`, confirming the workaround.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "npm_arborist_crash",
  "source_extraction_id": "b1cf2e9c22244fffa24714be5957cac9",
  "version": 2,
  "memory_type": "entities"
}
-->