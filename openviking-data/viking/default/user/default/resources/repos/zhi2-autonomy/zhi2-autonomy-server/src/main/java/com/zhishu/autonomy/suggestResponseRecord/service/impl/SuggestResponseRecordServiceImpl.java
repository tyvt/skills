package com.zhishu.autonomy.suggestResponseRecord.service.impl;

import java.util.List;
import java.util.Date;
import java.util.stream.Collectors;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.core.util.ObjectUtil;
import org.springframework.stereotype.Service;
import com.zhishu.autonomy.suggestResponseRecord.mapper.SuggestResponseRecordMapper;
import com.zhishu.autonomy.suggestResponseRecord.domain.SuggestResponseRecord;
import com.zhishu.autonomy.suggestResponseRecord.domain.SuggestResponseRecordDto;
import com.zhishu.autonomy.suggestResponseRecord.domain.SuggestResponseRecordQueryDto;
import com.zhishu.autonomy.suggestResponseRecord.domain.SuggestResponseRecordSaveDto;
import com.zhishu.autonomy.suggestResponseRecord.domain.SuggestResponseRecordListDto;

import com.zhishu.autonomy.suggestResponseRecord.service.SuggestResponseRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.metadata.IPage;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import com.zhishu.flowable.api.domain.vo.ApprovalInfoVo;
import com.zhishu.flowable.api.domain.vo.SubmitInfoVo;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.flowable.api.RemoteFlowDefinitionService;
import com.zhishu.common.core.constant.SecurityConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.security.utils.SecurityUtils;

/**
 * 倡议响应记录Service业务层处理
 *
 * @author zhishu
 * @date 2026-05-21
 */
