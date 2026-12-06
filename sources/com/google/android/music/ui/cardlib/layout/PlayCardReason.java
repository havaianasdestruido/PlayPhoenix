package com.google.android.music.ui.cardlib.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.art.SimpleArtView;

/* loaded from: classes2.dex */
public class PlayCardReason extends LinearLayout {
    private Context mContext;
    private TextView mReason;
    private SimpleArtView mReasonImage;

    public PlayCardReason(Context context) {
        super(context);
        this.mContext = context;
    }

    public PlayCardReason(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mContext = context;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mReason = (TextView) findViewById(R.id.li_reason);
        this.mReasonImage = (SimpleArtView) findViewById(R.id.li_thumbnail_reason);
    }

    public void bind(CharSequence reason, String url) {
        this.mReason.setText(reason);
        this.mReasonImage.setVisibility(8);
        if (url != null) {
            Log.wtf("View", "implementation needed for non-null url", new Throwable());
        }
    }

    public void setReasonMaxLines(int reasonMaxLines) {
        this.mReason.setMaxLines(reasonMaxLines);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        int height = getHeight();
        int width = getWidth();
        int measuredHeight = this.mReason.getMeasuredHeight();
        int measuredHeight2 = this.mReasonImage.getMeasuredHeight();
        int measuredWidth = this.mReasonImage.getMeasuredWidth();
        if (measuredHeight2 > measuredHeight) {
            int i = (height - measuredHeight2) / 2;
            this.mReasonImage.layout(0, i, measuredWidth, measuredHeight2 + i);
            int i2 = (height - measuredHeight) / 2;
            this.mReason.layout(measuredWidth, i2, width, measuredHeight + i2);
            return;
        }
        int i3 = (height - measuredHeight) / 2;
        int i4 = measuredHeight + i3;
        this.mReasonImage.layout(0, i3, measuredWidth, i4);
        this.mReason.layout(measuredWidth, i3, width, i4);
    }

    /* renamed from: com.google.android.music.ui.cardlib.layout.PlayCardReason$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$document$Document$Type;

        static {
            int[] iArr = new int[Document.Type.values().length];
            $SwitchMap$com$google$android$music$document$Document$Type = iArr;
            try {
                iArr[Document.Type.ALBUM.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.RADIO.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PLAYLIST.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    public void setReasonIcon(final Document doc) {
        int i;
        int i2 = AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[doc.getType().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    if (doc.getPlaylistType() == 50) {
                        if (!UIStateManager.getInstance().getPrefs().displayRadioAsInstantMix()) {
                            i = R.drawable.ic_reason_radio;
                        } else {
                            i = R.drawable.ic_reason_instantmix;
                        }
                    } else {
                        i = R.drawable.ic_reason_playlist;
                    }
                } else {
                    return;
                }
            } else if (doc.getMainstageReason() == 8) {
                i = R.drawable.ic_reason_youtube;
            } else {
                i = R.drawable.ic_reason_radio;
            }
        } else if (doc.getMainstageReason() == 4) {
            i = R.drawable.ic_reason_newrelease;
        } else {
            i = R.drawable.ic_reason_album;
        }
        this.mReason.setCompoundDrawablesWithIntrinsicBounds(i, 0, 0, 0);
    }
}
