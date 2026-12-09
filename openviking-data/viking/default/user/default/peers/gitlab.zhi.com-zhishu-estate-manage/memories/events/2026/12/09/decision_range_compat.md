# Summary
On 2026-12-09, the selfDecisionRangeIds method in APPDecisionServiceImpl.java (zhi2-autonomy-server) was changed to match the logged-in user's ID number against both plaintext and SM4 uppercase ciphertext. The new code builds idNumberCandidates from the plain ID number and encryptionService.encrypt(idNumber, EncryptionAlgorithm.SM4).toUpperCase(), queries decision players for each candidate and merges distinct non-null rangeIds, then falls back to decision responses using .in(idNumberCandidates) with null-filtering and de-duplication.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: The file D:\repository\estate-manage\zhi2-autonomy\zhi2-autonomy-server\src\main\java\com\zhishu\autonomy\app\service\impl\APPDecisionServiceImpl.java has been updated successfully.
...
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...EXIT=0
=== 改动文件行 ===
    private List<Long> selfDecisionRangeIds(Long decisionId) {
        try {
            CtUserLoginInfo ctUser = SecurityUtils.getCtUserLoginInfo();
            if (ctUser == null || StrUtil.isBlank(ctUser.getIdNumber())) {
                return new ArrayList<>();
            }
            // 证件号在库内可能以明文或 SM4 大写密文存储（encryption.enabled 切换导致），两种口径都参与匹配
            String idNumber = ctUser.getIdNumber();
            List<String> idNumberCandidates = new ArrayList<>();
            idNumberCandidates.add(idNumber);
            String encryptedIdNumber = encryptionService.encrypt(idNumber, EncryptionAlgorithm.SM4).toUpperCase();
            if (!idNumber.equals(encryptedIdNumber)) {
                idNumberCandidates.add(encryptedIdNumber);
            }
            List<Long> rangeIds = new ArrayList<>();
            for (String candidate : idNumberCandidates) {
                List<DecisionPlayer> players = decisionPlayerService
                        .listByIdNumberAndDecisionId(candidate, decisionId);
                if (!CollectionUtils.isEmpty(players)) {
                    rangeIds.addAll(players.stream().map(DecisionPlayer::getDecisionRangeId)
                            .filter(java.util.Objects::nonNull).collect(Collectors.toList()));
                }
            }
            if (!CollectionUtils.isEmpty(rangeIds)) {
                return rangeIds.stream().distinct().collect(Collectors.toList());
            }
            // t_decision_player 无记录时回退按投票记录反查决策范围ID，保留不信任前端 rangeId 的安全口径
            List<DecisionResponse> responses = decisionResponseMapper.selectList(
                    new LambdaQueryWrapper<DecisionResponse>()
                            .eq(DecisionResponse::getTheState, DataConstants.TheState.VALID)
                            .eq(DecisionResponse::getDecisionId, decisionId)
                            .in(DecisionResponse::getDecisionPlayerIdNumber, idNumberCandidates)
            );
            if (CollectionUtils.isEmpty(responses)) {
                return new ArrayList<>();
            }
            return responses.stream().map(DecisionResponse::getDecisionRangeId)
                    .filter(java.util.Objects::nonNull).distinct().collect(Collectors.toList());
        } catch (Exception e) {

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "decision_range_compat",
  "goal": "Implement ID number compatibility",
  "summary": "On 2026-12-09, the selfDecisionRangeIds method in APPDecisionServiceImpl.java (zhi2-autonomy-server) was changed to match the logged-in user's ID number against both plaintext and SM4 uppercase ciphertext. The new code builds idNumberCandidates from the plain ID number and encryptionService.encrypt(idNumber, EncryptionAlgorithm.SM4).toUpperCase(), queries decision players for each candidate and merges distinct non-null rangeIds, then falls back to decision responses using .in(idNumberCandidates) with null-filtering and de-duplication.",
  "ranges": "47,68-85",
  "source_extraction_id": "d1feebaea1c144249f4937f859f0beff",
  "version": 1,
  "memory_type": "events"
}
-->