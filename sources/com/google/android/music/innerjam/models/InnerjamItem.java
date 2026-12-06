package com.google.android.music.innerjam.models;

import android.os.Parcelable;
import com.google.android.music.innerjam.models.C$AutoValue_InnerjamItem;
import com.google.android.music.models.ValidationException;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class InnerjamItem implements Parcelable {
    public abstract int getCardType();

    public abstract List<InnerjamContextMenuItem> getContextMenuItemList();

    public abstract int getCursorIndex();

    public abstract InnerjamPlayButton getPlayButton();

    public abstract Builder toBuilder();

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        abstract InnerjamItem autoBuild();

        public abstract Builder setCardType(int cardType);

        public abstract Builder setContextMenuItemList(List<InnerjamContextMenuItem> contextMenuItemList);

        public abstract Builder setCursorIndex(int cursorIndex);

        public abstract Builder setPlayButton(InnerjamPlayButton playButton);

        public InnerjamItem build() {
            InnerjamItem autoBuild = autoBuild();
            autoBuild.validate();
            return autoBuild;
        }
    }

    void validate() throws ValidationException {
        if (getContextMenuItemList() != null && getContextMenuItemList().size() == 0) {
            throw new ValidationException("Action list cannot be empty");
        }
    }

    public static Builder newBuilder() {
        return new C$AutoValue_InnerjamItem.Builder().setCardType(0);
    }
}
