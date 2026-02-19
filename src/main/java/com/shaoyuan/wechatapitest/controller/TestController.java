package com.shaoyuan.wechatapitest.controller;

import com.shaoyuan.wechatapitest.utils.SignatureUtils;
import me.chanjar.weixin.mp.bean.message.WxMpXmlMessage;
import me.chanjar.weixin.mp.bean.message.WxMpXmlOutMessage;
import me.chanjar.weixin.mp.bean.message.WxMpXmlOutTextMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wechat/test")
public class TestController {
    private static final Logger log = LoggerFactory.getLogger(TestController.class);
    @Value("${wechat.config.originalid}")
    private String originalId;
    @Value("${wechat.config.token}")
    private String token;


    @GetMapping(value="/receive", produces = "text/plain;charset=utf-8")
    public String validate(@RequestParam(value = "signature", required = false) String signature,
                           @RequestParam(value = "timestamp", required = false) String timestamp,
                           @RequestParam(value = "nonce", required = false) String nonce,
                           @RequestParam(value = "echostr", required = false) String echostr) {
        try {
            log.info("Received WeChat validation request: signature={}, timestamp={}, nonce={}, echostr={}", signature, timestamp, nonce, echostr);
            if (signature == null || timestamp == null || nonce == null || echostr == null) {
                log.warn("Missing required parameters for WeChat validation");
                throw new IllegalArgumentException("Missing required parameters");
            }
            boolean check = SignatureUtils.check(token, signature, timestamp, nonce);
            System.out.println("check result: " + check);
            if (!check) {
                log.warn("WeChat validation failed: signature check did not pass");
                return null;
            }
            return echostr;
        }catch (Exception e) {
            log.error("Error during WeChat validation", e);
            return null;
        }
    }

    @PostMapping(value = "/receive", produces = "application/xml; charset=UTF-8")
    public String receiveMessage(@RequestBody String requestBody,
                                 @RequestParam("signature") String signature,
                                 @RequestParam("timestamp") String timestamp,
                                 @RequestParam("nonce") String nonce,
                                 @RequestParam("openid") String openid,
                                 @RequestParam(name = "encrypt_type", required = false) String encType,
                                 @RequestParam(name = "msg_signature", required = false) String msgSignature) {

        try {
            if (signature == null || timestamp == null || nonce == null) {
                log.warn("Missing required parameters for WeChat validation");
                throw new IllegalArgumentException("Missing required parameters");
            }
            boolean check = SignatureUtils.check(token, signature, timestamp, nonce);
            System.out.println("check result: " + check);
            if (!check) {
                log.warn("WeChat validation failed: signature check did not pass");
                return null;
            }
            log.info("接收微信公众号信息请求{}开始 {}", openid, requestBody);
            // 消息转换
            WxMpXmlMessage wxMpXmlMessage = WxMpXmlMessage.fromXml(requestBody);
            WxMpXmlOutTextMessage outTextMessage = WxMpXmlOutMessage.TEXT()
                    .content(wxMpXmlMessage.getContent())
                    .toUser(wxMpXmlMessage.getFromUser())
                    .fromUser(wxMpXmlMessage.getToUser())
                    .build();
            return outTextMessage.toXml();
        } catch (Exception e) {
            log.error("接收微信公众号信息请求{}失败 {}", openid, requestBody, e);
            return "";
        }
    }
}
