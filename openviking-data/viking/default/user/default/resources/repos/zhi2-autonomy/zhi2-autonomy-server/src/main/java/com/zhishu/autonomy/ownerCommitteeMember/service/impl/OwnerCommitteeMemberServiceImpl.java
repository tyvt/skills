package com.zhishu.autonomy.ownerCommitteeMember.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.api.decision.constant.DecisionResultConstant;
import com.zhishu.autonomy.api.ownerCommitteeMember.domain.OwnerCommitteeMemberBasicVo;
import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.autonomy.decisionOption.service.DecisionOptionService;
import com.zhishu.autonomy.ownerCommittee.constant.OwnerCommitteeConstants;
import com.zhishu.autonomy.ownerCommitteeElection.domain.OwnerCommitteeElection;
import com.zhishu.autonomy.ownerCommitteeElection.service.OwnerCommitteeElectionService;
import com.zhishu.autonomy.ownerCommitteeMember.constant.CommitteeMemberConstant;
import com.zhishu.autonomy.ownerCommitteeMember.domain.OwnerCommitteeMember;
import com.zhishu.autonomy.ownerCommitteeMember.domain.OwnerCommitteeMemberDto;
import com.zhishu.autonomy.ownerCommitteeMember.domain.OwnerCommitteeMemberListDto;
import com.zhishu.autonomy.ownerCommitteeMember.domain.OwnerCommitteeMemberVo;
import com.zhishu.autonomy.ownerCommitteeMember.mapper.OwnerCommitteeMemberMapper;
import com.zhishu.autonomy.ownerCommitteeMember.service.OwnerCommitteeMemberService;
import com.zhishu.autonomy.ownerCommitteeVersion.constant.SourceTypeConstant;
import com.zhishu.autonomy.ownerCommitteeVersion.domain.OwnerCommitteeVersion;
import com.zhishu.autonomy.ownerCommitteeVersion.domain.OwnerCommitteeVersionVo;
import com.zhishu.autonomy.ownerCommitteeVersion.service.OwnerCommitteeVersionService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.core.utils.StringUtils;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.mybatis.annotation.EncryptionAlgorithm;
import com.zhishu.mybatis.service.EncryptionService;
import com.zhishu.property.api.houseObligee.RemoteHouseObligeeService;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 委员信息Service业务层处理
 *
 * @author zhishu
 * @date 2022-03-16
 */
@Service
public class OwnerCommitteeMemberServiceImpl extends ServiceImpl<OwnerCommitteeMemberMapper, OwnerCommitteeMember> implements OwnerCommitteeMemberService {

    @Autowired
    private OwnerCommitteeVersionService ownerCommitteeVersionService;

    @Autowired
    private OwnerCommitteeMemberMapper ownerCommitteeMemberMapper;

    @Autowired
    RemoteHouseObligeeService remoteHouseObligeeService;

    @Autowired
    OwnerCommitteeElectionService ownerCommitteeElectionService;

    @Autowired
    DecisionOptionService decisionOptionService;

    @Autowired
    private EncryptionService encryptionService;

    /**
     * 查询委员信息列表
     *
     * @param ownerCommitteeMember 委员信息
     * @return 委员信息
     */
    @Override
    public List<OwnerCommitteeMemberVo> list(OwnerCommitteeMemberDto ownerCommitteeMember) {
        ownerCommitteeMember.setTheState(DataConstants.TheState.VALID);
        return ownerCommitteeMemberMapper.selectCommitteeMemberList(ownerCommitteeMember);
    }

    @Override
    public List<OwnerCommitteeMember> listByCommitteeVersionId(Long committeeVersionId) {
        if (ObjectUtils.isNull(committeeVersionId)) {
            throw new ServiceException("业委会id不为空");
        }
        //提交业务校验
        Map<String, Object> parMap = new HashMap<>();
        parMap.put("committeeVersionId", committeeVersionId);
        List<OwnerCommitteeMember> list = ownerCommitteeMemberMapper.selectCommitteeMemberByMap(parMap);
        return list;
    }

    @Override
    public List<String> listNameByCommitteeVersionId(String job, Long committeeVersionId) {
        return ownerCommitteeMemberMapper.selectPeopleListByCommitteeVersionId(job, committeeVersionId);
    }

