package repackaged.com.google.api.client.json;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.codehaus.jackson.JsonEncoding;
import org.codehaus.jackson.JsonFactory;
import org.codehaus.jackson.JsonGenerator;
import org.codehaus.jackson.JsonParser;
import org.codehaus.jackson.JsonToken;
import repackaged.com.google.api.client.util.ClassInfo;
import repackaged.com.google.api.client.util.DataUtil;
import repackaged.com.google.api.client.util.DateTime;
import repackaged.com.google.api.client.util.FieldInfo;
import repackaged.com.google.api.client.util.GenericData;

/* loaded from: classes2.dex */
public class Json {
    public static final JsonFactory JSON_FACTORY = new JsonFactory().configure(JsonParser.Feature.ALLOW_UNQUOTED_CONTROL_CHARS, true).configure(JsonGenerator.Feature.AUTO_CLOSE_TARGET, false);

    public static String toString(final Object item) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            JsonGenerator createJsonGenerator = JSON_FACTORY.createJsonGenerator(byteArrayOutputStream, JsonEncoding.UTF8);
            serialize(createJsonGenerator, item);
            createJsonGenerator.close();
        } catch (IOException e) {
            ThrowableExtension.printStackTrace(e, new PrintStream(byteArrayOutputStream));
        }
        return byteArrayOutputStream.toString();
    }

    public static void serialize(final JsonGenerator generator, final Object value) throws IOException {
        if (value == null) {
            generator.writeNull();
        }
        if ((value instanceof String) || (value instanceof Long) || (value instanceof Double) || (value instanceof BigInteger) || (value instanceof BigDecimal)) {
            generator.writeString(value.toString());
        } else if (value instanceof Boolean) {
            generator.writeBoolean(((Boolean) value).booleanValue());
        } else if ((value instanceof Integer) || (value instanceof Short) || (value instanceof Byte)) {
            generator.writeNumber(((Number) value).intValue());
        } else if (value instanceof Float) {
            generator.writeNumber(((Float) value).floatValue());
        } else if (value instanceof DateTime) {
            generator.writeString(((DateTime) value).toStringRfc3339());
        } else if (value instanceof List) {
            generator.writeStartArray();
            List list = (List) value;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                serialize(generator, list.get(i));
            }
            generator.writeEndArray();
        } else {
            generator.writeStartObject();
            for (Map.Entry<String, Object> entry : DataUtil.mapOf(value).entrySet()) {
                Object value2 = entry.getValue();
                if (value2 != null) {
                    generator.writeFieldName(entry.getKey());
                    serialize(generator, value2);
                }
            }
            generator.writeEndObject();
        }
    }

    public static <T> T parse(final JsonParser parser, final Class<T> destinationClass, final CustomizeJsonParser customizeParser) throws IOException {
        T t = (T) ClassInfo.newInstance(destinationClass);
        parse(parser, t, customizeParser);
        return t;
    }

    public static void parse(final JsonParser parser, final Object destination, final CustomizeJsonParser customizeParser) throws IOException {
        Class<?> cls = destination.getClass();
        ClassInfo of = ClassInfo.of(cls);
        boolean isAssignableFrom = GenericData.class.isAssignableFrom(cls);
        if (!isAssignableFrom && Map.class.isAssignableFrom(cls)) {
            parseMap(parser, (Map) destination, ClassInfo.getMapValueParameter(cls.getGenericSuperclass()), customizeParser);
            return;
        }
        while (parser.nextToken() != JsonToken.END_OBJECT) {
            String currentName = parser.getCurrentName();
            JsonToken nextToken = parser.nextToken();
            if (customizeParser != null && customizeParser.stopAt(destination, currentName)) {
                return;
            }
            FieldInfo fieldInfo = of.getFieldInfo(currentName);
            if (fieldInfo != null) {
                if (fieldInfo.isFinal && !fieldInfo.isPrimitive) {
                    throw new IllegalArgumentException("final array/object fields are not supported");
                }
                Field field = fieldInfo.field;
                FieldInfo.setFieldValue(field, destination, parseValue(parser, nextToken, field, fieldInfo.type, destination, customizeParser));
            } else if (isAssignableFrom) {
                ((GenericData) destination).set(currentName, parseValue(parser, nextToken, null, null, destination, customizeParser));
            } else {
                if (customizeParser != null) {
                    customizeParser.handleUnrecognizedKey(destination, currentName);
                }
                parser.skipChildren();
            }
        }
    }

    public static <T> void parseArray(final JsonParser parser, final Collection<? super T> destinationCollection, final Class<T> destinationItemClass, final CustomizeJsonParser customizeParser) throws IOException {
        while (true) {
            JsonToken nextToken = parser.nextToken();
            if (nextToken != JsonToken.END_ARRAY) {
                ((java.util.Collection) destinationCollection).add(parseValue(parser, nextToken, null, destinationItemClass, destinationCollection, customizeParser));
            } else {
                return;
            }
        }
    }

    private static void parseMap(final JsonParser parser, final Map<String, Object> destinationMap, final Class<?> valueClass, final CustomizeJsonParser customizeParser) throws IOException {
        while (parser.nextToken() != JsonToken.END_OBJECT) {
            String currentName = parser.getCurrentName();
            JsonToken nextToken = parser.nextToken();
            if (customizeParser != null && customizeParser.stopAt(destinationMap, currentName)) {
                return;
            }
            destinationMap.put(currentName, parseValue(parser, nextToken, null, valueClass, destinationMap, customizeParser));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: repackaged.com.google.api.client.json.Json$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$codehaus$jackson$JsonToken;

        static {
            int[] iArr = new int[JsonToken.values().length];
            $SwitchMap$org$codehaus$jackson$JsonToken = iArr;
            try {
                iArr[JsonToken.START_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.START_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.VALUE_TRUE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.VALUE_FALSE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.VALUE_NUMBER_INT.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.VALUE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.VALUE_NULL.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.Collection] */
    private static Object parseValue(final JsonParser parser, final JsonToken token, final Field field, final Class<?> fieldClass, final Object destination, final CustomizeJsonParser customizeParser) throws IOException {
        Class<?> mapValueParameter;
        Object obj = 0;
        switch (AnonymousClass1.$SwitchMap$org$codehaus$jackson$JsonToken[token.ordinal()]) {
            case 1:
                if (fieldClass == null || Collection.class.isAssignableFrom(fieldClass)) {
                    if (customizeParser != null && field != null) {
                        obj = customizeParser.newInstanceForArray(destination, field);
                    }
                    if (obj == null) {
                        obj = ClassInfo.newCollectionInstance(fieldClass);
                    }
                    parseArray(parser, (java.util.Collection) obj, ClassInfo.getCollectionParameter(field), customizeParser);
                    return obj;
                }
                String valueOf = String.valueOf(fieldClass);
                String valueOf2 = String.valueOf(field);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 66 + String.valueOf(valueOf2).length());
                sb.append("expected field type that implements Collection but got ");
                sb.append(valueOf);
                sb.append(" for field ");
                sb.append(valueOf2);
                throw new IllegalArgumentException(sb.toString());
            case 2:
                boolean z = fieldClass == null || Map.class.isAssignableFrom(fieldClass);
                if (fieldClass != null && customizeParser != null) {
                    obj = customizeParser.newInstanceForObject(destination, fieldClass);
                }
                if (obj == null) {
                    if (z) {
                        obj = ClassInfo.newMapInstance(fieldClass);
                    } else {
                        obj = ClassInfo.newInstance(fieldClass);
                    }
                }
                if (z && fieldClass != null) {
                    if (field != null) {
                        mapValueParameter = ClassInfo.getMapValueParameter(field);
                    } else {
                        mapValueParameter = ClassInfo.getMapValueParameter(fieldClass.getGenericSuperclass());
                    }
                    if (mapValueParameter != null) {
                        parseMap(parser, (Map) obj, mapValueParameter, customizeParser);
                        return obj;
                    }
                }
                parse(parser, obj, customizeParser);
                return obj;
            case 3:
            case 4:
                if (fieldClass == null || fieldClass == Boolean.class || fieldClass == Boolean.TYPE) {
                    return token == JsonToken.VALUE_TRUE ? Boolean.TRUE : Boolean.FALSE;
                }
                String currentName = parser.getCurrentName();
                String valueOf3 = String.valueOf(fieldClass);
                String valueOf4 = String.valueOf(field);
                StringBuilder sb2 = new StringBuilder(String.valueOf(currentName).length() + 54 + String.valueOf(valueOf3).length() + String.valueOf(valueOf4).length());
                sb2.append(currentName);
                sb2.append(": expected type Boolean or boolean but got ");
                sb2.append(valueOf3);
                sb2.append(" for field ");
                sb2.append(valueOf4);
                throw new IllegalArgumentException(sb2.toString());
            case 5:
                if (fieldClass != null && fieldClass != Float.class && fieldClass != Float.TYPE) {
                    String currentName2 = parser.getCurrentName();
                    String valueOf5 = String.valueOf(fieldClass);
                    String valueOf6 = String.valueOf(field);
                    StringBuilder sb3 = new StringBuilder(String.valueOf(currentName2).length() + 50 + String.valueOf(valueOf5).length() + String.valueOf(valueOf6).length());
                    sb3.append(currentName2);
                    sb3.append(": expected type Float or float but got ");
                    sb3.append(valueOf5);
                    sb3.append(" for field ");
                    sb3.append(valueOf6);
                    throw new IllegalArgumentException(sb3.toString());
                }
                return Float.valueOf(parser.getFloatValue());
            case 6:
                if (fieldClass == null || fieldClass == Integer.class || fieldClass == Integer.TYPE) {
                    return Integer.valueOf(parser.getIntValue());
                }
                if (fieldClass == Short.class || fieldClass == Short.TYPE) {
                    return Short.valueOf(parser.getShortValue());
                }
                if (fieldClass == Byte.class || fieldClass == Byte.TYPE) {
                    return Byte.valueOf(parser.getByteValue());
                }
                String currentName3 = parser.getCurrentName();
                String valueOf7 = String.valueOf(fieldClass);
                String valueOf8 = String.valueOf(field);
                StringBuilder sb4 = new StringBuilder(String.valueOf(currentName3).length() + 69 + String.valueOf(valueOf7).length() + String.valueOf(valueOf8).length());
                sb4.append(currentName3);
                sb4.append(": expected type Integer/int/Short/short/Byte/byte but got ");
                sb4.append(valueOf7);
                sb4.append(" for field ");
                sb4.append(valueOf8);
                throw new IllegalArgumentException(sb4.toString());
            case 7:
                try {
                    return FieldInfo.parsePrimitiveValue(fieldClass, parser.getText());
                } catch (IllegalArgumentException e) {
                    String currentName4 = parser.getCurrentName();
                    String valueOf9 = String.valueOf(field);
                    StringBuilder sb5 = new StringBuilder(String.valueOf(currentName4).length() + 11 + String.valueOf(valueOf9).length());
                    sb5.append(currentName4);
                    sb5.append(" for field ");
                    sb5.append(valueOf9);
                    throw new IllegalArgumentException(sb5.toString(), e);
                }
            case 8:
                return null;
            default:
                String currentName5 = parser.getCurrentName();
                String valueOf10 = String.valueOf(token);
                StringBuilder sb6 = new StringBuilder(String.valueOf(currentName5).length() + 29 + String.valueOf(valueOf10).length());
                sb6.append(currentName5);
                sb6.append(": unexpected JSON node type: ");
                sb6.append(valueOf10);
                throw new IllegalArgumentException(sb6.toString());
        }
    }
}
