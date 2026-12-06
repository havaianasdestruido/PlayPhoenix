package com.google.android.exoplayer.extractor;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class GaplessInfo {
    private static final Pattern GAPLESS_COMMENT_PATTERN = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public final int encoderDelay;
    public final int encoderPadding;

    public static GaplessInfo createFromComment(String name, String data) {
        if ("iTunSMPB".equals(name)) {
            Matcher matcher = GAPLESS_COMMENT_PATTERN.matcher(data);
            if (matcher.find()) {
                try {
                    int parseInt = Integer.parseInt(matcher.group(1), 16);
                    int parseInt2 = Integer.parseInt(matcher.group(2), 16);
                    if (parseInt == 0 && parseInt2 == 0) {
                        return null;
                    }
                    return new GaplessInfo(parseInt, parseInt2);
                } catch (NumberFormatException e) {
                }
            }
            return null;
        }
        return null;
    }

    public static GaplessInfo createFromXingHeaderValue(int value) {
        int i = value >> 12;
        int i2 = value & 4095;
        if (i == 0 && i2 == 0) {
            return null;
        }
        return new GaplessInfo(i, i2);
    }

    private GaplessInfo(int encoderDelay, int encoderPadding) {
        this.encoderDelay = encoderDelay;
        this.encoderPadding = encoderPadding;
    }
}
