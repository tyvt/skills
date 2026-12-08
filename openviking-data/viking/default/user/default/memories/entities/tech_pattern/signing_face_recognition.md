# Signing Face Recognition Regression
The 2026-12-03 zhi2-mobile-shimin signing form issue involved a submit click with no response or error.

## Symptom
- The form `src/pages_ownerV2/elect/form.vue` had a submit click with no response or error and a gray button.
- The chain was `StepSign.next → SignBoard.submit() → emit('next') → afterSign → faceRecognize → ls.checkIdentity` using the Lingxi face SDK.
- Upload returned 200, and the suspected cause was a missing face-recognition callback causing silent failure.

## Regression
- Commit `7e43e3c` changed `afterSign` from "Su Housing directly submit()" to "always faceRecognize()" while Su Housing was a 3-step flow without a face step and `isSuZhuFang` was hardcoded `true`.
- Screenshots showed the submit button and SDK/config being confirmed, and the fix was not committed.


<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "signing_face_recognition",
  "source_extraction_id": "6f7d4624afe74dd9a4572d8e6e54c2f4",
  "version": 1,
  "memory_type": "entities"
}
-->