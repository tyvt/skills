package com.zhishu.autonomy.common.task;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.zhishu.autonomy.api.decision.constant.DecisionState;
import com.zhishu.autonomy.api.decision.constant.DecisionType;
import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.decision.mapper.DecisionMapper;
import com.zhishu.autonomy.decision.service.DecisionService;
import com.zhishu.autonomy.decisionManage.domain.DecisionManage;
import com.zhishu.autonomy.decisionManage.mapper.DecisionManageMapper;
import com.zhishu.autonomy.decisionManage.service.DecisionManageService;
import com.zhishu.be.core.utils.SqlSessionUtil;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.flowable.api.constant.FlowableConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.concurrent.Executor;

@Slf4j
@Component
@EnableAsync
@EnableScheduling
@RefreshScope
public class Schedule {

    @Autowired
    private DecisionMapper decisionMapper;
    @Autowired
    private DecisionManageMapper decisionManageMapper;

    @Autowired
    private SqlSessionUtil sqlSessionUtil;

    @Autowired
    private DecisionService decisionService;

    @Autowired
    private DecisionManageService decisionManageService;

    @Bean("taskExecutor")
    public Executor taskExecutor() {
        ThreadPoolTaskExecutor taskExecutor = new ThreadPoolTaskExecutor();
        taskExecutor.setCorePoolSize(10);
        taskExecutor.setMaxPoolSize(10);
        taskExecutor.setQueueCapacity(10);
        taskExecutor.setKeepAliveSeconds(60);
        taskExecutor.setThreadNamePrefix("自定义-");
        taskExecutor.setAwaitTerminationSeconds(60);
        return taskExecutor;
    }

    /**
     * 表决定时开始
     */
    @Transactional(rollbackFor = Exception.class)
    @Async("taskExecutor")
    @Scheduled(cron = "${scheduled.decisionStart:0 0 0/1 * * ?}")
    public void decisionStartTask() {
        Decision tMfOwnerDecision = new Decision();
        tMfOwnerDecision.setTheState(DataConstants.TheState.VALID);
        Date nowDate = DateUtils.getNowDate();
        tMfOwnerDecision.setDecisionState(DecisionState.NOT_START);
        tMfOwnerDecision.setBizState(FlowableConstants.BizState.FINISHED);
        tMfOwnerDecision.setIgnoreDecisionType(DecisionType.MULTIPLE_ISSUES);
        List<Decision> tMfOwnerDecisions = decisionMapper.selectTMfOwnerDecisionList(tMfOwnerDecision);
        if (tMfOwnerDecisions != null && tMfOwnerDecisions.size() > 0) {
            for (Decision mfOwnerDecision : tMfOwnerDecisions) {
                if (nowDate.compareTo(mfOwnerDecision.getDecisionStartTime()) >= 0) {
                    decisionService.startDecision(mfOwnerDecision.getDecisionId());
                }
            }
        }
    }

    /**
     * 表决定时结束
     */
    @Transactional(rollbackFor = Exception.class)
    @Async("taskExecutor")
    @Scheduled(cron = "${scheduled.decisionEnd:0 0 1 * * ?}")
    public void decisionEndTask() {
        Decision query = new Decision();
        query.setTheState(DataConstants.TheState.VALID);
        query.setFiltrWord(DecisionState.IN_THE_ELECTION);
        query.setBizState(FlowableConstants.BizState.FINISHED);
        query.setIgnoreDecisionType(DecisionType.MULTIPLE_ISSUES);
        List<Decision> decisions = decisionMapper.selectTMfOwnerDecisionList(query);
        Date nowDate = new Date();
        if (decisions != null && decisions.size() > 0) {
            for (Decision decision : decisions) {
                Date decisionEndTime = decision.getDecisionEndTime();
                if (nowDate.compareTo(decisionEndTime) >= 0) {
                    decisionService.calculateTheResult(decision.getDecisionId());
                    decision.setDecisionState(DecisionState.ELECTION_END);
                }
            }
            try {
                sqlSessionUtil
                        .batchUpdate(decisions, DecisionMapper.class.getName(), "batchUpdateObject");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 表决定时开始
     */
    @Transactional(rollbackFor = Exception.class)
    @Async("taskExecutor")
    @Scheduled(cron = "${scheduled.decisionStart:0 0 0/1 * * ?}")
    public void decisionManageStartTask() {
        log.info("多议题表决定时开始 >>>>>>>>>>>>>>");
        DecisionManage query = new DecisionManage();
        query.setTheState(DataConstants.TheState.VALID);
        query.setDecisionState(DecisionState.NOT_START);
        query.setBizState(FlowableConstants.BizState.FINISHED);
        query.setDecisionType(DecisionType.MULTIPLE_ISSUES);
        List<DecisionManage> tMfOwnerDecisionManageList = decisionManageMapper.selectDecisionManageList(query);
        if (CollUtil.isEmpty(tMfOwnerDecisionManageList)) {
            return;
        }
        Date now = DateUtils.getNowDate();
        for (DecisionManage decisionManage : tMfOwnerDecisionManageList) {
            log.info("多议题表决id:" + decisionManage.getDecisionManageId());
            if (FlowableConstants.BizState.FINISHED.equals(decisionManage.getBizState())
                    && ObjectUtil.isNotNull(decisionManage.getDecisionStartTime())
                    && decisionManage.getDecisionStartTime().before(now)) {
                try {
                    log.info("开始执行:" + decisionManage.getDecisionManageId());
                    decisionManageService.inAdvanceStart(decisionManage);
                } catch (Exception ex) {
                    log.debug("表决启动异常，记录相关信息: {}", ex.getMessage());
                }
            }
        }
        log.info("表决定时开始 <<<<<<<<<<<<<<<<<<<");
    }

    /**
     * 表决定时结束
     */
    @Transactional(rollbackFor = Exception.class)
    @Async("taskExecutor")
    @Scheduled(cron = "${scheduled.decisionEnd:0 0 1 * * ?}")
    public void decisionManageEndTask() {
        DecisionManage query = new DecisionManage();
        query.setTheState(DataConstants.TheState.VALID);
        query.setDecisionState(DecisionState.IN_THE_ELECTION);
        query.setBizState(FlowableConstants.BizState.FINISHED);
        query.setDecisionType(DecisionType.MULTIPLE_ISSUES);
        List<DecisionManage> tMfOwnerDecisionManageList = decisionManageMapper.selectDecisionManageList(query);
        if (CollUtil.isEmpty(tMfOwnerDecisionManageList)) {
            return;
        }
        Date now = new Date();
        for (DecisionManage tMfOwnerDecisionManage : tMfOwnerDecisionManageList) {
            Date decisionEndDate = tMfOwnerDecisionManage.getDecisionEndTime();
            if (ObjectUtil.isNull(decisionEndDate)) {
                continue;
            }
            if (now.before(decisionEndDate)) {
                continue;
            }
            try {
                decisionManageService.calculateTheResult(tMfOwnerDecisionManage.getDecisionManageId());
            } catch (Exception ex) {
                log.debug("表决结果计算异常，记录相关信息: {}", ex.getMessage());
            }
        }
    }

}
