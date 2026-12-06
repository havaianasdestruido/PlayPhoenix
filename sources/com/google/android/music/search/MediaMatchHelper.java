package com.google.android.music.search;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.music.log.Log;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.utils.DebugUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

/* loaded from: classes2.dex */
public class MediaMatchHelper {
    public static final String EXTRA_MEDIA_GENRE;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.SEARCH);
    private static final Map<String, Set<Integer>> MEDIA_STORE_TO_SEARCH_ITEM_TYPE_MAP;
    private final PriorityQueue<SearchResult> mQueue;
    private final SearchHints mSearchHints;

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            EXTRA_MEDIA_GENRE = "android.intent.extra.genre";
        } else {
            EXTRA_MEDIA_GENRE = "android.intent.extra.genre";
        }
        MEDIA_STORE_TO_SEARCH_ITEM_TYPE_MAP = new HashMap(10, 1.0f);
        Set<Integer> createMusicContentSet = createMusicContentSet(1, 2, 6);
        MEDIA_STORE_TO_SEARCH_ITEM_TYPE_MAP.put("vnd.android.cursor.dir/artists", createMusicContentSet);
        MEDIA_STORE_TO_SEARCH_ITEM_TYPE_MAP.put("vnd.android.cursor.item/artist", createMusicContentSet);
        Set<Integer> createMusicContentSet2 = createMusicContentSet(1, 3, 7);
        MEDIA_STORE_TO_SEARCH_ITEM_TYPE_MAP.put("vnd.android.cursor.dir/albums", createMusicContentSet2);
        MEDIA_STORE_TO_SEARCH_ITEM_TYPE_MAP.put("vnd.android.cursor.item/album", createMusicContentSet2);
        MEDIA_STORE_TO_SEARCH_ITEM_TYPE_MAP.put("vnd.android.cursor.item/audio", createMusicContentSet(5, 8));
        Set<Integer> createMusicContentSet3 = createMusicContentSet(9, 10);
        MEDIA_STORE_TO_SEARCH_ITEM_TYPE_MAP.put("vnd.android.cursor.dir/genre", createMusicContentSet3);
        MEDIA_STORE_TO_SEARCH_ITEM_TYPE_MAP.put("vnd.android.cursor.item/genre", createMusicContentSet3);
        Set<Integer> createMusicContentSet4 = createMusicContentSet(4);
        MEDIA_STORE_TO_SEARCH_ITEM_TYPE_MAP.put("vnd.android.cursor.dir/playlist", createMusicContentSet4);
        MEDIA_STORE_TO_SEARCH_ITEM_TYPE_MAP.put("vnd.android.cursor.item/playlist", createMusicContentSet4);
        MEDIA_STORE_TO_SEARCH_ITEM_TYPE_MAP.put("vnd.android.cursor.item/*", createMusicContentSet4);
    }

    public MediaMatchHelper(final SearchHints searchHints) {
        this(new TrackMatchComparator(searchHints));
    }

    public MediaMatchHelper(final AbstractMatchComparator comparator) {
        this.mQueue = new PriorityQueue<>(20, comparator);
        this.mSearchHints = comparator.getSearchHints();
    }

    public void add(final SearchResult searchResult) {
        if (LOGV) {
            String valueOf = String.valueOf(searchResult);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 17);
            sb.append("Add new result = ");
            sb.append(valueOf);
            Log.d("MediaMatchHelper", sb.toString());
        }
        this.mQueue.add(searchResult);
    }

    public final SearchResult match() {
        return this.mQueue.poll();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean checkIsBestMatch() {
        char c;
        SearchResult peek = this.mQueue.peek();
        if (peek == null) {
            return false;
        }
        if (LOGV) {
            String valueOf = String.valueOf(peek);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("Suggested the best match = ");
            sb.append(valueOf);
            Log.d("MediaMatchHelper", sb.toString());
        }
        if (TextUtils.isEmpty(this.mSearchHints.mFocus)) {
            return compareArtistAlbumSongGenreMetadata(this.mSearchHints, peek);
        }
        if (!isResultTypeCompatibleWithFocus(this.mSearchHints.mFocus, peek.mCursorSearchResult == null ? null : peek.mCursorSearchResult.resultType())) {
            return false;
        }
        String str = this.mSearchHints.mFocus;
        switch (str.hashCode()) {
            case -1398863478:
                if (str.equals("vnd.android.cursor.dir/genre")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -635624365:
                if (str.equals("vnd.android.cursor.dir/artists")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -580759363:
                if (str.equals("vnd.android.cursor.dir/albums")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -451210025:
                if (str.equals("vnd.android.cursor.item/playlist")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 583381099:
                if (str.equals("vnd.android.cursor.dir/playlist")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 892096906:
                if (str.equals("vnd.android.cursor.item/album")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 892366577:
                if (str.equals("vnd.android.cursor.item/audio")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 897440926:
                if (str.equals("vnd.android.cursor.item/genre")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1277597893:
                if (str.equals("vnd.android.cursor.item/*")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 1891266444:
                if (str.equals("vnd.android.cursor.item/artist")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
            case 1:
                return checkForGenreBestMatch(this.mSearchHints, peek);
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return compareArtistAlbumSongGenreMetadata(this.mSearchHints, peek);
            case 7:
            case '\b':
            case '\t':
                return checkPlaylistResultForBestMatch(this.mSearchHints, peek);
            default:
                String valueOf2 = String.valueOf(this.mSearchHints.mFocus);
                Log.w("MediaMatchHelper", valueOf2.length() != 0 ? "Not implemented focus type ".concat(valueOf2) : new String("Not implemented focus type "));
                return false;
        }
    }

    private static boolean checkForGenreBestMatch(SearchHints searchHints, SearchResult result) {
        boolean z;
        if (result.mCursorSearchResult == null || result.mCursorSearchResult.resultType() == null) {
            z = false;
        } else {
            z = 10 == result.mCursorSearchResult.resultType().intValue();
        }
        return z && !TextUtils.isEmpty(searchHints.genre) && searchHints.genre.equals(result.genre) && searchHints.genre.equals(result.mCursorSearchResult.normalizedRadioName());
    }

    /* loaded from: classes2.dex */
    public static class SearchHints extends SearchFields {
        private final String mFocus;
        private final String mTitle;

        public SearchHints(final Bundle extras) {
            super(extras.getString("android.intent.extra.artist"), extras.getString("android.intent.extra.album"), extras.getString(MediaMatchHelper.EXTRA_MEDIA_GENRE));
            this.mFocus = extras.getString("android.intent.extra.focus");
            if (!TextUtils.isEmpty(extras.getString("android.intent.extra.title"))) {
                this.mTitle = this.tagNormalizer.normalize(extras.getString("android.intent.extra.title"));
            } else {
                this.mTitle = this.tagNormalizer.normalize(extras.getString("query"));
            }
            if (MediaMatchHelper.LOGV) {
                String valueOf = String.valueOf(this);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 14);
                sb.append("SearchHints = ");
                sb.append(valueOf);
                Log.d("MediaMatchHelper", sb.toString());
            }
        }

        @Override // com.google.android.music.search.MediaMatchHelper.SearchFields
        public String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("[");
            sb.append("artist : ");
            sb.append(this.artist);
            sb.append("; ");
            sb.append("album : ");
            sb.append(this.album);
            sb.append("; ");
            sb.append("genre : ");
            sb.append(this.genre);
            sb.append("; ");
            sb.append("focus : ");
            sb.append(this.mFocus);
            sb.append("; ");
            sb.append("title : ");
            sb.append(this.mTitle);
            sb.append("]");
            return sb.toString();
        }
    }

    /* loaded from: classes2.dex */
    public static class SearchResult extends SearchFields {
        public final CursorSearchResult mCursorSearchResult;

        public SearchResult(String artist, String album, String genre, int playlistType, CursorSearchResult resultItem) {
            super(artist, album, genre, playlistType);
            this.mCursorSearchResult = resultItem;
        }

        @Override // com.google.android.music.search.MediaMatchHelper.SearchFields
        public String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("[");
            sb.append("artist : ");
            sb.append(this.artist);
            sb.append("; ");
            sb.append("album : ");
            sb.append(this.album);
            sb.append("; ");
            sb.append("genre : ");
            sb.append(this.genre);
            sb.append("; ");
            sb.append("playlistType : ");
            sb.append(this.playlistType);
            sb.append("; ");
            sb.append("voiceResultItem : ");
            sb.append(this.mCursorSearchResult);
            sb.append("]");
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static abstract class SearchFields {
        public final String album;
        public final String artist;
        public final String genre;
        public final int playlistType;
        protected final TagNormalizer tagNormalizer;

        protected SearchFields(String artist, String album, String genre) {
            this(artist, album, genre, -1);
        }

        protected SearchFields(String artist, String album, String genre, int playlistType) {
            TagNormalizer defaultInstance = TagNormalizer.getDefaultInstance();
            this.tagNormalizer = defaultInstance;
            this.artist = defaultInstance.normalize(artist);
            this.album = this.tagNormalizer.normalize(album);
            this.genre = this.tagNormalizer.normalize(genre);
            this.playlistType = playlistType;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("[");
            sb.append("artist : ");
            sb.append(this.artist);
            sb.append("; ");
            sb.append("album : ");
            sb.append(this.album);
            sb.append("; ");
            sb.append("genre : ");
            sb.append(this.genre);
            sb.append("; ");
            sb.append("playlistType : ");
            sb.append(this.playlistType);
            sb.append("]");
            return sb.toString();
        }
    }

    /* loaded from: classes2.dex */
    private static class TrackMatchComparator extends AbstractMatchComparator {
        public TrackMatchComparator(SearchHints searchHints) {
            super(searchHints);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // java.util.Comparator
        public int compare(SearchResult resultA, SearchResult resultB) {
            char c;
            boolean z;
            String normalizedRadioName;
            String str = getSearchHints().mFocus;
            boolean z2 = false;
            if (TextUtils.isEmpty(str)) {
                return deepComparison(getSearchHints(), resultA, resultB);
            }
            Integer resultType = resultA.mCursorSearchResult == null ? null : resultA.mCursorSearchResult.resultType();
            boolean isResultTypeCompatibleWithFocus = MediaMatchHelper.isResultTypeCompatibleWithFocus(str, resultType);
            Integer resultType2 = resultB.mCursorSearchResult != null ? resultB.mCursorSearchResult.resultType() : null;
            boolean isResultTypeCompatibleWithFocus2 = MediaMatchHelper.isResultTypeCompatibleWithFocus(str, resultType2);
            if (!isResultTypeCompatibleWithFocus || isResultTypeCompatibleWithFocus2) {
                if (isResultTypeCompatibleWithFocus || !isResultTypeCompatibleWithFocus2) {
                    switch (str.hashCode()) {
                        case -1398863478:
                            if (str.equals("vnd.android.cursor.dir/genre")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case -635624365:
                            if (str.equals("vnd.android.cursor.dir/artists")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case -580759363:
                            if (str.equals("vnd.android.cursor.dir/albums")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case -451210025:
                            if (str.equals("vnd.android.cursor.item/playlist")) {
                                c = '\b';
                                break;
                            }
                            c = 65535;
                            break;
                        case 583381099:
                            if (str.equals("vnd.android.cursor.dir/playlist")) {
                                c = 7;
                                break;
                            }
                            c = 65535;
                            break;
                        case 892096906:
                            if (str.equals("vnd.android.cursor.item/album")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        case 892366577:
                            if (str.equals("vnd.android.cursor.item/audio")) {
                                c = 6;
                                break;
                            }
                            c = 65535;
                            break;
                        case 897440926:
                            if (str.equals("vnd.android.cursor.item/genre")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1277597893:
                            if (str.equals("vnd.android.cursor.item/*")) {
                                c = '\t';
                                break;
                            }
                            c = 65535;
                            break;
                        case 1891266444:
                            if (str.equals("vnd.android.cursor.item/artist")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    switch (c) {
                        case 0:
                        case 1:
                            if (resultType != null) {
                                z = 10 == resultType.intValue();
                            } else {
                                z = false;
                            }
                            if (resultType2 != null && 10 == resultType2.intValue()) {
                                z2 = true;
                            }
                            if (z != z2) {
                                return z ? -1 : 1;
                            }
                            int compare = compare(getSearchHints().genre, resultA.genre, resultB.genre);
                            if (compare == 0) {
                                if (resultA.mCursorSearchResult == null) {
                                    normalizedRadioName = "";
                                } else {
                                    normalizedRadioName = resultA.mCursorSearchResult.normalizedRadioName();
                                }
                                return compare(getSearchHints().genre, normalizedRadioName, resultB.mCursorSearchResult != null ? resultB.mCursorSearchResult.normalizedTitle() : "");
                            }
                            return compare;
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            return deepComparison(getSearchHints(), resultA, resultB);
                        case 7:
                        case '\b':
                        case '\t':
                            return comparePlaylistResults(getSearchHints(), resultA, resultB);
                        default:
                            String valueOf = String.valueOf(getSearchHints().mFocus);
                            Log.w("MediaMatchHelper", valueOf.length() != 0 ? "Not implemented focus type = ".concat(valueOf) : new String("Not implemented focus type = "));
                            return 0;
                    }
                }
                return 1;
            }
            return -1;
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class AbstractMatchComparator implements Comparator<SearchResult> {
        private final SearchHints mSearchHints;

        public AbstractMatchComparator(SearchHints searchHints) {
            this.mSearchHints = searchHints;
        }

        public final SearchHints getSearchHints() {
            return this.mSearchHints;
        }

        public static int compare(final String original, final String a2, final String b) {
            boolean equals;
            if (TextUtils.isEmpty(original) || (equals = original.equals(a2)) == original.equals(b)) {
                return 0;
            }
            if (equals) {
                return -1;
            }
            return 1;
        }

        public static int deepComparison(final SearchHints hints, final SearchResult resultA, final SearchResult resultB) {
            if (hints == null) {
                return 0;
            }
            int compare = compare(hints.artist, resultA.artist, resultB.artist);
            if (compare != 0) {
                return compare;
            }
            int compare2 = compare(hints.album, resultA.album, resultB.album);
            if (compare2 != 0) {
                return compare2;
            }
            if ("vnd.android.cursor.item/audio".equals(hints.mFocus)) {
                int compare3 = compare(hints.mTitle, resultA.mCursorSearchResult == null ? "" : resultA.mCursorSearchResult.normalizedTitle(), resultB.mCursorSearchResult != null ? resultB.mCursorSearchResult.normalizedTitle() : "");
                if (compare3 != 0) {
                    return compare3;
                }
            }
            return compare(hints.genre, resultA.genre, resultB.genre);
        }

        public static int comparePlaylistResults(final SearchHints hints, final SearchResult resultA, final SearchResult resultB) {
            if (hints == null) {
                return 0;
            }
            if (resultA == null && resultB == null) {
                return 0;
            }
            if (resultA == null) {
                return 1;
            }
            if (resultB != null) {
                int compare = compare(hints.mTitle, resultA.mCursorSearchResult == null ? "" : resultA.mCursorSearchResult.normalizedTitle(), resultB.mCursorSearchResult != null ? resultB.mCursorSearchResult.normalizedTitle() : "");
                if (compare != 0) {
                    return compare;
                }
                boolean z = resultA.playlistType == 0;
                if (z == (resultB.playlistType == 0)) {
                    return 0;
                }
                if (!z) {
                    return 1;
                }
                return -1;
            }
            return -1;
        }
    }

    static boolean compareArtistAlbumSongGenreMetadata(SearchHints hints, SearchResult candidate) {
        if (candidate == null) {
            return false;
        }
        if (!TextUtils.isEmpty(hints.artist) && !hints.artist.equals(candidate.artist)) {
            return false;
        }
        if (!TextUtils.isEmpty(hints.album) && !hints.album.equals(candidate.album)) {
            return false;
        }
        if ("vnd.android.cursor.item/audio".equals(hints.mFocus) && !TextUtils.isEmpty(hints.mTitle) && !hints.mTitle.equals(candidate.mCursorSearchResult.normalizedTitle())) {
            return false;
        }
        if (!TextUtils.isEmpty(hints.genre) && !hints.genre.equals(candidate.genre)) {
            return false;
        }
        return true;
    }

    static boolean checkPlaylistResultForBestMatch(SearchHints hints, SearchResult result) {
        if (result == null) {
            return false;
        }
        return (TextUtils.isEmpty(hints.mTitle) || hints.mTitle.equals(result.mCursorSearchResult == null ? "" : result.mCursorSearchResult.normalizedTitle())) && result.playlistType == 0;
    }

    private static Set<Integer> createMusicContentSet(Integer... musicContentTypes) {
        if (musicContentTypes == null || musicContentTypes.length == 0) {
            return Collections.unmodifiableSet(Collections.emptySet());
        }
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(musicContentTypes)));
    }

    static boolean isResultTypeCompatibleWithFocus(final String focus, Integer resultType) {
        return resultType != null && MEDIA_STORE_TO_SEARCH_ITEM_TYPE_MAP.containsKey(focus) && MEDIA_STORE_TO_SEARCH_ITEM_TYPE_MAP.get(focus).contains(resultType);
    }
}
