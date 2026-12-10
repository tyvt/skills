package com.zhishu.autonomy.api.ownerCommitteeUser.factory;


import com.zhishu.autonomy.api.ownerCommitteeUser.RemoteOwnerCommitteeUserService;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.system.api.user.domain.OperableProjectVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;

import java.util.List;


@Slf4j
public class RemoteOwnerCommitteeUserFallbackFactory implements FallbackFactory<RemoteOwnerCommitteeUserService> {

    @Override
    public RemoteOwnerCommitteeUserService create(Throwable cause) {
        return new RemoteOwnerCommitteeUserService() {
            @Override
            public JsonResult<List<OperableProjectVo>> operableProjectList(){
                return JsonResult.fail("获取可操作物业管理区域失败:" + cause.getMessage());
            }
        };
    }
}
