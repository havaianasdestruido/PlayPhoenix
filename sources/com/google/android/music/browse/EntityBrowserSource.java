package com.google.android.music.browse;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.sync.api.MusicUrl;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.play.music.entitybrowser.v1.BatchGetRootEntitiesResponse;
import com.google.play.music.entitybrowser.v1.Entity;
import com.google.play.music.entitybrowser.v1.EntityList;
import com.google.protobuf.Any;
import com.google.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class EntityBrowserSource {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.BROWSE);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getRootMediaId(String clientPkgName) {
        return Uri.parse("com.google.android.music.entitybrowse").buildUpon().appendQueryParameter("caller", clientPkgName).toString();
    }

    public static MusicUrl buildUrl(Context context, MusicUrl url, String timeZone, String regionCode, String languageCode, String callingPackage) {
        url.put("time_zone", (Object) timeZone);
        url.put("region_code", (Object) regionCode);
        url.put("language_code", (Object) languageCode);
        url.put("device_id", (Object) String.valueOf(Gservices.getLong(context.getContentResolver(), "android_id", 0L)));
        url.put("metadata_child_entity_depth", "REQUEST_MAXIMUM_DEPTH");
        int pageSizeForCaller = getPageSizeForCaller(callingPackage);
        if (pageSizeForCaller > 0) {
            url.put("page_size", (Object) Integer.valueOf(pageSizeForCaller));
        }
        return url;
    }

    private static int getPageSizeForCaller(String caller) {
        char c;
        int hashCode = caller.hashCode();
        if (hashCode == -272283330) {
            if (caller.equals("com.google.android.music")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != 1186316181) {
            if (hashCode == 1761546923 && caller.equals("com.google.android.music.experimental.mediasessiondemo")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (caller.equals("com.samsung.android.app.spage")) {
                c = 2;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    return 0;
                }
                return ConfigUtils.getPageSizeForSamsungMinusOne();
            }
            return ConfigUtils.getPageSizeForAndroidTv();
        }
        return ConfigUtils.getPageSizeForAndroidTv();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static BatchGetRootEntitiesResponse getRootEntities(Context context, Uri uri) {
        try {
            return Factory.getMusicCloud(context).getEntityBrowserRoot(uri.getQueryParameter("caller"));
        } catch (IOException | InterruptedException e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 46);
            sb.append("failed to getEntityBrowserRoot in music cloud ");
            sb.append(valueOf);
            Log.d("EntityBrowserSource", sb.toString());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<Entity> getEntitiesFromResponse(BatchGetRootEntitiesResponse response) {
        ArrayList arrayList = new ArrayList();
        for (Entity entity : response.getEntitiesList()) {
            Any any = entity.getMetadataMap().get("children");
            if (any != null) {
                if (any.getTypeUrl().equals("type.googleapis.com/google.play.music.entitybrowser.v1.EntityList")) {
                    try {
                        EntityList parseFrom = EntityList.parseFrom(any.getValue());
                        if (LOGV) {
                            int size = parseFrom.getEntitiesList().size();
                            StringBuilder sb = new StringBuilder(28);
                            sb.append("entity list size ");
                            sb.append(size);
                            Log.d("EntityBrowserSource", sb.toString());
                        }
                        for (Entity entity2 : parseFrom.getEntitiesList()) {
                            arrayList.add(entity2);
                            if (LOGV) {
                                String valueOf = String.valueOf(entity2);
                                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 17);
                                sb2.append("Retrieved entity ");
                                sb2.append(valueOf);
                                Log.d("EntityBrowserSource", sb2.toString());
                            }
                        }
                    } catch (InvalidProtocolBufferException e) {
                        String valueOf2 = String.valueOf(response);
                        StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 40);
                        sb3.append("failed to retrieve entity from response ");
                        sb3.append(valueOf2);
                        Log.d("EntityBrowserSource", sb3.toString());
                    }
                }
            } else if (LOGV) {
                String valueOf3 = String.valueOf(entity);
                StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf3).length() + 23);
                sb4.append("non-best guess content ");
                sb4.append(valueOf3);
                Log.d("EntityBrowserSource", sb4.toString());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.music.browse.BrowserUtil.InternalMediaItem createMediaIdFromEntity(android.content.Context r17, com.google.play.music.entitybrowser.v1.Entity r18, com.google.android.music.store.TagNormalizer r19) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.browse.EntityBrowserSource.createMediaIdFromEntity(android.content.Context, com.google.play.music.entitybrowser.v1.Entity, com.google.android.music.store.TagNormalizer):com.google.android.music.browse.BrowserUtil$InternalMediaItem");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.browse.EntityBrowserSource$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$play$music$entitybrowser$v1$Entity$EntityType;

        static {
            int[] iArr = new int[Entity.EntityType.values().length];
            $SwitchMap$com$google$play$music$entitybrowser$v1$Entity$EntityType = iArr;
            try {
                iArr[Entity.EntityType.CURATED_RADIO_STATION.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$play$music$entitybrowser$v1$Entity$EntityType[Entity.EntityType.ALBUM.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$play$music$entitybrowser$v1$Entity$EntityType[Entity.EntityType.ARTIST_RADIO_STATION.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$play$music$entitybrowser$v1$Entity$EntityType[Entity.EntityType.NON_PLAYABLE_ENTITY.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }
}
