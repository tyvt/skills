package com.zhishu.autonomy.decisionOption.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.zhishu.autonomy.api.decision.constant.DecisionType;
import com.zhishu.autonomy.common.constant.FileBusType;
import com.zhishu.autonomy.common.constant.TheState;
import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.decision.mapper.DecisionMapper;
import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.autonomy.decisionOption.mapper.DecisionOptionMapper;
import com.zhishu.autonomy.decisionOption.service.DecisionOptionService;
import com.zhishu.autonomy.decisionOptionGroup.mapper.DecisionOptionGroupMapper;
import com.zhishu.autonomy.decisionSortWeight.domain.DecisionSortWeight;
import com.zhishu.autonomy.decisionSortWeight.service.DecisionSortWeightService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.file.api.attachment.RemoteAttachmentService;
import com.zhishu.file.api.attachment.constant.AttachmentBusCode;
import com.zhishu.file.api.attachment.domain.AttachmentRequestVo;
import com.zhishu.file.api.attachment.domain.AttachmentVo;
import com.zhishu.flowable.api.constant.FlowableConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 表决项Service业务层处理
 *
 * @author zhishu
 * @date 2022-06-23
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DecisionOptionServiceImpl implements DecisionOptionService {

    @Resource
    private DecisionOptionMapper decisionOptionMapper;

    @Resource
    private DecisionOptionGroupMapper decisionOptionGroupMapper;

    @Resource
    private RemoteAttachmentService remoteAttachmentService;

    @Resource
    private DecisionMapper decisionMapper;

    @Autowired
    private DecisionSortWeightService decisionSortWeightService;


    /**
     * 查询表决项
     *
     * @param decisionOptionId 表决项主键
     * @return 表决项
     */
    @Override
    public DecisionOption getByDecisionOptionId(Long decisionOptionId) {
        DecisionOption decisionOption = decisionOptionMapper.selectTMfOptionByOptionId(decisionOptionId);
        AttachmentRequestVo attachmentRequestVo = new AttachmentRequestVo();
        attachmentRequestVo.setBusId(String.valueOf(decisionOptionId));
        attachmentRequestVo.setBusCode(AttachmentBusCode.OPTION);
        List<AttachmentVo> ownerFiles = remoteAttachmentService.list(attachmentRequestVo).getCheckedData();
        decisionOption.setOwnerFileList(ownerFiles);
        return decisionOption;
    }

    /**
     * 查询表决项列表
     *
     * @param decisionOption 表决项
     * @return 表决项
     */
    @Override
    public List<DecisionOption> list(DecisionOption decisionOption) {
        decisionOption.setTheState(DataConstants.TheState.VALID);
        List<DecisionOption> decisionOptions = decisionOptionMapper.selectTMfOptionList(decisionOption);
        if (decisionOptions == null || decisionOptions.size() == 0) {
            return new ArrayList<>();
        }
        AttachmentRequestVo attachmentRequestVo = new AttachmentRequestVo();
        attachmentRequestVo.setBusCode(AttachmentBusCode.OPTION);
        for (DecisionOption tmfOp : decisionOptions) {
            attachmentRequestVo.setBusId(String.valueOf(tmfOp.getDecisionOptionId()));
            tmfOp.setOwnerFileList(remoteAttachmentService.list(attachmentRequestVo).getCheckedData());
        }
        return decisionOptions;
    }

    /**
     * 新增表决项
     *
     * @param decisionOption 表决项
     * @return 结果
     */
    @Override
    public int add(DecisionOption decisionOption) {
        Long decisionId = decisionOption.getDecisionId();

        int count = decisionOptionMapper.countByName(decisionId, decisionOption.getDecisionOptionName(), null);
        if (count > 0) {
            throw new ServiceException("选项名称已存在");
        }
        optionCheck(decisionOption);
        decisionOption.setBizState(FlowableConstants.BizState.READ_COMMITTED);
        decisionOption.setTheState(DataConstants.TheState.VALID);
        decisionOption.setCreateUser(SecurityUtils.getUsername());
        decisionOption.setCreateTime(DateUtils.getNowDate());

        int i = decisionOptionMapper.insertTMfOption(decisionOption);
        List<AttachmentVo> ownerFiles = decisionOption.getOwnerFileList();
        if (ownerFiles != null) {
            for (AttachmentVo ownerFile : ownerFiles) {
                ownerFile.setBusId(String.valueOf(decisionOption.getDecisionOptionId()));
                ownerFile.setBusCode(FileBusType.OPTION);
                ownerFile.setCreateUser(SecurityUtils.getUsername());
                ownerFile.setCreateTime(DateUtils.getNowDate());
                remoteAttachmentService.add(ownerFile);
            }
        }
        updateOptionNum(decisionId);
        insertSortWeight(decisionOption);
        return i;
    }

    private void insertSortWeight(DecisionOption tMfOption) {
        Long decisionId = tMfOption.getDecisionId();
        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        if (!DecisionType.SORT.equals(decision.getDecisionType())) {
            return;
        }
        // 排序表决，新增选项时，新增权重
        Integer count = decisionOptionMapper.selectCountByDecisionId(decisionId);
        DecisionSortWeight tMfSortWeight = new DecisionSortWeight();
        tMfSortWeight.setDecisionId(decisionId);
        tMfSortWeight.setSort(count);
        tMfSortWeight.setScore(count);
        decisionSortWeightService.add(tMfSortWeight);
    }

    private void updateOptionNum(Long decisionId) {
        Integer count1 = decisionOptionMapper.selectCountByDecisionId(decisionId);
        Decision decision = new Decision();
        decision.setDecisionId(decisionId);
        decision.setOptionNum(count1);
        decisionMapper.updateTMfOwnerDecision(decision);
    }


    /**
     * 新增表决项(处理附件上传问题)
     *
     * @param decisionOption 表决项
     * @return 结果
     */
    @Override
    public int insertByFile(DecisionOption decisionOption) {
        decisionOption.setBizState(FlowableConstants.BizState.READ_COMMITTED);
        decisionOption.setTheState(TheState.CACHE);
        decisionOption.setCreateUser(SecurityUtils.getUsername());
        decisionOption.setCreateTime(DateUtils.getNowDate());
        return decisionOptionMapper.insertTMfOption(decisionOption);
    }

    /**
     * 修改表决项
     *
     * @param decisionOption 表决项
     * @return 结果
     */
    @Override
    public int update(DecisionOption decisionOption) {
        int count = decisionOptionMapper.countByName(decisionOption.getDecisionId(), decisionOption.getDecisionOptionName(), decisionOption.getDecisionOptionId());
        if (count > 0) {
            throw new ServiceException("选项名称已存在");
        }
        optionCheck(decisionOption);
        decisionOption.setTheState(DataConstants.TheState.VALID);
        decisionOption.setUpdateUser(SecurityUtils.getUsername());
        decisionOption.setUpdateTime(DateUtils.getNowDate());
        int i = decisionOptionMapper.updateTMfOption(decisionOption);

        List<AttachmentVo> ownerFiles2 = remoteAttachmentService.list(AttachmentRequestVo.builder()
                .busId(String.valueOf(decisionOption.getDecisionOptionId()))
                .busCode(AttachmentBusCode.OPTION)
                .build()).getCheckedData();
        if (ownerFiles2 != null && ownerFiles2.size() > 0) {
            ownerFiles2.forEach(item -> remoteAttachmentService.deleteById(item.getAttachmentId()));
        }
        //附件处理
        List<AttachmentVo> attachmentVos = decisionOption.getOwnerFileList();
        if (attachmentVos != null) {
            for (AttachmentVo attachmentVo : attachmentVos) {
                attachmentVo.setBusId(String.valueOf(decisionOption.getDecisionOptionId()));
                attachmentVo.setBusCode(AttachmentBusCode.OPTION);
                attachmentVo.setCreateUser(SecurityUtils.getUsername());
                attachmentVo.setCreateTime(DateUtils.getNowDate());
                attachmentVo.setAttachmentId(null);
                remoteAttachmentService.add(attachmentVo);
            }
        }
        return i;
    }

    /**
     * 批量删除表决项
     *
     * @param optionIds 需要删除的表决项主键
     * @return 结果
     */
    @Override
    public int deleteByDecisionOptionIds(Long[] optionIds) {
        DecisionOption param = new DecisionOption();
        param.setOptionIds(Arrays.asList(optionIds));
        List<DecisionOption> decisionOptions = decisionOptionMapper.selectTMfOptionList(param);
        if (CollUtil.isEmpty(decisionOptions)) {
            throw new ServiceException("单据不存在");
        }
        int i = decisionOptionMapper.deleteTMfOptionByOptionIds(optionIds);
        decisionOptions.stream().map(DecisionOption::getDecisionId).forEach(this::updateOptionNum);
        deleteSortWeight(decisionOptions);
        return i;
    }

    private void deleteSortWeight(List<DecisionOption> decisionOptions) {
        Map<Long, Long> optionSizeMap = decisionOptions.stream().collect(Collectors.groupingBy(DecisionOption::getDecisionId, Collectors.counting()));
        List<Long> decisionIds = decisionOptions.stream()
                .map(DecisionOption::getDecisionId)
                .distinct()
                .filter(i -> {
                    Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(i);
                    return DecisionType.SORT.equals(decision.getDecisionType());
                })
                .collect(Collectors.toList());
        DecisionSortWeight query = new DecisionSortWeight();
        Long optionSize = null;
        List<DecisionSortWeight> sortWeights = null;
        Long[] sortWeightIds = null;
        for (Long decisionId : decisionIds) {
            optionSize = optionSizeMap.get(decisionId);
            query.setDecisionId(decisionId);
            sortWeights = decisionSortWeightService.list(query);
            // 按sort倒序，删除和删除的选项数量一样数量的权重
            sortWeightIds = sortWeights.stream()
                    .sorted(Comparator.comparing(DecisionSortWeight::getSort).reversed())
                    .limit(optionSize)
                    .map(DecisionSortWeight::getDecisionSortWeightId)
                    .toArray(Long[]::new);
            decisionSortWeightService.deleteByDecisionSortWeightIds(sortWeightIds);
        }
    }

    /**
     * 删除表决项信息
     *
     * @param decisionOptionId 表决项主键
     * @return 结果
     */
    @Override
    public int deleteByDecisionOptionId(Long decisionOptionId) {
        DecisionOption decisionOption = decisionOptionMapper.selectTMfOptionByOptionId(decisionOptionId);
        if (decisionOption == null) {
            throw new ServiceException("单据不存在");
        }
        int i = decisionOptionMapper.deleteTMfOptionByOptionId(decisionOptionId);
        updateOptionNum(decisionOption.getDecisionId());
        return i;
    }

    private void optionCheck(DecisionOption decisionOption) {
        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionOption.getDecisionId());
        if (decision == null) {
            throw new ServiceException("表决不存在");
        }
        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(decision.getBizState())) {
            throw new ServiceException("非待提交单据无法变更选项");
        }
        if (DecisionType.MULTIPLE_ISSUES.equals(decision.getDecisionType())) {
            if (decisionOption.getOptionSort() == null) {
                throw new ServiceException("请维护选择排序");
            }
        }
    }
}
