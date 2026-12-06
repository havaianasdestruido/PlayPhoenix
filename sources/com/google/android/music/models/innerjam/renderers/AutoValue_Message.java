package com.google.android.music.models.innerjam.renderers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.models.innerjam.elements.DismissalOption;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_Message extends C$AutoValue_Message {
    public static final Parcelable.Creator<AutoValue_Message> CREATOR = new Parcelable.Creator<AutoValue_Message>() { // from class: com.google.android.music.models.innerjam.renderers.AutoValue_Message.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Message createFromParcel(Parcel in) {
            return new AutoValue_Message((RenderContext) in.readParcelable(Message.class.getClassLoader()), (BottomSheetMessage) in.readParcelable(Message.class.getClassLoader()), (SystemNotificationMessage) in.readParcelable(Message.class.getClassLoader()), (CompatibilityLoggingTokens) in.readParcelable(Message.class.getClassLoader()), in.readString(), (DismissalOption) in.readParcelable(Message.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Message[] newArray(int size) {
            return new AutoValue_Message[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_Message(RenderContext renderContext, BottomSheetMessage bottomSheetMessage, SystemNotificationMessage systemNotificationMessage, CompatibilityLoggingTokens compatibilityLoggingTokens, String dismissalKey, DismissalOption dismissalOption) {
        super(renderContext, bottomSheetMessage, systemNotificationMessage, compatibilityLoggingTokens, dismissalKey, dismissalOption);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(getRenderContext(), flags);
        dest.writeParcelable(getBottomSheetMessage(), flags);
        dest.writeParcelable(getSystemNotificationMessage(), flags);
        dest.writeParcelable(getCompatibilityLoggingTokens(), flags);
        dest.writeString(getDismissalKey());
        dest.writeParcelable(getDismissalOption(), flags);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
