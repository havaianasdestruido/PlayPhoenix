package com.google.android.music.models.innerjam.visuals;

import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import com.google.android.music.models.innerjam.visuals.C$AutoValue_AttributedText;
import com.google.android.music.utils.ColorUtils;
import com.google.internal.play.music.innerjam.v1.visuals.AttributedTextV1Proto;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class AttributedText implements Parcelable {

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract AttributedText build();

        public abstract Builder setColor(int color);

        public abstract Builder setDecorations(List<AttributedTextV1Proto.TextDecoration> decorations);

        public abstract Builder setText(String text);
    }

    public abstract int getColor();

    public abstract List<AttributedTextV1Proto.TextDecoration> getDecorations();

    public abstract String getText();

    public static Builder newBuilder() {
        return new C$AutoValue_AttributedText.Builder();
    }

    public static AttributedText fromProto(AttributedTextV1Proto.AttributedText attributedTextProto) {
        List<AttributedTextV1Proto.TextDecoration> decorationList;
        Builder color = newBuilder().setText(attributedTextProto.getText()).setColor(ColorUtils.getArgbColor(attributedTextProto.getColor()));
        if (attributedTextProto.getDecorationList().size() == 0) {
            decorationList = null;
        } else {
            decorationList = attributedTextProto.getDecorationList();
        }
        return color.setDecorations(decorationList).build();
    }

    public CharSequence decorate() {
        SpannableString spannableString = new SpannableString(getText());
        List<AttributedTextV1Proto.TextDecoration> decorations = getDecorations();
        if (decorations == null) {
            return spannableString;
        }
        for (AttributedTextV1Proto.TextDecoration textDecoration : decorations) {
            int i = AnonymousClass1.$SwitchMap$com$google$internal$play$music$innerjam$v1$visuals$AttributedTextV1Proto$TextDecoration[textDecoration.ordinal()];
            if (i == 1) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 0);
            } else if (i == 2) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 0);
            } else if (i == 3) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 0);
            } else {
                int number = textDecoration.getNumber();
                StringBuilder sb = new StringBuilder(42);
                sb.append("Not supported decoration type: ");
                sb.append(number);
                Log.e("AttributedText", sb.toString());
            }
        }
        spannableString.setSpan(new ForegroundColorSpan(getColor()), 0, spannableString.length(), 0);
        return spannableString;
    }

    /* renamed from: com.google.android.music.models.innerjam.visuals.AttributedText$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$innerjam$v1$visuals$AttributedTextV1Proto$TextDecoration;

        static {
            int[] iArr = new int[AttributedTextV1Proto.TextDecoration.values().length];
            $SwitchMap$com$google$internal$play$music$innerjam$v1$visuals$AttributedTextV1Proto$TextDecoration = iArr;
            try {
                iArr[AttributedTextV1Proto.TextDecoration.UNDERLINE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$visuals$AttributedTextV1Proto$TextDecoration[AttributedTextV1Proto.TextDecoration.STRONG.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$visuals$AttributedTextV1Proto$TextDecoration[AttributedTextV1Proto.TextDecoration.EMPHASIS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }
}
