package com.google.android.music.provider.contracts;

import android.net.Uri;
import com.google.android.music.provider.contracts.adapters.ClientTypeProtoLiteEnumConverter;
import com.google.android.music.provider.framework.parameters.Parameter;
import com.google.android.music.provider.framework.parameters.Parameters;
import com.google.android.music.store.MusicContent;
import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import com.google.internal.play.music.innerjam.v1.resources.ResourceIdV1Proto;

/* loaded from: classes2.dex */
public class AdaptivePageContract {
    public static final Parameter<ClientContextV1Proto.ClientType> PARAM_CLIENT_TYPE = Parameters.newRequiredProtoLiteEnum("clientType", new ClientTypeProtoLiteEnumConverter());
    public static final Parameter<Boolean> PARAM_ALLOW_EXPIRED = Parameters.newRequiredBoolean("allowExpired");
    public static final Parameter<ResourceIdV1Proto.ResourceId> PARAM_RESOURCE_ID = Parameters.newRequiredProtoLite("resourceId", ResourceIdV1Proto.ResourceId.getDefaultInstance());
    public static final Parameter<String> PARAM_VERSION = Parameters.newRequiredString("version");

    public static Uri getPage(ClientContextV1Proto.ClientType clientType, ResourceIdV1Proto.ResourceId resourceId, boolean allowExpired) {
        Uri.Builder appendEncodedPath = MusicContent.CONTENT_URI.buildUpon().appendEncodedPath("adaptive_page");
        PARAM_CLIENT_TYPE.setInUriQueryParameters(appendEncodedPath, clientType);
        PARAM_ALLOW_EXPIRED.setInUriQueryParameters(appendEncodedPath, Boolean.valueOf(allowExpired));
        PARAM_RESOURCE_ID.setInUriQueryParameters(appendEncodedPath, resourceId);
        return appendEncodedPath.build();
    }
}
