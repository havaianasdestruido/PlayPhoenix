package com.google.android.music.ui.settings;

import android.content.Context;
import android.support.v4.util.Pair;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.utils.IOUtils;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public final class StorageUsageView extends FrameLayout {
    private ProgressBar mBar;
    private long mFreeBytes;
    private TextView mFreeSpaceCaption;
    private long mMusicBytes;
    private long mOtherBytes;
    private TextView mUsedSpaceUnits;
    private TextView mUsedSpaceValue;

    public StorageUsageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        inflateViews();
    }

    public void setOtherBytes(long bytes) {
        this.mOtherBytes = bytes;
        updateUi();
    }

    public void setMusicBytes(long bytes) {
        this.mMusicBytes = bytes;
        updateUi();
    }

    public void setFreeBytes(long bytes) {
        this.mFreeBytes = bytes;
        updateUi();
    }

    private void updateUi() {
        int i;
        float max = (float) Math.max(this.mOtherBytes + this.mMusicBytes + this.mFreeBytes, 1L);
        int fractionAsPercentage = fractionAsPercentage((float) this.mOtherBytes, max);
        long j = this.mMusicBytes;
        if (j > 0) {
            i = Math.max(1, fractionAsPercentage((float) j, max));
        } else {
            i = 0;
        }
        this.mBar.setProgress(fractionAsPercentage);
        this.mBar.setSecondaryProgress(fractionAsPercentage + i);
        Pair<String, String> spaceBytesToValueAndUnits = spaceBytesToValueAndUnits(this.mMusicBytes);
        this.mUsedSpaceValue.setText(spaceBytesToValueAndUnits.first);
        this.mUsedSpaceUnits.setText(spaceBytesToValueAndUnits.second);
        this.mFreeSpaceCaption.setText(freeSpaceBytesToLocalizedString(this.mFreeBytes));
    }

    private int fractionAsPercentage(float numerator, float denominator) {
        return (int) ((numerator / denominator) * 100.0f);
    }

    private void inflateViews() {
        inflate(getContext(), R.layout.storage_usage_view, this);
        this.mBar = (ProgressBar) Preconditions.checkNotNull(findViewById(R.id.storage_usage_bar));
        this.mFreeSpaceCaption = (TextView) Preconditions.checkNotNull(findViewById(R.id.storage_usage_free_caption));
        this.mUsedSpaceValue = (TextView) Preconditions.checkNotNull(findViewById(R.id.header_text_storage_used_value));
        this.mUsedSpaceUnits = (TextView) Preconditions.checkNotNull(findViewById(R.id.header_text_storage_used_units));
    }

    private Pair<String, String> spaceBytesToValueAndUnits(long bytes) {
        if (bytes == 0) {
            return Pair.create("0", getContext().getString(R.string.units_megabytes));
        }
        return IOUtils.readableFileSize(bytes, IOUtils.getSizeUnitStrings(getContext()));
    }

    private String freeSpaceBytesToLocalizedString(long freeBytes) {
        Pair<String, String> spaceBytesToValueAndUnits = spaceBytesToValueAndUnits(freeBytes);
        return getResources().getString(R.string.free_space_formatting, spaceBytesToValueAndUnits.first, spaceBytesToValueAndUnits.second);
    }
}
