package com.google.android.music.store;

import android.net.Uri;
import com.google.common.base.Preconditions;
import java.util.List;

/* loaded from: classes2.dex */
public class ConfigContent {
    public static final Uri ALL_KEYS_URI;
    public static final Uri CONTENT_URI;
    public static final Uri INDIVIDUAL_KEY_URI;

    /* loaded from: classes2.dex */
    public static abstract class NamespaceAndName {
        public abstract String getName();

        public abstract int getNamespace();

        public static NamespaceAndName create(int namespace, String name) {
            return new AutoValue_ConfigContent_NamespaceAndName(namespace, name);
        }
    }

    static {
        Uri parse = Uri.parse("content://com.google.android.music.ConfigContent");
        CONTENT_URI = parse;
        ALL_KEYS_URI = Uri.withAppendedPath(parse, "all-keys");
        INDIVIDUAL_KEY_URI = Uri.withAppendedPath(CONTENT_URI, "one-key");
    }

    private static int parseNamespaceFromString(String namespaceString) {
        return Integer.parseInt(namespaceString);
    }

    public static Uri getUriForAllKeysInNamespace(int namespace) {
        return Uri.withAppendedPath(ALL_KEYS_URI, Integer.toString(namespace));
    }

    public static int getNamespaceFromUriForAllKeysOfNamespace(Uri uri) {
        return parseNamespaceFromString(uri.getLastPathSegment());
    }

    public static Uri getUriForKey(int namespace, String name) {
        return INDIVIDUAL_KEY_URI.buildUpon().appendPath(Integer.toString(namespace)).appendPath(name).build();
    }

    public static NamespaceAndName getNamespaceAndNameFromUriForKey(Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        Preconditions.checkArgument(pathSegments.size() >= 2, "URI had more than 2 path segments. It was probably not generated via a call to getUriForKey");
        return NamespaceAndName.create(parseNamespaceFromString(pathSegments.get(pathSegments.size() - 2)), pathSegments.get(pathSegments.size() - 1));
    }

    public static int getSchemaType(int namespace) {
        if (namespace != 0) {
            if (namespace != 1) {
                if (namespace != 2) {
                    if (namespace == 3) {
                        return 4;
                    }
                    StringBuilder sb = new StringBuilder(34);
                    sb.append("Unrecognized namespace ");
                    sb.append(namespace);
                    throw new IllegalArgumentException(sb.toString());
                }
                return 3;
            }
            return 2;
        }
        return 1;
    }
}
