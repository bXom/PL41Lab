package com.bxom.pl41utils.tools;

import com.bxom.pl41utils.deserializer.ByteArrayDeserializer;
import com.bxom.pl41utils.deserializer.DateDeserializerForGson;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializer;
import com.google.gson.reflect.TypeToken;
import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Slf4j
public class JsonConvertUtil {
    private static final Gson gson;

    private JsonConvertUtil() {
    }

    static {
//        gson = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").create();
//        gson = new Gson();
        gson = new GsonBuilder()
                // 注册反序列化器（处理读）
                .registerTypeAdapter(Date.class, new DateDeserializerForGson())
                // 注册序列化器（处理写）
                .registerTypeAdapter(Date.class, (JsonSerializer<Date>) (src, typeOfSrc, context) ->
                        new JsonPrimitive(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(src)))
                .registerTypeAdapter(byte[].class, new ByteArrayDeserializer())
                .create();
    }

    /**
     * JSON 转 Object
     */
    public static <T> T jsonToObject(String pojo, Class<T> clazz) {
        return gson.fromJson(pojo, clazz);
    }

    /**
     * Object 转 JSON
     */
    public static <T> String objectToJson(T t) {
        return gson.toJson(t);
    }

    /**
     * json 转 List<T>
     */
    public static <T> List<T> jsonToList(String jsonString) {
        return gson.fromJson(jsonString, new TypeToken<List<T>>() {
        }.getType());
    }

    /**
     * json 转 List<T>
     */
    public static <T> List<T> jsonToObjList(String jsonString, Class<T> clazz) {
        Type type = TypeToken.getParameterized(List.class, clazz).getType();
        return gson.fromJson(jsonString, type);
    }

    /**
     * json 转 含有 Map 的 List<T>
     */
    public static <T> List<Map<String, T>> jsonToListMaps(String gsonString) {
        return gson.fromJson(gsonString, new TypeToken<List<Map<String, T>>>() {
        }.getType());
    }

    /**
     * json 转 Map<T>
     */
    public static <T> Map<String, T> jsonToMaps(String gsonString) {
        return gson.fromJson(gsonString, new TypeToken<Map<String, T>>() {
        }.getType());
    }

//    public static <T> Map<String, T> jsonToMapsNullable(String gsonString) {
//        GsonBuilder gsonBuilder = new GsonBuilder();
//        gsonBuilder.registerTypeAdapter(HashMap.class, new MyMapTypeAdapter<String, Object>());
//        return gsonBuilder.create().fromJson(gsonString, new TypeToken<Map<String, T>>() {}.getType());
//    }

    /**
     * List<T> 转 json 保存到数据库
     */
    public static <T> String listToJson(List<T> ts) {
        return gson.toJson(ts);
    }


}