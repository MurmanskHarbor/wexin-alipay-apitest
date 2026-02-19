package com.shaoyuan.wechatapitest;

import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.shaoyuan.wechatapitest.utils.AlipayBrowserUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("dev")
public class WechatApItestApplicationTests {
    @Value("${alipay.config.prkey}")
    private String private_key;
    @Value("${alipay.config.pbkey}")
    private String public_key;
    @Value("${alipay.config.appid}")
    private String app_id;
    @Value("${alipay.config.gatewayurl}")
    private String gateway_url;
    @Value("${alipay.config.notifyurl}")
    private String notify_url;
    @Value("${alipay.config.returnurl}")
    private String return_url;

    private AlipayClient alipayClient;

    @BeforeEach
    public void init() {
        this.alipayClient = new DefaultAlipayClient(gateway_url,
                app_id,
                private_key,
                "json",
                "utf-8",
                public_key,
                "RSA2");
    }
    @Test
    public void testAlipayClient() {
        AlipayTradePagePayRequest alipayTradePagePayRequest = new AlipayTradePagePayRequest();
        alipayTradePagePayRequest.setReturnUrl(return_url);
        alipayTradePagePayRequest.setNotifyUrl(notify_url);
        alipayTradePagePayRequest.setBizContent("{" +
                "    \"out_trade_no\":\"ceshi20260209\"," +
                "    \"product_code\":\"FAST_INSTANT_TRADE_PAY\"," +
                "    \"subject\":\"测试商品2\"," +
                "    \"total_amount\":0.01" +
                "  }");
        try {
            String body = alipayClient.pageExecute(alipayTradePagePayRequest).getBody();
            AlipayBrowserUtil.openInBrowser(body);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
