package com.google.android.libraries.storage.file.common.internal;

import android.net.Uri;
import android.text.TextUtils;
import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class LiteTransformFragments {
    private static final Pattern XFORM_NAME_PATTERN = Pattern.compile("(\\w+).*");

    public static String joinTransformSpecs(List<String> list) {
        if (list.isEmpty()) {
            return null;
        }
        String valueOf = String.valueOf("transform=");
        String valueOf2 = String.valueOf(Joiner.on("+").join(list));
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    public static String parseSpecName(String str) {
        Matcher matcher = XFORM_NAME_PATTERN.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        String valueOf = String.valueOf(str);
        throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid fragment spec: ".concat(valueOf) : new String("Invalid fragment spec: "));
    }

    public static ImmutableList<String> parseTransformNames(Uri uri) {
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList<String> parseTransformSpecs = parseTransformSpecs(uri);
        int size = parseTransformSpecs.size();
        for (int i = 0; i < size; i++) {
            builder.add((ImmutableList.Builder) parseSpecName(parseTransformSpecs.get(i)));
        }
        return builder.build();
    }

    public static ImmutableList<String> parseTransformSpecs(Uri uri) {
        String encodedFragment = uri.getEncodedFragment();
        if (TextUtils.isEmpty(encodedFragment) || !encodedFragment.startsWith("transform=")) {
            return ImmutableList.of();
        }
        return ImmutableList.copyOf(Splitter.on("+").omitEmptyStrings().split(encodedFragment.substring("transform=".length())));
    }
}
