package com.google.android.music.models.innerjam.renderers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.visuals.AttributedText;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_SystemNotificationMessage extends C$AutoValue_SystemNotificationMessage {
    public static final Parcelable.Creator<AutoValue_SystemNotificationMessage> CREATOR = new Parcelable.Creator<AutoValue_SystemNotificationMessage>() { // from class: com.google.android.music.models.innerjam.renderers.AutoValue_SystemNotificationMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_SystemNotificationMessage createFromParcel(Parcel in) {
            return new AutoValue_SystemNotificationMessage((AttributedText) in.readParcelable(SystemNotificationMessage.class.getClassLoader()), (AttributedText) in.readParcelable(SystemNotificationMessage.class.getClassLoader()), in.readArrayList(SystemNotificationMessage.class.getClassLoader()), in.readInt() == 0 ? in.readString() : null, in.readArrayList(SystemNotificationMessage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_SystemNotificationMessage[] newArray(int size) {
            return new AutoValue_SystemNotificationMessage[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_SystemNotificationMessage(AttributedText title, AttributedText body, List<IconTextButtonDescriptor> buttons, String thumbnailImageReference, List<Action> bodyClickActions) {
        super(title, body, buttons, thumbnailImageReference, bodyClickActions);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(getTitle(), flags);
        dest.writeParcelable(getBody(), flags);
        dest.writeList(getButtons());
        if (getThumbnailImageReference() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getThumbnailImageReference());
        }
        dest.writeList(getBodyClickActions());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
