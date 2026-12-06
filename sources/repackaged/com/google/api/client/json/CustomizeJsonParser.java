package repackaged.com.google.api.client.json;

import java.lang.reflect.Field;
import java.util.Collection;

/* loaded from: classes2.dex */
public class CustomizeJsonParser {
    public boolean stopAt(final Object context, final String key) {
        return false;
    }

    public void handleUnrecognizedKey(final Object context, final String key) {
    }

    public Collection<Object> newInstanceForArray(final Object context, final Field field) {
        return null;
    }

    public Object newInstanceForObject(final Object context, final Class<?> fieldClass) {
        return null;
    }
}
