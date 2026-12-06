package com.google.android.music.cloudclient.signup;

import com.google.android.music.cloudclient.LegacyJsonUtils;
import java.io.IOException;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SignupFetchFamilyRequestJson extends GenericJson {
    @Key("gmsCoreVersionCode")
    public int gmsCoreVersionCode;
    @Key("isInFamily")
    public boolean isInFamily;
    @Key("consistencyToken")
    public String mConsistencyToken;
    @Key("familySignupToken")
    public String mFamilySignupToken;
    @Key("phoneskyVersionCode")
    public int phoneskyVersionCode;

    public static byte[] serialize(String signupToken, String consistencyToken, int phoneskyVersionCode, int gmsCoreVersionCode, boolean isInFamily) throws IOException {
        SignupFetchFamilyRequestJson signupFetchFamilyRequestJson = new SignupFetchFamilyRequestJson();
        signupFetchFamilyRequestJson.mFamilySignupToken = signupToken;
        signupFetchFamilyRequestJson.mConsistencyToken = consistencyToken;
        signupFetchFamilyRequestJson.phoneskyVersionCode = phoneskyVersionCode;
        signupFetchFamilyRequestJson.gmsCoreVersionCode = gmsCoreVersionCode;
        signupFetchFamilyRequestJson.isInFamily = isInFamily;
        return LegacyJsonUtils.toJsonByteArray(signupFetchFamilyRequestJson);
    }
}
