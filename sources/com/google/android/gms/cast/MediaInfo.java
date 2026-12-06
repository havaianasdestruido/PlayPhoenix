package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.util.zzp;
import com.google.android.gms.internal.zzwy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MediaInfo extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<MediaInfo> CREATOR = new zzh();
    private int mStreamType;
    String zzawR;
    private JSONObject zzawS;
    private final String zzaym;
    private String zzayn;
    private MediaMetadata zzayo;
    private long zzayp;
    private List<MediaTrack> zzayq;
    private TextTrackStyle zzayr;
    private List<AdBreakInfo> zzays;
    private List<AdBreakClipInfo> zzayt;

    /* loaded from: classes.dex */
    public static class Builder {
        private final MediaInfo zzayu;

        public Builder(String str) throws IllegalArgumentException {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Content ID cannot be empty");
            }
            this.zzayu = new MediaInfo(str);
        }

        public MediaInfo build() throws IllegalArgumentException {
            this.zzayu.zzue();
            return this.zzayu;
        }

        public Builder setContentType(String str) throws IllegalArgumentException {
            this.zzayu.setContentType(str);
            return this;
        }

        public Builder setMetadata(MediaMetadata mediaMetadata) {
            this.zzayu.zza(mediaMetadata);
            return this;
        }

        public Builder setStreamType(int i) throws IllegalArgumentException {
            this.zzayu.setStreamType(i);
            return this;
        }
    }

    MediaInfo(String str) throws IllegalArgumentException {
        this(str, -1, null, null, -1L, null, null, null, null, null);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("content ID cannot be null or empty");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaInfo(String str, int i, String str2, MediaMetadata mediaMetadata, long j, List<MediaTrack> list, TextTrackStyle textTrackStyle, String str3, List<AdBreakInfo> list2, List<AdBreakClipInfo> list3) {
        this.zzaym = str;
        this.mStreamType = i;
        this.zzayn = str2;
        this.zzayo = mediaMetadata;
        this.zzayp = j;
        this.zzayq = list;
        this.zzayr = textTrackStyle;
        this.zzawR = str3;
        if (str3 != null) {
            try {
                this.zzawS = new JSONObject(this.zzawR);
            } catch (JSONException e) {
                this.zzawS = null;
                this.zzawR = null;
            }
        } else {
            this.zzawS = null;
        }
        this.zzays = list2;
        this.zzayt = list3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaInfo(JSONObject jSONObject) throws JSONException {
        this(jSONObject.getString("contentId"), -1, null, null, -1L, null, null, null, null, null);
        String string = jSONObject.getString("streamType");
        if ("NONE".equals(string)) {
            this.mStreamType = 0;
        } else {
            this.mStreamType = "BUFFERED".equals(string) ? 1 : "LIVE".equals(string) ? 2 : -1;
        }
        this.zzayn = jSONObject.getString("contentType");
        if (jSONObject.has("metadata")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("metadata");
            MediaMetadata mediaMetadata = new MediaMetadata(jSONObject2.getInt("metadataType"));
            this.zzayo = mediaMetadata;
            mediaMetadata.zzn(jSONObject2);
        }
        this.zzayp = -1L;
        if (jSONObject.has("duration") && !jSONObject.isNull("duration")) {
            double optDouble = jSONObject.optDouble("duration", 0.0d);
            if (!Double.isNaN(optDouble) && !Double.isInfinite(optDouble)) {
                this.zzayp = zzwy.zzf(optDouble);
            }
        }
        if (jSONObject.has("tracks")) {
            this.zzayq = new ArrayList();
            JSONArray jSONArray = jSONObject.getJSONArray("tracks");
            for (int i = 0; i < jSONArray.length(); i++) {
                this.zzayq.add(new MediaTrack(jSONArray.getJSONObject(i)));
            }
        } else {
            this.zzayq = null;
        }
        if (jSONObject.has("textTrackStyle")) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("textTrackStyle");
            TextTrackStyle textTrackStyle = new TextTrackStyle();
            textTrackStyle.zzn(jSONObject3);
            this.zzayr = textTrackStyle;
        } else {
            this.zzayr = null;
        }
        zzm(jSONObject);
        this.zzawS = jSONObject.optJSONObject("customData");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzue() throws IllegalArgumentException {
        if (TextUtils.isEmpty(this.zzaym)) {
            throw new IllegalArgumentException("content ID cannot be null or empty");
        }
        if (TextUtils.isEmpty(this.zzayn)) {
            throw new IllegalArgumentException("content type cannot be null or empty");
        }
        if (this.mStreamType == -1) {
            throw new IllegalArgumentException("a valid stream type must be specified");
        }
    }

    public boolean equals(Object obj) {
        JSONObject jSONObject;
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaInfo) {
            MediaInfo mediaInfo = (MediaInfo) obj;
            if ((this.zzawS == null) != (mediaInfo.zzawS == null)) {
                return false;
            }
            JSONObject jSONObject2 = this.zzawS;
            return (jSONObject2 == null || (jSONObject = mediaInfo.zzawS) == null || zzp.zze(jSONObject2, jSONObject)) && zzwy.zza(this.zzaym, mediaInfo.zzaym) && this.mStreamType == mediaInfo.mStreamType && zzwy.zza(this.zzayn, mediaInfo.zzayn) && zzwy.zza(this.zzayo, mediaInfo.zzayo) && this.zzayp == mediaInfo.zzayp && zzwy.zza(this.zzayq, mediaInfo.zzayq) && zzwy.zza(this.zzayr, mediaInfo.zzayr) && zzwy.zza(this.zzays, mediaInfo.zzays) && zzwy.zza(this.zzayt, mediaInfo.zzayt);
        }
        return false;
    }

    public List<AdBreakClipInfo> getAdBreakClips() {
        List<AdBreakClipInfo> list = this.zzayt;
        if (list == null) {
            return null;
        }
        return Collections.unmodifiableList(list);
    }

    public List<AdBreakInfo> getAdBreaks() {
        List<AdBreakInfo> list = this.zzays;
        if (list == null) {
            return null;
        }
        return Collections.unmodifiableList(list);
    }

    public String getContentId() {
        return this.zzaym;
    }

    public String getContentType() {
        return this.zzayn;
    }

    public List<MediaTrack> getMediaTracks() {
        return this.zzayq;
    }

    public MediaMetadata getMetadata() {
        return this.zzayo;
    }

    public long getStreamDuration() {
        return this.zzayp;
    }

    public int getStreamType() {
        return this.mStreamType;
    }

    public TextTrackStyle getTextTrackStyle() {
        return this.zzayr;
    }

    public int hashCode() {
        return zzaa.hashCode(this.zzaym, Integer.valueOf(this.mStreamType), this.zzayn, this.zzayo, Long.valueOf(this.zzayp), String.valueOf(this.zzawS), this.zzayq, this.zzayr, this.zzays, this.zzayt);
    }

    void setContentType(String str) throws IllegalArgumentException {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("content type cannot be null or empty");
        }
        this.zzayn = str;
    }

    void setStreamType(int i) throws IllegalArgumentException {
        if (i < -1 || i > 2) {
            throw new IllegalArgumentException("invalid stream type");
        }
        this.mStreamType = i;
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("contentId", this.zzaym);
            int i = this.mStreamType;
            jSONObject.put("streamType", i != 1 ? i != 2 ? "NONE" : "LIVE" : "BUFFERED");
            if (this.zzayn != null) {
                jSONObject.put("contentType", this.zzayn);
            }
            if (this.zzayo != null) {
                jSONObject.put("metadata", this.zzayo.toJson());
            }
            if (this.zzayp <= -1) {
                jSONObject.put("duration", JSONObject.NULL);
            } else {
                jSONObject.put("duration", zzwy.zzK(this.zzayp));
            }
            if (this.zzayq != null) {
                JSONArray jSONArray = new JSONArray();
                for (MediaTrack mediaTrack : this.zzayq) {
                    jSONArray.put(mediaTrack.toJson());
                }
                jSONObject.put("tracks", jSONArray);
            }
            if (this.zzayr != null) {
                jSONObject.put("textTrackStyle", this.zzayr.toJson());
            }
            if (this.zzawS != null) {
                jSONObject.put("customData", this.zzawS);
            }
        } catch (JSONException e) {
        }
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        JSONObject jSONObject = this.zzawS;
        this.zzawR = jSONObject == null ? null : jSONObject.toString();
        zzh.zza(this, parcel, i);
    }

    void zza(MediaMetadata mediaMetadata) {
        this.zzayo = mediaMetadata;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzm(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("breaks")) {
            JSONArray jSONArray = jSONObject.getJSONArray("breaks");
            this.zzays = new ArrayList(jSONArray.length());
            int i = 0;
            while (true) {
                if (i >= jSONArray.length()) {
                    break;
                }
                AdBreakInfo zzk = AdBreakInfo.zzk(jSONArray.getJSONObject(i));
                if (zzk == null) {
                    this.zzays.clear();
                    break;
                } else {
                    this.zzays.add(zzk);
                    i++;
                }
            }
        }
        if (jSONObject.has("breakClips")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("breakClips");
            this.zzayt = new ArrayList(jSONArray2.length());
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                AdBreakClipInfo zzj = AdBreakClipInfo.zzj(jSONArray2.getJSONObject(i2));
                if (zzj == null) {
                    this.zzayt.clear();
                    return;
                }
                this.zzayt.add(zzj);
            }
        }
    }
}
