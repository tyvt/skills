package com.zhishu.autonomy.suggestTopicMatter.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.suggest.contant.DictConstant;
import com.zhishu.autonomy.suggest.domain.Suggest;
import com.zhishu.autonomy.suggest.service.SuggestService;
import com.zhishu.autonomy.suggestTopicMatter.domain.*;
import com.zhishu.autonomy.suggestTopicMatter.mapper.SuggestTopicMatterMapper;
import com.zhishu.autonomy.suggestTopicMatter.service.SuggestTopicMatterService;
import com.zhishu.common.core.constant.UserExtensionName;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.loginInfo.UserLoginInfo;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.mybatis.domain.BaseDO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 倡议议题事项Service业务层处理
 *
 * @author zhishu
 * @date 2026-05-18
 */
@Service
@Slf4j
public class SuggestTopicMatterServiceImpl
        extends ServiceImpl<SuggestTopicMatterMapper, SuggestTopicMatter>  implements SuggestTopicMatterService{

    @Autowired
    private SuggestService suggestService;

    /**
     * 查询倡议议题事项列表
     * @param queryDto 倡议议题事项
     * @return 倡议议题事项列表
     */
    @Override
    public List<SuggestTopicMatterListDto> list(SuggestTopicMatterQueryDto queryDto){
       LambdaQueryWrapper<SuggestTopicMatter> queryWrapper=createWrapper(queryDto);
       List<SuggestTopicMatter> list = list(queryWrapper);
       return list.stream().map(i -> BeanUtil.copyProperties(i, SuggestTopicMatterListDto.class)).collect(Collectors.toList());
    }

    /**
     * 分页查询倡议议题事项列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 倡议议题事项
     * @return 倡议议题事项列表
     */
    @Override
    public IPage<SuggestTopicMatterListDto> page(Integer pageNum,Integer pageSize,SuggestTopicMatterQueryDto queryDto){
        Page<SuggestTopicMatter> page=new Page<>(pageNum,pageSize);

        LambdaQueryWrapper<SuggestTopicMatter> queryWrapper=createWrapper(queryDto);
        page = page(page,queryWrapper);
        return page.convert(i-> BeanUtil.copyProperties(i, SuggestTopicMatterListDto.class));
    }

    private static LambdaQueryWrapper<SuggestTopicMatter> createWrapper(SuggestTopicMatterQueryDto queryDto) {
       LambdaQueryWrapper<SuggestTopicMatter> queryWrapper = new LambdaQueryWrapper<>();
       queryWrapper
             .eq(ObjectUtil.isNotNull(queryDto.getPlatformTenantId()),SuggestTopicMatter::getPlatformTenantId,queryDto.getPlatformTenantId())
             .eq(ObjectUtil.isNotNull(queryDto.getDeptId()),SuggestTopicMatter::getDeptId,queryDto.getDeptId())
             .eq(ObjectUtil.isNotNull(queryDto.getSuggestTopicId()),SuggestTopicMatter::getSuggestTopicId,queryDto.getSuggestTopicId())
             .like(StrUtil.isNotBlank(queryDto.getSuggestTopicName()),SuggestTopicMatter::getSuggestTopicName,queryDto.getSuggestTopicName())
             .like(StrUtil.isNotBlank(queryDto.getSuggestTopicMatterName()),SuggestTopicMatter::getSuggestTopicMatterName,queryDto.getSuggestTopicMatterName())
             .eq(StrUtil.isNotBlank(queryDto.getSerial()),SuggestTopicMatter::getSerial,queryDto.getSerial())
             .eq(StrUtil.isNotBlank(queryDto.getApproveState()),SuggestTopicMatter::getApproveState,queryDto.getApproveState())
             .eq(StrUtil.isNotBlank(queryDto.getBizState()),SuggestTopicMatter::getBizState,queryDto.getBizState())
             .eq(StrUtil.isNotBlank(queryDto.getTheState()),SuggestTopicMatter::getTheState,queryDto.getTheState())
             .eq(StrUtil.isNotBlank(queryDto.getCreateUser()),SuggestTopicMatter::getCreateUser,queryDto.getCreateUser())
             .eq(StrUtil.isNotBlank(queryDto.getUpdateUser()),SuggestTopicMatter::getUpdateUser,queryDto.getUpdateUser())
             .eq(StrUtil.isNotBlank(queryDto.getRecordUser()),SuggestTopicMatter::getRecordUser,queryDto.getRecordUser())
             .eq(ObjectUtil.isNotNull(queryDto.getRecordTime()),SuggestTopicMatter::getRecordTime,queryDto.getRecordTime());
       return queryWrapper;
    }

    /**
     * 获取倡议议题事项详细信息
     * @param id 主键
     * @return 倡议议题事项详细信息
     */
    @Override
    public SuggestTopicMatterDto getById(Long id) {
        if (id == null) {
            return new SuggestTopicMatterDto();
        }
        SuggestTopicMatter suggestTopicMatter = baseMapper.selectById(id);
        return suggestTopicMatter2Dto(suggestTopicMatter);
    }

    /**
     * 新增倡议议题事项
     * @param suggestTopicMatterSaveDto 倡议议题事项
     * @return 主键
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long add(SuggestTopicMatterSaveDto suggestTopicMatterSaveDto){
        SuggestTopicMatter suggestTopicMatter = BeanUtil.copyProperties(suggestTopicMatterSaveDto, SuggestTopicMatter.class);
        save(suggestTopicMatter);
        return suggestTopicMatter.getId();
    }

    /**
     * 修改倡议议题事项
     * @param suggestTopicMatterSaveDto 倡议议题事项
     * @return true:成功；false:失败
     */
     @Transactional(rollbackFor = Exception.class)
     @Override
     public Boolean update(SuggestTopicMatterSaveDto suggestTopicMatterSaveDto){
         SuggestTopicMatter suggestTopicMatter = BeanUtil.copyProperties(suggestTopicMatterSaveDto, SuggestTopicMatter.class);
         return updateById(suggestTopicMatter);
     }

    /**
     * 删除倡议议题事项
     * @param ids 主键列表
     * @return true:成功；false:失败
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean deleteByIds(List<Long> ids){
        return removeBatchByIds(ids);
    }

    @Override
    public List<SuggestTopicMatterAppVo> listByComplexIdAndTopicId(TopicMatterByComplexIdDto queryDto) {

        UserLoginInfo userLoginInfo = SecurityUtils.getUserLoginInfo();
        log.info("当前登录用户信息：{}", userLoginInfo);
        Map<String, String> extensions = userLoginInfo.getExtensions();
        if (CollUtil.isEmpty(extensions)) {
            return new ArrayList<>();
        }
        String idNumber = extensions.get(UserExtensionName.ID_NUMBER);
        if(StrUtil.isBlank(idNumber)){
            throw new ServiceException("获取当前登录用户证件信息失败!");
        }
        // String userName = extensions.get(UserExtensionName.REAL_NAME);

        LambdaQueryWrapper<SuggestTopicMatter> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SuggestTopicMatter::getSuggestTopicId, queryDto.getSuggestTopicId());
        List<SuggestTopicMatter> suggestTopicMatterList = list(wrapper);
        if (CollectionUtils.isEmpty(suggestTopicMatterList)) {
            return Collections.emptyList();
        }

        List<SuggestTopicMatterAppVo> suggestTopicAppVoList = suggestTopicMatterList.stream().map(this::suggestTopicMatterApp2Vo).collect(Collectors.toList());

        List<Long> matterIdList = suggestTopicAppVoList.stream().map(SuggestTopicMatterAppVo::getId).collect(Collectors.toList());
        LambdaQueryWrapper<Suggest> querySuggestWrapper = new LambdaQueryWrapper<>();
        //同一个小区是否存在已经发起的倡议
        querySuggestWrapper.in(Suggest::getSuggestTopicMatterId, matterIdList);
        querySuggestWrapper.eq(Suggest::getComplexId, queryDto.getComplexId());
        querySuggestWrapper.in(Suggest::getSuggestStatus, DictConstant.SuggestStatusType.RESPONSEING
                        , DictConstant.SuggestStatusType.UNSUBMIT
                        , DictConstant.SuggestStatusType.UNAUDITED
                        , DictConstant.SuggestStatusType.SUCCESS
                )
                .orderByDesc(BaseDO::getCreateTime);
        List<Suggest> suggests = suggestService.list(querySuggestWrapper);
        //转Map
        Map<Long, List<Suggest>> suggestMap = suggests.stream().collect(Collectors.groupingBy(Suggest::getSuggestTopicMatterId));

        suggestTopicAppVoList.stream().forEach(
                item -> {

                    //同一个小区是否存在已经发起的倡议
                    List<Suggest> suggestList = suggestMap.get(item.getId());
                    if (CollectionUtils.isEmpty(suggestList)) {
                        item.setIsStart(DictConstant.SuggestTopicType.NO);
                    } else {
                        Suggest suggest = suggestList.get(0);
                        switch (suggest.getSuggestStatus()) {
                            case DictConstant.SuggestStatusType.RESPONSEING:
                                item.setIsStart(DictConstant.SuggestTopicType.REPONSE);
                                break;
                            case DictConstant.SuggestStatusType.UNSUBMIT:
                            case DictConstant.SuggestStatusType.UNAUDITED:
                                item.setIsStart(DictConstant.SuggestTopicType.NOAUDIT);
                                break;
                            default:
                                long day = DateUtils.betweenDay(suggest.getSuggestEndDate(), DateUtils.getNowDate(), true);
                                if (180 > day) {
                                    item.setIsStart(DictConstant.SuggestTopicType.HALF_YEAR);
                                } else {
                                    item.setIsStart(DictConstant.SuggestTopicType.NO);
                                    return;
                                }
                                break;
                        }
                        item.setSuggestId(suggest.getSuggestId());
                        if (idNumber.equals(suggest.getInitiatorIdNumber())
                                && queryDto.getComplexId().equals(suggest.getComplexId())) {
                            item.setIsIssueByMe(DictConstant.SysYesNo.YES);
                        } else {
                            item.setIsIssueByMe(DictConstant.SysYesNo.NO);
                        }
                        if (idNumber.equals(suggest.getInitiatorIdNumber())
                                && (DictConstant.SuggestStatusType.CANCEL.equals(suggest.getSuggestStatus())
                                || DictConstant.SuggestStatusType.AUDIT_FAILED.equals(suggest.getSuggestStatus()))) {

                            item.setIsStart(DictConstant.SuggestTopicType.RESTART);
                        }
                    }
                });
        return suggestTopicAppVoList;

    }


    private SuggestTopicMatterAppVo suggestTopicMatterApp2Vo(SuggestTopicMatter suggestTopicMatter) {
        SuggestTopicMatterAppVo suggestTopicMatterAppVo = new SuggestTopicMatterAppVo();
        BeanUtil.copyProperties(suggestTopicMatter, suggestTopicMatterAppVo);
        return suggestTopicMatterAppVo;
    }


    private SuggestTopicMatterDto suggestTopicMatter2Dto(SuggestTopicMatter suggestTopicMatter) {
        SuggestTopicMatterDto suggestTopicMatterDto = new SuggestTopicMatterDto();
        BeanUtil.copyProperties(suggestTopicMatter, suggestTopicMatterDto);
        return suggestTopicMatterDto;
    }
}
