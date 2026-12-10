package com.zhishu.autonomy.api.ownerCommitteeUser;

import com.zhishu.autonomy.api.ownerCommitteeUser.factory.RemoteOwnerCommitteeUserFallbackFactory;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.system.api.user.domain.OperableProjectVo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(
        contextId = "remoteOwnerCommitteeUserService",
        value = "${feign-service.autonomy:zhi2-autonomy}",
        fallbackFactory = RemoteOwnerCommitteeUserFallbackFactory.class
)
public interface RemoteOwnerCommitteeUserService {
    /**
     * 查询业委会、物管会、监委会用户关联的物业管理区域
     *
     * @return
     */
    @GetMapping("/v2.0/autonomy/ownerCommitteeUser/operableProjectList")
    JsonResult<List<OperableProjectVo>> operableProjectList();
}
