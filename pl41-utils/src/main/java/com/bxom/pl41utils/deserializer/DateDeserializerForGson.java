package com.bxom.pl41utils.deserializer;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;

import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DateDeserializerForGson implements JsonDeserializer<Date> {

    private static final String[] DATE_FORMATS = {
            "yyyy-MM-dd HH:mm:ss",
            "yyyy-MM-dd",
            "yyyy-MM",
            "yyyy年MM月dd日",
            "yyyy年MM月",
            "MMM dd, yyyy hh:mm:ss a",
    };

    @Override
    public Date deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        String dateString = json.getAsString();
        for (String dateFormat : DATE_FORMATS) {
            try {
                SimpleDateFormat sdf;
                if (dateFormat.contains("MMM")) sdf = new SimpleDateFormat(dateFormat, Locale.ENGLISH);
                else sdf = new SimpleDateFormat(dateFormat);
                return sdf.parse(dateString);
            } catch (ParseException e) {
                // 尝试下一个日期时间格式
            }
        }
        // 如果没有格式匹配，你可以根据需求处理，例如抛出异常
        throw new JsonParseException("无法解析日期时间: " + dateString);
    }
}