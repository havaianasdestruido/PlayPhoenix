package com.google.android.music.cloudclient;

import com.google.android.music.models.Coupon;
import java.io.IOException;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class OffersRequestJson extends GenericJson {
    @Key("couponCode")
    public String mCouponCode;
    @Key("couponType")
    public String mCouponType;
    @Key("gmsCoreVersionCode")
    public int mGmsCoreVersionCode;
    @Key("phoneskyVersionCode")
    public int mPhoneskyVersionCode;
    @Key("navigationOrigin")
    public int navigationOrigin;

    public static byte[] serialize(Coupon coupon, int phoneskyVersionCode, int gmsCoreVersionCode, int navigationOrigin) throws IOException {
        OffersRequestJson offersRequestJson = new OffersRequestJson();
        if (coupon != null) {
            offersRequestJson.mCouponCode = coupon.getCode();
            offersRequestJson.mCouponType = coupon.getType().toUpperCase();
        }
        offersRequestJson.mGmsCoreVersionCode = gmsCoreVersionCode;
        offersRequestJson.mPhoneskyVersionCode = phoneskyVersionCode;
        offersRequestJson.navigationOrigin = navigationOrigin;
        return LegacyJsonUtils.toJsonByteArray(offersRequestJson);
    }
}
