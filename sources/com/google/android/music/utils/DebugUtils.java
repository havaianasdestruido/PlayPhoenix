package com.google.android.music.utils;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.log.Log;
import com.google.common.collect.ImmutableSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public class DebugUtils {
    public static final String HTTP_TAG = MusicTag.HTTP.toString();
    public static final String LIFECYCLE_TAG = MusicTag.LIFECYCLE.toString();
    private static final Set<MusicTag> sAutoDebugOffTags = new ImmutableSet.Builder().add((ImmutableSet.Builder) MusicTag.ALBUM_ART).add((ImmutableSet.Builder) MusicTag.ART_RESOLVER).add((ImmutableSet.Builder) MusicTag.ASYNC).add((ImmutableSet.Builder) MusicTag.AUTO_START).add((ImmutableSet.Builder) MusicTag.CACHE).add((ImmutableSet.Builder) MusicTag.CALLS).add((ImmutableSet.Builder) MusicTag.DROIDGUARD).add((ImmutableSet.Builder) MusicTag.EVENT_LOG).add((ImmutableSet.Builder) MusicTag.FOREGROUND_SERVICES).add((ImmutableSet.Builder) MusicTag.LATENCY).add((ImmutableSet.Builder) MusicTag.LOG_FILE).add((ImmutableSet.Builder) MusicTag.MEDIA_LIST).add((ImmutableSet.Builder) MusicTag.NOTIFICATIONS).add((ImmutableSet.Builder) MusicTag.STORE_IMPORTER).add((ImmutableSet.Builder) MusicTag.TIMED_TRACE).add((ImmutableSet.Builder) MusicTag.ART_CONTENT_PROVIDER).build();
    private static final Set<MusicTag> sAutoDebugOnTags = new ImmutableSet.Builder().add((ImmutableSet.Builder) MusicTag.CAST).add((ImmutableSet.Builder) MusicTag.CAST_REMOTE).add((ImmutableSet.Builder) MusicTag.CAST_RECONNECT).add((ImmutableSet.Builder) MusicTag.DIAL_MRP_COMMUNICATION).add((ImmutableSet.Builder) MusicTag.DIAL_MRP_PLAYBACK).add((ImmutableSet.Builder) MusicTag.MEDIA_ROUTER_CLIENT).add((ImmutableSet.Builder) MusicTag.MESSAGES).add((ImmutableSet.Builder) MusicTag.NET).add((ImmutableSet.Builder) MusicTag.PLAYBACK_SERVICE).add((ImmutableSet.Builder) MusicTag.PROFILER).add((ImmutableSet.Builder) MusicTag.SOUND_SEARCH).add((ImmutableSet.Builder) MusicTag.DEEPLINK).build();
    private static final Set<MusicTag> sUseDebugLogsTags = new ImmutableSet.Builder().add((ImmutableSet.Builder) MusicTag.ADS).add((ImmutableSet.Builder) MusicTag.CLOUD_CLIENT).add((ImmutableSet.Builder) MusicTag.CLOUD_QUEUE_SERVICE).add((ImmutableSet.Builder) MusicTag.CONTENT_PROVIDER).add((ImmutableSet.Builder) MusicTag.DOWNLOAD).add((ImmutableSet.Builder) MusicTag.DIAL_MRP).add((ImmutableSet.Builder) MusicTag.DIAL_MRP_DISCOVERY).add((ImmutableSet.Builder) MusicTag.DIAL_MRP_MANAGEMENT).add((ImmutableSet.Builder) MusicTag.HTTP).add((ImmutableSet.Builder) MusicTag.INNERJAM).add((ImmutableSet.Builder) MusicTag.LEANBACK).add((ImmutableSet.Builder) MusicTag.LOCATION_REPORTING).add((ImmutableSet.Builder) MusicTag.AUTO_CACHE).add((ImmutableSet.Builder) MusicTag.LIFECYCLE).add((ImmutableSet.Builder) MusicTag.PREFERENCES).add((ImmutableSet.Builder) MusicTag.SEARCH).add((ImmutableSet.Builder) MusicTag.STORE).add((ImmutableSet.Builder) MusicTag.SYNC).add((ImmutableSet.Builder) MusicTag.UI).add((ImmutableSet.Builder) MusicTag.WOODSTOCK).build();
    private static final Set<MusicTag> sRegularAutoDebugOff = new ImmutableSet.Builder().addAll((Iterable) sAutoDebugOffTags).addAll((Iterable) sUseDebugLogsTags).build();
    private static final Set<MusicTag> sVerboseAutoDebugOff = new ImmutableSet.Builder().addAll((Iterable) sAutoDebugOffTags).build();
    private static volatile boolean sAutoLogAll = false;
    private static volatile boolean sUseDebugLogs = false;

    /* loaded from: classes2.dex */
    public enum MusicTag {
        ADS("MusicAds"),
        ALBUM_ART("MusicAlbumArt"),
        ART_CONTENT_PROVIDER("ArtContentProvider"),
        ART_RESOLVER("MusicArtResolver"),
        AUTO_CACHE("MusicAutoCache"),
        AUTO_START("MusicAutoStart"),
        ASYNC("MusicAsync"),
        ASYNC_TRACE("AsyncTrace"),
        BROWSE("MediaBrowser"),
        CACHE("MusicCache"),
        CALLS("MusicCalls"),
        CAST("MusicCast"),
        CAST_RECONNECT("MusicCastReconnect"),
        CAST_REMOTE("MusicCastRemote"),
        CLOUD_CLIENT("MusicCloudClient"),
        CLOUD_QUEUE_SERVICE("CloudQueueService"),
        CONTENT_PROVIDER("MusicContentProvider"),
        DEEPLINK("MusicDeeplink"),
        DIAL_MRP("DialMRP"),
        DIAL_MRP_COMMUNICATION("DialMRPCommunication"),
        DIAL_MRP_DISCOVERY("DialMRPDiscovery"),
        DIAL_MRP_MANAGEMENT("DialMRPManagement"),
        DIAL_MRP_PLAYBACK("DialMRPPlayback"),
        DOWNLOAD("MusicDownload"),
        DROIDGUARD("MusicDG"),
        EVENT_LOG("MusicEventLog"),
        EXPERIMENT_MANAGER("MusicExperimentManager"),
        FOREGROUND_SERVICES("ForegroundServices"),
        HTTP("MusicHttp"),
        INNERJAM("MusicInnerjam"),
        MESSAGES("MusicMessages"),
        LATENCY("MusicLatency"),
        LEANBACK("MusicLeanback"),
        LIFECYCLE("MusicLifecycle"),
        LOCATION_REPORTING("LocationReporting"),
        LOG_FILE("MusicLogFile"),
        MEDIA_LIST("MusicMediaList"),
        MEDIA_ROUTER_CLIENT("MediaRouterClient"),
        NET("NetworkState"),
        NOTIFICATIONS("MusicNotifications"),
        PLAYBACK_SERVICE("MusicPlaybackService"),
        PREFERENCES("MusicPreferences"),
        PROFILER("MusicProfiler"),
        SEARCH("Search"),
        SOUND_SEARCH("MusicSoundSearch"),
        STORE("MusicStore"),
        STORE_IMPORTER("MusicStoreImporter"),
        SYNC("MusicSync"),
        TIMED_TRACE("MusicTimedTrace"),
        UI("MusicUI"),
        WOODSTOCK("MusicWoodstock"),
        TOP_CHARTS_ICING("TopChartsIcing");
        
        private final String mText;

        MusicTag(String value) {
            if (value.length() > 23) {
                throw new IllegalArgumentException("Tag length is longer than the max 23");
            }
            this.mText = value;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.mText;
        }
    }

    public static void setAutoLogAll(boolean value) {
        sAutoLogAll = value;
    }

    public static void setUseDebugLogs(boolean value) {
        sUseDebugLogs = value;
    }

    public static final boolean isLoggable(MusicTag tag) {
        Set<MusicTag> set = sUseDebugLogs ? sVerboseAutoDebugOff : sRegularAutoDebugOff;
        return (sAutoLogAll && !set.contains(tag)) || Log.isLoggable(tag.toString(), 3) || (!set.contains(tag) && sAutoDebugOnTags.contains(tag));
    }

    public static final void maybeLogMethodName(MusicTag tag, Object instance) {
        if (isLoggable(tag)) {
            StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
            String musicTag = tag.toString();
            String name = instance.getClass().getName();
            String methodName = stackTraceElement.getMethodName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 1 + String.valueOf(methodName).length());
            sb.append(name);
            sb.append("#");
            sb.append(methodName);
            Log.d(musicTag, sb.toString());
        }
    }

    public static String arrayToString(String[] input) {
        StringBuilder sb = new StringBuilder();
        if (input != null) {
            for (int i = 0; i < input.length; i++) {
                if (i > 0) {
                    sb.append("#");
                }
                sb.append(input[i]);
            }
        }
        return sb.toString();
    }

    public static final String bundleToString(Bundle b) {
        if (b == null) {
            return "NULL";
        }
        unparcel(b);
        return b.toString();
    }

    public static final String intentToString(Intent intent) {
        if (intent == null) {
            return "intent=null";
        }
        return String.format("intent=%s extras=%s", intent, bundleToString(intent.getExtras()));
    }

    private static void unparcel(Bundle b) {
        for (String str : b.keySet()) {
            Object obj = b.get(str);
            if (obj instanceof Bundle) {
                unparcel((Bundle) obj);
            }
        }
    }

    public static String listToString(List<ContentIdentifier> input) {
        if (input == null) {
            return "null";
        }
        return TextUtils.join(",", input);
    }
}
