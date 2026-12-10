package com.zhishu.autonomy.suggestWeightRange.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.suggest.contant.DictConstant;
import com.zhishu.autonomy.suggest.domain.Suggest;
import com.zhishu.autonomy.suggest.service.SuggestService;
import com.zhishu.autonomy.suggestResponse.domain.SuggestResponse;
import com.zhishu.autonomy.suggestResponse.service.SuggestResponseService;
import com.zhishu.autonomy.suggestWeightRange.domain.*;
import com.zhishu.autonomy.suggestWeightRange.mapper.SuggestWeightRangeMapper;
import com.zhishu.autonomy.suggestWeightRange.service.SuggestWeightRangeService;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.mybatis.annotation.EncryptionAlgorithm;
import com.zhishu.mybatis.domain.BaseDO;
import com.zhishu.mybatis.service.EncryptionService;
import com.zhishu.property.api.houseObligee.RemoteHouseObligeeService;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeSimple;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * 倡议权数范围Service业务层处理
 *
 * @author zhishu
 * @date 2023-09-08
 */
@Service
public class SuggestWeightRangeServiceImpl extends ServiceImpl<SuggestWeightRangeMapper, SuggestWeightRange> implements SuggestWeightRangeService {
    @Autowired
    private SuggestResponseService suggestResponseService;

    @Autowired
    private RemoteHouseObligeeService houseObligeeService;
    @Autowired
    private EncryptionService encryptionService;
    @Autowired
    private SuggestService suggestService;


    /**
     * 查询倡议权数范围列表
     *
     * @param queryDto 倡议权数范围
     * @return 倡议权数范围列表
     */
    @Override
    public List<SuggestWeightRangeVo> list(SuggestWeightRangeQueryDto queryDto) {
        LambdaQueryWrapper<SuggestWeightRange> queryWrapper = createWrapper(queryDto);
        List<SuggestWeightRange> list = list(queryWrapper);
        return list.stream().map(this::tSuggestWeightRange2Vo).collect(Collectors.toList());
    }

    /**
     * 分页查询倡议权数范围列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 倡议权数范围
     * @return 倡议权数范围列表
     */
    @Override
    public IPage<SuggestWeightRangeListVo> page(Integer pageNum, Integer pageSize, SuggestWeightRangeQueryDto queryDto) {
        Page<SuggestWeightRange> page = new Page<>(pageNum, pageSize);

        LambdaQueryWrapper<SuggestWeightRange> queryWrapper = createWrapper(queryDto);
        page = page(page, queryWrapper);
        return page.convert(i -> BeanUtil.copyProperties(i, SuggestWeightRangeListVo.class));
    }

