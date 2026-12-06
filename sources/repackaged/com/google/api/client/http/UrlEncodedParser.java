package repackaged.com.google.api.client.http;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import repackaged.com.google.api.client.escape.CharEscapers;
import repackaged.com.google.api.client.util.ClassInfo;
import repackaged.com.google.api.client.util.FieldInfo;
import repackaged.com.google.api.client.util.GenericData;

/* loaded from: classes2.dex */
public final class UrlEncodedParser {
    public static void parse(final String content, final Object data) {
        String substring;
        int i;
        String str;
        Class<?> cls = data.getClass();
        ClassInfo of = ClassInfo.of(cls);
        GenericData genericData = GenericData.class.isAssignableFrom(cls) ? (GenericData) data : null;
        Map map = Map.class.isAssignableFrom(cls) ? (Map) data : null;
        int i2 = 0;
        int length = content.length();
        int indexOf = content.indexOf(61);
        while (i2 < length) {
            int indexOf2 = content.indexOf(38, i2);
            if (indexOf2 == -1) {
                indexOf2 = length;
            }
            if (indexOf != -1 && indexOf < indexOf2) {
                substring = content.substring(i2, indexOf);
                str = CharEscapers.decodeUri(content.substring(indexOf + 1, indexOf2));
                i = content.indexOf(61, indexOf2 + 1);
            } else {
                substring = content.substring(i2, indexOf2);
                i = indexOf;
                str = "";
            }
            String decodeUri = CharEscapers.decodeUri(substring);
            FieldInfo fieldInfo = of.getFieldInfo(decodeUri);
            if (fieldInfo != null) {
                Class<?> cls2 = fieldInfo.type;
                if (Collection.class.isAssignableFrom(cls2)) {
                    Collection<Object> collection = (Collection) fieldInfo.getValue(data);
                    if (collection == null) {
                        collection = ClassInfo.newCollectionInstance(cls2);
                        fieldInfo.setValue(data, collection);
                    }
                    collection.add(FieldInfo.parsePrimitiveValue(ClassInfo.getCollectionParameter(fieldInfo.field), str));
                } else {
                    fieldInfo.setValue(data, FieldInfo.parsePrimitiveValue(cls2, str));
                }
            } else {
                ArrayList arrayList = (ArrayList) map.get(decodeUri);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    if (genericData != null) {
                        genericData.set(decodeUri, arrayList);
                    } else {
                        map.put(decodeUri, arrayList);
                    }
                }
                arrayList.add(str);
            }
            i2 = indexOf2 + 1;
            indexOf = i;
        }
    }
}
