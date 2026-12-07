package com.google.android.music.store;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.music.Factory;
import com.google.android.music.cloudclient.ActivityEventContextJson;
import com.google.android.music.cloudclient.ActivityEventJson;
import com.google.android.music.cloudclient.ActivityEventResultJson;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.cloudclient.RecordRealTimeUserActivityResponseJson;
import com.google.android.music.cloudclient.RemoteTrackId;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.cache.CacheUtils;
import com.google.android.music.log.Log;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.Schema;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DbUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.common.base.Preconditions;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class ActivityEventsUtils {
    private Store mStore;
    static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.STORE);
    private static final String[] COLUMNS = {"EventId", "TrackSourceId", "TrackSourceIdType", "EventType", "CreatedTimestampMillis", "ContextId", "ContextType", "SkipWentryId", "StreamAuthId", "Rating", "PlayTrackDurationMillis", "PlayTimeMillis", "PlayIsWoodstock", "MultiPlayIncrementalPlayCount", "ContextRadioSeedSourceType", "ContextRadioSeedSourceId", "ContextDistilledContextToken", "IsExplicitTrackStart", "TerminationReason", "ContextAutoPlaylistType", "ContextPlaylistShareToken"};

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class TrackData {
        public final int mAccount;
        public final int mDomain;
        public final String mStreamAuthId;
        public final String mTrackId;
        public final int mTrackIdType;

        public TrackData(int account, String trackId, int trackIdType, int domain, String streamAuthId) {
            Preconditions.checkNotNull(trackId);
            this.mAccount = account;
            this.mTrackId = trackId;
            this.mTrackIdType = trackIdType;
            this.mDomain = domain;
            this.mStreamAuthId = streamAuthId;
        }

        public String toString() {
            return "[mAccount=" + this.mAccount + ", mTrackId=" + this.mTrackId + ", mTrackIdType=" + this.mTrackIdType + ", mDomain=" + this.mDomain + "mStreamAuthId=" + this.mStreamAuthId + "]";
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class EventContext {
        public abstract int autoPlaylistType();

        public abstract String id();

        public abstract String playlistShareToken();

        public abstract String radioSeedSourceId();

        public abstract int radioSeedSourceType();

        public abstract int type();

        public static EventContext create(int type, String id, int radioSeedSourceType, String radioSeedSourceId, int autoPlaylistType, String playlistShareToken) {
            return new AutoValue_ActivityEventsUtils_EventContext(type, id, radioSeedSourceType, radioSeedSourceId, autoPlaylistType, playlistShareToken);
        }

        public boolean hasRadioSeedSource() {
            return (radioSeedSourceType() == 0 || radioSeedSourceId() == null) ? false : true;
        }

        public boolean hasAutoPlaylistType() {
            return autoPlaylistType() != 0;
        }

        public boolean hasPlaylistShareToken() {
            return playlistShareToken() != null;
        }
    }

    public ActivityEventsUtils(Store store) {
        this.mStore = store;
    }

    public static void sendRealTimePlayPositionEvent(Context context, String episodeId, long position, ContainerDescriptor descriptor, String distilledContext) {
        boolean z;
        RemoteTrackId createTrackId = RemoteTrackId.createTrackId(episodeId, 3);
        MusicCloud musicCloud = Factory.getMusicCloud(context);
        removeStoredRealTimeEvents(context, episodeId);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            RecordRealTimeUserActivityResponseJson recordRealTimePlayPositionEvent = musicCloud.recordRealTimePlayPositionEvent(createTrackId, position, descriptor);
            if (LOGV) {
                Log.d("MusicActivityEvents", String.format("reported real time event for %s", createTrackId));
            }
            List<ActivityEventResultJson> list = recordRealTimePlayPositionEvent.mEventResults;
            if (list != null && !list.isEmpty() && list.get(0) != null) {
                z = ActivityEventResultJson.OK.equals(recordRealTimePlayPositionEvent.mEventResults.get(0).mCode);
            } else {
                z = false;
            }
        } catch (IOException | InterruptedException e) {
            String valueOf = String.valueOf(e.getMessage());
            Log.w("MusicActivityEvents", valueOf.length() != 0 ? "Failed to send play position: ".concat(valueOf) : new String("Failed to send play position: "));
            z = false;
        }
        if (!z) {
            if (LOGV) {
                Log.d("MusicActivityEvents", String.format("real time play position: failing back to storing position event for %s", createTrackId.getRemoteId()));
            }
            storePlayPositionActivityEvent(currentTimeMillis, context, createTrackId.getRemoteId(), position, descriptor, distilledContext);
        }
    }

    public static void removeStoredRealTimeEvents(Context context, String episodeId) {
        DatabaseWrapper beginWriteTxn = Store.getInstance(context).beginWriteTxn();
        try {
            Log.d("MusicActivityEvents", String.format("Deleted %d position events for %s", Integer.valueOf(beginWriteTxn.delete("ACTIVITY_EVENTS", "EventType=? AND TrackSourceId= ?", new String[]{String.valueOf(6), episodeId})), episodeId));
            beginWriteTxn.endTransaction(true);
        } catch (Throwable th) {
            beginWriteTxn.endTransaction(false);
            throw th;
        }
    }

    public static void storeSkipActivityEvent(Context context, long trackId, String wentryId, ContainerDescriptor descriptor, String distilledContext) {
        if (LOGV) {
            StringBuilder sb = new StringBuilder(52);
            sb.append("storeSkipActivityEvent: trackId=");
            sb.append(trackId);
            Log.d("MusicActivityEvents", sb.toString());
        }
        TrackData trackData = getTrackData(context, trackId);
        if (trackData == null) {
            StringBuilder sb2 = new StringBuilder(73);
            sb2.append("storeSkipActivityEvent: no trackData found for track ");
            sb2.append(trackId);
            Log.w("MusicActivityEvents", sb2.toString());
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("EventType", (Integer) 5);
        contentValues.put("SkipWentryId", wentryId);
        storeActivityEvent(context, trackData, contentValues, descriptor, distilledContext);
    }

    public static void storeRatingActivityEvent(Context context, long trackId, int rating, ContainerDescriptor descriptor, String distilledContext) {
        TrackData trackData = getTrackData(context, trackId);
        if (trackData == null) {
            StringBuilder sb = new StringBuilder(75);
            sb.append("storeRatingActivityEvent: no trackData found for track ");
            sb.append(trackId);
            Log.w("MusicActivityEvents", sb.toString());
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("EventType", (Integer) 4);
        contentValues.put("Rating", Integer.valueOf(rating));
        storeActivityEvent(context, trackData, contentValues, descriptor, distilledContext);
    }

    public static String storePlayActivityEvent(Context context, long trackId, long duration, long playTime, ContainerDescriptor descriptor, boolean isWoodstockPlay, String distilledContext, boolean isExplicitTrackStart, int terminationReason) {
        TrackData trackData = getTrackData(context, trackId);
        if (trackData == null) {
            StringBuilder sb = new StringBuilder(73);
            sb.append("storePlayActivityEvent: no trackData found for track ");
            sb.append(trackId);
            Log.w("MusicActivityEvents", sb.toString());
            return null;
        }
        if (trackData.mDomain == 5 && TextUtils.isEmpty(trackData.mStreamAuthId)) {
            StringBuilder sb2 = new StringBuilder(69);
            sb2.append("storePlayActivityEvent: Missing authToken for id=");
            sb2.append(trackId);
            Log.d("MusicActivityEvents", sb2.toString());
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("EventType", (Integer) 3);
        contentValues.put("PlayTrackDurationMillis", Long.valueOf(duration));
        contentValues.put("PlayTimeMillis", Long.valueOf(playTime));
        contentValues.put("PlayIsWoodstock", Integer.valueOf(isWoodstockPlay ? 1 : 0));
        contentValues.put("StreamAuthId", trackData.mStreamAuthId);
        contentValues.put("IsExplicitTrackStart", Integer.valueOf(isExplicitTrackStart ? 1 : 0));
        contentValues.put("TerminationReason", Integer.valueOf(terminationReason));
        return storeActivityEvent(context, trackData, contentValues, descriptor, distilledContext);
    }

    public static void storeCancellationActivityEvent(Context context, long trackId, String distilledContext) {
        if (LOGV) {
            StringBuilder sb = new StringBuilder(60);
            sb.append("storeCancellationActivityEvent: trackId=");
            sb.append(trackId);
            Log.d("MusicActivityEvents", sb.toString());
        }
        TrackData trackData = getTrackData(context, trackId);
        if (trackData == null) {
            StringBuilder sb2 = new StringBuilder(81);
            sb2.append("storeCancellationActivityEvent: no trackData found for track ");
            sb2.append(trackId);
            Log.w("MusicActivityEvents", sb2.toString());
            return;
        }
        Preconditions.checkNotNull(trackData.mStreamAuthId);
        ContentValues contentValues = new ContentValues();
        contentValues.put("EventType", (Integer) 1);
        contentValues.put("StreamAuthId", trackData.mStreamAuthId);
        storeActivityEvent(context, trackData, contentValues, null, distilledContext);
    }

    public static void storePlayPositionActivityEvent(long timestamp, Context context, String episodeSourceId, long position, ContainerDescriptor descriptor, String distilledContext) {
        if (LOGV) {
            String valueOf = String.valueOf(episodeSourceId);
            Log.d("MusicActivityEvents", valueOf.length() != 0 ? "storePlayPositionActivityEvent: episodeId=".concat(valueOf) : new String("storePlayPositionActivityEvent: episodeId="));
        }
        TrackData trackData = getTrackData(context, getTrackIdForEpisode(context, episodeSourceId));
        if (trackData == null) {
            String valueOf2 = String.valueOf(episodeSourceId);
            Log.w("MusicActivityEvents", valueOf2.length() != 0 ? "storePlayPositionActivityEvent: no trackData found for track ".concat(valueOf2) : new String("storePlayPositionActivityEvent: no trackData found for track "));
        } else if (trackData.mStreamAuthId == null) {
            Log.w("MusicActivityEvents", "storePlayPositionActivityEvent: no stream auth ID");
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("EventType", (Integer) 6);
            contentValues.put("PlayTimeMillis", Long.valueOf(position));
            storeActivityEvent(timestamp, context, trackData, contentValues, descriptor, distilledContext);
        }
    }

    private static String storeActivityEvent(Context context, TrackData trackData, ContentValues values, ContainerDescriptor descriptor, String distilledContext) {
        return storeActivityEvent(-1L, context, trackData, values, descriptor, distilledContext);
    }

    private static String storeActivityEvent(long timestamp, Context context, TrackData trackData, ContentValues values, ContainerDescriptor descriptor, String distilledContext) {
        if (LOGV) {
            Log.d("MusicActivityEvents", String.format("storeActivityEvent: track=%s descriptor=%s", trackData, descriptor));
        }
        Preconditions.checkNotNull(trackData, "Missing track id");
        Store store = Store.getInstance(context);
        DatabaseWrapper beginWriteTxn = store.beginWriteTxn();
        try {
            if (!cleanupOldEvents(context, beginWriteTxn)) {
                Log.e("MusicActivityEvents", "storeActivityEvent: Failed to delete old events");
                return null;
            }
            if (descriptor != null) {
                EventContext eventContext = getEventContext(beginWriteTxn, descriptor);
                if (eventContext == null) {
                    Log.w("MusicActivityEvents", "storeActivityEvent: Failed to get event context");
                    return null;
                }
                values.put("ContextType", Integer.valueOf(eventContext.type()));
                if (eventContext.id() != null) {
                    values.put("ContextId", eventContext.id());
                }
                if (eventContext.hasRadioSeedSource()) {
                    values.put("ContextRadioSeedSourceType", Integer.valueOf(eventContext.radioSeedSourceType()));
                    values.put("ContextRadioSeedSourceId", eventContext.radioSeedSourceId());
                }
                if (eventContext.hasAutoPlaylistType()) {
                    values.put("ContextAutoPlaylistType", Integer.valueOf(eventContext.autoPlaylistType()));
                }
                if (eventContext.hasPlaylistShareToken()) {
                    values.put("ContextPlaylistShareToken", eventContext.playlistShareToken());
                }
            }
            values.put("ContextDistilledContextToken", distilledContext);
            if (timestamp <= -1) {
                timestamp = System.currentTimeMillis();
            }
            String generateClientId = Store.generateClientId();
            values.put("EventId", generateClientId);
            values.put("SourceAccount", Integer.valueOf(trackData.mAccount));
            values.put("TrackSourceId", trackData.mTrackId);
            values.put("TrackSourceIdType", Integer.valueOf(trackData.mTrackIdType));
            values.put("CreatedTimestampMillis", Long.valueOf(timestamp));
            long insert = beginWriteTxn.insert("ACTIVITY_EVENTS", values);
            if (LOGV) {
                StringBuilder sb = new StringBuilder(44);
                sb.append("storeActivityEvent: ret=");
                sb.append(insert);
                Log.d("MusicActivityEvents", sb.toString());
            }
            store.endWriteTxn(beginWriteTxn, insert != -1);
            return generateClientId;
        } finally {
            store.endWriteTxn(beginWriteTxn, false);
        }
    }

    public static boolean removeActivityEvents(DatabaseWrapper db, List<String> clientIds) {
        if (clientIds.isEmpty()) {
            Log.w("MusicActivityEvents", "removeActivityEvents called with empty list");
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("EventId");
        DbUtils.stringAppendIN(sb, clientIds);
        long delete = db.delete("ACTIVITY_EVENTS", sb.toString(), null);
        if (LOGV) {
            StringBuilder sb2 = new StringBuilder(50);
            sb2.append("removeActivityEvents: removed ");
            sb2.append(delete);
            Log.d("MusicActivityEvents", sb2.toString());
        }
        return delete == ((long) clientIds.size());
    }

    public static List<ActivityEventJson> getActivitySkipEvents(DatabaseWrapper db, int account, String remoteRadioId, boolean isIFL) {
        String sb;
        String num = Integer.toString(account);
        StringBuilder sb2 = new StringBuilder(String.valueOf(num).length() + 34);
        sb2.append("SourceAccount = ");
        sb2.append(num);
        sb2.append(" AND ");
        sb2.append("EventType");
        sb2.append(" = ");
        sb2.append(5);
        String sb3 = sb2.toString();
        if (isIFL) {
            String valueOf = String.valueOf(sb3);
            String valueOf2 = String.valueOf(" AND ContextType = 4");
            sb = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
        } else {
            String valueOf3 = String.valueOf(sb3);
            String quoteStringValue = DbUtils.quoteStringValue(remoteRadioId);
            StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf3).length() + 37 + String.valueOf(quoteStringValue).length());
            sb4.append(valueOf3);
            sb4.append(" AND ContextType = 3 AND ContextId = ");
            sb4.append(quoteStringValue);
            sb = sb4.toString();
        }
        return getActivityEvents(db, sb, null);
    }

    public static List<ActivityEventJson> getActivityEvents(DatabaseWrapper db, int account) {
        String valueOf = String.valueOf("SourceAccount = ");
        String valueOf2 = String.valueOf(Integer.toString(account));
        return getActivityEvents(db, valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), null);
    }

    public static List<ActivityEventJson> getActivityEventsByEventId(DatabaseWrapper db, int account, Collection<String> eventIds) {
        Preconditions.checkNotNull(db);
        Preconditions.checkNotNull(eventIds);
        if (eventIds.size() == 0) {
            return new ArrayList();
        }
        String format = String.format("SourceAccount = ? AND EventId IN(%s)", DbUtils.makePlaceHolders(eventIds.size()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.toString(account));
        arrayList.addAll(eventIds);
        return getActivityEvents(db, format, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0337  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.List<com.google.android.music.cloudclient.ActivityEventJson> getActivityEvents(com.google.android.music.store.DatabaseWrapper r17, java.lang.String r18, java.util.List<java.lang.String> r19) {
        /*
            Method dump skipped, instructions count: 890
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.ActivityEventsUtils.getActivityEvents(com.google.android.music.store.DatabaseWrapper, java.lang.String, java.util.List):java.util.List");
    }

    private static boolean cleanupOldEvents(Context context, DatabaseWrapper db) {
        ColumnIndexableCursor columnIndexableCursor;
        boolean z = false;
        for (int i = 0; i < Schema.ActivityEvents.ALL_EVENT_TYPES.length; i++) {
            int i2 = Schema.ActivityEvents.ALL_EVENT_TYPES[i];
            if (LOGV) {
                StringBuilder sb = new StringBuilder(51);
                sb.append("cleanupOldEvents: examining event type: ");
                sb.append(i2);
                Log.d("MusicActivityEvents", sb.toString());
            }
            try {
                columnIndexableCursor = db.query("ACTIVITY_EVENTS", new String[]{"count(*)"}, "EventType=?", new String[]{String.valueOf(i2)}, (String) null, (String) null, (String) null);
                if (columnIndexableCursor != null) {
                    try {
                        if (columnIndexableCursor.moveToFirst()) {
                            int i3 = columnIndexableCursor.getInt(0);
                            if (LOGV) {
                                StringBuilder sb2 = new StringBuilder(35);
                                sb2.append("cleanupOldEvents: count=");
                                sb2.append(i3);
                                Log.d("MusicActivityEvents", sb2.toString());
                            }
                            IOUtils.safeClose(columnIndexableCursor);
                            int userActivityBufferSize = i3 >= ConfigUtils.getUserActivityBufferSize() ? (i3 - ConfigUtils.getUserActivityBufferSize()) + 1 : 0;
                            if (userActivityBufferSize != 0) {
                                if (LOGV) {
                                    StringBuilder sb3 = new StringBuilder(39);
                                    sb3.append("cleanupOldEvents deleteSize=");
                                    sb3.append(userActivityBufferSize);
                                    Log.d("MusicActivityEvents", sb3.toString());
                                }
                                String valueOf = String.valueOf(i2);
                                String num = Integer.toString(userActivityBufferSize);
                                StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf).length() + 101 + String.valueOf(num).length());
                                sb4.append("Id IN (SELECT Id FROM ACTIVITY_EVENTS WHERE EventType=");
                                sb4.append(valueOf);
                                sb4.append(" ORDER BY ");
                                sb4.append("CreatedTimestampMillis");
                                sb4.append(" ASC  LIMIT  ");
                                sb4.append(num);
                                sb4.append(" )");
                                int delete = db.delete("ACTIVITY_EVENTS", sb4.toString(), null);
                                if (delete != userActivityBufferSize) {
                                    Log.e("MusicActivityEvents", "cleanupOldEvents: Failed to delete old events");
                                    z = true;
                                }
                                Factory.getMusicEventLogger(context).logDroppedUserActivityEvent(i2, delete);
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        IOUtils.safeClose(columnIndexableCursor);
                        throw th;
                    }
                }
                Log.e("MusicActivityEvents", "cleanupOldEvents: Failed to get count");
                IOUtils.safeClose(columnIndexableCursor);
                return false;
            } catch (Throwable th2) {
                /* JADX unused: th = th2; */
                columnIndexableCursor = null;
            }
        }
        return !z;
    }

    private static EventContext getEventContext(DatabaseWrapper db, ContainerDescriptor descriptor) {
        String seedSourceId;
        String str;
        int i;
        String str2;
        int i2;
        int i3;
        switch (AnonymousClass1.$SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[descriptor.getType().ordinal()]) {
            case 1:
                RadioStation read = RadioStation.read(db, descriptor.getLocalId());
                if (read == null) {
                    long localId = descriptor.getLocalId();
                    StringBuilder sb = new StringBuilder(57);
                    sb.append("Unable to find RadioStation with id: ");
                    sb.append(localId);
                    Log.e("MusicActivityEvents", sb.toString());
                    return null;
                }
                String sourceId = read.getSourceId();
                int seedSourceType = read.getSeedSourceType();
                seedSourceId = read.getSeedSourceId();
                str = sourceId;
                i = seedSourceType;
                str2 = null;
                i2 = 3;
                i3 = 0;
                break;
            case 2:
                str = null;
                seedSourceId = null;
                str2 = null;
                i2 = 4;
                i = 0;
                i3 = 0;
                break;
            case 3:
                str = Store.getAlbumMetajamId(db, descriptor.getLocalId());
                seedSourceId = null;
                str2 = null;
                i2 = 2;
                i = 0;
                i3 = 0;
                break;
            case 4:
                str = descriptor.getExternalId();
                seedSourceId = null;
                str2 = null;
                i2 = 2;
                i = 0;
                i3 = 0;
                break;
            case 5:
                str = descriptor.getExternalId();
                seedSourceId = null;
                str2 = null;
                i2 = 5;
                i = 0;
                i3 = 0;
                break;
            case 6:
                str = descriptor.getExternalId();
                seedSourceId = null;
                str2 = null;
                i2 = 6;
                i = 0;
                i3 = 0;
                break;
            case 7:
                str = descriptor.getExternalId();
                seedSourceId = null;
                str2 = null;
                i2 = 7;
                i = 0;
                i3 = 0;
                break;
            case 8:
                str = descriptor.getExternalId();
                seedSourceId = null;
                str2 = null;
                i2 = 8;
                i = 0;
                i3 = 0;
                break;
            case 9:
                str = null;
                seedSourceId = null;
                str2 = null;
                i2 = 9;
                i = 0;
                i3 = 1;
                break;
            case 10:
                str = null;
                seedSourceId = null;
                str2 = null;
                i2 = 9;
                i = 0;
                i3 = 2;
                break;
            case 11:
                str = null;
                seedSourceId = null;
                str2 = null;
                i2 = 9;
                i = 0;
                i3 = 3;
                break;
            case 12:
            case 13:
                str = null;
                seedSourceId = null;
                str2 = null;
                i2 = 9;
                i = 0;
                i3 = 4;
                break;
            case 14:
                str = null;
                seedSourceId = null;
                str2 = null;
                i2 = 10;
                i = 0;
                i3 = 0;
                break;
            case 15:
                str = descriptor.getExternalId();
                seedSourceId = null;
                str2 = null;
                i2 = 11;
                i = 0;
                i3 = 0;
                break;
            case 16:
                str = descriptor.getExternalId();
                seedSourceId = null;
                str2 = null;
                i2 = 12;
                i = 0;
                i3 = 0;
                break;
            case 17:
                str = null;
                seedSourceId = null;
                str2 = null;
                i2 = 13;
                i = 0;
                i3 = 0;
                break;
            case 18:
                PlayList readPlayList = new PlayListDatabaseRepository(null, null, null, null, null).readPlayList(db, descriptor.getLocalId(), (PlayList) null);
                if (readPlayList == null) {
                    long localId2 = descriptor.getLocalId();
                    StringBuilder sb2 = new StringBuilder(53);
                    sb2.append("Unable to find PlayList with id: ");
                    sb2.append(localId2);
                    Log.e("MusicActivityEvents", sb2.toString());
                    return null;
                }
                String sourceId2 = readPlayList.getSourceId();
                str2 = readPlayList.getShareToken();
                str = sourceId2;
                seedSourceId = null;
                i2 = 14;
                i = 0;
                i3 = 0;
                break;
            case 19:
                str = null;
                seedSourceId = null;
                str2 = null;
                i2 = 15;
                i = 0;
                i3 = 0;
                break;
            default:
                str = null;
                seedSourceId = null;
                str2 = null;
                i2 = 1;
                i = 0;
                i3 = 0;
                break;
        }
        return EventContext.create(i2, str, i, seedSourceId, i3, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.store.ActivityEventsUtils$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type;

        static {
            int[] iArr = new int[ContainerDescriptor.Type.values().length];
            $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type = iArr;
            try {
                iArr[ContainerDescriptor.Type.RADIO.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.LUCKY_RADIO.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ALBUM.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.NAUTILUS_ALBUM.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.PODCAST_SERIES.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.PODCAST_PODLIST.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.SINGLE_PODCAST_EPISODE.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ARTIST_SHUFFLE.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.THUMBS_UP_PLAYLIST.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.RECENTLY_ADDED_PLAYLIST.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.STORE_PLAYLIST.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.CACHED_MUSIC_PLAYLIST.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.KEPT_AND_CACHED_MUSIC_PLAYLIST.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ALL_SONGS_MY_LIBRARY.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.TOP_SONGS_ARTIST.ordinal()] = 15;
            } catch (NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.TOP_SONGS_GENRE.ordinal()] = 16;
            } catch (NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.TOP_SONGS_IN_ALL_ACCESS.ordinal()] = 17;
            } catch (NoSuchFieldError e17) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.PLAYLIST.ordinal()] = 18;
            } catch (NoSuchFieldError e18) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.SEARCH_RESULTS.ordinal()] = 19;
            } catch (NoSuchFieldError e19) {
            }
        }
    }

    public static long getTrackIdForEpisode(Context context, String episodeId) {
        Store store = Store.getInstance(context);
        DatabaseWrapper beginRead = store.beginRead();
        try {
            ColumnIndexableCursor query = beginRead.query("PODCAST_EPISODE", new String[]{"MusicId"}, "SourceId=?", new String[]{episodeId}, (String) null, (String) null, (String) null);
            if (query != null && query.moveToNext()) {
                long j = query.getInt(0);
                IOUtils.safeClose(query);
                store.endRead(beginRead);
                return j;
            }
            throw new IllegalStateException("Unable to retrieve track id for episode.");
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            store.endRead(beginRead);
            throw th;
        }
    }

    private static TrackData getTrackData(Context context, long trackId) {
        ColumnIndexableCursor columnIndexableCursor;
        int i;
        Store store = Store.getInstance(context);
        DatabaseWrapper beginRead = store.beginRead();
        try {
            columnIndexableCursor = beginRead.query("MUSIC", new String[]{"SourceAccount", "SourceId", "SourceType", "Domain", "LocalCopyStreamAuthId"}, "Id=?", new String[]{Long.toString(trackId)}, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null) {
                try {
                    if (columnIndexableCursor.moveToNext()) {
                        int i2 = columnIndexableCursor.getInt(0);
                        String string = columnIndexableCursor.getString(1);
                        int i3 = columnIndexableCursor.getInt(2);
                        if (i3 == 2) {
                            i = 1;
                        } else if (i3 != 3) {
                            StringBuilder sb = new StringBuilder(41);
                            sb.append("Unsupported track source type ");
                            sb.append(i3);
                            Log.w("MusicActivityEvents", sb.toString());
                            IOUtils.safeClose(columnIndexableCursor);
                            store.endRead(beginRead);
                            return null;
                        } else {
                            i = 2;
                        }
                        TrackData trackData = new TrackData(i2, string, i, columnIndexableCursor.getInt(3), columnIndexableCursor.isNull(4) ? null : columnIndexableCursor.getString(4));
                        IOUtils.safeClose(columnIndexableCursor);
                        store.endRead(beginRead);
                        return trackData;
                    }
                } catch (Throwable th) {
                    th = th;
                    IOUtils.safeClose(columnIndexableCursor);
                    store.endRead(beginRead);
                    throw th;
                }
            }
            IOUtils.safeClose(columnIndexableCursor);
            store.endRead(beginRead);
            return null;
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
            columnIndexableCursor = null;
        }
        return null;
    }

    private static void removeFile(Context context, ContentIdentifier trackId) {
        MusicFile musicFile;
        Store store = Store.getInstance(context);
        try {
            musicFile = MusicFile.getSummaryMusicFile(store, trackId.getId());
        } catch (DataNotFoundException e) {
            String valueOf = String.valueOf(trackId);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 34);
            sb.append("Failed to load music file for id: ");
            sb.append(valueOf);
            Log.e("MusicActivityEvents", sb.toString());
            musicFile = null;
        }
        if (musicFile != null) {
            File resolveMusicPath = CacheUtils.resolveMusicPath(context, musicFile);
            if (resolveMusicPath != null) {
                resolveMusicPath.delete();
            }
        } else {
            String valueOf2 = String.valueOf(trackId);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 30);
            sb2.append("Failed to load music file for ");
            sb2.append(valueOf2);
            Log.w("MusicActivityEvents", sb2.toString());
        }
        store.removeFileLocation(trackId.getId());
    }

    public static String markSongPlayed(Context context, ContentIdentifier trackId, long duration, long position, boolean isWoodstockMode, ContainerDescriptor containerDescriptor, String distilledContext, boolean isExplicitTrackStart, int terminationReason) {
        String str;
        if (LOGV) {
            Log.d("MusicActivityEvents", String.format("markSongPlayed: trackId=%s duration=%s position=%s", trackId, Long.valueOf(duration), Long.valueOf(position)));
        }
        if (trackId.isSharedDomain()) {
            str = null;
        } else {
            str = storePlayActivityEvent(context, trackId.getId(), duration, position, containerDescriptor, isWoodstockMode, distilledContext, isExplicitTrackStart, terminationReason);
        }
        if (isWoodstockMode) {
            removeFile(context, trackId);
        } else {
            Store.getInstance(context).markSongPlayed(trackId.getId());
        }
        return str;
    }

    private static boolean setRadioSeed(ActivityEventContextJson activityEventContext, int radioSeedSourceType, String radioSeedSourceId) {
        Preconditions.checkArgument(activityEventContext.mRadioIdJson != null);
        if (radioSeedSourceType == 0 || TextUtils.isEmpty(radioSeedSourceId)) {
            return false;
        }
        ActivityEventContextJson.RadioIdJson.SeedInfo seedInfo = new ActivityEventContextJson.RadioIdJson.SeedInfo();
        switch (radioSeedSourceType) {
            case 1:
                seedInfo.mTrackLockerId = radioSeedSourceId;
                break;
            case 2:
                seedInfo.mTrackMetajamCompactKey = radioSeedSourceId;
                break;
            case 3:
                seedInfo.mAlbumReleaseMetajamCompactKey = radioSeedSourceId;
                break;
            case 4:
                seedInfo.mArtistMetajamCompactKey = radioSeedSourceId;
                break;
            case 5:
                seedInfo.mGenreId = radioSeedSourceId;
                break;
            case 6:
            case 7:
                break;
            case 8:
                seedInfo.mPlaylistShareToken = radioSeedSourceId;
                break;
            case 9:
                seedInfo.mCuratedStationMetajamCompactKey = radioSeedSourceId;
                break;
            default:
                StringBuilder sb = new StringBuilder(100);
                sb.append("Unable to add seed info for event. Seed type was unknown or unsupported. seedSourceType: ");
                sb.append(radioSeedSourceType);
                Log.w("MusicActivityEvents", sb.toString());
                break;
        }
        activityEventContext.mRadioIdJson.mSeedInfo = seedInfo;
        return true;
    }

    public long getMinimumUnpropagatedPlayTime(int accountId) {
        long j = Long.MAX_VALUE;
        for (ActivityEventJson activityEventJson : getActivityEvents(this.mStore.beginRead(), accountId)) {
            if (activityEventJson.mDetails != null && activityEventJson.mDetails.mPlay != null) {
                j = Math.min(j, activityEventJson.mDetails.mPlay.mPlayTimeMillis);
            }
        }
        if (j == Long.MAX_VALUE) {
            return -1L;
        }
        return j;
    }
}
