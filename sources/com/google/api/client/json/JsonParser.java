package com.google.api.client.json;

import com.google.api.client.json.JsonPolymorphicTypeMap;
import com.google.api.client.util.ClassInfo;
import com.google.api.client.util.Data;
import com.google.api.client.util.FieldInfo;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Sets;
import com.google.api.client.util.Types;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes2.dex */
public abstract class JsonParser {
    private static WeakHashMap<Class<?>, Field> cachedTypemapFields = new WeakHashMap<>();
    private static final Lock lock = new ReentrantLock();

    public abstract void close() throws IOException;

    public abstract BigInteger getBigIntegerValue() throws IOException;

    public abstract byte getByteValue() throws IOException;

    public abstract String getCurrentName() throws IOException;

    public abstract JsonToken getCurrentToken();

    public abstract BigDecimal getDecimalValue() throws IOException;

    public abstract double getDoubleValue() throws IOException;

    public abstract JsonFactory getFactory();

    public abstract float getFloatValue() throws IOException;

    public abstract int getIntValue() throws IOException;

    public abstract long getLongValue() throws IOException;

    public abstract short getShortValue() throws IOException;

    public abstract String getText() throws IOException;

    public abstract JsonToken nextToken() throws IOException;

    public abstract JsonParser skipChildren() throws IOException;

