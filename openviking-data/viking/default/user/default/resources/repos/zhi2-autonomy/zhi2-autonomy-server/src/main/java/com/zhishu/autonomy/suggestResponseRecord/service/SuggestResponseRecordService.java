package com.zhishu.autonomy.suggestResponseRecord.service;

import java.util.List;

import com.zhishu.autonomy.suggestResponseRecord.domain.SuggestResponseRecord;
import com.zhishu.autonomy.suggestResponseRecord.domain.SuggestResponseRecordDto;
import com.zhishu.autonomy.suggestResponseRecord.domain.SuggestResponseRecordQueryDto;
import com.zhishu.autonomy.suggestResponseRecord.domain.SuggestResponseRecordSaveDto;
import com.zhishu.autonomy.suggestResponseRecord.domain.SuggestResponseRecordListDto;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;

/**
 * 倡议响应记录Service接口
 *
 * @author zhishu
 * @date 2026-05-21
 */
public interface SuggestResponseRecordService extends IService<SuggestResponseRecord> {

    /**
     * 查询倡议响应记录列表
     * @param queryDto 倡议响应记录查询对象
     * @return 倡议响应记录列表
     */
    List<SuggestResponseRecordListDto> list(SuggestResponseRecordQueryDto queryDto);

    /**
     * 分页查询倡议响应记录列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 倡议响应记录查询对象
     * @return 倡议响应记录列表
     */
    IPage<SuggestResponseRecordListDto> page(Integer pageNum,Integer pageSize,SuggestResponseRecordQueryDto queryDto);

    /**
     * 获取倡议响应记录详细信息
     * @param id 主键
     * @return 倡议响应记录详细信息
     */
    SuggestResponseRecordDto getById(Long id);

    /**
     * 新增倡议响应记录
     * @param suggestResponseRecordSaveDto 倡议响应记录
     * @return 主键
     */
    Long add(SuggestResponseRecordSaveDto suggestResponseRecordSaveDto);

    /**
     * 修改倡议响应记录
     * @param suggestResponseRecordSaveDto 倡议响应记录
     * @return true:成功；false:失败
     */
    Boolean update(SuggestResponseRecordSaveDto suggestResponseRecordSaveDto);

    /**
     * 删除倡议响应记录
     * @param ids 主键列表
     * @return true:成功；false:失败
     */
    Boolean deleteByIds(List<Long> ids);

}
