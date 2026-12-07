package com.google.android.music.innerjam;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.document.Document;
import com.google.android.music.document.DocumentFactory;
import com.google.android.music.innerjam.models.InnerjamDocument;
import com.google.android.music.innerjam.models.InnerjamDocumentModuleHeader;
import com.google.android.music.store.ExplicitType;
import com.google.android.music.store.ProjectionUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DebugUtils;
import com.google.common.base.Preconditions;
import com.google.internal.play.music.ads.v1.AdInfoV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.ImageReferenceV1Proto;
import com.google.protobuf.InvalidProtocolBufferException;

/* loaded from: classes2.dex */
public class InnerjamDocumentBuilder {
    private static final boolean DEBUG = DebugUtils.isLoggable(DebugUtils.MusicTag.INNERJAM);
    public static String[] PROJECTION = {"innerjam_title", "innerjam_title_color", "innerjam_subtitle", "innerjam_subtitle_color", "innerjam_description", "innerjam_description_color", "innerjam_number", "innerjam_number_color", "innerjam_number_background_color", "innerjam_imageUrl", "innerjam_image_aspect_ratio", "innerjam_image_representative_color", "innerjam_image_source", "innerjam_a11y_text", "innerjam_log_token", "innerjam_dismissal_key", "innerjam_track_locker_id", "Nid", "episode_id", "series_metajam_id", "StoreAlbumId", "playlist_share_token", "radio_seed_source_id", "radio_seed_source_type", "album_id", "radio_art_composite_square", "radio_art_composite_wide", "playlist_id", "playlist_type", "radio_id", "radio_source_id", "podlist_metajam_id", "innerjam_recent_reason", "innerjam_page_token", "innerjam_page_pos", "innerjam_pos_in_page", "innerjam_module_header_token", "innerjam_module_header_title", "innerjam_module_header_title_color", "innerjam_module_header_subtitle", "innerjam_module_header_subtitle_color", "innerjam_module_header_a11y_text", "innerjam_module_header_image_url", "innerjam_module_header_scrim_color", "innerjam_module_header_log_token", "innerjam_explicitness_icon_type", "innerjam_module_title_underline_color", "innerjam_ad_info", "radio_content_category", "browsable_card"};

