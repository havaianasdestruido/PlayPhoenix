package com.google.android.gms.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.cloudclient.TrackJson;
import java.util.List;

@zzlz
/* loaded from: classes.dex */
public class zzdv extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzdv> CREATOR = new zzdw();
    public final String url;
    public final long zzze;
    public final String zzzf;
    public final String zzzg;
    public final String zzzh;
    public final Bundle zzzi;
    public final boolean zzzj;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdv(String str, long j, String str2, String str3, String str4, Bundle bundle, boolean z) {
        this.url = str;
        this.zzze = j;
        this.zzzf = str2 == null ? "" : str2;
        this.zzzg = str3 == null ? "" : str3;
        this.zzzh = str4 != null ? str4 : "";
        this.zzzi = bundle == null ? new Bundle() : bundle;
        this.zzzj = z;
    }

    public static zzdv zzI(String str) {
        return zzd(Uri.parse(str));
    }

    public static zzdv zzd(Uri uri) {
        try {
            if ("gcache".equals(uri.getScheme())) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 2) {
                    int size = pathSegments.size();
                    StringBuilder sb = new StringBuilder(62);
                    sb.append("Expected 2 path parts for namespace and id, found :");
                    sb.append(size);
                    zzpf.w(sb.toString());
                    return null;
                }
                String str = pathSegments.get(0);
                String str2 = pathSegments.get(1);
                String host = uri.getHost();
                String queryParameter = uri.getQueryParameter("url");
                boolean equals = TrackJson.MEDIA_TYPE_TRACK.equals(uri.getQueryParameter("read_only"));
                String queryParameter2 = uri.getQueryParameter("expiration");
                long parseLong = queryParameter2 == null ? 0L : Long.parseLong(queryParameter2);
                Bundle bundle = new Bundle();
                for (String str3 : com.google.android.gms.ads.internal.zzw.zzcZ().zzg(uri)) {
                    if (str3.startsWith("tag.")) {
                        bundle.putString(str3.substring("tag.".length()), uri.getQueryParameter(str3));
                    }
                }
                return new zzdv(queryParameter, parseLong, host, str, str2, bundle, equals);
            }
            return null;
        } catch (NullPointerException | NumberFormatException e) {
            zzpf.w("Unable to parse Uri into cache offering.", e);
            return null;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzdw.zza(this, parcel, i);
    }
}
