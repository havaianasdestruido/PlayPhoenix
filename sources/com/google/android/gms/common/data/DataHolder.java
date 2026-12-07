package com.google.android.gms.common.data;

import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.zzac;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class DataHolder extends com.google.android.gms.common.internal.safeparcel.zza implements Closeable {
    public static final Parcelable.Creator<DataHolder> CREATOR = new zze();
    private static final Builder zzaPS = new Builder(new String[0], null) { // from class: com.google.android.gms.common.data.DataHolder.1
    };
    boolean mClosed;
    final int mVersionCode;
    private final int zzaGj;
    private final String[] zzaPL;
    Bundle zzaPM;
    private final CursorWindow[] zzaPN;
    private final Bundle zzaPO;
    int[] zzaPP;
    int zzaPQ;
    private boolean zzaPR;

    /* loaded from: classes.dex */
    public static class Builder {
        private final String[] zzaPL;
        private final ArrayList<HashMap<String, Object>> zzaPT;
        private final String zzaPU;
        private final HashMap<Object, Integer> zzaPV;
        private boolean zzaPW;
        private String zzaPX;

        private Builder(String[] strArr, String str) {
            this.zzaPL = (String[]) zzac.zzC(strArr);
            this.zzaPT = new ArrayList<>();
            this.zzaPU = str;
            this.zzaPV = new HashMap<>();
            this.zzaPW = false;
            this.zzaPX = null;
        }
    }

    /* loaded from: classes.dex */
    public static class zzb extends RuntimeException {
        public zzb(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataHolder(int i, String[] strArr, CursorWindow[] cursorWindowArr, int i2, Bundle bundle) {
        this.mClosed = false;
        this.zzaPR = true;
        this.mVersionCode = i;
        this.zzaPL = strArr;
        this.zzaPN = cursorWindowArr;
        this.zzaGj = i2;
        this.zzaPO = bundle;
    }

    private DataHolder(Builder builder, int i, Bundle bundle) {
        this(builder.zzaPL, zza(builder, -1), i, bundle);
    }

    public DataHolder(String[] strArr, CursorWindow[] cursorWindowArr, int i, Bundle bundle) {
        this.mClosed = false;
        this.zzaPR = true;
        this.mVersionCode = 1;
        this.zzaPL = (String[]) zzac.zzC(strArr);
        this.zzaPN = (CursorWindow[]) zzac.zzC(cursorWindowArr);
        this.zzaGj = i;
        this.zzaPO = bundle;
        validateContents();
    }

    public static DataHolder empty(int i) {
        return empty(i, null);
    }

    public static DataHolder empty(int i, Bundle bundle) {
        return new DataHolder(zzaPS, i, bundle);
    }

    private static CursorWindow[] zza(Builder builder, int i) {
        long j = 0L;
        if (builder.zzaPL.length == 0) {
            return new CursorWindow[0];
        }
        List subList = (i < 0 || i >= builder.zzaPT.size()) ? builder.zzaPT : builder.zzaPT.subList(0, i);
        int size = subList.size();
        CursorWindow cursorWindow = new CursorWindow(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(cursorWindow);
        cursorWindow.setNumColumns(builder.zzaPL.length);
        CursorWindow cursorWindow2 = cursorWindow;
        int i2 = 0;
        boolean z = false;
        while (i2 < size) {
            try {
                if (!cursorWindow2.allocRow()) {
                    StringBuilder sb = new StringBuilder(72);
                    sb.append("Allocating additional cursor window for large data set (row ");
                    sb.append(i2);
                    sb.append(")");
                    Log.d("DataHolder", sb.toString());
                    cursorWindow2 = new CursorWindow(false);
                    cursorWindow2.setStartPosition(i2);
                    cursorWindow2.setNumColumns(builder.zzaPL.length);
                    arrayList.add(cursorWindow2);
                    if (!cursorWindow2.allocRow()) {
                        Log.e("DataHolder", "Unable to allocate row to hold data.");
                        arrayList.remove(cursorWindow2);
                        return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
                    }
                }
                Map map = (Map) subList.get(i2);
                boolean z2 = true;
                for (int i3 = 0; i3 < builder.zzaPL.length && z2; i3++) {
                    String str = builder.zzaPL[i3];
                    Object obj = map.get(str);
                    if (obj == null) {
                        z2 = cursorWindow2.putNull(i2, i3);
                    } else if (obj instanceof String) {
                        z2 = cursorWindow2.putString((String) obj, i2, i3);
                    } else {
                        if (obj instanceof Long) {
                            j = ((Long) obj).longValue();
                        } else if (obj instanceof Integer) {
                            z2 = cursorWindow2.putLong(((Integer) obj).intValue(), i2, i3);
                        } else if (obj instanceof Boolean) {
                            j = ((Boolean) obj).booleanValue() ? 1L : 0L;
                        } else if (obj instanceof byte[]) {
                            z2 = cursorWindow2.putBlob((byte[]) obj, i2, i3);
                        } else if (obj instanceof Double) {
                            z2 = cursorWindow2.putDouble(((Double) obj).doubleValue(), i2, i3);
                        } else if (!(obj instanceof Float)) {
                            String valueOf = String.valueOf(obj);
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 32 + String.valueOf(valueOf).length());
                            sb2.append("Unsupported object for column ");
                            sb2.append(str);
                            sb2.append(": ");
                            sb2.append(valueOf);
                            throw new IllegalArgumentException(sb2.toString());
                        } else {
                            z2 = cursorWindow2.putDouble(((Float) obj).floatValue(), i2, i3);
                        }
                        z2 = cursorWindow2.putLong(j, i2, i3);
                    }
                }
                if (z2) {
                    z = false;
                } else if (z) {
                    throw new zzb("Could not add the value to a new CursorWindow. The size of value may be larger than what a CursorWindow can handle.");
                } else {
                    StringBuilder sb3 = new StringBuilder(74);
                    sb3.append("Couldn't populate window data for row ");
                    sb3.append(i2);
                    sb3.append(" - allocating new window.");
                    Log.d("DataHolder", sb3.toString());
                    cursorWindow2.freeLastRow();
                    cursorWindow2 = new CursorWindow(false);
                    cursorWindow2.setStartPosition(i2);
                    cursorWindow2.setNumColumns(builder.zzaPL.length);
                    arrayList.add(cursorWindow2);
                    i2--;
                    z = true;
                }
                i2++;
            } catch (RuntimeException e) {
                int size2 = arrayList.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    ((CursorWindow) arrayList.get(i4)).close();
                }
                throw e;
            }
        }
        return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
    }

    private void zzk(String str, int i) {
        Bundle bundle = this.zzaPM;
        if (bundle == null || !bundle.containsKey(str)) {
            String valueOf = String.valueOf(str);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "No such column: ".concat(valueOf) : new String("No such column: "));
        } else if (isClosed()) {
            throw new IllegalArgumentException("Buffer is closed.");
        } else {
            if (i < 0 || i >= this.zzaPQ) {
                throw new CursorIndexOutOfBoundsException(i, this.zzaPQ);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            if (!this.mClosed) {
                this.mClosed = true;
                for (int i = 0; i < this.zzaPN.length; i++) {
                    this.zzaPN[i].close();
                }
            }
        }
    }

    protected void finalize() throws Throwable {
        try {
            if (this.zzaPR && this.zzaPN.length > 0 && !isClosed()) {
                close();
                String valueOf = String.valueOf(toString());
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 178);
                sb.append("Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: ");
                sb.append(valueOf);
                sb.append(")");
                Log.e("DataBuffer", sb.toString());
            }
        } finally {
            super.finalize();
        }
    }

    public byte[] getByteArray(String str, int i, int i2) {
        zzk(str, i);
        return this.zzaPN[i2].getBlob(i, this.zzaPM.getInt(str));
    }

    public int getCount() {
        return this.zzaPQ;
    }

    public int getInteger(String str, int i, int i2) {
        zzk(str, i);
        return this.zzaPN[i2].getInt(i, this.zzaPM.getInt(str));
    }

    public int getStatusCode() {
        return this.zzaGj;
    }

    public String getString(String str, int i, int i2) {
        zzk(str, i);
        return this.zzaPN[i2].getString(i, this.zzaPM.getInt(str));
    }

    public boolean hasColumn(String str) {
        return this.zzaPM.containsKey(str);
    }

    public boolean hasNull(String str, int i, int i2) {
        zzk(str, i);
        return this.zzaPN[i2].isNull(i, this.zzaPM.getInt(str));
    }

    public boolean isClosed() {
        boolean z;
        synchronized (this) {
            z = this.mClosed;
        }
        return z;
    }

    public void validateContents() {
        this.zzaPM = new Bundle();
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = this.zzaPL;
            if (i2 >= strArr.length) {
                break;
            }
            this.zzaPM.putInt(strArr[i2], i2);
            i2++;
        }
        this.zzaPP = new int[this.zzaPN.length];
        int i3 = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.zzaPN;
            if (i >= cursorWindowArr.length) {
                this.zzaPQ = i3;
                return;
            }
            this.zzaPP[i] = i3;
            i3 += this.zzaPN[i].getNumRows() - (i3 - cursorWindowArr[i].getStartPosition());
            i++;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zze.zza(this, parcel, i);
    }

    public int zzfN(int i) {
        int i2 = 0;
        zzac.zzav(i >= 0 && i < this.zzaPQ);
        while (true) {
            int[] iArr = this.zzaPP;
            if (i2 >= iArr.length) {
                break;
            } else if (i < iArr[i2]) {
                i2--;
                break;
            } else {
                i2++;
            }
        }
        return i2 == this.zzaPP.length ? i2 - 1 : i2;
    }

    public Bundle zzwW() {
        return this.zzaPO;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String[] zzzd() {
        return this.zzaPL;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CursorWindow[] zzze() {
        return this.zzaPN;
    }
}
