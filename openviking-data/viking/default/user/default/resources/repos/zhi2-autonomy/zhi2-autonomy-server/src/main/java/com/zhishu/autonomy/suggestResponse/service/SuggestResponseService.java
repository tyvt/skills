package com.zhishu.autonomy.suggestResponse.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.suggestResponse.domain.*;

import java.util.List;

/**
 * 倡议响应Service接口
 *
 * @author zhishu
 * @date 2023-08-11
 */
public interface SuggestResponseService extends IService<SuggestResponse> {

    /**
     * 查询倡议响应列表
     * @param queryDto 倡议响应查询对象
     * @return 倡议响应列表
     */
    List<SuggestResponseVo> list(SuggestResponseQueryDto queryDto);

    /**
     * 分页查询倡议响应列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 倡议响应查询对象
     * @return 倡议响应列表
     */
    IPage<SuggestResponseListVo> page(Integer pageNum, Integer pageSize, SuggestResponseQueryDto queryDto);

    /**
     * 获取倡议响应详细信息
     * @param suggestResponseId 主键
     * @return 倡议响应详细信息
     */
    SuggestResponseVo getBySuggestResponseId(Long suggestResponseId);

   /**
     * 新增倡议响应
     * @param suggestResponseDto 倡议响应
     * @return 主键
     */
    Long add(SuggestResponseSaveDto suggestResponseDto);

    /**
     * 删除倡议响应
     * @param suggestResponseIds 主键列表
     * @return true:成功；false:失败
     */
    Boolean deleteByIds(List<Long> suggestResponseIds);

    /**
     * 撤回倡议响应
     * @param suggestResponseDto 撤回倡议响应
     * @return true:成功；false:失败
     */
    int cancelSuggestResponse(SuggestResponseDto suggestResponseDto);

    /**
     * App倡议响应
     * @param appSuggestResponseDto App倡议响应
     * @return 主键
     */
    Boolean appSuggestResponse(AppSuggestResponseDto appSuggestResponseDto);

}
