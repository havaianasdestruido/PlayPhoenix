package com.google.android.gms.appdatasearch;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* loaded from: classes.dex */
public class SuggestionResults extends com.google.android.gms.common.internal.safeparcel.zza implements Iterable<SuggestionResults.Result> {
    public static final Parcelable.Creator<SuggestionResults> CREATOR = new zzag();
    final String mErrorMessage;
    final String[] zzahU;
    final String[] zzahV;

    /* loaded from: classes.dex */
    public class Result {
        private final int zzahP;

        Result(int i) {
            this.zzahP = i;
        }
    }

    /* loaded from: classes.dex */
    public final class ResultIterator implements Iterator<Result> {
        private int mCurIdx = 0;

        public ResultIterator() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.mCurIdx < SuggestionResults.this.zzahU.length;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public Result next() {
            SuggestionResults suggestionResults = SuggestionResults.this;
            int i = this.mCurIdx;
            this.mCurIdx = i + 1;
            return new Result(i);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new IllegalStateException("remove not supported");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SuggestionResults(String str, String[] strArr, String[] strArr2) {
        this.mErrorMessage = str;
        this.zzahU = strArr;
        this.zzahV = strArr2;
    }

    public boolean hasError() {
        return this.mErrorMessage != null;
    }

    @Override // java.lang.Iterable
    public Iterator<Result> iterator() {
        if (hasError()) {
            return null;
        }
        return new ResultIterator();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzag.zza(this, parcel, i);
    }
}
