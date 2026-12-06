package com.google.android.music.cloudclient;

import java.io.IOException;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class EnableNautilusRequest extends GenericJson {
    @Key("offer_id")
    public String mOfferId;

    public static byte[] serialize(String offerId) throws IOException {
        EnableNautilusRequest enableNautilusRequest = new EnableNautilusRequest();
        enableNautilusRequest.mOfferId = offerId;
        return LegacyJsonUtils.toJsonByteArray(enableNautilusRequest);
    }
}
