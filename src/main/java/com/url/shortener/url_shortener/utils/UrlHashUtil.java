package com.url.shortener.url_shortener.utils;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class UrlHashUtil {

    private static final String BASE62 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public static String hashUrl(String url) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(url.getBytes(StandardCharsets.UTF_8));

            return toBase62(digest).substring(0, 7); // 7-char short code
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static String toBase62(byte[] bytes) {
        BigInteger bigInt = new BigInteger(1, bytes);
        StringBuilder sb = new StringBuilder();
        while (bigInt.compareTo(BigInteger.ZERO) > 0) {
            BigInteger[] divRem = bigInt.divideAndRemainder(BigInteger.valueOf(62));
            sb.append(BASE62.charAt(divRem[1].intValue()));
            bigInt = divRem[0];
        }
        return sb.reverse().toString();
    }
}

