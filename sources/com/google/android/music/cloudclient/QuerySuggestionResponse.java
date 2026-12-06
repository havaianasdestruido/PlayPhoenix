package com.google.android.music.cloudclient;

import com.google.android.music.cloudclient.SearchClientResponseJson;
import com.google.android.music.log.Log;
import com.google.android.music.store.NautilusContentProviderHelper;
import com.google.android.music.store.TagNormalizer;
import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class QuerySuggestionResponse extends GenericJson {
    @Key("suggested_queries")
    public List<QuerySuggestionResponseEntry> suggestions = new ArrayList();

    /* loaded from: classes.dex */
    public static class QuerySuggestionResponseEntry {
        @Key("suggestionCategory")
        public int category;
        @Key("entity")
        public SearchClientResponseJson.SearchClientResponseEntry entity;
        @Key("suggestion_string")
        public String suggestion;
        @Key("type")
        public int type;

        public String getSuggestion() {
            if (this.category != 2) {
                return this.suggestion;
            }
            int i = this.entity.type;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 6) {
                            if (i != 7) {
                                if (i == 9) {
                                    return this.entity.podcastSeries.mTitle;
                                }
                                int i2 = this.entity.type;
                                StringBuilder sb = new StringBuilder(37);
                                sb.append("Unsupported entity type : ");
                                sb.append(i2);
                                Log.e("QuerySuggestionResponse", sb.toString());
                                return null;
                            }
                            return this.entity.situation.mTitle;
                        }
                        return this.entity.station.mName;
                    }
                    return this.entity.album.mName;
                }
                return this.entity.artist.mName;
            }
            return this.entity.track.mTitle;
        }

        public String getSubtitle() {
            if (this.category != 2) {
                return null;
            }
            return this.entity.subtitle;
        }

        public String getArtUrl() {
            if (this.category != 2) {
                return null;
            }
            int i = this.entity.type;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 6) {
                            if (i != 7) {
                                if (i == 9) {
                                    return getFirstImageUrl(this.entity.podcastSeries.mArt);
                                }
                                int i2 = this.entity.type;
                                StringBuilder sb = new StringBuilder(37);
                                sb.append("Unsupported entity type : ");
                                sb.append(i2);
                                Log.e("QuerySuggestionResponse", sb.toString());
                                return null;
                            }
                            return this.entity.situation.mImageUrl;
                        }
                        return getFirstImageUrl(this.entity.station.mArtComposites);
                    }
                    return this.entity.album.mAlbumArtRef;
                }
                return this.entity.artist.mArtistArtRef;
            }
            return getFirstImageUrl(this.entity.track.mAlbumArtRef);
        }

        private String getFirstImageUrl(List<ImageRefJson> images) {
            if (images != null && !images.isEmpty()) {
                return images.get(0).mUrl;
            }
            return null;
        }

        public String getMetajamId() {
            if (this.category != 2) {
                return null;
            }
            int i = this.entity.type;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 6) {
                            if (i != 7) {
                                if (i == 9) {
                                    return this.entity.podcastSeries.mSeriesId;
                                }
                                int i2 = this.entity.type;
                                StringBuilder sb = new StringBuilder(37);
                                sb.append("Unsupported entity type : ");
                                sb.append(i2);
                                Log.e("QuerySuggestionResponse", sb.toString());
                                return null;
                            }
                            return this.entity.situation.mId;
                        }
                        return this.entity.station.getRemoteId();
                    }
                    return this.entity.album.mAlbumId;
                }
                return this.entity.artist.mArtistId;
            }
            return this.entity.track.getEffectiveRemoteId();
        }

        public long getLocalId() {
            if (this.category != 2) {
                return -1L;
            }
            int i = this.entity.type;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return -1L;
                    }
                    return NautilusContentProviderHelper.generateLocalId(TagNormalizer.getDefaultInstance(), this.entity.album);
                }
                return NautilusContentProviderHelper.generateLocalId(TagNormalizer.getDefaultInstance(), this.entity.artist);
            }
            return NautilusContentProviderHelper.generateLocalId(TagNormalizer.getDefaultInstance(), this.entity.track);
        }

        public int getSearchType() {
            if (this.category != 2) {
                return 0;
            }
            return this.entity.type;
        }

        public boolean isPlayable() {
            return this.category == 2 && this.entity.playable;
        }
    }
}