    public static InnerjamDocument getDocument(Context context, ColumnIndexableCursor cursor) {
        Document makeAlbumDocument;
        InnerjamDocumentModuleHeader innerjamDocumentModuleHeader;
        String string;
        String str;
        String str2;
        Preconditions.checkNotNull(cursor);
        if (cursor.isNull("album_id") && cursor.isNull("StoreAlbumId")) {
            if (cursor.isNull("playlist_id")) {
                if (!cursor.isNull("radio_id")) {
                    if (cursor.getInt("radio_seed_source_type", -1) == 7) {
                        long j = cursor.getLong("radio_id");
                        makeAlbumDocument = DocumentFactory.makeArtistDocument(j, cursor.getString("radio_seed_source_id", (String) null), cursor.getString("innerjam_title", (String) null), cursor.getString("innerjam_imageUrl", (String) null), ProjectionUtils.isFauxNautilusId(j));
                    } else {
                        boolean isFauxNautilusId = ProjectionUtils.isFauxNautilusId(cursor.getLong("radio_id"));
                        String string2 = cursor.getString("innerjam_image_source", (String) null);
                        if (!cursor.isNull("radio_art_composite_square")) {
                            String string3 = cursor.getString("radio_art_composite_square");
                            string = cursor.getString("innerjam_imageUrl", (String) null);
                            str = string3;
                        } else if (ImageReferenceV1Proto.ImageSource.ARTPOP.name().equals(string2)) {
                            str = cursor.getString("innerjam_imageUrl", (String) null);
                            string = null;
                        } else {
                            string = cursor.getString("innerjam_imageUrl", (String) null);
                            str = null;
                        }
                        if (!cursor.isNull("radio_art_composite_wide")) {
                            str2 = cursor.getString("radio_art_composite_wide");
                        } else {
                            str2 = null;
                        }
                        Document makeRadioStationDocument = DocumentFactory.makeRadioStationDocument(context, cursor.getLong("radio_id", -1L), cursor.getString("radio_source_id", (String) null), cursor.getString("radio_seed_source_id", (String) null), cursor.getInt("radio_seed_source_type", -1), cursor.getString("innerjam_title", (String) null), null, string, str, str2, isFauxNautilusId, false);
                        makeRadioStationDocument.setDontModifyRadioDisplayTitle(true);
                        makeAlbumDocument = makeRadioStationDocument;
                    }
                } else {
                    int i = 0;
                    if (cursor.isNull("innerjam_track_locker_id")) {
                        if (cursor.isNull("Nid")) {
                            if (cursor.isNull("episode_id")) {
                                if (cursor.isNull("series_metajam_id")) {
                                    if (cursor.isNull("podlist_metajam_id")) {
                                        if (!cursor.isNull("browsable_card")) {
                                            String valueOf = String.valueOf(cursor.getString("browsable_card", (String) null));
                                            Log.d("InnerjamDocumentBuilder", valueOf.length() != 0 ? "Client populated module found: ".concat(valueOf) : new String("Client populated module found: "));
                                            Document document = new Document();
                                            document.setType(Document.Type.MBS_BROWSABLE_CARD);
                                            document.setTitle(cursor.getString("innerjam_title", (String) null));
                                            document.setArtUrl(cursor.getString("innerjam_imageUrl", (String) null));
                                            makeAlbumDocument = document;
                                        } else {
                                            Log.wtf("InnerjamDocumentBuilder", "Unknown document type from cursor");
                                            if (DEBUG) {
                                                Log.d("InnerjamDocumentBuilder", "Cursor dump: ");
                                                StringBuilder sb = new StringBuilder();
                                                while (true) {
                                                    String[] strArr = PROJECTION;
                                                    if (i >= strArr.length) {
                                                        break;
                                                    }
                                                    String str3 = strArr[i];
                                                    String string4 = cursor.getString(i);
                                                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 5 + String.valueOf(string4).length());
                                                    sb2.append("(");
                                                    sb2.append(str3);
                                                    sb2.append(":");
                                                    sb2.append(string4);
                                                    sb2.append("), ");
                                                    sb.append(sb2.toString());
                                                    i++;
                                                }
                                                Log.d("InnerjamDocumentBuilder", sb.toString());
                                            }
                                            return null;
                                        }
                                    } else {
                                        makeAlbumDocument = DocumentFactory.makePodcastPodlistDocument(cursor.getString("podlist_metajam_id", (String) null), cursor.getString("innerjam_title", (String) null), cursor.getString("innerjam_imageUrl", (String) null), null);
                                    }
                                } else {
                                    makeAlbumDocument = DocumentFactory.makePodcastSeriesDocument(cursor.getString("series_metajam_id", (String) null), cursor.getString("innerjam_title", (String) null), cursor.getString("innerjam_imageUrl", (String) null));
                                }
                            } else {
                                makeAlbumDocument = DocumentFactory.makeSinglePodcastEpisodeDocument(cursor.getString("episode_id", (String) null), null, cursor.getString("innerjam_title", (String) null), cursor.getString("innerjam_imageUrl", (String) null));
                            }
                        } else {
                            makeAlbumDocument = DocumentFactory.makeSubscriptionTrackDocument(cursor.getString("Nid", (String) null), cursor.getString("innerjam_title", (String) null), cursor.getString("innerjam_imageUrl", (String) null));
                        }
                    } else {
                        Document document2 = new Document();
                        document2.setIsNautilus(false);
                        document2.setTitle(cursor.getString("innerjam_title", (String) null));
                        document2.setArtUrl(cursor.getString("innerjam_imageUrl", (String) null));
                        document2.setType(Document.Type.TRACK);
                        makeAlbumDocument = document2;
                    }
                }
            } else {
                makeAlbumDocument = DocumentFactory.makePlaylistDocument(cursor.getLong("playlist_id", -1L), cursor.getString("innerjam_title", (String) null), cursor.getInt("playlist_type", -1), cursor.getString("playlist_share_token", (String) null), cursor.getString("innerjam_imageUrl", (String) null));
            }
        } else {
            long j2 = cursor.getLong("album_id", ProjectionUtils.generateFakeNumericIdForServerContent());
            makeAlbumDocument = DocumentFactory.makeAlbumDocument(j2, cursor.getString("StoreAlbumId", (String) null), cursor.getString("innerjam_title", (String) null), null, null, cursor.getString("innerjam_imageUrl", (String) null), ProjectionUtils.isFauxNautilusId(j2), false, -1L);
        }
        makeAlbumDocument.setDescription(cursor.getString("innerjam_description"));
        if (!TextUtils.isEmpty(cursor.getString("innerjam_subtitle"))) {
            makeAlbumDocument.setSubTitle(cursor.getString("innerjam_subtitle"));
        }
        if (!cursor.isNull("innerjam_recent_reason")) {
            makeAlbumDocument.setMainstageReason(cursor.getInt("innerjam_recent_reason"));
            makeAlbumDocument.setCanDismiss(true);
        }
        makeAlbumDocument.setNavBarSection(PlayMusicLogClient.PlaylogMusicClientExtension.Section.THRILLER);
        makeAlbumDocument.setCollectionId(cursor.getString("innerjam_page_token", (String) null));
        makeAlbumDocument.setCollectionPos(cursor.getInt("innerjam_page_pos"));
        makeAlbumDocument.setPosition(cursor.getInt("innerjam_pos_in_page"));
        makeAlbumDocument.setShowDescription(true);
        makeAlbumDocument.setExplicitType(ExplicitType.fromInnerjam(cursor.getInt("innerjam_explicitness_icon_type")));
        if (cursor.isNull("innerjam_ad_info")) {
            if (!cursor.isNull("radio_content_category")) {
                makeAlbumDocument.setRadioContentCategory(cursor.getString("radio_content_category"));
            }
        } else {
            try {
                AdInfoV1Proto.AdInfo parseFrom = AdInfoV1Proto.AdInfo.parseFrom(cursor.getBlob("innerjam_ad_info"));
                if (parseFrom.containsAdParams("sitid")) {
                    makeAlbumDocument.setSituationId(parseFrom.getAdParamsOrDefault("sitid", null));
                }
                if (parseFrom.containsAdParams("kw")) {
                    makeAlbumDocument.setRadioContentCategory(parseFrom.getAdParamsOrDefault("kw", null));
                }
            } catch (InvalidProtocolBufferException e) {
                Log.w("InnerjamDocumentBuilder", "Problem parsing ad info", e);
            }
        }
        if (cursor.isNull("innerjam_module_header_title")) {
            innerjamDocumentModuleHeader = null;
        } else {
            innerjamDocumentModuleHeader = InnerjamDocumentModuleHeader.newBuilder().setToken(cursor.getString("innerjam_module_header_token", (String) null)).setTitle(cursor.getString("innerjam_module_header_title", (String) null)).setTitleColor(cursor.getInt("innerjam_module_header_title_color", Integer.MAX_VALUE)).setSubtitle(cursor.getString("innerjam_module_header_subtitle", (String) null)).setSubtitleColor(cursor.getInt("innerjam_module_header_subtitle_color", Integer.MAX_VALUE)).setA11yText(cursor.getString("innerjam_module_header_a11y_text", (String) null)).setImageUrl(cursor.getString("innerjam_module_header_image_url", (String) null)).setScrimColor(cursor.getInt("innerjam_module_header_scrim_color", Integer.MAX_VALUE)).setLogToken(cursor.getString("innerjam_module_header_log_token", (String) null)).build();
        }
        return InnerjamDocument.newBuilder().setDocument(makeAlbumDocument).setTitleColor(cursor.getInt("innerjam_title_color", Integer.MAX_VALUE)).setTitleUnderlineColor(cursor.getInt("innerjam_module_title_underline_color", Integer.MAX_VALUE)).setSubtitleColor(cursor.getInt("innerjam_subtitle_color", Integer.MAX_VALUE)).setDescriptionColor(cursor.getInt("innerjam_description_color", Integer.MAX_VALUE)).setNumber(cursor.getString("innerjam_number")).setNumberColor(cursor.getInt("innerjam_number_color", Integer.MAX_VALUE)).setNumberBackgroundColor(cursor.getInt("innerjam_number_background_color", Integer.MAX_VALUE)).setImageAspectRatio(cursor.getFloat("innerjam_image_aspect_ratio", -1.0f)).setImageRepresentativeColor(cursor.getInt("innerjam_image_representative_color", Integer.MAX_VALUE)).setA11yText(cursor.getString("innerjam_a11y_text", (String) null)).setLogToken(cursor.getString("innerjam_log_token", (String) null)).setDismissalKey(cursor.getString("innerjam_dismissal_key", (String) null)).setTrackLockerId(cursor.getString("innerjam_track_locker_id", (String) null)).setModuleHeader(innerjamDocumentModuleHeader).build();
    }
}
