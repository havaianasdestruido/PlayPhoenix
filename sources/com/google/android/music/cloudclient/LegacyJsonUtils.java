package com.google.android.music.cloudclient;

import android.text.TextUtils;
import com.google.android.music.utils.IOUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.util.Collection;
import org.codehaus.jackson.JsonEncoding;
import org.codehaus.jackson.JsonGenerator;
import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.JsonParser;
import repackaged.com.google.api.client.json.CustomizeJsonParser;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.json.Json;

@Deprecated
/* loaded from: classes.dex */
public class LegacyJsonUtils {
    public static <T extends GenericJson> T parseFromJsonString(Class<T> clazz, String str) throws IOException {
        checkClass(clazz);
        try {
            JsonParser createJsonParser = Json.JSON_FACTORY.createJsonParser(str);
            createJsonParser.nextToken();
            return (T) Json.parse(createJsonParser, (Class<Object>) clazz, (CustomizeJsonParser) null);
        } catch (JsonParseException e) {
            String simpleName = clazz.getSimpleName();
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder(String.valueOf(simpleName).length() + 18 + String.valueOf(message).length());
            sb.append("Failed to parse ");
            sb.append(simpleName);
            sb.append(" :");
            sb.append(message);
            throw new IOException(sb.toString());
        }
    }

    public static <T extends GenericJson> void parseFromJsonString(Collection<T> collection, Class<T> clazz, String str) throws IOException {
        checkClass(clazz);
        try {
            JsonParser createJsonParser = Json.JSON_FACTORY.createJsonParser(str);
            createJsonParser.nextToken();
            Json.parseArray(createJsonParser, collection, clazz, null);
        } catch (JsonParseException e) {
            String simpleName = clazz.getSimpleName();
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder(String.valueOf(simpleName).length() + 18 + String.valueOf(message).length());
            sb.append("Failed to parse ");
            sb.append(simpleName);
            sb.append(" :");
            sb.append(message);
            throw new IOException(sb.toString());
        }
    }

    public static <T extends GenericJson> T parseFromJsonInputStream(Class<T> clazz, InputStream in) throws IOException {
        checkClass(clazz);
        try {
            JsonParser createJsonParser = Json.JSON_FACTORY.createJsonParser(in);
            createJsonParser.nextToken();
            return (T) Json.parse(createJsonParser, (Class<Object>) clazz, (CustomizeJsonParser) null);
        } catch (JsonParseException e) {
            String simpleName = clazz.getSimpleName();
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder(String.valueOf(simpleName).length() + 18 + String.valueOf(message).length());
            sb.append("Failed to parse ");
            sb.append(simpleName);
            sb.append(" :");
            sb.append(message);
            throw new IOException(sb.toString());
        }
    }

    public static <T extends GenericJson> T parseFromJsonData(Class<T> clazz, byte[] data) throws IOException {
        checkClass(clazz);
        try {
            JsonParser createJsonParser = Json.JSON_FACTORY.createJsonParser(data);
            createJsonParser.nextToken();
            return (T) Json.parse(createJsonParser, (Class<Object>) clazz, (CustomizeJsonParser) null);
        } catch (JsonParseException e) {
            String simpleName = clazz.getSimpleName();
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder(String.valueOf(simpleName).length() + 18 + String.valueOf(message).length());
            sb.append("Failed to parse ");
            sb.append(simpleName);
            sb.append(" :");
            sb.append(message);
            throw new IOException(sb.toString());
        }
    }

    public static byte[] toJsonByteArray(GenericJson jsonObj) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        JsonGenerator createJsonGenerator = Json.JSON_FACTORY.createJsonGenerator(byteArrayOutputStream, JsonEncoding.UTF8);
        try {
            Json.serialize(createJsonGenerator, jsonObj);
            createJsonGenerator.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            createJsonGenerator.close();
            throw th;
        }
    }

    public static String toJsonString(GenericJson jsonObj) {
        StringWriter stringWriter = new StringWriter();
        JsonGenerator jsonGenerator = null;
        try {
            try {
                jsonGenerator = Json.JSON_FACTORY.createJsonGenerator(stringWriter);
                Json.serialize(jsonGenerator, jsonObj);
                IOUtils.safeClose(jsonGenerator);
                return stringWriter.toString();
            } catch (IOException e) {
                throw new RuntimeException("Failed to serialize json", e);
            }
        } catch (Throwable th) {
            IOUtils.safeClose(jsonGenerator);
            throw th;
        }
    }

    public static String getRequiredStringField(String fieldValue, String fieldKey) throws MissingJsonFieldException {
        if (TextUtils.isEmpty(fieldValue)) {
            String valueOf = String.valueOf(fieldKey);
            throw new MissingJsonFieldException(valueOf.length() != 0 ? "Missing required field: ".concat(valueOf) : new String("Missing required field: "));
        }
        return fieldValue;
    }

    private static <T> void checkClass(Class<T> clazz) {
        if (com.google.api.client.json.GenericJson.class.isAssignableFrom(clazz)) {
            throw new IllegalArgumentException("Can't parse JSON into com.google.api.client.json.GenericJson");
        }
    }
}
