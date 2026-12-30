package com.bxom.pl41utils.tools;

import org.springframework.http.HttpHeaders;

import java.util.HashMap;
import java.util.Map;

public class HttpUtil {
    private HttpUtil() {
    }

    public static Map<String, String> parseHeader(HttpHeaders headers) {
        Map<String, String> headerMap = new HashMap<>();
        headers.forEach((key, value) -> {
            if (value != null && !value.isEmpty()) {
                headerMap.put(key, value.get(0));
            }
        });
        return headerMap;
    }
}
