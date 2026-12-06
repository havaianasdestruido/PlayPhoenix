package com.google.android.music.ui.url;

import android.app.Activity;
import android.content.Intent;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.MediaStore;
import android.support.v4.content.ContextCompat;
import com.google.android.music.store.MusicContent;
import com.google.android.music.ui.playback.AudioPreviewActivity;
import com.google.android.music.ui.search.SearchResultTrampolineActivity;
import com.google.android.music.utils.MusicUtils;
import java.util.List;

/* loaded from: classes2.dex */
public class MediaStoreContentUriAction implements MusicUrlAction {
    private static final String[] MEDIA_STORE_PROJECTION = {"_id"};
    private final UriMatcher uriMatcher = new UriMatcher(this, -1) { // from class: com.google.android.music.ui.url.MediaStoreContentUriAction.1
        {
            addURI("music.google.com", "media/*/audio/albums/*", 1);
            addURI("music.google.com", "media/*/audio/artists/*", 2);
            addURI("music.google.com", "media/*/audio/media/*", 3);
        }
    };

    @Override // com.google.android.music.deeplink.UrlAction
    public String getPath() {
        return "media/*/audio/*/*";
    }

    @Override // com.google.android.music.utils.UriActionMatcher.Action
    public MusicUrlActionResult run(final Uri uri, final MusicUrlActionContext input) {
        final String str;
        final String str2;
        final String lastPathSegment = uri.getLastPathSegment();
        List<String> pathSegments = uri.getPathSegments();
        final int match = this.uriMatcher.match(uri);
        if (match == 1) {
            str2 = "album_id";
            str = str2;
        } else if (match == 2) {
            str = "AlbumArtistId";
            str2 = "artist_id";
        } else if (match == 3) {
            str = "audio_id";
            str2 = "_id";
        } else {
            input.getOpenMetajamItemCallback().onLookupError();
            return MusicUrlActionResult.newAllowActivityToFinish();
        }
        final String str3 = pathSegments.get(pathSegments.size() - 4);
        MusicUtils.runAsync(new Runnable(this, input, str3, str2, lastPathSegment, str, match, uri) { // from class: com.google.android.music.ui.url.MediaStoreContentUriAction$$Lambda$0
            private final MediaStoreContentUriAction arg$1;
            private final MusicUrlActionContext arg$2;
            private final String arg$3;
            private final String arg$4;
            private final String arg$5;
            private final String arg$6;
            private final int arg$7;
            private final Uri arg$8;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
                this.arg$2 = input;
                this.arg$3 = str3;
                this.arg$4 = str2;
                this.arg$5 = lastPathSegment;
                this.arg$6 = str;
                this.arg$7 = match;
                this.arg$8 = uri;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.arg$1.lambda$run$0$MediaStoreContentUriAction(this.arg$2, this.arg$3, this.arg$4, this.arg$5, this.arg$6, this.arg$7, this.arg$8);
            }
        });
        return MusicUrlActionResult.newMustKeepActivityOpenForBackgroundWork();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$run$0$MediaStoreContentUriAction(MusicUrlActionContext musicUrlActionContext, String str, String str2, String str3, String str4, int i, Uri uri) {
        long findLocalIdBySourceId = findLocalIdBySourceId(musicUrlActionContext.getActivity(), MediaStore.Audio.Media.getContentUri(str), str2, str3, str4);
        if (findLocalIdBySourceId > -1) {
            if (i == 1) {
                showAudioByType(musicUrlActionContext, "album", findLocalIdBySourceId);
            } else if (i == 2) {
                showAudioByType(musicUrlActionContext, "albumartist", findLocalIdBySourceId);
            } else if (i == 3) {
                showAudioByType(musicUrlActionContext, "track", findLocalIdBySourceId);
            } else {
                finishWithItemNotFoundError(musicUrlActionContext);
            }
        } else if (i == 3) {
            finishWithFallbackToAudioPreview(musicUrlActionContext, uri);
        } else {
            finishWithItemNotFoundError(musicUrlActionContext);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0098 A[Catch: SecurityException -> 0x009c, TRY_LEAVE, TryCatch #2 {SecurityException -> 0x009c, blocks: (B:3:0x0004, B:42:0x0098, B:5:0x0022, B:7:0x0028, B:9:0x002e, B:11:0x003a, B:28:0x0082, B:13:0x0066, B:15:0x006c), top: B:47:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private long findLocalIdBySourceId(android.content.Context r18, android.net.Uri r19, java.lang.String r20, java.lang.String r21, java.lang.String r22) {
        /*
            r17 = this;
            r0 = r22
            r1 = -1
            java.lang.String[] r5 = com.google.android.music.ui.url.MediaStoreContentUriAction.MEDIA_STORE_PROJECTION     // Catch: java.lang.SecurityException -> L9c
            java.lang.String r3 = java.lang.String.valueOf(r20)     // Catch: java.lang.SecurityException -> L9c
            java.lang.String r4 = "=?"
            java.lang.String r6 = r3.concat(r4)     // Catch: java.lang.SecurityException -> L9c
            r9 = 1
            java.lang.String[] r7 = new java.lang.String[r9]     // Catch: java.lang.SecurityException -> L9c
            r10 = 0
            r7[r10] = r21     // Catch: java.lang.SecurityException -> L9c
            r8 = 0
            r3 = r18
            r4 = r19
            com.google.android.music.utils.ColumnIndexableCursor r3 = com.google.android.music.utils.MusicUtils.query(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.SecurityException -> L9c
            if (r3 == 0) goto L94
            int r4 = r3.getCount()     // Catch: java.lang.Throwable -> L86
            if (r4 <= 0) goto L94
            boolean r4 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L86
            if (r4 == 0) goto L94
            java.lang.String r4 = "_id"
            long r4 = r3.getLong(r4)     // Catch: java.lang.Throwable -> L86
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 <= 0) goto L94
            android.net.Uri r6 = com.google.android.music.provider.contracts.AudioContract.CONTENT_URI     // Catch: java.lang.Throwable -> L86
            android.net.Uri$Builder r6 = r6.buildUpon()     // Catch: java.lang.Throwable -> L86
            java.lang.String r7 = "sourceId"
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> L86
            android.net.Uri$Builder r4 = r6.appendQueryParameter(r7, r4)     // Catch: java.lang.Throwable -> L86
            java.lang.String r5 = "filter"
            java.lang.String r6 = com.google.android.music.store.MusicContent.PARAM_FILTER_USER_LOCAL     // Catch: java.lang.Throwable -> L86
            android.net.Uri$Builder r4 = r4.appendQueryParameter(r5, r6)     // Catch: java.lang.Throwable -> L86
            android.net.Uri r12 = r4.build()     // Catch: java.lang.Throwable -> L86
            java.lang.String[] r13 = new java.lang.String[r9]     // Catch: java.lang.Throwable -> L86
            r13[r10] = r0     // Catch: java.lang.Throwable -> L86
            r14 = 0
            r15 = 0
            r16 = 0
            r11 = r18
            com.google.android.music.utils.ColumnIndexableCursor r4 = com.google.android.music.utils.MusicUtils.query(r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Throwable -> L86
            if (r4 == 0) goto L7f
            boolean r5 = r4.moveToFirst()     // Catch: java.lang.Throwable -> L71
            if (r5 == 0) goto L7f
            long r5 = r4.getLong(r0)     // Catch: java.lang.Throwable -> L71
            goto L80
        L71:
            r0 = move-exception
            r5 = r0
            if (r4 == 0) goto L7e
            r4.close()     // Catch: java.lang.Throwable -> L79
            goto L7e
        L79:
            r0 = move-exception
            r4 = r0
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.addSuppressed(r5, r4)     // Catch: java.lang.Throwable -> L86
        L7e:
            throw r5     // Catch: java.lang.Throwable -> L86
        L7f:
            r5 = r1
        L80:
            if (r4 == 0) goto L95
            r4.close()     // Catch: java.lang.Throwable -> L86
            goto L95
        L86:
            r0 = move-exception
            r4 = r0
            if (r3 == 0) goto L93
            r3.close()     // Catch: java.lang.Throwable -> L8e
            goto L93
        L8e:
            r0 = move-exception
            r3 = r0
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.addSuppressed(r4, r3)     // Catch: java.lang.SecurityException -> L9c
        L93:
            throw r4     // Catch: java.lang.SecurityException -> L9c
        L94:
            r5 = r1
        L95:
            if (r3 == 0) goto L9b
            r3.close()     // Catch: java.lang.SecurityException -> L9c
        L9b:
            return r5
        L9c:
            r0 = move-exception
            java.lang.String r3 = java.lang.String.valueOf(r19)
            java.lang.String r4 = java.lang.String.valueOf(r3)
            int r4 = r4.length()
            int r4 = r4 + 12
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r4)
            java.lang.String r4 = "Cannot open "
            r5.append(r4)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            java.lang.String r4 = "ContentUriAction"
            com.google.android.music.log.Log.w(r4, r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.ui.url.MediaStoreContentUriAction.findLocalIdBySourceId(android.content.Context, android.net.Uri, java.lang.String, java.lang.String, java.lang.String):long");
    }

    private void finishWithItemNotFoundError(MusicUrlActionContext input) {
        input.getOpenMetajamItemCallback().onLookupError();
    }

    private void finishWithFallbackToAudioPreview(MusicUrlActionContext input, Uri processedUri) {
        Activity activity = input.getActivity();
        if (MusicUtils.isContextValid(activity)) {
            Intent createAudioPreviewViewIntent = AudioPreviewActivity.createAudioPreviewViewIntent(activity, input.getOriginalDataUri().or(new Uri.Builder().scheme(processedUri.getScheme()).appendEncodedPath(processedUri.getEncodedPath()).build()));
            createAudioPreviewViewIntent.setFlags(1);
            ContextCompat.startActivity(activity, createAudioPreviewViewIntent, null);
            input.getOpenMetajamItemCallback().onSuccess();
        }
    }

    private void showAudioByType(MusicUrlActionContext input, String icingType, long gpmLocalId) {
        Activity activity = input.getActivity();
        if (MusicUtils.isContextValid(activity)) {
            Uri build = MusicContent.CONTENT_URI.buildUpon().appendPath(icingType).appendPath(String.valueOf(gpmLocalId)).build();
            Intent intent = new Intent(activity, SearchResultTrampolineActivity.class);
            intent.setData(build);
            intent.putExtra("autoPlay", true);
            ContextCompat.startActivity(activity, intent, null);
            input.getOpenMetajamItemCallback().onSuccess();
        }
    }
}
