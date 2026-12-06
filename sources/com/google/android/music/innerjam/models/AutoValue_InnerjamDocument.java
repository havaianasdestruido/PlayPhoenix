package com.google.android.music.innerjam.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.document.Document;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_InnerjamDocument extends C$AutoValue_InnerjamDocument {
    public static final Parcelable.Creator<AutoValue_InnerjamDocument> CREATOR = new Parcelable.Creator<AutoValue_InnerjamDocument>() { // from class: com.google.android.music.innerjam.models.AutoValue_InnerjamDocument.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_InnerjamDocument createFromParcel(Parcel in) {
            return new AutoValue_InnerjamDocument((Document) in.readParcelable(InnerjamDocument.class.getClassLoader()), in.readInt(), in.readInt(), in.readInt(), in.readInt(), in.readInt() == 0 ? in.readString() : null, in.readInt(), in.readInt(), in.readFloat(), in.readInt(), in.readInt() == 0 ? in.readString() : null, in.readInt() == 0 ? in.readString() : null, in.readInt() == 0 ? in.readString() : null, in.readInt() == 0 ? in.readString() : null, (InnerjamDocumentModuleHeader) in.readParcelable(InnerjamDocument.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_InnerjamDocument[] newArray(int size) {
            return new AutoValue_InnerjamDocument[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_InnerjamDocument(Document document, int titleColor, int titleUnderlineColor, int subtitleColor, int descriptionColor, String number, int numberColor, int numberBackgroundColor, float imageAspectRatio, int imageRepresentativeColor, String a11yText, String logToken, String dismissalKey, String trackLockerId, InnerjamDocumentModuleHeader moduleHeader) {
        super(document, titleColor, titleUnderlineColor, subtitleColor, descriptionColor, number, numberColor, numberBackgroundColor, imageAspectRatio, imageRepresentativeColor, a11yText, logToken, dismissalKey, trackLockerId, moduleHeader);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(getDocument(), flags);
        dest.writeInt(getTitleColor());
        dest.writeInt(getTitleUnderlineColor());
        dest.writeInt(getSubtitleColor());
        dest.writeInt(getDescriptionColor());
        if (getNumber() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getNumber());
        }
        dest.writeInt(getNumberColor());
        dest.writeInt(getNumberBackgroundColor());
        dest.writeFloat(getImageAspectRatio());
        dest.writeInt(getImageRepresentativeColor());
        if (getA11yText() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getA11yText());
        }
        if (getLogToken() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getLogToken());
        }
        if (getDismissalKey() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getDismissalKey());
        }
        if (getTrackLockerId() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getTrackLockerId());
        }
        dest.writeParcelable(getModuleHeader(), flags);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
