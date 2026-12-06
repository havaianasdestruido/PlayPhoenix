package com.google.android.music.search;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.music.log.Log;
import com.google.android.music.search.VoiceActionHelper;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class VoiceActionHelperUtil {
    private static final Map<String, String> MAP_FOCUS_TO_TYPE;
    private static final Map<String, String> MAP_TYPE_TO_EXTRA;
    public static final String TAG = VoiceActionHelper.class.getSimpleName();
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.SEARCH);

    static {
        HashMap hashMap = new HashMap();
        MAP_TYPE_TO_EXTRA = hashMap;
        hashMap.put("track", "android.intent.extra.title");
        MAP_TYPE_TO_EXTRA.put("artist", "android.intent.extra.artist");
        MAP_TYPE_TO_EXTRA.put("album", "android.intent.extra.album");
        MAP_TYPE_TO_EXTRA.put("playlist", "android.intent.extra.playlist");
        MAP_TYPE_TO_EXTRA.put("genre", "android.intent.extra.genre");
        MAP_TYPE_TO_EXTRA.put("radio", "android.intent.extra.radio_channel");
        MAP_TYPE_TO_EXTRA.put("series", "android.intent.extra.title");
        HashMap hashMap2 = new HashMap();
        MAP_FOCUS_TO_TYPE = hashMap2;
        hashMap2.put("vnd.android.cursor.item/artist", "artist");
        MAP_FOCUS_TO_TYPE.put("vnd.android.cursor.item/album", "album");
        MAP_FOCUS_TO_TYPE.put("vnd.android.cursor.item/genre", "genre");
        MAP_FOCUS_TO_TYPE.put("vnd.android.cursor.item/playlist", "playlist");
        MAP_FOCUS_TO_TYPE.put("vnd.android.cursor.item/audio", "track");
        MAP_FOCUS_TO_TYPE.put("vnd.android.cursor.item/radio", "radio");
        MAP_FOCUS_TO_TYPE.put("vnd.android.cursor.item/podcast", "series");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<VoiceActionHelper.RawQuerySearchItem> getQueryItems(Bundle extras, boolean queryNautilus) {
        String str;
        String string = extras.getString("android.intent.extra.focus", "");
        if (MAP_FOCUS_TO_TYPE.containsKey(string)) {
            str = MAP_FOCUS_TO_TYPE.get(string);
        } else {
            Log.w(TAG, "Could not resolve focus from Android GSA. This is either a bug in GSA or this app is out of date.");
            str = "track";
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(buildQueryItem("track", null, extras, queryNautilus), buildQueryItem("artist", null, extras, false), buildQueryItem("album", null, extras, queryNautilus), buildQueryItem("playlist", null, extras, false), buildQueryItem("genre", null, extras, false), buildQueryItem("series", null, extras, false)));
        if (ConfigUtils.isCuratedStationVoiceActionEnabled()) {
            arrayList.add(buildQueryItem("radio", str, extras, true));
        }
        swapFocusPosition(str, 0, arrayList);
        if (ConfigUtils.isCuratedStationVoiceActionEnabled() && str.equals("genre")) {
            swapFocusPosition("radio", 1, arrayList);
        }
        return arrayList;
    }

    private static VoiceActionHelper.RawQuerySearchItem buildQueryItem(String type, String typeForQueryBuilding, Bundle extras, final boolean appendArtist) {
        if (TextUtils.isEmpty(typeForQueryBuilding)) {
            typeForQueryBuilding = type;
        }
        String str = MAP_TYPE_TO_EXTRA.get(typeForQueryBuilding);
        String string = extras.getString(str, extras.getString("query"));
        String str2 = type.equals("radio") ? null : string;
        if (appendArtist && extras.containsKey(str) && !TextUtils.isEmpty(extras.getString("android.intent.extra.artist"))) {
            String string2 = extras.getString("android.intent.extra.artist");
            StringBuilder sb = new StringBuilder(String.valueOf(string2).length() + 1 + String.valueOf(string).length());
            sb.append(string2);
            sb.append(" ");
            sb.append(string);
            string = sb.toString();
        }
        return new VoiceActionHelper.RawQuerySearchItem(string, type, str2);
    }

    private static void swapFocusPosition(String focusedType, int idx, List<VoiceActionHelper.RawQuerySearchItem> queryItems) {
        for (int i = 0; i < queryItems.size(); i++) {
            if (queryItems.get(i).getType().equals(focusedType)) {
                Collections.swap(queryItems, idx, i);
                return;
            }
        }
    }
}
