package com.zhishu.autonomy.api.publicity.factory;


import com.zhishu.autonomy.api.publicity.RemotePublicityService;
import com.zhishu.autonomy.api.publicity.domain.PublicityDto;
import com.zhishu.autonomy.api.publicity.domain.PublicityVo;
import com.zhishu.common.web.domain.JsonResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;

import java.util.List;


@Slf4j
public class RemotePublicityFallbackFactory implements FallbackFactory<RemotePublicityService> {

    @Override
    public RemotePublicityService create(Throwable cause) {
        return new RemotePublicityService() {

            @Override
            public JsonResult<PublicityVo> queryByPublicityId(Long publicityId) {
                log.error("查询公示失败", cause);
                return JsonResult.fail("查询公示失败");
            }

            @Override
            public JsonResult<List<PublicityVo>> listPublicity(PublicityVo publicityVo) {
                return null;
            }

            @Override
            public JsonResult<String> getConclusion(String publicityType, Long relBusinessId) {
                RemotePublicityFallbackFactory.log.error("查询公示失败", cause);
                return JsonResult.fail("查询公示失败");
            }

            @Override
            public JsonResult<Long> add(PublicityDto dto) {
                return JsonResult.fail("新增公示失败");
            }

            @Override
            public JsonResult<Boolean> updateOldToCancel(Long oldPublicityId) {
                return JsonResult.fail("更新公示为撤销失败");
            }
        };
    }
}