    private static LambdaQueryWrapper<SuggestWeightRange> createWrapper(SuggestWeightRangeQueryDto queryDto) {
        LambdaQueryWrapper<SuggestWeightRange> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ObjectUtil.isNotNull(queryDto.getSuggestId()), SuggestWeightRange::getSuggestId, queryDto.getSuggestId())
                .eq(StrUtil.isNotBlank(queryDto.getSuggestResponseStatus()), SuggestWeightRange::getSuggestResponseStatus, queryDto.getSuggestResponseStatus())
                .like(StrUtil.isNotBlank(queryDto.getObligeeIds()), SuggestWeightRange::getObligeeIds, queryDto.getObligeeIds());
        return queryWrapper;
    }

    /**
     * 获取倡议权数范围详细信息
     *
     * @param suggestWeightRangeId 主键
     * @return 倡议权数范围详细信息
     */
    @Override
    public SuggestWeightRangeVo getBySuggestWeightRangeId(Long suggestWeightRangeId) {
        if (suggestWeightRangeId == null) {
            return new SuggestWeightRangeVo();
        }
        SuggestWeightRange tSuggestWeightRange = baseMapper.selectById(suggestWeightRangeId);
        return tSuggestWeightRange2Vo(tSuggestWeightRange);
    }

    /**
     * 新增倡议权数范围
     *
     * @param suggestWeightRangeDto 倡议权数范围
     * @return 主键
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long add(SuggestWeightRangeDto suggestWeightRangeDto) {
        SuggestWeightRange tSuggestWeightRange = BeanUtil.copyProperties(suggestWeightRangeDto, SuggestWeightRange.class);
        save(tSuggestWeightRange);
        return tSuggestWeightRange.getSuggestWeightRangeId();
    }

    /**
     * 初始化倡议权数
     *
     * @param tSuggest
     */
    @Override
    public Integer initSuggestWeightRanges(Suggest tSuggest) {
        Long suggestId = tSuggest.getSuggestId();
        Long complexId = tSuggest.getComplexId();
        JsonResult<List<HouseObligeeSimple>> jsonResult = houseObligeeService.queryObligeesByComplexId(complexId);
        List<HouseObligeeSimple> houseObligeeVos = jsonResult.getCheckedData();
        if (CollUtil.isEmpty(houseObligeeVos)) {
            return 0;
        }
        List<String> pjIdNumbers = houseObligeeVos.stream().map(HouseObligeeSimple::getPjIdNumber).distinct().collect(Collectors.toList());
        List<SuggestWeightRange> weightRanges = pjIdNumbers.stream().map(i -> {
            SuggestWeightRange range = new SuggestWeightRange();
            range.setSuggestId(suggestId);
            range.setObligeeIds(i);
            range.setSuggestResponseStatus(DictConstant.SuggestResponseStatusType.UNRESPONSE);
            return range;
        }).collect(Collectors.toList());
        saveBatch(weightRanges);
        return weightRanges.size();
    }

    /**
     * 修改倡议权数范围
     *
     * @param suggestWeightRangeDto 倡议权数范围
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean update(SuggestWeightRangeDto suggestWeightRangeDto) {
        SuggestWeightRange tSuggestWeightRange = BeanUtil.copyProperties(suggestWeightRangeDto, SuggestWeightRange.class);
        return updateById(tSuggestWeightRange);
    }

    /**
     * 删除倡议权数范围
     *
     * @param suggestWeightRangeIds 主键列表
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteByIds(List<Long> suggestWeightRangeIds) {
        return removeBatchByIds(suggestWeightRangeIds);
    }

    /**
     * 撤销响应权数
     *
     * @param suggestResponseId
     */
    @Override
    public void cancelWeight(Long suggestResponseId) {
        SuggestResponse suggestReponse = suggestResponseService.getById(suggestResponseId);
        String responserIdNumber = suggestReponse.getResponserIdNumber();
        Long suggestId = suggestReponse.getSuggestId();
        // 查询相关权数（当前响应产生的权数）
        LambdaQueryWrapper<SuggestWeightRange> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SuggestWeightRange::getSuggestResponseId, suggestResponseId)
                .eq(SuggestWeightRange::getSuggestId, suggestId);
        List<SuggestWeightRange> weightRanges = list(wrapper);

        String obligeeIds = null;
        List<String> split = null;
        List<String> otherIds = null;
        List<Long> clearList = new ArrayList<>();
        List<SuggestWeightRange> updateList = new ArrayList<>();
        for (SuggestWeightRange range : weightRanges) {
            obligeeIds = range.getObligeeIds();
            split = StrUtil.split(obligeeIds, ",");
            // 其他权利人
            otherIds = split.stream().filter(id -> !id.equals(responserIdNumber)).collect(Collectors.toList());
            if (CollUtil.isEmpty(otherIds)) {
                clearList.add(range.getSuggestWeightRangeId());
                continue;
            }
            // 其他权利人的响应
            LambdaQueryWrapper<SuggestResponse> responseWrapper = new LambdaQueryWrapper<>();
            responseWrapper.eq(SuggestResponse::getSuggestId, suggestId)
                    .in(SuggestResponse::getResponserIdNumber, otherIds)
                    .eq(SuggestResponse::getSuggestResponseStatus, DictConstant.SuggestResponseStatusType.RESPONSE)
                    .orderByDesc(BaseDO::getCreateTime);
            List<SuggestResponse> tSuggestReponses = suggestResponseService.list(responseWrapper);
            if (CollUtil.isEmpty(tSuggestReponses)) {
                clearList.add(range.getSuggestWeightRangeId());
            } else {
                SuggestWeightRange updateObj = new SuggestWeightRange();
                updateObj.setSuggestWeightRangeId(range.getSuggestWeightRangeId());
                updateObj.setSuggestResponseId(tSuggestReponses.get(0).getSuggestResponseId());
                updateList.add(updateObj);
            }
        }
        // 修改为未响应状态
        clearList.forEach(id -> {
            LambdaUpdateWrapper<SuggestWeightRange> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(SuggestWeightRange::getSuggestWeightRangeId, id)
                    .set(SuggestWeightRange::getSuggestResponseStatus, DictConstant.SuggestResponseStatusType.UNRESPONSE)
                    .set(SuggestWeightRange::getSuggestResponseId, null);
            update(updateWrapper);
        });
        if (CollUtil.isNotEmpty(updateList)) {
            updateBatchById(updateList);
        }

    }

    /**
     * 更新响应权数
     *
     * @param tSuggestReponse
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateWeight(SuggestResponse tSuggestReponse) {
        Long suggestResponseId = tSuggestReponse.getSuggestResponseId();
        String responserIdNumber = tSuggestReponse.getResponserIdNumber();
        //身份证加密判断
        if (StrUtil.isNotBlank(responserIdNumber)) {
            responserIdNumber = encryptionService.encrypt(responserIdNumber, EncryptionAlgorithm.SM4).toUpperCase();
        }
        // 查询相关权数
        LambdaQueryWrapper<SuggestWeightRange> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(SuggestWeightRange::getObligeeIds, responserIdNumber)
                .eq(SuggestWeightRange::getSuggestId, tSuggestReponse.getSuggestId());
        List<SuggestWeightRange> weightRanges = list(wrapper);
        String finalResponserIdNumber = responserIdNumber;
        List<Long> ids = weightRanges.stream()
                .filter(i -> {
                    String obligeeIds = i.getObligeeIds();
                    List<String> split = StrUtil.split(obligeeIds, ",");
                    return split.contains(finalResponserIdNumber);
                }).map(SuggestWeightRange::getSuggestWeightRangeId)
                .collect(Collectors.toList());
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        LambdaUpdateWrapper<SuggestWeightRange> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(SuggestWeightRange::getSuggestResponseStatus, DictConstant.SuggestResponseStatusType.RESPONSE)
                .set(SuggestWeightRange::getSuggestResponseId, suggestResponseId)
                .in(SuggestWeightRange::getSuggestWeightRangeId, ids);
        update(updateWrapper);
        //更新倡议结果
        suggestService.updateSuggestResult(Collections.singletonList(tSuggestReponse.getSuggestId()));
    }

    private SuggestWeightRangeVo tSuggestWeightRange2Vo(SuggestWeightRange tSuggestWeightRange) {
        SuggestWeightRangeVo suggestWeightRangeVo = new SuggestWeightRangeVo();
        BeanUtil.copyProperties(tSuggestWeightRange, suggestWeightRangeVo);
        return suggestWeightRangeVo;
    }

    private BigDecimal calculateWeight(Long complexId, String idNumber) {
        // 查询小区全体业主
        JsonResult<List<HouseObligeeSimple>> jsonResult = houseObligeeService.queryObligeesByComplexId(complexId); // TODO 查询远程
        List<HouseObligeeSimple> houseObligeeList = jsonResult.getCheckedData();
        
        if (houseObligeeList == null || houseObligeeList.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return BigDecimal.ZERO;
    }
}
