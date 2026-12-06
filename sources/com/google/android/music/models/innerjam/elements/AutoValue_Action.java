package com.google.android.music.models.innerjam.elements;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_Action extends C$AutoValue_Action {
    public static final Parcelable.Creator<AutoValue_Action> CREATOR = new Parcelable.Creator<AutoValue_Action>() { // from class: com.google.android.music.models.innerjam.elements.AutoValue_Action.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Action createFromParcel(Parcel in) {
            return new AutoValue_Action((DismissalOption) in.readParcelable(Action.class.getClassLoader()), (ExternalUrl) in.readParcelable(Action.class.getClassLoader()), (InternalUrl) in.readParcelable(Action.class.getClassLoader()), (RequestCapability) in.readParcelable(Action.class.getClassLoader()), (ShowPage) in.readParcelable(Action.class.getClassLoader()), (ShowModule) in.readParcelable(Action.class.getClassLoader()), (StartPlayableItem) in.readParcelable(Action.class.getClassLoader()), (PurchaseOption) in.readParcelable(Action.class.getClassLoader()), (NavigationAction) in.readParcelable(Action.class.getClassLoader()), (StartFeedback) in.readParcelable(Action.class.getClassLoader()), (SetUserSetting) in.readParcelable(Action.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Action[] newArray(int size) {
            return new AutoValue_Action[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_Action(DismissalOption dismissalOption, ExternalUrl externalUrl, InternalUrl internalUrl, RequestCapability requestCapability, ShowPage showPage, ShowModule showModule, StartPlayableItem startPlayableItem, PurchaseOption purchaseOption, NavigationAction navigationAction, StartFeedback startFeedback, SetUserSetting setUserSetting) {
        super(dismissalOption, externalUrl, internalUrl, requestCapability, showPage, showModule, startPlayableItem, purchaseOption, navigationAction, startFeedback, setUserSetting);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(getDismissalOption(), flags);
        dest.writeParcelable(getExternalUrl(), flags);
        dest.writeParcelable(getInternalUrl(), flags);
        dest.writeParcelable(getRequestCapability(), flags);
        dest.writeParcelable(getShowPage(), flags);
        dest.writeParcelable(getShowModule(), flags);
        dest.writeParcelable(getStartPlayableItem(), flags);
        dest.writeParcelable(getPurchaseOption(), flags);
        dest.writeParcelable(getNavigationAction(), flags);
        dest.writeParcelable(getStartFeedback(), flags);
        dest.writeParcelable(getSetUserSetting(), flags);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
