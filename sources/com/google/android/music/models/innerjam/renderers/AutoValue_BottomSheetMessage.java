package com.google.android.music.models.innerjam.renderers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.models.innerjam.visuals.AttributedText;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_BottomSheetMessage extends C$AutoValue_BottomSheetMessage {
    public static final Parcelable.Creator<AutoValue_BottomSheetMessage> CREATOR = new Parcelable.Creator<AutoValue_BottomSheetMessage>() { // from class: com.google.android.music.models.innerjam.renderers.AutoValue_BottomSheetMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_BottomSheetMessage createFromParcel(Parcel in) {
            return new AutoValue_BottomSheetMessage((AttributedText) in.readParcelable(BottomSheetMessage.class.getClassLoader()), (AttributedText) in.readParcelable(BottomSheetMessage.class.getClassLoader()), in.readArrayList(BottomSheetMessage.class.getClassLoader()), in.readInt() == 1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_BottomSheetMessage[] newArray(int size) {
            return new AutoValue_BottomSheetMessage[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_BottomSheetMessage(AttributedText title, AttributedText body, List<TextButtonDescriptor> buttons, boolean allowTapOutside) {
        super(title, body, buttons, allowTapOutside);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(getTitle(), flags);
        dest.writeParcelable(getBody(), flags);
        dest.writeList(getButtons());
        dest.writeInt(getAllowTapOutside() ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
