package com.google.android.music.ui.wear;

import com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceController;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
final class DefaultUnpinWarningPolicy implements ManageWearDownloadsOneDeviceController.UnpinWarningPolicy {
    private final Settings mSettings;

    /* loaded from: classes2.dex */
    interface Settings {
        boolean getUnpinConfirmatonDialogEnabled();

        void setUnpinConfirmationDialogEnabled(boolean unpinConfirmationDialogEnabled);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DefaultUnpinWarningPolicy(Settings settings) {
        this.mSettings = (Settings) Preconditions.checkNotNull(settings);
    }

    @Override // com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceController.UnpinWarningPolicy
    public boolean shouldShowUnpinWarningIfTapped(ManageWearDownloadsOneDeviceController.ListItem listItem) {
        return listItem.syncEnabled && (((float) listItem.sizeBytes) * listItem.completionPercentage) / 100.0f >= 2.0E7f && this.mSettings.getUnpinConfirmatonDialogEnabled();
    }

    @Override // com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceController.UnpinWarningPolicy
    public void disableUnpinWarnings() {
        this.mSettings.setUnpinConfirmationDialogEnabled(false);
    }
}