@Service
public class SuggestResponseRecordServiceImpl
        extends ServiceImpl<SuggestResponseRecordMapper, SuggestResponseRecord>  implements SuggestResponseRecordService{

    @Autowired
    private RemoteFlowDefinitionService remoteFlowDefinitionService;

    /**
     * 查询倡议响应记录列表
     * @param queryDto 倡议响应记录
     * @return 倡议响应记录列表
     */
    @Override
    public List<SuggestResponseRecordListDto> list(SuggestResponseRecordQueryDto queryDto){
       LambdaQueryWrapper<SuggestResponseRecord> queryWrapper=createWrapper(queryDto);
       List<SuggestResponseRecord> list = list(queryWrapper);
       return list.stream().map(i -> BeanUtil.copyProperties(i, SuggestResponseRecordListDto.class)).collect(Collectors.toList());
    }

    /**
     * 分页查询倡议响应记录列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 倡议响应记录
     * @return 倡议响应记录列表
     */
    @Override
    public IPage<SuggestResponseRecordListDto> page(Integer pageNum,Integer pageSize,SuggestResponseRecordQueryDto queryDto){
        Page<SuggestResponseRecord> page=new Page<>(pageNum,pageSize);

        LambdaQueryWrapper<SuggestResponseRecord> queryWrapper=createWrapper(queryDto);
        page = page(page,queryWrapper);
        return page.convert(i-> BeanUtil.copyProperties(i, SuggestResponseRecordListDto.class));
    }

    private static LambdaQueryWrapper<SuggestResponseRecord> createWrapper(SuggestResponseRecordQueryDto queryDto) {
       LambdaQueryWrapper<SuggestResponseRecord> queryWrapper = new LambdaQueryWrapper<>();
       queryWrapper
             .eq(ObjectUtil.isNotNull(queryDto.getDeptId()),SuggestResponseRecord::getDeptId,queryDto.getDeptId())
             .eq(ObjectUtil.isNotNull(queryDto.getSuggestResponseId()),SuggestResponseRecord::getSuggestResponseId,queryDto.getSuggestResponseId())
             .eq(ObjectUtil.isNotNull(queryDto.getSuggestId()),SuggestResponseRecord::getSuggestId,queryDto.getSuggestId())
             .eq(ObjectUtil.isNotNull(queryDto.getPlayerId()),SuggestResponseRecord::getPlayerId,queryDto.getPlayerId())
             .like(StrUtil.isNotBlank(queryDto.getResponserName()),SuggestResponseRecord::getResponserName,queryDto.getResponserName())
             .eq(StrUtil.isNotBlank(queryDto.getResponserIdType()),SuggestResponseRecord::getResponserIdType,queryDto.getResponserIdType())
             .eq(StrUtil.isNotBlank(queryDto.getResponserIdNumber()),SuggestResponseRecord::getResponserIdNumber,queryDto.getResponserIdNumber())
             .eq(StrUtil.isNotBlank(queryDto.getResponserPhone()),SuggestResponseRecord::getResponserPhone,queryDto.getResponserPhone())
             .eq(StrUtil.isNotBlank(queryDto.getSignatureUrl()),SuggestResponseRecord::getSignatureUrl,queryDto.getSignatureUrl())
             .eq(StrUtil.isNotBlank(queryDto.getApproveState()),SuggestResponseRecord::getApproveState,queryDto.getApproveState())
             .eq(StrUtil.isNotBlank(queryDto.getBizState()),SuggestResponseRecord::getBizState,queryDto.getBizState())
             .eq(StrUtil.isNotBlank(queryDto.getTheState()),SuggestResponseRecord::getTheState,queryDto.getTheState())
             .eq(StrUtil.isNotBlank(queryDto.getCreateUser()),SuggestResponseRecord::getCreateUser,queryDto.getCreateUser())
             .eq(StrUtil.isNotBlank(queryDto.getUpdateUser()),SuggestResponseRecord::getUpdateUser,queryDto.getUpdateUser())
             .eq(StrUtil.isNotBlank(queryDto.getRecordUser()),SuggestResponseRecord::getRecordUser,queryDto.getRecordUser())
             .eq(ObjectUtil.isNotNull(queryDto.getRecordTime()),SuggestResponseRecord::getRecordTime,queryDto.getRecordTime())
             .eq(ObjectUtil.isNotNull(queryDto.getPlatformTenantId()),SuggestResponseRecord::getPlatformTenantId,queryDto.getPlatformTenantId());
       return queryWrapper;
    }

    /**
     * 获取倡议响应记录详细信息
     * @param id 主键
     * @return 倡议响应记录详细信息
     */
    @Override
    public SuggestResponseRecordDto getById(Long id) {
        if (id == null) {
            return new SuggestResponseRecordDto();
        }
        SuggestResponseRecord suggestResponseRecord = baseMapper.selectById(id);
        return suggestResponseRecord2Dto(suggestResponseRecord);
    }

    /**
     * 新增倡议响应记录
     * @param suggestResponseRecordSaveDto 倡议响应记录
     * @return 主键
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long add(SuggestResponseRecordSaveDto suggestResponseRecordSaveDto){
        SuggestResponseRecord suggestResponseRecord = BeanUtil.copyProperties(suggestResponseRecordSaveDto, SuggestResponseRecord.class);
        save(suggestResponseRecord);
        return suggestResponseRecord.getId();
    }

    /**
     * 修改倡议响应记录
     * @param suggestResponseRecordSaveDto 倡议响应记录
     * @return true:成功；false:失败
     */
     @Transactional(rollbackFor = Exception.class)
     @Override
     public Boolean update(SuggestResponseRecordSaveDto suggestResponseRecordSaveDto){
         SuggestResponseRecord suggestResponseRecord = BeanUtil.copyProperties(suggestResponseRecordSaveDto, SuggestResponseRecord.class);
         return updateById(suggestResponseRecord);
     }

    /**
     * 删除倡议响应记录
     * @param ids 主键列表
     * @return true:成功；false:失败
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean deleteByIds(List<Long> ids){
        return removeBatchByIds(ids);
    }


    private SuggestResponseRecordDto suggestResponseRecord2Dto(SuggestResponseRecord suggestResponseRecord) {
        SuggestResponseRecordDto suggestResponseRecordDto = new SuggestResponseRecordDto();
        BeanUtil.copyProperties(suggestResponseRecord, suggestResponseRecordDto);
        return suggestResponseRecordDto;
    }
}
