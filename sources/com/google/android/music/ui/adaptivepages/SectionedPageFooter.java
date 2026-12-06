package com.google.android.music.ui.adaptivepages;

import android.content.Context;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.innerjam.actions.ActionRegistry;
import com.google.android.music.models.innerjam.visuals.ActionableText;
import com.google.internal.play.music.innerjam.v1.renderers.SectionedPageModuleV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.SmallTextFooterV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.ActionableTextV1Proto;

/* loaded from: classes2.dex */
public class SectionedPageFooter extends FrameLayout {
    private ActionRegistry mActionRegistry;
    private SectionedPageModuleV1Proto.SectionedPageModuleFooter mFooter;

    public SectionedPageFooter(Context context) {
        super(context);
    }

    public SectionedPageFooter(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void bind(SectionedPageModuleV1Proto.SectionedPageModuleFooter sectionedPageModuleFooter, ActionRegistry registry) {
        SectionedPageModuleV1Proto.SectionedPageModuleFooter sectionedPageModuleFooter2 = this.mFooter;
        if (sectionedPageModuleFooter2 != null && sectionedPageModuleFooter2.equals(sectionedPageModuleFooter)) {
            return;
        }
        this.mFooter = sectionedPageModuleFooter;
        this.mActionRegistry = registry;
        removeAllViews();
        if (AnonymousClass1.$SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$SectionedPageModuleV1Proto$SectionedPageModuleFooter$TypeCase[this.mFooter.getTypeCase().ordinal()] == 1) {
            configureSmallTextFooter();
            return;
        }
        String valueOf = String.valueOf(this.mFooter.getTypeCase());
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 57);
        sb.append("Rendering not supported for SectionedPageFooter of type: ");
        sb.append(valueOf);
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: com.google.android.music.ui.adaptivepages.SectionedPageFooter$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$SectionedPageModuleV1Proto$SectionedPageModuleFooter$TypeCase;

        static {
            int[] iArr = new int[SectionedPageModuleV1Proto.SectionedPageModuleFooter.TypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$SectionedPageModuleV1Proto$SectionedPageModuleFooter$TypeCase = iArr;
            try {
                iArr[SectionedPageModuleV1Proto.SectionedPageModuleFooter.TypeCase.SMALL_TEXT_FOOTER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
        }
    }

    private void configureSmallTextFooter() {
        SmallTextFooterV1Proto.SmallTextFooterDescriptor smallTextFooter = this.mFooter.getSmallTextFooter();
        LayoutInflater.from(getContext()).inflate(R.layout.ij_renderer_small_text_footer, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(R.id.footer_text);
        CharSequence charSequence = "";
        for (ActionableTextV1Proto.ActionableText actionableText : smallTextFooter.getContentList()) {
            charSequence = TextUtils.concat(charSequence, ActionableText.fromProto(actionableText).decorate(this.mActionRegistry, getContext()));
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(charSequence);
    }
}