    private JsonToken startParsing() throws IOException {
        JsonToken currentToken = getCurrentToken();
        if (currentToken == null) {
            currentToken = nextToken();
        }
        Preconditions.checkArgument(currentToken != null, "no JSON input found");
        return currentToken;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.api.client.json.JsonParser$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$api$client$json$JsonToken;

        static {
            int[] iArr = new int[JsonToken.values().length];
            $SwitchMap$com$google$api$client$json$JsonToken = iArr;
            try {
                iArr[JsonToken.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.START_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.END_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.FIELD_NAME.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.END_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_TRUE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_FALSE.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_NUMBER_INT.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_STRING.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_NULL.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
        }
    }

    private JsonToken startParsingObjectOrArray() throws IOException {
        JsonToken startParsing = startParsing();
        int i = AnonymousClass1.$SwitchMap$com$google$api$client$json$JsonToken[startParsing.ordinal()];
        boolean z = true;
        if (i != 1) {
            if (i == 2) {
                return nextToken();
            }
            return startParsing;
        }
        JsonToken nextToken = nextToken();
        if (nextToken != JsonToken.FIELD_NAME && nextToken != JsonToken.END_OBJECT) {
            z = false;
        }
        Preconditions.checkArgument(z, nextToken);
        return nextToken;
    }

    public final <T> T parse(Class<T> cls) throws IOException {
        return (T) parse(cls, null);
    }

    public final <T> T parse(Class<T> cls, CustomizeJsonParser customizeJsonParser) throws IOException {
        return (T) parse((Type) cls, false, customizeJsonParser);
    }

    public Object parse(Type type, boolean z, CustomizeJsonParser customizeJsonParser) throws IOException {
        try {
            if (!Void.class.equals(type)) {
                startParsing();
            }
            return parseValue(null, type, new ArrayList<>(), null, customizeJsonParser, true);
        } finally {
            if (z) {
                close();
            }
        }
    }

    private void parse(ArrayList<Type> arrayList, Object obj, CustomizeJsonParser customizeJsonParser) throws IOException {
        if (obj instanceof GenericJson) {
            ((GenericJson) obj).setFactory(getFactory());
        }
        JsonToken startParsingObjectOrArray = startParsingObjectOrArray();
        Class<?> cls = obj.getClass();
        ClassInfo of = ClassInfo.of(cls);
        boolean isAssignableFrom = GenericData.class.isAssignableFrom(cls);
        if (!isAssignableFrom && Map.class.isAssignableFrom(cls)) {
            parseMap(null, (Map) obj, Types.getMapValueParameter(cls), arrayList, customizeJsonParser);
            return;
        }
        while (startParsingObjectOrArray == JsonToken.FIELD_NAME) {
            String text = getText();
            nextToken();
            if (customizeJsonParser != null && customizeJsonParser.stopAt(obj, text)) {
                return;
            }
            FieldInfo fieldInfo = of.getFieldInfo(text);
            if (fieldInfo != null) {
                if (fieldInfo.isFinal() && !fieldInfo.isPrimitive()) {
                    throw new IllegalArgumentException("final array/object fields are not supported");
                }
                Field field = fieldInfo.getField();
                int size = arrayList.size();
                arrayList.add(field.getGenericType());
                Object parseValue = parseValue(field, fieldInfo.getGenericType(), arrayList, obj, customizeJsonParser, true);
                arrayList.remove(size);
                fieldInfo.setValue(obj, parseValue);
            } else if (isAssignableFrom) {
                ((GenericData) obj).set(text, parseValue(null, null, arrayList, obj, customizeJsonParser, true));
            } else {
                if (customizeJsonParser != null) {
                    customizeJsonParser.handleUnrecognizedKey(obj, text);
                }
                skipChildren();
            }
            startParsingObjectOrArray = nextToken();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> void parseArray(Field field, Collection<T> collection, Type type, ArrayList<Type> arrayList, CustomizeJsonParser customizeJsonParser) throws IOException {
        JsonToken startParsingObjectOrArray = startParsingObjectOrArray();
        while (startParsingObjectOrArray != JsonToken.END_ARRAY) {
            ((java.util.Collection) collection).add(parseValue(field, type, arrayList, collection, customizeJsonParser, true));
            startParsingObjectOrArray = nextToken();
        }
    }

    private void parseMap(Field field, Map<String, Object> map, Type type, ArrayList<Type> arrayList, CustomizeJsonParser customizeJsonParser) throws IOException {
        JsonToken startParsingObjectOrArray = startParsingObjectOrArray();
        while (startParsingObjectOrArray == JsonToken.FIELD_NAME) {
            String text = getText();
            nextToken();
            if (customizeJsonParser != null && customizeJsonParser.stopAt(map, text)) {
                return;
            }
            map.put(text, parseValue(field, type, arrayList, map, customizeJsonParser, true));
            startParsingObjectOrArray = nextToken();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0186 A[Catch: IllegalArgumentException -> 0x0308, TryCatch #0 {IllegalArgumentException -> 0x0308, blocks: (B:14:0x0025, B:15:0x0033, B:16:0x0036, B:208:0x02e5, B:209:0x0307, B:18:0x003c, B:21:0x0043, B:23:0x004a, B:25:0x0052, B:27:0x005a, B:29:0x0067, B:31:0x006f, B:33:0x007c, B:36:0x0087, B:39:0x0091, B:42:0x009a, B:45:0x00aa, B:48:0x00b3, B:50:0x00ba, B:55:0x00c8, B:59:0x00d1, B:64:0x00db, B:69:0x00e5, B:74:0x00ee, B:79:0x00f7, B:84:0x0100, B:87:0x0105, B:88:0x0129, B:89:0x012a, B:91:0x0133, B:93:0x013c, B:95:0x0145, B:97:0x014e, B:99:0x0157, B:101:0x0160, B:104:0x0167, B:107:0x016d, B:112:0x0179, B:114:0x0186, B:115:0x0189, B:117:0x018c, B:121:0x0196, B:126:0x01a2, B:129:0x01b0, B:132:0x01b8, B:135:0x01bf, B:140:0x01d2, B:142:0x01e1, B:137:0x01c6, B:139:0x01ce, B:145:0x01eb, B:149:0x01f4, B:151:0x01ff, B:156:0x020a, B:159:0x0212, B:164:0x021f, B:171:0x0235, B:173:0x023b, B:175:0x0240, B:177:0x0248, B:179:0x0250, B:182:0x0259, B:184:0x0265, B:186:0x026a, B:189:0x0270, B:193:0x0280, B:195:0x029a, B:197:0x02a6, B:202:0x02b3, B:204:0x02bf, B:206:0x02c9, B:205:0x02c4, B:198:0x02ac, B:169:0x022c, B:170:0x0231), top: B:221:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0189 A[Catch: IllegalArgumentException -> 0x0308, TryCatch #0 {IllegalArgumentException -> 0x0308, blocks: (B:14:0x0025, B:15:0x0033, B:16:0x0036, B:208:0x02e5, B:209:0x0307, B:18:0x003c, B:21:0x0043, B:23:0x004a, B:25:0x0052, B:27:0x005a, B:29:0x0067, B:31:0x006f, B:33:0x007c, B:36:0x0087, B:39:0x0091, B:42:0x009a, B:45:0x00aa, B:48:0x00b3, B:50:0x00ba, B:55:0x00c8, B:59:0x00d1, B:64:0x00db, B:69:0x00e5, B:74:0x00ee, B:79:0x00f7, B:84:0x0100, B:87:0x0105, B:88:0x0129, B:89:0x012a, B:91:0x0133, B:93:0x013c, B:95:0x0145, B:97:0x014e, B:99:0x0157, B:101:0x0160, B:104:0x0167, B:107:0x016d, B:112:0x0179, B:114:0x0186, B:115:0x0189, B:117:0x018c, B:121:0x0196, B:126:0x01a2, B:129:0x01b0, B:132:0x01b8, B:135:0x01bf, B:140:0x01d2, B:142:0x01e1, B:137:0x01c6, B:139:0x01ce, B:145:0x01eb, B:149:0x01f4, B:151:0x01ff, B:156:0x020a, B:159:0x0212, B:164:0x021f, B:171:0x0235, B:173:0x023b, B:175:0x0240, B:177:0x0248, B:179:0x0250, B:182:0x0259, B:184:0x0265, B:186:0x026a, B:189:0x0270, B:193:0x0280, B:195:0x029a, B:197:0x02a6, B:202:0x02b3, B:204:0x02bf, B:206:0x02c9, B:205:0x02c4, B:198:0x02ac, B:169:0x022c, B:170:0x0231), top: B:221:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01b8 A[Catch: IllegalArgumentException -> 0x0308, TryCatch #0 {IllegalArgumentException -> 0x0308, blocks: (B:14:0x0025, B:15:0x0033, B:16:0x0036, B:208:0x02e5, B:209:0x0307, B:18:0x003c, B:21:0x0043, B:23:0x004a, B:25:0x0052, B:27:0x005a, B:29:0x0067, B:31:0x006f, B:33:0x007c, B:36:0x0087, B:39:0x0091, B:42:0x009a, B:45:0x00aa, B:48:0x00b3, B:50:0x00ba, B:55:0x00c8, B:59:0x00d1, B:64:0x00db, B:69:0x00e5, B:74:0x00ee, B:79:0x00f7, B:84:0x0100, B:87:0x0105, B:88:0x0129, B:89:0x012a, B:91:0x0133, B:93:0x013c, B:95:0x0145, B:97:0x014e, B:99:0x0157, B:101:0x0160, B:104:0x0167, B:107:0x016d, B:112:0x0179, B:114:0x0186, B:115:0x0189, B:117:0x018c, B:121:0x0196, B:126:0x01a2, B:129:0x01b0, B:132:0x01b8, B:135:0x01bf, B:140:0x01d2, B:142:0x01e1, B:137:0x01c6, B:139:0x01ce, B:145:0x01eb, B:149:0x01f4, B:151:0x01ff, B:156:0x020a, B:159:0x0212, B:164:0x021f, B:171:0x0235, B:173:0x023b, B:175:0x0240, B:177:0x0248, B:179:0x0250, B:182:0x0259, B:184:0x0265, B:186:0x026a, B:189:0x0270, B:193:0x0280, B:195:0x029a, B:197:0x02a6, B:202:0x02b3, B:204:0x02bf, B:206:0x02c9, B:205:0x02c4, B:198:0x02ac, B:169:0x022c, B:170:0x0231), top: B:221:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01bf A[Catch: IllegalArgumentException -> 0x0308, TryCatch #0 {IllegalArgumentException -> 0x0308, blocks: (B:14:0x0025, B:15:0x0033, B:16:0x0036, B:208:0x02e5, B:209:0x0307, B:18:0x003c, B:21:0x0043, B:23:0x004a, B:25:0x0052, B:27:0x005a, B:29:0x0067, B:31:0x006f, B:33:0x007c, B:36:0x0087, B:39:0x0091, B:42:0x009a, B:45:0x00aa, B:48:0x00b3, B:50:0x00ba, B:55:0x00c8, B:59:0x00d1, B:64:0x00db, B:69:0x00e5, B:74:0x00ee, B:79:0x00f7, B:84:0x0100, B:87:0x0105, B:88:0x0129, B:89:0x012a, B:91:0x0133, B:93:0x013c, B:95:0x0145, B:97:0x014e, B:99:0x0157, B:101:0x0160, B:104:0x0167, B:107:0x016d, B:112:0x0179, B:114:0x0186, B:115:0x0189, B:117:0x018c, B:121:0x0196, B:126:0x01a2, B:129:0x01b0, B:132:0x01b8, B:135:0x01bf, B:140:0x01d2, B:142:0x01e1, B:137:0x01c6, B:139:0x01ce, B:145:0x01eb, B:149:0x01f4, B:151:0x01ff, B:156:0x020a, B:159:0x0212, B:164:0x021f, B:171:0x0235, B:173:0x023b, B:175:0x0240, B:177:0x0248, B:179:0x0250, B:182:0x0259, B:184:0x0265, B:186:0x026a, B:189:0x0270, B:193:0x0280, B:195:0x029a, B:197:0x02a6, B:202:0x02b3, B:204:0x02bf, B:206:0x02c9, B:205:0x02c4, B:198:0x02ac, B:169:0x022c, B:170:0x0231), top: B:221:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01e1 A[Catch: IllegalArgumentException -> 0x0308, TryCatch #0 {IllegalArgumentException -> 0x0308, blocks: (B:14:0x0025, B:15:0x0033, B:16:0x0036, B:208:0x02e5, B:209:0x0307, B:18:0x003c, B:21:0x0043, B:23:0x004a, B:25:0x0052, B:27:0x005a, B:29:0x0067, B:31:0x006f, B:33:0x007c, B:36:0x0087, B:39:0x0091, B:42:0x009a, B:45:0x00aa, B:48:0x00b3, B:50:0x00ba, B:55:0x00c8, B:59:0x00d1, B:64:0x00db, B:69:0x00e5, B:74:0x00ee, B:79:0x00f7, B:84:0x0100, B:87:0x0105, B:88:0x0129, B:89:0x012a, B:91:0x0133, B:93:0x013c, B:95:0x0145, B:97:0x014e, B:99:0x0157, B:101:0x0160, B:104:0x0167, B:107:0x016d, B:112:0x0179, B:114:0x0186, B:115:0x0189, B:117:0x018c, B:121:0x0196, B:126:0x01a2, B:129:0x01b0, B:132:0x01b8, B:135:0x01bf, B:140:0x01d2, B:142:0x01e1, B:137:0x01c6, B:139:0x01ce, B:145:0x01eb, B:149:0x01f4, B:151:0x01ff, B:156:0x020a, B:159:0x0212, B:164:0x021f, B:171:0x0235, B:173:0x023b, B:175:0x0240, B:177:0x0248, B:179:0x0250, B:182:0x0259, B:184:0x0265, B:186:0x026a, B:189:0x0270, B:193:0x0280, B:195:0x029a, B:197:0x02a6, B:202:0x02b3, B:204:0x02bf, B:206:0x02c9, B:205:0x02c4, B:198:0x02ac, B:169:0x022c, B:170:0x0231), top: B:221:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ea A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object parseValue(java.lang.reflect.Field r8, java.lang.reflect.Type r9, java.util.ArrayList<java.lang.reflect.Type> r10, java.lang.Object r11, com.google.api.client.json.CustomizeJsonParser r12, boolean r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 852
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.json.JsonParser.parseValue(java.lang.reflect.Field, java.lang.reflect.Type, java.util.ArrayList, java.lang.Object, com.google.api.client.json.CustomizeJsonParser, boolean):java.lang.Object");
    }

    private static Field getCachedTypemapFieldFor(Class<?> cls) {
        Field field = null;
        if (cls == null) {
            return null;
        }
        lock.lock();
        try {
            if (cachedTypemapFields.containsKey(cls)) {
                return cachedTypemapFields.get(cls);
            }
            for (FieldInfo fieldInfo : ClassInfo.of(cls).getFieldInfos()) {
                Field field2 = fieldInfo.getField();
                JsonPolymorphicTypeMap jsonPolymorphicTypeMap = (JsonPolymorphicTypeMap) field2.getAnnotation(JsonPolymorphicTypeMap.class);
                if (jsonPolymorphicTypeMap != null) {
                    Preconditions.checkArgument(field == null, "Class contains more than one field with @JsonPolymorphicTypeMap annotation: %s", cls);
                    Preconditions.checkArgument(Data.isPrimitive(field2.getType()), "Field which has the @JsonPolymorphicTypeMap, %s, is not a supported type: %s", cls, field2.getType());
                    JsonPolymorphicTypeMap.TypeDef[] typeDefinitions = jsonPolymorphicTypeMap.typeDefinitions();
                    HashSet newHashSet = Sets.newHashSet();
                    Preconditions.checkArgument(typeDefinitions.length > 0, "@JsonPolymorphicTypeMap must have at least one @TypeDef");
                    for (JsonPolymorphicTypeMap.TypeDef typeDef : typeDefinitions) {
                        Preconditions.checkArgument(newHashSet.add(typeDef.key()), "Class contains two @TypeDef annotations with identical key: %s", typeDef.key());
                    }
                    field = field2;
                }
            }
            cachedTypemapFields.put(cls, field);
            return field;
        } finally {
            lock.unlock();
        }
    }
}
