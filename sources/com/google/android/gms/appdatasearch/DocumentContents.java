package com.google.android.gms.appdatasearch;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public class DocumentContents extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<DocumentContents> CREATOR = new zzd();
    public final Account account;
    public final boolean globalSearchEnabled;
    public final String schemaOrgType;
    final DocumentSection[] zzafY;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DocumentContents(DocumentSection[] documentSectionArr, String str, boolean z, Account account) {
        this.zzafY = documentSectionArr;
        this.schemaOrgType = str;
        this.globalSearchEnabled = z;
        this.account = account;
    }

    public boolean equals(Object obj) {
        if (obj instanceof DocumentContents) {
            DocumentContents documentContents = (DocumentContents) obj;
            return com.google.android.gms.common.internal.zzaa.equal(this.schemaOrgType, documentContents.schemaOrgType) && com.google.android.gms.common.internal.zzaa.equal(Boolean.valueOf(this.globalSearchEnabled), Boolean.valueOf(documentContents.globalSearchEnabled)) && com.google.android.gms.common.internal.zzaa.equal(this.account, documentContents.account) && Arrays.equals(getDocumentSectionContents(), documentContents.getDocumentSectionContents());
        }
        return false;
    }

    public DocumentSection[] getDocumentSectionContents() {
        return this.zzafY;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzaa.hashCode(this.schemaOrgType, Boolean.valueOf(this.globalSearchEnabled), this.account, Integer.valueOf(Arrays.hashCode(this.zzafY)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzd.zza(this, parcel, i);
    }
}