    @Override
    public List<OwnerCommitteeMemberBasicVo> listByComplex(String complexName) {
        //查询当届业委会
        List<OwnerCommitteeVersionVo> vos = ownerCommitteeVersionService.listByComplexName(complexName);
        List<Long> ownerCommitteeVersionIds = vos.stream().map(OwnerCommitteeVersionVo::getCommitteeVersionId).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(ownerCommitteeVersionIds)) {
            return new ArrayList<>();
        }
        Map<Long, List<OwnerCommitteeVersionVo>> ownerCommitteeVersionMap = vos.stream().collect(Collectors.groupingBy(OwnerCommitteeVersionVo::getCommitteeVersionId));
        LambdaQueryWrapper<OwnerCommitteeMember> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(OwnerCommitteeMember::getCommitteeVersionId, ownerCommitteeVersionIds);
        List<OwnerCommitteeMember> list = list(queryWrapper);
        List<OwnerCommitteeMemberBasicVo> basicVos = BeanUtil.copyToList(list, OwnerCommitteeMemberBasicVo.class);
        basicVos.forEach(v -> {
            if (ownerCommitteeVersionMap.containsKey(v.getCommitteeVersionId())) {
                v.setComplexName(ownerCommitteeVersionMap.get(v.getCommitteeVersionId()).get(0).getComplexName());
            }
        });
        return basicVos;
    }

    @Override
    public IPage<OwnerCommitteeMemberVo> pageByComplexIdAndTitleType(Integer pageNum, Integer pageSize, Long complexId, List<String> jobs) {
        //查询当届业委会
        OwnerCommitteeVersionVo ownerCommitteeVersion = ownerCommitteeVersionService.getCurrentByComplexId(complexId);
        Long ownerCommitteeVersionId = ownerCommitteeVersion.getCommitteeVersionId();
        if (ObjectUtil.isEmpty(ownerCommitteeVersionId)) {
            return new Page<>();
        }
        Page<OwnerCommitteeMemberListDto> page = new Page<>(pageNum, pageSize);
        return ownerCommitteeMemberMapper.getHomeownerMemberPage(page, ownerCommitteeVersionId, jobs);
    }

    /**
     * 查询委员信息
     *
     * @param committeeMemberId 委员信息主键
     * @return 委员信息
     */
    @Override
    public OwnerCommitteeMember getByCommitteeMemberId(Long committeeMemberId) {
        //做兼容
        OwnerCommitteeMember ownerCommitteeMember = ownerCommitteeMemberMapper.selectCommitteeMemberByCommitteeMemberId(committeeMemberId);
        if(ownerCommitteeMember.getHouseId() == null){
            List<OwnerCommitteeVersion> ownerCommitteeVersionList = ownerCommitteeVersionService.list(new LambdaQueryWrapper<>(OwnerCommitteeVersion.class)
                    .eq(OwnerCommitteeVersion::getCommitteeVersionId, ownerCommitteeMember.getCommitteeVersionId()));
            OwnerCommitteeVersion ownerCommitteeVersion = ownerCommitteeVersionList.get(0);
            if(ownerCommitteeVersion.getPreparatoryApplyId() != null){
                Long preparatoryApplyId = ownerCommitteeVersion.getPreparatoryApplyId();
                OwnerCommitteeElection queryElection = new OwnerCommitteeElection();
                queryElection.setPreparatoryApplyId(preparatoryApplyId);
                queryElection.setBizState(FlowableConstants.BizState.FINISHED);
                List<OwnerCommitteeElection> ownerCommitteeElections = ownerCommitteeElectionService.list(queryElection);
                List<OwnerCommitteeElection> finishElections = ownerCommitteeElections.stream().filter(e -> null != e.getDecisionId())
                        .filter(e -> com.baomidou.mybatisplus.core.toolkit.StringUtils.isNotBlank(e.getDecisionResult()))
                        .filter(e -> e.getDecisionResult().equals(DecisionResultConstant.PASS)).collect(Collectors.toList());
                if (!CollectionUtils.isEmpty(finishElections)) {
                    Long decisionId = finishElections.get(0).getDecisionId();
                    DecisionOption decisionOptionQueryDto = new DecisionOption();
                    decisionOptionQueryDto.setDecisionId(decisionId);
                    decisionOptionQueryDto.setIdNumber(ownerCommitteeMember.getIdNumber());
                    List<DecisionOption> decisionOptions = decisionOptionService.list(decisionOptionQueryDto);
                    if (!CollectionUtils.isEmpty(decisionOptions)) {
                        DecisionOption decisionOption = decisionOptions.get(0);
                        ownerCommitteeMember.setHouseId(decisionOption.getHouseId());
                        ownerCommitteeMember.setHouseNo(decisionOption.getHouseNo());
                        ownerCommitteeMember.setBuildingId(decisionOption.getBuildingId());
                        ownerCommitteeMember.setConstructionNo(decisionOption.getConstructionNo());
                        ownerCommitteeMember.setUnitId(decisionOption.getUnitId());
                        ownerCommitteeMember.setUnitName(decisionOption.getUnitName());
                    }
                }
            }
        }
        return ownerCommitteeMember;
    }

    /**
     * 新增委员信息
     *
     * @param ownerCommitteeMember 委员信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int add(OwnerCommitteeMember ownerCommitteeMember) {
        ownerCommitteeMember.setTheState(DataConstants.TheState.VALID);
        ownerCommitteeMember.setCreateUser(SecurityUtils.getUsername());
        ownerCommitteeMember.setCreateTime(DateUtils.getNowDate());

        checkHouseObligee(ownerCommitteeMember);

        return ownerCommitteeMemberMapper.insertCommitteeMember(ownerCommitteeMember);
    }

    /**
     * 新增委员信息
     *
     * @param ownerCommitteeMembers 委员信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int addBatch(List<OwnerCommitteeMember> ownerCommitteeMembers) {
        ownerCommitteeMembers.forEach(m ->{
            m.setCommitteeMemberId(null);
            m.setBizState(FlowableConstants.BizState.PENDING_SUBMIT);
            m.setApproveState(null);
            m.setRecordTime(null);
            m.setRecordUser(null);
        });
        return ownerCommitteeMemberMapper.batchInsertCommitteeMember(ownerCommitteeMembers);
    }

    /**
     * 修改委员信息
     *
     * @param ownerCommitteeMember 委员信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int update(OwnerCommitteeMember ownerCommitteeMember) {
        ownerCommitteeMember.setUpdateUser(SecurityUtils.getUsername());
        ownerCommitteeMember.setUpdateTime(DateUtils.getNowDate());
        checkHouseObligee(ownerCommitteeMember);
        return ownerCommitteeMemberMapper.updateCommitteeMember(ownerCommitteeMember);
    }

    /**
     * 批量删除委员信息
     *
     * @param committeeMemberId 需要删除的委员信息主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteByIds(Long[] committeeMemberId) {
        return ownerCommitteeMemberMapper.deleteCommitteeMemberByCommitteeMemberIds(committeeMemberId);
    }

    /**
     * 删除委员信息信息
     *
     * @param committeeMemberId 委员信息主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteById(Long committeeMemberId) {
        return ownerCommitteeMemberMapper.deleteCommitteeMemberByCommitteeMemberId(committeeMemberId);
    }

    private void checkHouseObligee(OwnerCommitteeMember ownerCommitteeMember){
        if(ownerCommitteeMember.getCommitteeVersionId() != null){
            List<OwnerCommitteeVersion> ownerCommitteeVersionList = ownerCommitteeVersionService.list(new LambdaQueryWrapper<>(OwnerCommitteeVersion.class)
                    .eq(OwnerCommitteeVersion::getCommitteeVersionId, ownerCommitteeMember.getCommitteeVersionId()));
            if(!CollectionUtils.isEmpty(ownerCommitteeVersionList)){
                OwnerCommitteeVersion ownerCommitteeVersion = ownerCommitteeVersionList.get(0);
                if((SourceTypeConstant.RECORDREGISTER.equals(ownerCommitteeVersion.getSourceType())
                        && OwnerCommitteeConstants.business_type.OWNER.equals(ownerCommitteeVersion.getBusinessType()))
                        && CommitteeMemberConstant.IdentifyLabel.OWNER.equals(ownerCommitteeMember.getIdentifyLabel())
                    || (OwnerCommitteeConstants.business_type.MANAGEMENT.equals(ownerCommitteeVersion.getBusinessType()) && CommitteeMemberConstant.IdentifyLabel.OWNER.equals(ownerCommitteeMember.getIdentifyLabel()))){
                    //权利人验证:1.业委会备案数据 2.物管会成员是业主的
                    // 禅道33531  1.业委会备案数据且身份类型为业主的
                    //备案登记进行验证
                    isHouseObligee(ownerCommitteeMember);
                }
            }
        }
    }

    private void isHouseObligee(OwnerCommitteeMember ownerCommitteeMember) {
        JsonResult<List<HouseObligeeVo>> houseObligeeListResult = remoteHouseObligeeService.queryByHouseId(ownerCommitteeMember.getHouseId());
        if (houseObligeeListResult.isError()) {
            throw new ServiceException("通过房屋ID查询权利人失败");
        }
        List<HouseObligeeVo> houseObligeeList = houseObligeeListResult.getData().stream()
                .filter(houseObligeeVo -> StringUtils.isNotEmpty(houseObligeeVo.getObligeeIdNumber()) && (houseObligeeVo.getObligeeIdNumber().equals(ownerCommitteeMember.getIdNumber()) || houseObligeeVo.getObligeeIdNumber().equals(encryptionService.encrypt(ownerCommitteeMember.getIdNumber(), EncryptionAlgorithm.SM4))))
                .collect(Collectors.toList());
        if (CollectionUtils.isEmpty(houseObligeeList)) {
            throw new ServiceException("业主核验不通过！");
        }
    }
}
