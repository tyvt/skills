package com.zhishu.autonomy.decisionResponse.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.decisionResponse.domain.DecisionResponse;
import com.zhishu.autonomy.decisionResponse.domain.DecisionResponseImportVo;
import com.zhishu.autonomy.decisionResponse.domain.DecisionResponseManageVo;
import com.zhishu.autonomy.decisionResponse.domain.DecisionResponseVo;

import java.util.List;

/**
 * 决策记录Service接口
 *
 * @author zhishu
 * @date 2022-06-24
 */
public interface DecisionResponseService extends IService<DecisionResponse> {

    /**
     * 查询决策记录
     *
     * @param decisionResponseId 决策记录主键
     * @return 决策记录
     */
    public DecisionResponse getByDecisionResponseId(Long decisionResponseId);

    /**
     * 查询决策记录列表
     *
     * @param decisionResponse 决策记录
     * @return 决策记录集合
     */
    public List<DecisionResponse> list(DecisionResponse decisionResponse);

    /**
     * 新增决策记录
     *
     * @param decisionResponse 决策记录
     * @return 结果
     */
    public int add(DecisionResponse decisionResponse);

    /**
     * 修改决策记录
     *
     * @param decisionResponse 决策记录
     * @return 结果
     */
    public int update(DecisionResponse decisionResponse);

    /**
     * 批量删除决策记录
     *
     * @param decisionResponseIds 需要删除的决策记录主键集合
     * @return 结果
     */
    public int deleteByDecisionResponseIds(Long[] decisionResponseIds);

    /**
     * 删除决策记录信息
     *
     * @param decisionResponseId 决策记录主键
     * @return 结果
     */
    public int deleteByDecisionResponseIdId(Long decisionResponseId);

    void importDecisionResponse(List<DecisionResponseImportVo> importVos, String decisionCode);

    DecisionResponseVo getInfoForApp(Long decisionResponseId);

    void addManage(DecisionResponseManageVo decisionResponseManageVo);

    void updateManage(DecisionResponseManageVo decisionResponseManageVo);
}
