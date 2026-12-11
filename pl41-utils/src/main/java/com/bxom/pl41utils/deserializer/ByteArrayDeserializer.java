package com.bxom.pl41utils.deserializer;

import com.google.gson.*;

import java.lang.reflect.Type;
import java.util.Base64;

public class ByteArrayDeserializer implements JsonDeserializer<byte[]> {

    @Override
    public byte[] deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        // 从 JSON 字符串获取内容并将其解码为 byte[]
        return Base64.getDecoder().decode(json.getAsString());
    }
}