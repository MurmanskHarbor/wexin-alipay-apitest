package com.shaoyuan.wechatapitest.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class SignatureUtils {
    /**
     * 验证微信服务器发送的请求是否合法
     * @param token 微信公众平台设置的Token
     * @param signature 微信服务器发送的签名
     * @param timestamp 微信服务器发送的时间戳
     * @param nonce 微信服务器发送的随机数
     * @return true如果验证通过，false如果验证失败
     */
    public static boolean check(String token, String signature, String timestamp, String nonce) {
        // 1. 将token、timestamp、nonce三个参数进行字典序排序
        String[] arr = new String[]{token, timestamp, nonce};
        java.util.Arrays.sort(arr);
        // 2. 将三个参数字符串拼接成一个字符串进行sha1加密
        StringBuilder content = new StringBuilder();
        for (String s : arr) {
            content.append(s);
        }
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            // 得到加密后的字节数组
            byte[] digest = md.digest(content.toString().getBytes());
            // 将字节数组转为十六进制字符串
            String tmpStr = byteToStr(digest);
            // 4. 将 sha1 加密后的字符串可与 signature 对比，标识该请求来源于微信
            return tmpStr != null && tmpStr.equals(signature.toUpperCase());
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * 将字节数组转换为十六进制字符串
     */
    private static String byteToStr(byte[] byteArray) {
        StringBuilder strDigest = new StringBuilder();
        for (byte b : byteArray) {
            strDigest.append(byteToHexStr(b));
        }
        return strDigest.toString();
    }

    /**
     * 将一个字节转换为十六进制字符串
     */
    private static String byteToHexStr(byte mByte) {
        char[] Digit = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] tempArr = new char[2];
        tempArr[0] = Digit[(mByte >>> 4) & 0X0F];
        tempArr[1] = Digit[mByte & 0X0F];
        return new String(tempArr);
    }
}
