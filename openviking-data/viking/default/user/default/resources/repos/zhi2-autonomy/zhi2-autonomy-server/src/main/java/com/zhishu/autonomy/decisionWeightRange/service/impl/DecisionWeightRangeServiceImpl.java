package com.zhishu.autonomy.decisionWeightRange.service.impl;

import com.zhishu.autonomy.decisionPlayer.domain.DecisionPlayer;
import com.zhishu.autonomy.decisionPlayer.mapper.DecisionPlayerMapper;
import com.zhishu.autonomy.decisionRange.domain.DecisionRange;
import com.zhishu.autonomy.decisionRange.mapper.DecisionRangeMapper;
import com.zhishu.autonomy.decisionWeightRange.domain.DecisionWeightRange;
import com.zhishu.autonomy.decisionWeightRange.mapper.DecisionWeightRangeMapper;
import com.zhishu.autonomy.decisionWeightRange.service.DecisionWeightRangeService;
import com.zhishu.be.core.utils.SqlSessionUtil;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.security.utils.SecurityUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 决策权数范围Service业务层处理
 *
 * @author zhishu
 * @date 2022-06-28
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DecisionWeightRangeServiceImpl implements DecisionWeightRangeService {

    private static final Logger log = LoggerFactory.getLogger(DecisionWeightRangeService.class);

    @Resource
    private DecisionRangeMapper decisionRangeMapper;

    @Resource
    private DecisionPlayerMapper decisionPlayerMapper;

    @Resource
    private DecisionWeightRangeMapper decisionWeightRangeMapper;

    @Autowired
    private SqlSessionUtil sqlSessionUtil;
    /**
     * 查询决策权数范围
     *
     * @param decisionWeightId 决策权数范围主键
     * @return 决策权数范围
     */
    @Override
    public DecisionWeightRange getByDecisionWeightId(Long decisionWeightId) {
        return decisionWeightRangeMapper.selectTMfDecisionWeightRangeByDecisionWeight(decisionWeightId);
    }

    /**
     * 查询决策权数范围列表
     *
     * @param decisionWeightRange 决策权数范围
     * @return 决策权数范围
     */
    @Override
    public List<DecisionWeightRange> list(DecisionWeightRange decisionWeightRange) {
        decisionWeightRange.setTheState(DataConstants.TheState.VALID);
        return decisionWeightRangeMapper.selectTMfDecisionWeightRangeList(decisionWeightRange);
    }

    /**
     * 新增决策权数范围
     *
     * @param decisionWeightRange 决策权数范围
     * @return 结果
     */
    @Override
    public int add(DecisionWeightRange decisionWeightRange) {
        decisionWeightRange.setTheState(DataConstants.TheState.VALID);
        decisionWeightRange.setCreateUser(SecurityUtils.getUsername());
        decisionWeightRange.setCreateTime(DateUtils.getNowDate());
        return decisionWeightRangeMapper.insertTMfDecisionWeightRange(decisionWeightRange);
    }

    /**
     * 修改决策权数范围
     *
     * @param decisionWeightRange 决策权数范围
     * @return 结果
     */
    @Override
    public int update(DecisionWeightRange decisionWeightRange) {
        decisionWeightRange.setUpdateUser(SecurityUtils.getUsername());
        decisionWeightRange.setUpdateTime(DateUtils.getNowDate());
        return decisionWeightRangeMapper.updateTMfDecisionWeightRange(decisionWeightRange);
    }

    /**
     * 批量删除决策权数范围
     *
     * @param decisionWeightIds 需要删除的决策权数范围主键
     * @return 结果
     */
    @Override
    public int deleteByDecisionWeightIds(Long[] decisionWeightIds) {
        return decisionWeightRangeMapper.deleteTMfDecisionWeightRangeByDecisionWeights(decisionWeightIds);
    }

    /**
     * 删除决策权数范围信息
     *
     * @param decisionWeightId 决策权数范围主键
     * @return 结果
     */
    @Override
    public int deleteByDecisionWeightId(Long decisionWeightId) {
        return decisionWeightRangeMapper.deleteTMfDecisionWeightRangeByDecisionWeight(decisionWeightId);
    }



    /**
     * 维护好的户室范围中计算出决策范围权数（前提是决策参与人维护好）
     *
     * @param oldList
     * @return
     */
    public static List<DecisionWeightRange> getNewList(List<DecisionRange> oldList) {
        HashMap<String, DecisionWeightRange> tempMap = new HashMap<>();

        // 去掉重复的key
        DecisionWeightRange newPerson = null;
        for (DecisionRange person : oldList) {
            newPerson = new DecisionWeightRange();
            String name = person.getPjIdNumber();

            if (StringUtils.isEmpty(name)) {
                continue;
            }

            newPerson.setDecisionId(person.getDecisionId());
            // containsKey(Object key)该方法判断Map集合中是否包含指定的键名，如果包含返回true，不包含返回false
            // containsValue(Object
            // value)该方法判断Map集合中是否包含指定的键值，如果包含返回true，不包含返回false
            if (tempMap.containsKey(name)) {
                // 合并相同key的value
                newPerson.setDecisionRangeIds(
                        tempMap.get(name).getDecisionRangeIds() + "," + person.getDecisionRangeId());
                newPerson.setDecisionPlayerNames(person.getObligee());
                // HashMap不允许key重复，当有key重复时，前面key对应的value值会被覆盖
                tempMap.put(name, newPerson);
            } else {
                newPerson.setDecisionRangeIds(person.getDecisionRangeId().toString());
                newPerson.setDecisionPlayerNames(person.getObligee());
                tempMap.put(name, newPerson);
            }
        }
        List<DecisionWeightRange> newList = new ArrayList<>();
        Iterator iter = tempMap.entrySet().iterator();
        while (iter.hasNext()) {
            Map.Entry entry = (Map.Entry) iter.next();
            DecisionWeightRange newPersonc = (DecisionWeightRange) entry.getValue();
            newPersonc.setTheState(DataConstants.TheState.VALID);
            newPersonc.setCreateTime(DateUtils.getNowDate());
            //            newPerson.setCreateUser(SecurityUtils.getUsername());
            newList.add(newPersonc);
        }

        tempMap = null;
        return newList;
    }

    /**
     * 初始化权数范围
     */
    @Override
    public void initialize(Long decisionId) throws Exception {
        long startTime = System.currentTimeMillis();
        //查询表决户室范围
        DecisionRange tMfDecisionRange = new DecisionRange();
        tMfDecisionRange.setDecisionId(decisionId);
        tMfDecisionRange.setTheState(DataConstants.TheState.VALID);
        long firstSearchEnd = System.currentTimeMillis();
        log.info("初始化权数范围,firstSearchCost:{}", firstSearchEnd - startTime);

        List<DecisionRange> decisionRangeList = decisionRangeMapper.selectDecRangeRoomIdList(tMfDecisionRange);
        long secSearchEnd = System.currentTimeMillis();
        log.info("初始化权数范围,firstSearchCost:{}", secSearchEnd - firstSearchEnd);
        if (decisionRangeList != null && decisionRangeList.size() > 0) {
            // 获取证件号拼接
            List<DecisionRange> decisionRangesNumList = decisionRangeMapper
                    .queryPjIdNumberByDecisId(decisionId);

            Map<Long, List<DecisionRange>> decisionRangesNumMap = decisionRangesNumList.stream()
                    .filter(e -> e.getDecisionRangeId() != null && e.getPjIdNumber() != null)
                    .collect(Collectors.groupingBy(DecisionRange::getDecisionRangeId));

            decisionRangesNumList.clear();
            for (Map.Entry<Long, List<DecisionRange>> longListEntry : decisionRangesNumMap.entrySet()) {
                DecisionRange decisionRange = new DecisionRange();
                decisionRange.setDecisionRangeId(longListEntry.getKey());
                decisionRange.setPjIdNumber(longListEntry.getValue().stream().map(DecisionRange::getPjIdNumber).collect(Collectors.joining(",")));
                decisionRangesNumList.add(decisionRange);
            }




            if (decisionRangesNumList != null && decisionRangesNumList.size() > 0) {
                Map<Long, String> pjIdNumberMap = decisionRangesNumList.stream()
                        .filter(e -> e.getDecisionRangeId() != null && e.getPjIdNumber() != null)
                        .collect(Collectors.toMap(e -> e.getDecisionRangeId(), e -> e.getPjIdNumber(), (e1, e2) -> e1));
                for (DecisionRange mfDecisionRange : decisionRangeList) {
                    Long decisionRangeId = mfDecisionRange.getDecisionRangeId();
                    if (decisionRangeId != null && pjIdNumberMap != null
                            && pjIdNumberMap.get(decisionRangeId) != null) {
                        mfDecisionRange.setPjIdNumber(pjIdNumberMap.get(decisionRangeId));
                    }
                }
                pjIdNumberMap = null;
                decisionRangesNumList = null;
            }

            List<DecisionWeightRange> newList = getNewList(decisionRangeList); //得到新的权数list
            long getNewListTime = System.currentTimeMillis();
            log.info("初始化权数范围,getNewListCost:{},listSize:{}", getNewListTime - secSearchEnd, newList.size());
            if (newList != null && newList.size() > 0) {
                try {
                    sqlSessionUtil
                            .batchSave(newList, DecisionWeightRangeMapper.class.getName(), "batchInsertObject");
                } catch (Exception e) {
                    log.error("异常：", e);
                    throw new ServiceException("异常：" + e);
                    //                    e.printStackTrace();
                }
                long batchInsertWRange = System.currentTimeMillis();
                log.info("初始化权数范围,batchInsertWRangeCost:{}", batchInsertWRange - getNewListTime);
                DecisionWeightRange decisionWeightRange = new DecisionWeightRange();
                decisionWeightRange.setTheState(DataConstants.TheState.VALID);
                decisionWeightRange.setDecisionId(decisionId);
                //                List<DecisionWeightRange> decisionWeightRanges = decisionWeightRangeMapper
                //                        .list(decisionWeightRange);
                List<DecisionWeightRange> decisionWeightRanges = decisionWeightRangeMapper
                        .queryWeightRangByDecisId(decisionWeightRange);

                Map<Long, String> playerNameMap = new HashMap<>();
                DecisionPlayer decisionPlayer = new DecisionPlayer();
                decisionPlayer.setDecisionId((Long.valueOf(decisionId)));
                decisionPlayer.setTheState(DataConstants.TheState.VALID);
                List<DecisionPlayer> decisionPlayers = decisionPlayerMapper
                        .selectDecisionPlayerByDecisIdList(decisionPlayer);
                if (decisionPlayers != null && decisionPlayers.size() > 0) {
                    Map<Long, List<DecisionPlayer>> collect = decisionPlayers.stream()
                            .filter(e -> e.getDecisionRangeId() != null && e.getDecisionPlayerName() != null)
                            .collect(Collectors.groupingBy(e -> e.getDecisionRangeId()));
                    if (collect != null && !collect.isEmpty()) {
                        for (Map.Entry<Long, List<DecisionPlayer>> longListEntry : collect.entrySet()) {
                            Long key = longListEntry.getKey();
                            List<DecisionPlayer> values = longListEntry.getValue();
                            if (values == null || values.size() == 0) {
                                continue;
                            }
                            playerNameMap.put(key, StringUtils.join(values, ","));
                        }
                    }

                    collect = null;
                }
                decisionPlayers = null;

                DecisionRange decisionRange = null;
                List<DecisionRange> decisionRanges = new ArrayList<>();
                Iterator<DecisionWeightRange> iterator = decisionWeightRanges.iterator();
                while (iterator.hasNext()) {
                    DecisionWeightRange tMfDecisionWeightRange = iterator.next();

                    String decisionRangeIds = tMfDecisionWeightRange.getDecisionRangeIds();
                    if (decisionRangeIds != null) {
                        List<String> decisionRangeIdList = Arrays.stream(decisionRangeIds.split(","))
                                .collect(Collectors.toList());

                        for (String decisionRangeId : decisionRangeIdList) {
                            String collect = "";
                            if (playerNameMap != null && playerNameMap.get(decisionRangeId) != null) {
                                collect = playerNameMap.get(decisionRangeId);
                            }

                            //                            List<DecisionPlayer> collect1 = decisionPlayers.stream()
                            //                                    .filter(e -> e.getDecisionRangeId().equals(decisionRangeId))
                            //                                    .collect(Collectors.toList());
                            //
                            //                            String collect = collect1.stream().map(DecisionPlayer::getDecisionPlayerName)
                            //                                    .collect(Collectors.joining(","));
                            decisionRange = new DecisionRange();
                            decisionRange.setObligee(collect);
                            decisionRange.setDecisionRangeId(Long.valueOf(decisionRangeId));
                            decisionRange.setDecisionWeightId(tMfDecisionWeightRange.getDecisionWeightId());
                            //                            decisionRange.setVoteState("2");
                            decisionRanges.add(decisionRange);
                        }

                        decisionRangeIds = null;
                    }

                    iterator.remove();
                }

                try {
                    sqlSessionUtil.batchUpdate(decisionRanges, DecisionRangeMapper.class.getName(),
                            "batchUpdateObject");
                } catch (Exception e) {
                    log.error("异常：", e);
                    throw new ServiceException("异常：" + e);
                }

                decisionRanges = null;
                log.info("初始化权数范围,batchUpdateRangeCost:{}", System.currentTimeMillis() - batchInsertWRange);
            }
        }
    }
}
