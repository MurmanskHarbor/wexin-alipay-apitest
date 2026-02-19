package com.shaoyuan.wechatapitest.controller;

import com.alibaba.fastjson.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.domain.AlipayTradePagePayModel;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.alipay.api.response.AlipayTradePagePayResponse;
import com.shaoyuan.wechatapitest.utils.AlipayBrowserUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/alipay")
public class AlipayTestController {
    @Value("${alipay.config.notifyurl}")
    private String notify_url;
    @Value("${alipay.config.returnurl}")
    private String return_url;
    @Autowired
    private AlipayClient alipayClient;

    @PostMapping("/notify")
    public String handleAlipayNotification() {
        // 处理支付宝异步通知的逻辑
        // 这里可以解析支付宝发送的参数，验证签名，并根据业务需求进行相应的处理
        return "success"; // 返回给支付宝，表示通知已成功处理
    }

    @GetMapping(value = "/pay", produces = "text/html;charset=utf-8")
    public String testAlipayClient() {
// 1. 创建请求对象
        AlipayTradePagePayRequest request = new AlipayTradePagePayRequest();

        // 2. 设置同步跳转和异步通知地址
        request.setReturnUrl(return_url);
        request.setNotifyUrl(notify_url);

        // 3. 使用 Model 填充参数（官方推荐，最稳健）
        AlipayTradePagePayModel model = new AlipayTradePagePayModel();
        // 动态生成订单号，防止“订单号重复”导致的 SYSTEM_ERROR
        model.setOutTradeNo("ORDER_" + System.currentTimeMillis());
        model.setTotalAmount("0.01"); // 金额必须是字符串格式
        model.setSubject("测试商品支付-2026");
        model.setProductCode("FAST_INSTANT_TRADE_PAY"); // 必须固定为此值

        request.setBizModel(model);

        try {
            // 4. 执行请求并捕获详细响应
            AlipayTradePagePayResponse response = alipayClient.pageExecute(request);

            if (response.isSuccess()) {
                System.out.println("✅ 支付宝请求成功，准备跳转...");
                return response.getBody(); // 返回生成的自动提交表单 HTML
            } else {
                // 如果报错了，这里的 subMsg 会告诉你真实的“死因”
                System.err.println("❌ 支付宝请求失败！");
                System.err.println("错误码 (sub_code): " + response.getSubCode());
                System.err.println("错误原因 (sub_msg): " + response.getSubMsg());
                return "支付发起失败，原因：" + response.getSubMsg();
            }
        } catch (AlipayApiException e) {
            e.printStackTrace();
            return "SDK 调用异常，请检查配置或网关地址。";
        }
    }
}
