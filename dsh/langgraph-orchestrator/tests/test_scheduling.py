"""分时定价与规划质量兜底测试。

时间是系统边界：测试通过注入 now 模拟峰时/谷时，不 mock 路由器自身。
"""
import sys
from datetime import datetime
from pathlib import Path
from types import SimpleNamespace

sys.path.insert(0, str(Path(__file__).resolve().parent.parent))

from src.config import (
    DeepSeekPeakHours,
    GatewayConfig,
    ModelSpec,
    OrchestratorConfig,
    SchedulingConfig,
    ToolSpec,
)
from src.graph import plan_needs_fallback
from src.router import ModelRouter

PEAK = datetime(2026, 11, 10, 10, 0)   # 周二 10:00，落在 09:00-12:00
OFF = datetime(2026, 11, 10, 13, 0)    # 周二 13:00，午休谷时
WEEKEND = datetime(2026, 11, 14, 10, 0)  # 周六

FLASH = "auto/deepseek-v4.1-flash"
GLM = "workbuddy/glm-5.3-flash"
HY3 = "workbuddy-ai/hy3"
# Cursor 系列已移除（2026-11-12），用网关内非 Cursor 模型代替作第 4 位兵底。
ZAI = "autoclaw-cn/zai_glm-5.3-flash"


def scheduling(**over):
    base = dict(
        deepseek_peak_hours=DeepSeekPeakHours(
            weekdays=[1, 2, 3, 4, 5],
            peak_periods=["09:00-12:00", "14:00-18:00"],
        ),
        planner_use_free_hy3=True,
        peak_use_glm_as_fallback=True,
    )
    base.update(over)
    return SchedulingConfig(**base)


def reader_cfg(sched):
    tool = ToolSpec(
        name="file_reader", description="read",
        models=[ModelSpec(model=m) for m in (FLASH, GLM, HY3, ZAI)],
    )
    return OrchestratorConfig(
        gateway=GatewayConfig(max_retries_per_model=0),
        defaults_temperature=0.2, defaults_max_tokens=64,
        tools={"file_reader": tool},
        scheduling=sched,
    )


class RecordingClient:
    def __init__(self):
        self.calls = []

        class Completions:
            def create(_, model, messages, temperature, max_tokens, timeout):
                self.calls.append(model)
                return SimpleNamespace(
                    choices=[SimpleNamespace(message=SimpleNamespace(content=f"OK::{model}"))]
                )

        self.chat = SimpleNamespace(completions=Completions())


def effective(cfg, tool, now):
    return [m.model for m in ModelRouter(cfg)._get_effective_models(tool, now=now)]


class FailingFirstClient:
    """第一个模型总是失败，第二个成功；记录每个模型被调用的次数。"""

    def __init__(self, fail_model):
        self.calls = []
        self.fail_model = fail_model

        class Completions:
            def create(_, model, messages, temperature, max_tokens, timeout):
                self.calls.append(model)
                if model == self.fail_model:
                    raise RuntimeError("simulated failure")
                return SimpleNamespace(
                    choices=[SimpleNamespace(message=SimpleNamespace(content=f"OK::{model}"))]
                )

        self.chat = SimpleNamespace(completions=Completions())


def test_max_retries_zero_tries_each_model_once():
    """max_retries_per_model=0 必须 fail-fast：单模型只试 1 次就降级。

    回归防护：值 0 不能被当成「未设置」而回退到默认重试次数。
    依据 router.py:216 的 range(max_retries_per_model + 1)。
    """
    client = FailingFirstClient(fail_model=FLASH)
    cfg = reader_cfg(scheduling())
    cfg.gateway.max_retries_per_model = 0
    res = ModelRouter(cfg, client=client).run_tool(
        "file_reader", [{"role": "user", "content": "hi"}], now=OFF
    )
    assert res.ok and res.model_used == GLM, (res.model_used, client.calls)
    # FLASH 只应被调用 1 次（无同模型重试），随后直接切到 GLM。
    assert client.calls == [FLASH, GLM], client.calls


def test_max_retries_one_tries_same_model_twice():
    """对照组：max_retries_per_model=1 时单模型试 2 次，证明 0 确实是 fail-fast。"""
    client = FailingFirstClient(fail_model=FLASH)
    cfg = reader_cfg(scheduling())
    cfg.gateway.max_retries_per_model = 1
    res = ModelRouter(cfg, client=client).run_tool(
        "file_reader", [{"role": "user", "content": "hi"}], now=OFF
    )
    assert res.ok and res.model_used == GLM, (res.model_used, client.calls)
    assert client.calls == [FLASH, FLASH, GLM], client.calls


def test_peak_skips_deepseek_flash():
    models = effective(reader_cfg(scheduling()), "file_reader", PEAK)
    assert models[0] == GLM, models
    assert FLASH not in models, models
    assert models == [GLM, ZAI, HY3], models


def test_offpeak_keeps_original_order():
    models = effective(reader_cfg(scheduling()), "file_reader", OFF)
    assert models == [FLASH, GLM, HY3, ZAI], models


def test_weekend_is_offpeak():
    models = effective(reader_cfg(scheduling()), "file_reader", WEEKEND)
    assert models[0] == FLASH, models


def test_strategy_off_keeps_pool_at_peak():
    models = effective(
        reader_cfg(scheduling(peak_use_glm_as_fallback=False)), "file_reader", PEAK
    )
    assert models[0] == FLASH, models


def test_run_tool_uses_glm_at_peak():
    client = RecordingClient()
    router = ModelRouter(reader_cfg(scheduling()), client=client)
    res = router.run_tool(
        "file_reader", [{"role": "user", "content": "hi"}], now=PEAK
    )
    assert res.ok and res.model_used == GLM, (res.model_used, client.calls)
    assert client.calls == [GLM], client.calls


def test_force_model_bypasses_pool():
    client = RecordingClient()
    router = ModelRouter(reader_cfg(scheduling()), client=client)
    res = router.run_tool(
        "file_reader", [{"role": "user", "content": "hi"}],
        force_model="autoclaw-cn/zai_glm-5.3-flash", now=PEAK,
    )
    assert res.model_used == "autoclaw-cn/zai_glm-5.3-flash", res.model_used
    assert client.calls == ["autoclaw-cn/zai_glm-5.3-flash"], client.calls


def test_plan_fallback_triggers():
    assert plan_needs_fallback("", [], "改一下文案") is True          # 解析失败
    assert plan_needs_fallback("[not json", [], "任务") is True       # 解析失败
    assert plan_needs_fallback("[]", [], "任务") is True               # 0 步
    hard = "这个死锁问题需要深度推理"
    assert plan_needs_fallback(
        '[{"tool":"file_reader","instruction":"x"}]',
        [{"tool": "file_reader", "instruction": "x"}],
        hard,
    ) is True
    assert plan_needs_fallback(
        '[{"tool":"file_reader","instruction":"x"}]',
        [{"tool": "file_reader", "instruction": "x"}],
        "读一下 README",
    ) is False


def main():
    tests = [v for k, v in sorted(globals().items()) if k.startswith("test_")]
    for t in tests:
        t()
        print(f"[PASS] {t.__name__}")
    print(f"\nALL {len(tests)} SCHEDULING TESTS PASSED")


if __name__ == "__main__":
    main()
