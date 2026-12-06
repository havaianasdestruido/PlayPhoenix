package com.google.android.gms.clearcut;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.clearcut.ClearcutLogger;
import com.google.android.gms.clearcut.internal.PlayLoggerContext;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.internal.zzcgl;
import java.util.Arrays;

/* loaded from: classes.dex */
public class LogEventParcelable extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<LogEventParcelable> CREATOR = new zza();
    public boolean addPhenotypeExperimentTokens;
    public final ClearcutLogger.MessageProducer clientVisualElementsProducer;
    public int[] experimentIds;
    public byte[][] experimentTokens;
    public final ClearcutLogger.MessageProducer extensionProducer;
    public final zzcgl.zzd logEvent;
    public byte[] logEventBytes;
    public String[] mendelPackages;
    public PlayLoggerContext playLoggerContext;
    public int[] testCodes;

    public LogEventParcelable(PlayLoggerContext playLoggerContext, zzcgl.zzd zzdVar, ClearcutLogger.MessageProducer messageProducer, ClearcutLogger.MessageProducer messageProducer2, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr, boolean z) {
        this.playLoggerContext = playLoggerContext;
        this.logEvent = zzdVar;
        this.extensionProducer = messageProducer;
        this.clientVisualElementsProducer = messageProducer2;
        this.testCodes = iArr;
        this.mendelPackages = strArr;
        this.experimentIds = iArr2;
        this.experimentTokens = bArr;
        this.addPhenotypeExperimentTokens = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LogEventParcelable(PlayLoggerContext playLoggerContext, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z) {
        this.playLoggerContext = playLoggerContext;
        this.logEventBytes = bArr;
        this.testCodes = iArr;
        this.mendelPackages = strArr;
        this.logEvent = null;
        this.extensionProducer = null;
        this.clientVisualElementsProducer = null;
        this.experimentIds = iArr2;
        this.experimentTokens = bArr2;
        this.addPhenotypeExperimentTokens = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LogEventParcelable) {
            LogEventParcelable logEventParcelable = (LogEventParcelable) obj;
            return zzaa.equal(this.playLoggerContext, logEventParcelable.playLoggerContext) && Arrays.equals(this.logEventBytes, logEventParcelable.logEventBytes) && Arrays.equals(this.testCodes, logEventParcelable.testCodes) && Arrays.equals(this.mendelPackages, logEventParcelable.mendelPackages) && zzaa.equal(this.logEvent, logEventParcelable.logEvent) && zzaa.equal(this.extensionProducer, logEventParcelable.extensionProducer) && zzaa.equal(this.clientVisualElementsProducer, logEventParcelable.clientVisualElementsProducer) && Arrays.equals(this.experimentIds, logEventParcelable.experimentIds) && Arrays.deepEquals(this.experimentTokens, logEventParcelable.experimentTokens) && this.addPhenotypeExperimentTokens == logEventParcelable.addPhenotypeExperimentTokens;
        }
        return false;
    }

    public int hashCode() {
        return zzaa.hashCode(this.playLoggerContext, this.logEventBytes, this.testCodes, this.mendelPackages, this.logEvent, this.extensionProducer, this.clientVisualElementsProducer, this.experimentIds, this.experimentTokens, Boolean.valueOf(this.addPhenotypeExperimentTokens));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LogEventParcelable[");
        sb.append(this.playLoggerContext);
        sb.append(", ");
        sb.append("LogEventBytes: ");
        sb.append(this.logEventBytes == null ? null : new String(this.logEventBytes));
        sb.append(", ");
        sb.append("TestCodes: ");
        sb.append(Arrays.toString(this.testCodes));
        sb.append(", ");
        sb.append("MendelPackages: ");
        sb.append(Arrays.toString(this.mendelPackages));
        sb.append(", ");
        sb.append("LogEvent: ");
        sb.append(this.logEvent);
        sb.append(", ");
        sb.append("ExtensionProducer: ");
        sb.append(this.extensionProducer);
        sb.append(", ");
        sb.append("VeProducer: ");
        sb.append(this.clientVisualElementsProducer);
        sb.append(", ");
        sb.append("ExperimentIDs: ");
        sb.append(Arrays.toString(this.experimentIds));
        sb.append(", ");
        sb.append("ExperimentTokens: ");
        sb.append(Arrays.toString(this.experimentTokens));
        sb.append(", ");
        sb.append("AddPhenotypeExperimentTokens: ");
        sb.append(this.addPhenotypeExperimentTokens);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }
}
