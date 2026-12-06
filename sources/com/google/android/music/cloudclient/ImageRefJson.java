package com.google.android.music.cloudclient;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class ImageRefJson extends GenericJson {
    @Key("aspectRatio")
    public int mAspectRatio;
    @Key("autogen")
    public boolean mAutogen;
    @Key("height")
    public int mHeight;
    @Key("url")
    public String mUrl;
    @Key("width")
    public int mWidth;
    @Key("resizeStrategy")
    public int resizeStrategy;

    @Override // repackaged.com.google.api.client.json.GenericJson, java.util.AbstractMap
    public String toString() {
        int i = this.mWidth;
        int i2 = this.mHeight;
        String str = this.mUrl;
        int i3 = this.mAspectRatio;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 69);
        sb.append("(width: ");
        sb.append(i);
        sb.append(";height: ");
        sb.append(i2);
        sb.append(";url:");
        sb.append(str);
        sb.append(",aspectRatio:");
        sb.append(i3);
        sb.append(")");
        return sb.toString();
    }

    public static ImageRefJson findImage(List<ImageRefJson> images, int ratio) {
        if (images != null && !images.isEmpty()) {
            for (ImageRefJson imageRefJson : images) {
                if (imageRefJson.mAspectRatio == ratio) {
                    return imageRefJson;
                }
            }
            return null;
        }
        return null;
    }

    public static List<ImageRefJson> findImages(List<ImageRefJson> images, int ratio) {
        ArrayList arrayList = new ArrayList();
        if (images != null && !images.isEmpty()) {
            for (ImageRefJson imageRefJson : images) {
                if (imageRefJson.mAspectRatio == ratio) {
                    arrayList.add(imageRefJson);
                }
            }
        }
        return arrayList;
    }

    public boolean hasValidUrl() {
        return !TextUtils.isEmpty(this.mUrl);
    }

    public float getFloatAspectRatio() {
        int i = this.mAspectRatio;
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        return 1.5f;
                    }
                    return 1.0f;
                }
                return 1.33f;
            }
            return 0.75f;
        }
        return 2.0f;
    }
}
