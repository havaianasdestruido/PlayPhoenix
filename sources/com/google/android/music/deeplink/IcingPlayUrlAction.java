package com.google.android.music.deeplink;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.deeplink.UrlPlayAction;
import com.google.android.music.icing.IcingHelper;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.AlbumSongList;
import com.google.android.music.medialist.ArtistSongList;
import com.google.android.music.medialist.PlaylistSongList;
import com.google.android.music.medialist.SingleSongList;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes.dex */
public class IcingPlayUrlAction extends UrlPlayAction {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DEEPLINK);

    @Override // com.google.android.music.deeplink.UrlAction
    public String getPath() {
        return "music/i/*";
    }

    @Override // com.google.android.music.utils.UriActionMatcher.Action
    public UrlPlayAction.Result run(Uri uri, UrlPlayAction.Input input) {
        if (LOGV) {
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 10);
            sb.append("run uri = ");
            sb.append(valueOf);
            Log.d("IcingPlayUrlAction", sb.toString());
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (TextUtils.isEmpty(lastPathSegment)) {
            if (LOGV) {
                Log.w("IcingPlayUrlAction", "Passed Uri does not have localId of media");
            }
            return null;
        }
        try {
            long parseLong = Long.parseLong(lastPathSegment);
            String queryParameter = uri.getQueryParameter("type");
            if (TextUtils.isEmpty(queryParameter)) {
                if (LOGV) {
                    String valueOf2 = String.valueOf(uri);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 40);
                    sb2.append("Passed Uri = ");
                    sb2.append(valueOf2);
                    sb2.append(" does not have Icing 'type'");
                    Log.w("IcingPlayUrlAction", sb2.toString());
                }
                return null;
            }
            char c = 65535;
            switch (queryParameter.hashCode()) {
                case -406221194:
                    if (queryParameter.equals("albumartist")) {
                        c = 2;
                        break;
                    }
                    break;
                case 92896879:
                    if (queryParameter.equals("album")) {
                        c = 0;
                        break;
                    }
                    break;
                case 110621003:
                    if (queryParameter.equals("track")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1879474642:
                    if (queryParameter.equals("playlist")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        if (c == 3) {
                            return processPlaylist(input.getContext(), parseLong, input.getPlayWhenReady());
                        }
                        if (LOGV) {
                            String valueOf3 = String.valueOf(queryParameter);
                            Log.w("IcingPlayUrlAction", valueOf3.length() != 0 ? "Unknown type = ".concat(valueOf3) : new String("Unknown type = "));
                        }
                        return null;
                    }
                    return processArtist(input.getContext(), parseLong, input.getPlayWhenReady());
                }
                return processTrack(input.getContext(), parseLong, input.getPlayWhenReady());
            }
            return UrlPlayAction.Result.newBuilder().setPlayWhenReady(input.getPlayWhenReady()).setSongList(new AlbumSongList(parseLong, false)).build();
        } catch (NumberFormatException e) {
            if (LOGV) {
                Log.w("IcingPlayUrlAction", "Passed 'id' value in uri must have number format!", e);
            }
            return null;
        }
    }

    private UrlPlayAction.Result processTrack(final Context context, final long trackId, final boolean playWhenReady) {
        IcingHelper.TrackResult queryTrack = IcingHelper.queryTrack(context, trackId, true);
        if (queryTrack == null) {
            return null;
        }
        return UrlPlayAction.Result.newBuilder().setPlayWhenReady(playWhenReady).setSongList(new SingleSongList(ContainerDescriptor.newSearchResultsDescriptor(queryTrack.getId(), queryTrack.getTitle()), queryTrack.getId(), queryTrack.getTitle())).build();
    }

    private UrlPlayAction.Result processArtist(final Context context, final long artistId, final boolean playWhenReady) {
        IcingHelper.ArtistResult queryArtist = IcingHelper.queryArtist(context, artistId);
        return UrlPlayAction.Result.newBuilder().setPlayWhenReady(playWhenReady).setSongList(new ArtistSongList(queryArtist.getId(), queryArtist.getName(), 1, true)).build();
    }

    private UrlPlayAction.Result processPlaylist(final Context context, final long playlistId, final boolean playWhenReady) {
        IcingHelper.PlaylistResult queryPlaylist = IcingHelper.queryPlaylist(context, playlistId);
        if (queryPlaylist == null) {
            return null;
        }
        return UrlPlayAction.Result.newBuilder().setPlayWhenReady(playWhenReady).setSongList(new PlaylistSongList(queryPlaylist.getId(), queryPlaylist.getName(), queryPlaylist.getType(), null, null, null, queryPlaylist.getArtUrl(), null, false)).build();
    }
}
