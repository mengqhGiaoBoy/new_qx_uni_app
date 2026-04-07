package io.dcloud.uniapp.wxapi;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;

/**
 * 微信支付/分享回调 Activity
 * 需要将 your_package_name 替换为你的应用包名
 */
public class WXEntryActivity extends Activity implements IWXAPIEventHandler {

    private IWXAPI api;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 替换为你的微信 AppID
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
        finish();
    }

    @Override
    public void onResp(BaseResp resp) {
        // 支付结果处理
        // resp.errCode == 0 表示成功
        // resp.errCode == -1 表示错误
        // resp.errCode == -2 表示用户取消
        finish();
    }
}
