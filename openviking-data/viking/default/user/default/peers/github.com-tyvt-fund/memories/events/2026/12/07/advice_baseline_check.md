# Summary
On 2026-12-07, the assistant compared `advice_engine.js` `computeCard` output against the Python baseline sidecar JSON at identical inputs. For 000688 with `changePct=-0.0066`, signal 观望, passed flags [True, False, True, True, True], and amount 53 matched exactly. A batch check of all 7 codes showed signal and amount matched for all 7, but `passed` flags differed for 930955, H30269, 000922, and SPX (the dividend-ladder/trend cases); the specific differing conditions remained unresolved at handoff.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=github.com-tyvt-fund]**: Fix verified: selecting 科创50 now renders "000688 科创50" card with 5 conditions and live quote. The dropdown→card binding works.

Now the baseline comparison (item 6): compare JS `computeCard` output vs the Python baseline JSON at fixed price. Let me get the baseline structure and a JS computeCard result at the same fixed price:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
KEYS= ['H30269', '000922', '930955', '000688', '399006', 'NDX', 'SPX']
000688 signal= 观望 passed= [True, False, True, True, True] amount= 53

[exit code: 0]
**user [peer=github.com-tyvt-fund]**: "{\"signal\":\"观望\",\"passed\":[true,false,true,true,true],\"amount\":50,\"baseClose\":1361.08}"
**assistant [peer=github.com-tyvt-fund]**: Signal and all 5 `passed` flags match exactly. Amount differs (JS 50 @ flat baseline vs Python 53) because I fed `pct=0` while Python used a live price. Let me extract the price Python used and re-run JS at the identical input for a true apples-to-apples check:
**user [peer=github.com-tyvt-fund]**: [cwd: resolvedFrom="D:\\repository\\fund"; cwdSource="workingDirectory"]
keys= ['code', 'name', 'title', 'signal', 'signalClass', 'changePct', 'mult', 'amount', 'reason', 'priceDisplay', 'conditions', 'tencentSymbol']
price= None baseClose= None changePct= -0.0066 mult= 1.066
detail0= 99.03%（需≥54%）

[exit code: 0]
**assistant [peer=github.com-tyvt-fund]**: Python used `changePct=-0.0066` → `mult=1.066` → `amount=53`. Let me feed JS the identical pct for the true comparison:
**user [peer=github.com-tyvt-fund]**: "{\"signal\":\"观望\",\"passed\":[true,false,true,true,true],\"amount\":53,\"mult\":1.07,\"changePct\":-0.0066}"
**assistant [peer=github.com-tyvt-fund]**: Exact match at identical input: signal `观望`, passed `[T,F,T,T,T]`, amount `53`. Baseline comparison passes for 000688. Let me batch-check all 7 codes at their baseline `changePct` in one eval against the JSON, to close item 6 fully:
**user [peer=github.com-tyvt-fund]**: "{\"399006\":{\"sigOK\":true,\"passOK\":true,\"amtOK\":true,\"js\":[\"买入\",56],\"py\":[\"买入\",56]},\"930955\":{\"sigOK\":true,\"passOK\":false,\"amtOK\":true,\"js\":[\"观望\",44],\"py\":[\"观望\",44]},\"H30269\":{\"sigOK\":true,\"passOK\":false,\"amtOK\":true,\"js\":[\"观望\",50],\"py\":[\"观望\",50]},\"000922\":{\"sigOK\":true,\"passOK\":false,\"amtOK\":true,\"js\":[\"观望\",46],\"py\":[\"观望\",46]},\"000688\":{\"sigOK\":true,\"passOK\":true,\"amtOK\":true,\"js\":[\"观望\",53],\"py\":[\"观望\",53]},\"NDX\":{\"sigOK\":true,\"passOK\":true,\"amtOK\":true,\"js\":[\"买入\",63],\"py\":[\"买入\",63]},\"SPX\":{\"sigOK\":true,\"passOK\":false,\"amtOK\":true,\"js\":[\"买入\",57],\"py\":[\"买入\",57]}}"
**assistant [peer=github.com-tyvt-fund]**: Signal and amount match all 7, but `passed` flags differ for 4 codes (930955, H30269, 000922, SPX) — all the dividend-ladder / trend cases. Need to inspect which exact condition differs. Let me get the per-condition diff:

<!-- MEMORY_FIELDS
{
  "event_name": "advice_baseline_check",
  "goal": "Compare card outputs",
  "summary": "On 2026-12-07, the assistant compared `advice_engine.js` `computeCard` output against the Python baseline sidecar JSON at identical inputs. For 000688 with `changePct=-0.0066`, signal 观望, passed flags [True, False, True, True, True], and amount 53 matched exactly. A batch check of all 7 codes showed signal and amount matched for all 7, but `passed` flags differed for 930955, H30269, 000922, and SPX (the dividend-ladder/trend cases); the specific differing conditions remained unresolved at handoff.",
  "ranges": "107-117",
  "source_extraction_id": "b5732c6ddc2b419c92b68bb17c0a4c3c",
  "version": 1,
  "memory_type": "events"
}
-->