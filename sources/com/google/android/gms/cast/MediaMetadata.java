package com.google.android.gms.cast;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.images.WebImage;
import com.google.android.gms.internal.zzxl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class MediaMetadata extends com.google.android.gms.common.internal.safeparcel.zza {
    private final List<WebImage> zzGf;
    final Bundle zzayx;
    private int zzayy;
    private static final String[] zzayv = {null, "String", "int", "double", "ISO-8601 date String"};
    public static final Parcelable.Creator<MediaMetadata> CREATOR = new zzi();
    private static final zza zzayw = new zza().zze("com.google.android.gms.cast.metadata.CREATION_DATE", "creationDateTime", 4).zze("com.google.android.gms.cast.metadata.RELEASE_DATE", "releaseDate", 4).zze("com.google.android.gms.cast.metadata.BROADCAST_DATE", "originalAirdate", 4).zze("com.google.android.gms.cast.metadata.TITLE", "title", 1).zze("com.google.android.gms.cast.metadata.SUBTITLE", "subtitle", 1).zze("com.google.android.gms.cast.metadata.ARTIST", "artist", 1).zze("com.google.android.gms.cast.metadata.ALBUM_ARTIST", "albumArtist", 1).zze("com.google.android.gms.cast.metadata.ALBUM_TITLE", "albumName", 1).zze("com.google.android.gms.cast.metadata.COMPOSER", "composer", 1).zze("com.google.android.gms.cast.metadata.DISC_NUMBER", "discNumber", 2).zze("com.google.android.gms.cast.metadata.TRACK_NUMBER", "trackNumber", 2).zze("com.google.android.gms.cast.metadata.SEASON_NUMBER", "season", 2).zze("com.google.android.gms.cast.metadata.EPISODE_NUMBER", "episode", 2).zze("com.google.android.gms.cast.metadata.SERIES_TITLE", "seriesTitle", 1).zze("com.google.android.gms.cast.metadata.STUDIO", "studio", 1).zze("com.google.android.gms.cast.metadata.WIDTH", "width", 2).zze("com.google.android.gms.cast.metadata.HEIGHT", "height", 2).zze("com.google.android.gms.cast.metadata.LOCATION_NAME", "location", 1).zze("com.google.android.gms.cast.metadata.LOCATION_LATITUDE", "latitude", 3).zze("com.google.android.gms.cast.metadata.LOCATION_LONGITUDE", "longitude", 3);

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class zza {
        private final Map<String, String> zzayz = new HashMap();
        private final Map<String, String> zzayA = new HashMap();
        private final Map<String, Integer> zzayB = new HashMap();

        public String zzcl(String str) {
            return this.zzayz.get(str);
        }

        public String zzcm(String str) {
            return this.zzayA.get(str);
        }

        public int zzcn(String str) {
            Integer num = this.zzayB.get(str);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        public zza zze(String str, String str2, int i) {
            this.zzayz.put(str, str2);
            this.zzayA.put(str2, str);
            this.zzayB.put(str, Integer.valueOf(i));
            return this;
        }
    }

    public MediaMetadata() {
        this(0);
    }

    public MediaMetadata(int i) {
        this(new ArrayList(), new Bundle(), i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaMetadata(List<WebImage> list, Bundle bundle, int i) {
        this.zzGf = list;
        this.zzayx = bundle;
        this.zzayy = i;
    }

    private void zza(JSONObject jSONObject, String... strArr) {
        try {
            for (String str : strArr) {
                if (this.zzayx.containsKey(str)) {
                    int zzcn = zzayw.zzcn(str);
                    if (zzcn != 1) {
                        if (zzcn == 2) {
                            jSONObject.put(zzayw.zzcl(str), this.zzayx.getInt(str));
                        } else if (zzcn == 3) {
                            jSONObject.put(zzayw.zzcl(str), this.zzayx.getDouble(str));
                        } else if (zzcn != 4) {
                        }
                    }
                    jSONObject.put(zzayw.zzcl(str), this.zzayx.getString(str));
                }
            }
            for (String str2 : this.zzayx.keySet()) {
                if (!str2.startsWith("com.google.")) {
                    Object obj = this.zzayx.get(str2);
                    if (!(obj instanceof String) && !(obj instanceof Integer) && !(obj instanceof Double)) {
                    }
                    jSONObject.put(str2, obj);
                }
            }
        } catch (JSONException e) {
        }
    }

    private void zzb(JSONObject jSONObject, String... strArr) {
        Bundle bundle = null;
        HashSet hashSet = new HashSet(Arrays.asList(strArr));
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!"metadataType".equals(next)) {
                    String zzcm = zzayw.zzcm(next);
                    if (zzcm == null) {
                        Object obj = jSONObject.get(next);
                        if (obj instanceof String) {
                            this.zzayx.putString(next, (String) obj);
                        } else if (obj instanceof Integer) {
                            this.zzayx.putInt(next, ((Integer) obj).intValue());
                        } else if (obj instanceof Double) {
                            this.zzayx.putDouble(next, ((Double) obj).doubleValue());
                        }
                    } else if (hashSet.contains(zzcm)) {
                        try {
                            Object obj2 = jSONObject.get(next);
                            if (obj2 != null) {
                                int zzcn = zzayw.zzcn(zzcm);
                                if (zzcn != 1) {
                                    if (zzcn != 2) {
                                        if (zzcn != 3) {
                                            if (zzcn == 4 && (obj2 instanceof String) && zzxl.zzcB((String) obj2) != null) {
                                                bundle = this.zzayx;
                                            }
                                        } else if (obj2 instanceof Double) {
                                            this.zzayx.putDouble(zzcm, ((Double) obj2).doubleValue());
                                        }
                                    } else if (obj2 instanceof Integer) {
                                        this.zzayx.putInt(zzcm, ((Integer) obj2).intValue());
                                    }
                                } else if (obj2 instanceof String) {
                                    bundle = this.zzayx;
                                }
                                bundle.putString(zzcm, (String) obj2);
                            }
                        } catch (JSONException e) {
                        }
                    }
                }
            }
        } catch (JSONException e2) {
        }
    }

    private boolean zzb(Bundle bundle, Bundle bundle2) {
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if ((obj instanceof Bundle) && (obj2 instanceof Bundle) && !zzb((Bundle) obj, (Bundle) obj2)) {
                return false;
            }
            if (obj == null) {
                if (obj2 != null || !bundle2.containsKey(str)) {
                    return false;
                }
            } else if (!obj.equals(obj2)) {
                return false;
            }
        }
        return true;
    }

    private void zzj(String str, int i) throws IllegalArgumentException {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("null and empty keys are not allowed");
        }
        int zzcn = zzayw.zzcn(str);
        if (zzcn == i || zzcn == 0) {
            return;
        }
        String valueOf = String.valueOf(zzayv[i]);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(valueOf).length());
        sb.append("Value for ");
        sb.append(str);
        sb.append(" must be a ");
        sb.append(valueOf);
        throw new IllegalArgumentException(sb.toString());
    }

    public void addImage(WebImage webImage) {
        this.zzGf.add(webImage);
    }

    public void clear() {
        this.zzayx.clear();
        this.zzGf.clear();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaMetadata) {
            MediaMetadata mediaMetadata = (MediaMetadata) obj;
            return zzb(this.zzayx, mediaMetadata.zzayx) && this.zzGf.equals(mediaMetadata.zzGf);
        }
        return false;
    }

    public List<WebImage> getImages() {
        return this.zzGf;
    }

    public int getMediaType() {
        return this.zzayy;
    }

    public int hashCode() {
        int i = 17;
        for (String str : this.zzayx.keySet()) {
            i = (i * 31) + this.zzayx.get(str).hashCode();
        }
        return (i * 31) + this.zzGf.hashCode();
    }

    public void putString(String str, String str2) {
        zzj(str, 1);
        this.zzayx.putString(str, str2);
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("metadataType", this.zzayy);
        } catch (JSONException e) {
        }
        zzxl.zza(jSONObject, this.zzGf);
        int i = this.zzayy;
        if (i == 0) {
            zza(jSONObject, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.SUBTITLE", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i == 1) {
            zza(jSONObject, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.STUDIO", "com.google.android.gms.cast.metadata.SUBTITLE", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i == 2) {
            zza(jSONObject, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.SERIES_TITLE", "com.google.android.gms.cast.metadata.SEASON_NUMBER", "com.google.android.gms.cast.metadata.EPISODE_NUMBER", "com.google.android.gms.cast.metadata.BROADCAST_DATE");
        } else if (i == 3) {
            zza(jSONObject, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.ALBUM_TITLE", "com.google.android.gms.cast.metadata.ALBUM_ARTIST", "com.google.android.gms.cast.metadata.COMPOSER", "com.google.android.gms.cast.metadata.TRACK_NUMBER", "com.google.android.gms.cast.metadata.DISC_NUMBER", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i != 4) {
            zza(jSONObject, new String[0]);
        } else {
            zza(jSONObject, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.LOCATION_NAME", "com.google.android.gms.cast.metadata.LOCATION_LATITUDE", "com.google.android.gms.cast.metadata.LOCATION_LONGITUDE", "com.google.android.gms.cast.metadata.WIDTH", "com.google.android.gms.cast.metadata.HEIGHT", "com.google.android.gms.cast.metadata.CREATION_DATE");
        }
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzi.zza(this, parcel, i);
    }

    public void zzn(JSONObject jSONObject) {
        clear();
        this.zzayy = 0;
        try {
            this.zzayy = jSONObject.getInt("metadataType");
        } catch (JSONException e) {
        }
        zzxl.zza(this.zzGf, jSONObject);
        int i = this.zzayy;
        if (i == 0) {
            zzb(jSONObject, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.SUBTITLE", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i == 1) {
            zzb(jSONObject, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.STUDIO", "com.google.android.gms.cast.metadata.SUBTITLE", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i == 2) {
            zzb(jSONObject, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.SERIES_TITLE", "com.google.android.gms.cast.metadata.SEASON_NUMBER", "com.google.android.gms.cast.metadata.EPISODE_NUMBER", "com.google.android.gms.cast.metadata.BROADCAST_DATE");
        } else if (i == 3) {
            zzb(jSONObject, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ALBUM_TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.ALBUM_ARTIST", "com.google.android.gms.cast.metadata.COMPOSER", "com.google.android.gms.cast.metadata.TRACK_NUMBER", "com.google.android.gms.cast.metadata.DISC_NUMBER", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i != 4) {
            zzb(jSONObject, new String[0]);
        } else {
            zzb(jSONObject, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.LOCATION_NAME", "com.google.android.gms.cast.metadata.LOCATION_LATITUDE", "com.google.android.gms.cast.metadata.LOCATION_LONGITUDE", "com.google.android.gms.cast.metadata.WIDTH", "com.google.android.gms.cast.metadata.HEIGHT", "com.google.android.gms.cast.metadata.CREATION_DATE");
        }
    }
}
