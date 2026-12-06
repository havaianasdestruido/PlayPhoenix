package com.google.android.music.ui;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.Html;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.ui.cardlib.ContainerMetadata;
import com.google.android.music.utils.ConfigUtils;

/* loaded from: classes2.dex */
public class ExpandedDescriptionFragment extends Fragment {
    private TextView mDescription;
    private TextView mDescriptionAttribution;
    private TextView mTitle;

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        ContainerMetadata containerMetadata = (ContainerMetadata) getArguments().getParcelable("containerMetadata");
        View inflate = inflater.inflate(R.layout.material_container_expanded_description, container, false);
        if (containerMetadata != null) {
            TextView textView = (TextView) inflate.findViewById(R.id.title);
            this.mTitle = textView;
            textView.setText(containerMetadata.primaryTitle);
            TextView textView2 = (TextView) inflate.findViewById(R.id.full_description);
            this.mDescription = textView2;
            textView2.setText(containerMetadata.description);
            if (ConfigUtils.isDescriptionAttributionEnabled()) {
                TextView textView3 = (TextView) inflate.findViewById(R.id.full_description_attribution);
                this.mDescriptionAttribution = textView3;
                textView3.setMovementMethod(LinkMovementMethod.getInstance());
                setDescriptionAttribution(containerMetadata);
            }
        }
        return inflate;
    }

    private void setDescriptionAttribution(ContainerMetadata metadata) {
        String str;
        URLSpan[] uRLSpanArr;
        String str2 = metadata.descriptionAttrSourceTitle;
        String str3 = metadata.descriptionAttrSourceUrl;
        String str4 = metadata.descriptionAttrLicenseTitle;
        String str5 = metadata.descriptionAttrLicenseUrl;
        boolean z = !TextUtils.isEmpty(str2);
        boolean z2 = !TextUtils.isEmpty(str3);
        boolean z3 = !TextUtils.isEmpty(str4);
        boolean z4 = !TextUtils.isEmpty(str5);
        if (z || z3) {
            if (!z3 && z) {
                if (!z2) {
                    str = getActivity().getResources().getString(R.string.description_attribution_st, str2);
                } else {
                    str = getActivity().getResources().getString(R.string.description_attribution_su_st, str3, str2);
                }
            } else if (z3 && !z) {
                if (!z4) {
                    str = getActivity().getResources().getString(R.string.description_attribution_lt, str4);
                } else {
                    str = getActivity().getResources().getString(R.string.description_attribution_lu_lt, str5, str4);
                }
            } else {
                if (z3 && z) {
                    if (z2 && z4) {
                        str = getActivity().getResources().getString(R.string.description_attribution_su_st_lu_lt, str3, str2, str5, str4);
                    } else if (z2 && !z4) {
                        str = getActivity().getResources().getString(R.string.description_attribution_su_st_lt, str3, str2, str4);
                    } else if (!z2 && z4) {
                        str = getActivity().getResources().getString(R.string.description_attribution_st_lu_lt, str2, str5, str4);
                    } else if (!z2 && !z4) {
                        str = getActivity().getResources().getString(R.string.description_attribution_st_lt, str2, str4);
                    }
                }
                str = "";
            }
            Spannable spannable = (Spannable) Html.fromHtml(str);
            for (URLSpan uRLSpan : (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class)) {
                spannable.setSpan(new UnderlineSpan(this) { // from class: com.google.android.music.ui.ExpandedDescriptionFragment.1
                    @Override // android.text.style.UnderlineSpan, android.text.style.CharacterStyle
                    public void updateDrawState(TextPaint tp) {
                        tp.setUnderlineText(false);
                    }
                }, spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 0);
            }
            this.mDescriptionAttribution.setText(spannable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Bundle createArguments(ContainerMetadata metadata) {
        Bundle bundle = new Bundle();
        if (metadata != null) {
            bundle.putParcelable("containerMetadata", metadata);
        }
        return bundle;
    }
}
