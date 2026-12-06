package com.google.android.music.store.ids;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.browse.MediaId;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.SongList;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.TagNormalizer;

/* loaded from: classes2.dex */
public class CanonicalIdConverter {
    private Context mContext;
    private TagNormalizer mTagNormalizer;

    public CanonicalIdConverter(Context context, TagNormalizer tagNormalizer) {
        this.mContext = context;
        this.mTagNormalizer = tagNormalizer;
    }

    public String getCanonicalIdFromMediaId(MediaId mediaId) {
        ContainerDescriptor.Type type;
        String extId = TextUtils.isEmpty(mediaId.getMetajamId()) ? mediaId.getExtId() : mediaId.getMetajamId();
        int type2 = mediaId.getType();
        if (type2 == 9) {
            type = ContainerDescriptor.Type.ARTIST;
        } else {
            switch (type2) {
                case 0:
                    type = ContainerDescriptor.Type.PLAYLIST;
                    break;
                case 1:
                    type = ContainerDescriptor.getAutoPlaylistTypeFromId(mediaId.getLocalId());
                    break;
                case 2:
                    type = ContainerDescriptor.Type.SHARED_WITH_ME_PLAYLIST;
                    break;
                case 3:
                    type = ContainerDescriptor.Type.ALBUM;
                    break;
                case 4:
                    type = ContainerDescriptor.Type.NAUTILUS_ALBUM;
                    break;
                case 5:
                    type = ContainerDescriptor.Type.RADIO;
                    break;
                case 6:
                    type = ContainerDescriptor.Type.LUCKY_RADIO;
                    break;
                default:
                    int type3 = mediaId.getType();
                    StringBuilder sb = new StringBuilder(36);
                    sb.append("Unsupported MediaId type ");
                    sb.append(type3);
                    Log.v("CanonicalIdUtils", sb.toString());
                    return null;
            }
        }
        return generateNewCanonicalId(type, mediaId.getLocalId(), extId, mediaId.getExtData());
    }

    public String getCanonicalIdFromKeepOnItem(KeepOnManager.Item keepOnItem) {
        ContainerDescriptor.Type type;
        long id = keepOnItem.getId();
        int type2 = keepOnItem.getType();
        if (type2 == 0) {
            type = ContainerDescriptor.Type.ALBUM;
        } else if (type2 == 1) {
            type = ContainerDescriptor.Type.PLAYLIST;
        } else if (type2 == 2) {
            type = ContainerDescriptor.getAutoPlaylistTypeFromId(id);
        } else if (type2 == 3) {
            type = ContainerDescriptor.Type.RADIO;
        } else {
            return null;
        }
        return generateNewCanonicalId(type, id, null, null);
    }

    public String getCanonicalIdFromSongList(SongList songList) {
        return songList.getCanonicalId(this.mContext, this.mTagNormalizer);
    }

    public SongList getSongListFromCanonicalId(String canonicalId, MusicPreferences musicPreferences, boolean shouldFilter) {
        Uri parse = Uri.parse(canonicalId);
        return CanonicalIdParserFactory.getCanonicalIdParser(this.mContext, musicPreferences, parse).getSongList(parse, shouldFilter);
    }

    public String generateNewCanonicalId(ContainerDescriptor.Type type, long localId, String extId, String extData) {
        Uri canonicalIdUri = CanonicalIdGeneratorFactory.getCanonicalIdGenerator(type, this.mContext, this.mTagNormalizer).getCanonicalIdUri(localId, extId, extData);
        if (canonicalIdUri == null) {
            return null;
        }
        return canonicalIdUri.toString();
    }
}
