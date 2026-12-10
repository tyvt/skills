package com.zhishu.autonomy.api.ownerCommitteeVersion.factory;
import com.zhishu.autonomy.api.ownerCommitteeVersion.RemoteOwnerCommitteeVersionService;
import com.zhishu.autonomy.api.ownerCommitteeVersion.domain.OwnerCommitteeVersionApiVo;
import com.zhishu.autonomy.api.ownerCommitteeVersion.domain.OwnerCommitteeVersionStatisticsDto;
import com.zhishu.common.web.domain.JsonResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;

import java.util.List;
@Slf4j
public class RemoteOwnerCommitteeVersionFallbackFactory  implements FallbackFactory<RemoteOwnerCommitteeVersionService> {
    @Override
    public RemoteOwnerCommitteeVersionService create(Throwable cause) {
        return new RemoteOwnerCommitteeVersionService() {

            @Override
            public JsonResult<List<OwnerCommitteeVersionStatisticsDto>> countByRegionCode(String region) {
                return JsonResult.fail("查询业委会失败");
            }

            @Override
            public JsonResult<List<OwnerCommitteeVersionApiVo>> queryOwnerCommitteeVersionListByComplexId(Long complexId, String businessType) {
                return JsonResult.fail("查询业委会失败");
            }

            @Override
            public JsonResult<OwnerCommitteeVersionStatisticsDto> countByComplexIdList(List<Long> complexIdList) {
                return JsonResult.fail("查询业主自治统计数据失败");
            }
        };
    }
}
