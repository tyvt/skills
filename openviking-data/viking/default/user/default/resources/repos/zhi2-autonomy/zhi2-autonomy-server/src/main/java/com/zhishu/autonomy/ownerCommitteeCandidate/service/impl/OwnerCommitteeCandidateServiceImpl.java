package com.zhishu.autonomy.ownerCommitteeCandidate.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.zhishu.autonomy.api.decision.constant.DecisionResultConstant;
import com.zhishu.autonomy.decisionOption.constant.PersonalTypeConstant;
import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.autonomy.decisionOption.service.DecisionOptionService;
import com.zhishu.autonomy.ownerCandidateApply.domain.OwnerCandidateApply;
import com.zhishu.autonomy.ownerCandidateApply.service.OwnerCandidateApplyService;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.OwnerCandidateConfirm;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.OwnerCandidateConfirmApplyDto;
import com.zhishu.autonomy.ownerCandidateConfirm.service.OwnerCandidateConfirmService;
import com.zhishu.autonomy.ownerCommitteeCandidate.domain.OwnerCommitteeCandidate;
import com.zhishu.autonomy.ownerCommitteeCandidate.domain.OwnerCommitteeCandidateElectionDefeatDto;
import com.zhishu.autonomy.ownerCommitteeCandidate.domain.OwnerCommitteeCandidateSetAsMemberDto;
import com.zhishu.autonomy.ownerCommitteeCandidate.mapper.OwnerCommitteeCandidateMapper;
import com.zhishu.autonomy.ownerCommitteeCandidate.service.OwnerCommitteeCandidateService;
import com.zhishu.autonomy.ownerCommitteeElection.constant.OwnerCommitteeElectionBusinessType;
import com.zhishu.autonomy.ownerCommitteeElection.domain.OwnerCommitteeElection;
import com.zhishu.autonomy.ownerCommitteeElection.mapper.OwnerCommitteeElectionMapper;
import com.zhishu.autonomy.ownerCommitteeElection.service.OwnerCommitteeElectionService;
import com.zhishu.autonomy.ownerCommitteeMember.constant.CommitteeMemberConstant;
import com.zhishu.autonomy.ownerCommitteeMember.domain.OwnerCommitteeMember;
import com.zhishu.autonomy.ownerCommitteeMember.service.OwnerCommitteeMemberService;
import com.zhishu.autonomy.ownerCommitteeVersion.domain.OwnerCommitteeVersionQueryDto;
import com.zhishu.autonomy.ownerCommitteeVersion.domain.OwnerCommitteeVersionVo;
import com.zhishu.autonomy.ownerCommitteeVersion.service.OwnerCommitteeVersionService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.file.api.attachment.RemoteAttachmentService;
import com.zhishu.file.api.attachment.constant.AttachmentBusCode;
import com.zhishu.file.api.attachment.domain.AttachmentRequestVo;
import com.zhishu.file.api.attachment.domain.AttachmentVo;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.mybatis.annotation.EncryptionAlgorithm;
import com.zhishu.mybatis.service.EncryptionService;
import com.zhishu.property.api.houseObligee.RemoteHouseObligeeService;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeVo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 候选业主Service业务层处理
 *
 * @author zhishu
 * @date 2022-07-21
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class OwnerCommitteeCandidateServiceImpl implements OwnerCommitteeCandidateService {


    @Resource
    private OwnerCommitteeCandidateMapper ownerCommitteeCandidateMapper;

    @Resource
    private OwnerCommitteeElectionMapper ownerCommitteeElectionMapper;

    @Resource
    private RemoteHouseObligeeService remoteHouseObligeeService;

    @Resource
    private RemoteAttachmentService remoteAttachmentService;

    @Autowired
    private OwnerCandidateApplyService committeeCandidateApplyService;

    @Autowired
    private OwnerCandidateConfirmService candidateConfirmService;

    @Autowired
    private OwnerCommitteeElectionService ownerCommitteeElectionService;

    @Autowired
    private OwnerCommitteeVersionService ownerCommitteeVersionService;

    @Autowired
    private OwnerCommitteeMemberService ownerCommitteeMemberService;

    @Autowired
    private DecisionOptionService decisionOptionService;

    @Autowired
    private EncryptionService encryptionService;

    /**
     * 查询候选业主列表
     *
     * @param ownerCommitteeCandidate 候选业主
     * @return 候选业主
     */
    @Override
    public List<OwnerCommitteeCandidate> list(OwnerCommitteeCandidate ownerCommitteeCandidate) {
        ownerCommitteeCandidate.setTheState(DataConstants.TheState.VALID);
        if (ObjectUtils.isNull(ownerCommitteeCandidate.getCandidateConfirmId())
                && ObjectUtils.isNull(ownerCommitteeCandidate.getCommitteeElectionId())) {
            return new ArrayList<>();
        }
        return ownerCommitteeCandidateMapper.selectCommitteeCandidateList(ownerCommitteeCandidate);
    }

    @Override
    public List<OwnerCommitteeCandidate> listByIdNumbers(OwnerCommitteeCandidate ownerCommitteeCandidate) {
        ownerCommitteeCandidate.setTheState(DataConstants.TheState.VALID);
        return ownerCommitteeCandidateMapper.selectCommitteeCandidateList(ownerCommitteeCandidate);
    }

    @Override
    public List<OwnerCommitteeCandidate> listByCandidateConfirmId(Long candidateConfirmId) {
        if (null == candidateConfirmId) {
            return new ArrayList<>();
        }
        return ownerCommitteeCandidateMapper.selectListByCandidateConfirmId(candidateConfirmId);
    }

    @Override
    public List<OwnerCommitteeCandidate> listByCandidateConfirmIds(List<Long> candidateConfirmIds) {
        if (CollectionUtils.isEmpty(candidateConfirmIds)) {
            return new ArrayList<>();
        }
        return ownerCommitteeCandidateMapper.selectListByCandidateConfirmIds(candidateConfirmIds);
    }

    @Override
    public List<OwnerCommitteeCandidateElectionDefeatDto> listElectionDefeat(Long ownerCommitteeElectionId) {
        OwnerCommitteeElection ownerCommitteeElection = ownerCommitteeElectionService.getByCommitteeElectionId(ownerCommitteeElectionId);
        if(null == ownerCommitteeElection){
            throw new ServiceException("业委会选举不存在");
        }
        if(ObjectUtils.isNull(ownerCommitteeElection.getDecisionId()) && !DecisionResultConstant.PASS.equals(ownerCommitteeElection.getDecisionResult())){
            throw new ServiceException("业委会选举未形成有效表决");
        }
        DecisionOption decisionOptionQueryDtos = new DecisionOption();
        decisionOptionQueryDtos.setDecisionId(ownerCommitteeElection.getDecisionId());
        decisionOptionQueryDtos.setPersonnelType(PersonalTypeConstant.DEFAULT);
        List<DecisionOption> decisionOptions = decisionOptionService.list(decisionOptionQueryDtos);

        OwnerCommitteeVersionQueryDto queryDto = new OwnerCommitteeVersionQueryDto();
        queryDto.setPreparatoryApplyId(ownerCommitteeElection.getPreparatoryApplyId());
        queryDto.setBizState(FlowableConstants.BizState.PENDING_SUBMIT);
        List<OwnerCommitteeVersionVo> ownerCommitteeVersions = ownerCommitteeVersionService.list(queryDto);
        List<String> memberInfos = new ArrayList<>();
        if(CollectionUtils.isNotEmpty(ownerCommitteeVersions)){
            OwnerCommitteeVersionVo ownerCommitteeVersion = ownerCommitteeVersions.get(0);
            List<OwnerCommitteeMember> members = ownerCommitteeMemberService.listByCommitteeVersionId(ownerCommitteeVersion.getCommitteeVersionId());
            if(CollectionUtils.isNotEmpty(members)) {
                memberInfos.addAll(members.stream().map(m -> m.getPhone() + m.getIdNumber()).collect(Collectors.toList()));
            }
        }
        List<OwnerCommitteeCandidateElectionDefeatDto> electionDefeats = new ArrayList<>();
        decisionOptions.forEach(d ->{
            if(!memberInfos.contains(d.getPhone() + d.getIdNumber())){
                OwnerCommitteeCandidateElectionDefeatDto electionDefeatDto = BeanUtil.copyProperties(d, OwnerCommitteeCandidateElectionDefeatDto.class);
                electionDefeats.add(electionDefeatDto);
            }
        });
        return electionDefeats;
    }

    /**
     * 查询候选业主
     *
     * @param committeeCandidateId 候选业主主键
     * @return 候选业主
     */
    @Override
    public OwnerCommitteeCandidate getByCommitteeCandidateId(Long committeeCandidateId) {
        OwnerCommitteeCandidate ownerCommitteeCandidate = ownerCommitteeCandidateMapper.selectCommitteeCandidateById(committeeCandidateId);
        AttachmentRequestVo requestVo = new AttachmentRequestVo();
        requestVo.setBusId(String.valueOf(committeeCandidateId));
        requestVo.setBusCode(AttachmentBusCode.CANDIDATE);
        List<AttachmentVo> ownerFileList = remoteAttachmentService.list(requestVo).getCheckedData();
        ownerCommitteeCandidate.setOwnerFileList(ownerFileList);
        return ownerCommitteeCandidate;
    }

    /**
     * 新增候选业主
     *
     * @param ownerCommitteeCandidate 候选业主
     * @return 结果
     */
    @Override
    public int add(OwnerCommitteeCandidate ownerCommitteeCandidate) {
        int count = ownerCommitteeCandidateMapper.selectCountByCommitteeCandidate(ownerCommitteeCandidate);
        if (count > 0) {
            throw new ServiceException("不能添加同一身份证号的候选业主！");
        }
        if (CommitteeMemberConstant.IdentifyLabel.OWNER.equals(ownerCommitteeCandidate.getIdentifyLabel())){
            isHouseObligee(ownerCommitteeCandidate);
        }else {
            if (StringUtils.isBlank(ownerCommitteeCandidate.getCert())){
                throw new ServiceException("非业主候选人必须上传证明材料");
            }
        }
        ownerCommitteeCandidate.setBizState(FlowableConstants.BizState.READ_COMMITTED);
        ownerCommitteeCandidate.setPersonnelType("0");//设置为候选人
        ownerCommitteeCandidate.setTheState(DataConstants.TheState.VALID);
        ownerCommitteeCandidate.setCreateUser(SecurityUtils.getUsername());
        ownerCommitteeCandidate.setCreateTime(DateUtils.getNowDate());
        int i = ownerCommitteeCandidateMapper.insertCommitteeCandidate(ownerCommitteeCandidate);
        List<AttachmentVo> ownerFiles = ownerCommitteeCandidate.getOwnerFileList();
        if (ownerFiles != null) {
            for (AttachmentVo ownerFile : ownerFiles) {
                ownerFile.setBusId(String.valueOf(ownerCommitteeCandidate.getCommitteeCandidateId()));
                ownerFile.setBusCode(AttachmentBusCode.CANDIDATE);
                remoteAttachmentService.add(ownerFile);
            }
        }
        return i;
    }

    @Override
    public void addByApply(OwnerCandidateConfirmApplyDto dto) {
        OwnerCandidateConfirm candidateConfirm = candidateConfirmService.getById(dto.getCandidateConfirmId());
        if (null == candidateConfirm) {
            throw new ServiceException("候选人征集确认单不存在");
        }
        List<OwnerCandidateApply> applyList = committeeCandidateApplyService.listByIds(dto.getCandidateApplyIds());
        List<OwnerCommitteeCandidate> committeeCandidates = new ArrayList<>();
        applyList.forEach(a -> {
            OwnerCommitteeCandidate committeeCandidate = BeanUtil.copyProperties(a, OwnerCommitteeCandidate.class);
            committeeCandidate.setCandidateConfirmId(candidateConfirm.getCandidateConfirmId());
            committeeCandidate.setCandidateApplyId(a.getCandidateApplyId());
            committeeCandidate.setCommitteeCandidateName(a.getApplyUserName());
            committeeCandidate.setElectionMethod(a.getApplyType());
            committeeCandidate.setActualarea(a.getActualArea());
            committeeCandidates.add(committeeCandidate);
        });
        committeeCandidates.forEach(o -> {
            o.setBizState(FlowableConstants.BizState.READ_COMMITTED);
            o.setPersonnelType("0");//设置为候选人
            o.setTheState(DataConstants.TheState.VALID);
            o.setCreateUser(SecurityUtils.getUsername());
            o.setCreateTime(DateUtils.getNowDate());
        });
        ownerCommitteeCandidateMapper.batchInsertCommitteeCandidate(committeeCandidates);
        List<OwnerCommitteeCandidate> candidates = ownerCommitteeCandidateMapper.selectByCandidateConfirmId(candidateConfirm.getCandidateConfirmId());
        List<String> applyIds = dto.getCandidateApplyIds().stream().map(String::valueOf).collect(Collectors.toList());
        AttachmentRequestVo requestVo = new AttachmentRequestVo();
        requestVo.setBusIds(applyIds);
        requestVo.setBusCode(AttachmentBusCode.APPLY);
        List<AttachmentVo> ownerFileList = remoteAttachmentService.list(requestVo).getCheckedData();
        Map<String, List<AttachmentVo>> attachmentMap = ownerFileList.stream().collect(Collectors.groupingBy(AttachmentVo::getBusId));
        List<AttachmentVo> allFiles = new ArrayList<>();
        candidates.forEach(c ->{
            if(attachmentMap.containsKey(String.valueOf(c.getCandidateApplyId()))){
                for(AttachmentVo vo : attachmentMap.get(String.valueOf(c.getCandidateApplyId()))){
                    vo.setBusCode(AttachmentBusCode.CANDIDATE);
                    vo.setBusId(String.valueOf(c.getCommitteeCandidateId()));
                    vo.setAttachmentId(null);
                    allFiles.add(vo);
                }
            }
        });
        remoteAttachmentService.addBatch(allFiles);
    }

    private void isHouseObligee(OwnerCommitteeCandidate ownerCommitteeCandidate) {
        Long committeeElectionId = ownerCommitteeCandidate.getCommitteeElectionId();
        OwnerCommitteeElection ownerCommitteeElection = ownerCommitteeElectionMapper.selectCommitteeElectionById(committeeElectionId);
        if (!OwnerCommitteeElectionBusinessType.SUPERVISORY.equals(ownerCommitteeElection.getBusinessType())) {
            JsonResult<List<HouseObligeeVo>> houseObligeeListResult = remoteHouseObligeeService.queryByHouseId(ownerCommitteeCandidate.getHouseId());
            if (houseObligeeListResult.isError()) {
                throw new ServiceException("通过房屋ID查询权利人失败");
            }
            List<HouseObligeeVo> houseObligeeList = houseObligeeListResult.getData().stream()
                    .filter(houseObligeeVo -> StringUtils.isNotEmpty(houseObligeeVo.getObligeeIdNumber()) && (houseObligeeVo.getObligeeIdNumber().equals(ownerCommitteeCandidate.getIdNumber()) || houseObligeeVo.getObligeeIdNumber().equals(encryptionService.encrypt(ownerCommitteeCandidate.getIdNumber(), EncryptionAlgorithm.SM4))))
                    .collect(Collectors.toList());

            if (houseObligeeList == null || houseObligeeList.size() == 0) {
                throw new ServiceException("业主核验不通过！");
            }
        }
    }

    /**
     * 修改候选业主
     *
     * @param ownerCommitteeCandidate 候选业主
     * @return 结果
     */
    @Override
    public int update(OwnerCommitteeCandidate ownerCommitteeCandidate) {
        int count = ownerCommitteeCandidateMapper.selectCountByCommitteeCandidate(ownerCommitteeCandidate);
        if (count > 0) {
            throw new ServiceException("不能添加同一身份证号的候选业主！");
        }
        isHouseObligee(ownerCommitteeCandidate);
        ownerCommitteeCandidate.setUpdateUser(SecurityUtils.getUsername());
        ownerCommitteeCandidate.setUpdateTime(DateUtils.getNowDate());
        int i = ownerCommitteeCandidateMapper.updateCommitteeCandidate(ownerCommitteeCandidate);
        //附件处理
        List<AttachmentVo> ownerFiles = ownerCommitteeCandidate.getOwnerFileList();
        deleteFile(ownerCommitteeCandidate.getCommitteeCandidateId());
        for (AttachmentVo ownerFile : ownerFiles) {
            ownerFile.setBusId(String.valueOf(ownerCommitteeCandidate.getCommitteeCandidateId()));
            ownerFile.setBusCode(AttachmentBusCode.CANDIDATE);
            ownerFile.setAttachmentId(null);
            remoteAttachmentService.add(ownerFile);
        }
        return i;
    }

    /**
     * 批量删除候选业主
     *
     * @param committeeCandidateIds 需要删除的候选业主主键
     * @return 结果
     */
    @Override
    public int deleteByIds(Long[] committeeCandidateIds) {
        int i = ownerCommitteeCandidateMapper.deleteCommitteeCandidateByIds(committeeCandidateIds);
        for (Long id : committeeCandidateIds) {
            deleteFile(id);
        }
        return i;
    }

    private void deleteFile(Long committeeCandidateId) {
        List<AttachmentVo> ownerFiles2 = remoteAttachmentService.list(AttachmentRequestVo.builder()
                .busId(String.valueOf(committeeCandidateId))
                .busCode(AttachmentBusCode.CANDIDATE)
                .build()).getCheckedData();
        ownerFiles2.forEach(i -> remoteAttachmentService.deleteById(i.getAttachmentId()));
    }

    /**
     * 删除候选业主信息
     *
     * @param committeeCandidateId 候选业主主键
     * @return 结果
     */
    @Override
    public int deleteById(Long committeeCandidateId) {
        int i = ownerCommitteeCandidateMapper.deleteCommitteeCandidateById(committeeCandidateId);
        deleteFile(committeeCandidateId);
        return i;
    }

    @Override
    public void deleteByApply(OwnerCandidateConfirmApplyDto dto) {
        OwnerCandidateConfirm candidateConfirm = candidateConfirmService.getById(dto.getCandidateConfirmId());
        if (null == candidateConfirm) {
            throw new ServiceException("候选人征集确认单不存在");
        }
        ownerCommitteeCandidateMapper.deleteByCandidateConfirmIdAndApplyIds(dto.getCandidateConfirmId(), dto.getCandidateApplyIds());
    }

    /**
     * 设置为委员
     *
     * @param ownerCommitteeCandidateSetAsMemberDto
     */
    @Override
    public Boolean updatePersonnelTypeById(OwnerCommitteeCandidateSetAsMemberDto ownerCommitteeCandidateSetAsMemberDto) {
        OwnerCommitteeCandidate ownerCommitteeCandidate = new OwnerCommitteeCandidate();
        ownerCommitteeCandidate.setCommitteeCandidateId(ownerCommitteeCandidateSetAsMemberDto.getCommitteeElectionId());
        ownerCommitteeCandidate.setTheState(DataConstants.TheState.VALID);
        List<String> idNumberList = ownerCommitteeCandidateSetAsMemberDto.getIdNumberList();
        for (String id : idNumberList) {
            ownerCommitteeCandidate.setIdNumber(id);
            List<OwnerCommitteeCandidate> tMfOptionApplies = ownerCommitteeCandidateMapper.selectCommitteeCandidateList(ownerCommitteeCandidate);
            if (tMfOptionApplies != null && tMfOptionApplies.size() > 0) {
                OwnerCommitteeCandidate committeeCandidate = tMfOptionApplies.get(0);
                //设置为委员
                committeeCandidate.setPersonnelType("1");
                ownerCommitteeCandidateMapper.updateCommitteeCandidate(committeeCandidate);
            }
        }
        return true;
    }
}
