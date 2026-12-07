package com.google.android.music.provider.repositories;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.google.android.music.innerjam.InnerjamDocumentBuilder;
import com.google.android.music.innerjam.models.InnerjamScreen;
import com.google.android.music.provider.contracts.AdaptiveHomeContract;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.common.base.Preconditions;
import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient;

/* loaded from: classes.dex */
public class AdaptiveHomeContentProviderRepository {
    private final Context mContext;

    public AdaptiveHomeContentProviderRepository(Context context) {
        this.mContext = ((Context) Preconditions.checkNotNull(context)).getApplicationContext();
    }

    public boolean reloadAdaptiveHome(ClientContextV1Proto.ClientType clientType, PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType triggerType) {
        try {
            Cursor query = this.mContext.getContentResolver().query(AdaptiveHomeContract.getHome(clientType, false, triggerType), InnerjamDocumentBuilder.PROJECTION, null, null, null);
            IOUtils.safeClose(query);
            return query != null;
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            throw th;
        }
    }

    public InnerjamScreen getAdaptiveHomeScreen(ClientContextV1Proto.ClientType clientType, PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType triggerType) {
        Cursor cursor = null;
        try {
            Cursor query = this.mContext.getContentResolver().query(AdaptiveHomeContract.getHome(clientType, false, triggerType), null, null, null, null);
            if (query == null) {
                IOUtils.safeClose(query);
                return null;
            }
            try {
                InnerjamScreen newInstance = InnerjamScreen.newInstance(this.mContext, ColumnIndexableCursor.newCursor(query));
                IOUtils.safeClose(query);
                return newInstance;
            } catch (Throwable th) {
                th = th;
                cursor = query;
                IOUtils.safeClose(cursor);
                throw th;
            }
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
        }
        return null;
    }

    public InnerjamScreen getAdaptiveHomeModuleByToken(ClientContextV1Proto.ClientType clientType, String moduleToken, String version) {
        Cursor cursor = null;
        try {
            Cursor query = this.mContext.getContentResolver().query(AdaptiveHomeContract.getModuleByVersion(clientType, moduleToken, version), null, null, null, null);
            if (query == null) {
                IOUtils.safeClose(query);
                return null;
            }
            try {
                InnerjamScreen newInstance = InnerjamScreen.newInstance(this.mContext, ColumnIndexableCursor.newCursor(query));
                IOUtils.safeClose(query);
                return newInstance;
            } catch (Throwable th) {
                th = th;
                cursor = query;
                IOUtils.safeClose(cursor);
                throw th;
            }
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
        }
        return null;
    }

    public boolean invalidateAdaptiveHome(ClientContextV1Proto.ClientType clientType) {
        return this.mContext.getContentResolver().update(AdaptiveHomeContract.invalidateHome(clientType), new ContentValues(), null, null) > 0;
    }
}
