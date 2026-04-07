package io.dcloud.uniapp.wxapi;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;

/**
 * 微信支付回调 Activity
 */
public class WXPayEntryActivity extends Activity implements IWXAPIEventHandler {

    private IWXAPI api;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        api = WXAPIFactory.createWXAPI(this, "替换为你的微信AppID");
        api.handleIntent(getIntent(), this);
    }

    @Override
    protected void onNewIntent(android.content.Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        api.handleIntent(intent, this);
    }

    @Override
    public void onReq(BaseReq req) {
        // 来自微信的请求
    }

    @Override
    public void onResp(BaseResp resp) {
        // resp.errCode == 0 表示支付成功
        // resp.errCode == -1 表示支付失败
        // resp.errCode == -2 表示用户取消支付
        if (resp.getType() == ConstantsAPI.COMMAND_PAY_BY_WX) {
            // 处理支付结果回调
            // 可以通过 uni.navigateTo 或事件通知前端
        }
        finish();
    }
}
