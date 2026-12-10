package com.zhishu.autonomy.suggest.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.suggest.domain.*;
import com.zhishu.autonomy.suggestTopic.domain.SuggestTopicQueryDto;
import com.zhishu.common.core.validate.group.Insert;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import com.zhishu.property.api.ctUserIdentity.domain.CtUserIdentityByConfirmUserIdNumberListVo;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.math.BigDecimal;
import java.util.List;

/**
 * 倡议Service接口
 *
 * @author zhishu
 * @date 2023-08-11
 */
public interface SuggestService extends IService<Suggest> {

    /**
     * 查询倡议列表
     * @param queryDto 倡议查询对象
     * @return 倡议列表
     */
    List<SuggestVo> list(SuggestQueryDto queryDto);

    /**
     * 获取倡议列表
     * @param queryDto
     * @return
     */
    List<SuggestAppVo> listByComplexIdAndStatus(AppSuggestQueryDto queryDto);

    /**
     * 获取议题列表
     * @return
     */
    List<SuggestAppVo> listSuggestTopic();


    /**
     * App新增倡议
     */
    Boolean addAppSuggest(AppSuggestDto suggestDto);

    /**
     * App依据倡议ID判断当前前登录人是否已响应
     */
    HasRespondInfo hasResponded(Long suggestId);


    /**
     * 分页查询倡议列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 倡议查询对象
     * @return 倡议列表
     */
    IPage<SuggestListVo> page(Integer pageNum, Integer pageSize, SuggestQueryDto queryDto);

    /**
     * 获取倡议详细信息
     * @param suggestId 主键
     * @return 倡议详细信息
     */
    SuggestVo getBySuggestId(Long suggestId);

   /**
     * 新增倡议
     * @param suggestDto 倡议
     * @return 主键
     */
    Long add(SuggestDto suggestDto);

   /**
     * 修改倡议
     * @param suggestDto 倡议
     * @return true:成功；false:失败
     */
    Boolean update(SuggestDto suggestDto);

    /**
     * 更新倡议结果
     * @param suggestIds
     */
    void updateSuggestResult(List<Long> suggestIds);

    /**
     *  关闭倡议
     * @param suggestCloseDto
     * @return
     */
    int closeSuggest(SuggestCloseDto suggestCloseDto);

    /**
     *  撤回倡议
     * @param suggestCancelDto
     * @return
     */
    int cancelSuggest(SuggestCancelDto suggestCancelDto);


    /**
     *  撤回倡议
     * @param suggestCancelDto
     * @return
     */
    Boolean oneKeyCancelSuggest(SuggestCancelDto suggestCancelDto);

    /**
     *  重新发起倡议
     * @param suggestDto
     * @return
     */
    SuggestRestartVo reissueSuggest(SuggestDto suggestDto);

    /**
     * 删除倡议
     * @param suggestIds 主键列表
     * @return true:成功；false:失败
     */
    Boolean deleteByIds(List<Long> suggestIds);

    /**
     * 提交备案申请
     *
     * @param dto
     */
    void submit(SubmitInfoDto dto);

    /**
     * 审批备案申请
     *
     * @param dto
     */
    void approval(ApprovalInfoDto dto);

    /**
     * 根据certNumber查询
     * @param certNumber
     * @return
     */
    List<CtUserIdentityByConfirmUserIdNumberListVo> getOwnerHouse(String certNumber);
    /**
     * 倡议成功，权数占比必须大于20%
     *
     * @return
     */
    BigDecimal suggestSuccessConfig();

    void finish(Suggest tSuggest);

    void checkSuggestResponseIsOwner(SuggestResponseIsOwnerDto responseIsOwnerDto);
}
