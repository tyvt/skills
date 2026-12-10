package com.zhishu.autonomy.publicity.service;

import com.zhishu.autonomy.publicity.domain.PublicityInfo;

/**
 * @author zhishu
 * @date 2023-11-27 09:31
 */
public interface PublicityCallbackService {

    /**
     * 根据公示新增更新
     * @param publicityInfo
     * @return
     */
    void updateOfAddPublicity(PublicityInfo publicityInfo);

    /**
     * 根据公示结论更新
     * @param publicityInfo
     * @return
     */
    void updateOfPublicityResult(PublicityInfo publicityInfo);

    /**
     * 根据公示删除更新
     * @param publicityInfo
     * @return
     */
    void updateOfDelPublicity(PublicityInfo publicityInfo);

    /**
     * 根据公示更新
     * @param publicityInfo
     * @return
     */
    void updateOfPublicityRecord(PublicityInfo publicityInfo);
}
