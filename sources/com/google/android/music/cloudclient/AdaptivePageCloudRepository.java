package com.google.android.music.cloudclient;

import android.text.TextUtils;
import com.google.android.music.cache.ProtoLiteVersionedCacheRepository;
import com.google.android.music.cache.VersionedCache;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.PageProtoUtils;
import com.google.common.hash.Hashing;
import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import com.google.internal.play.music.innerjam.v1.metadata.MetadataV1Proto;
import com.google.internal.play.music.innerjam.v1.pages.PagesV1Proto;
import com.google.internal.play.music.innerjam.v1.resources.ResourceIdV1Proto;
import java.io.IOException;

/* loaded from: classes.dex */
public class AdaptivePageCloudRepository {
    private final ProtoLiteVersionedCacheRepository<PageRequest, PagesV1Proto.Page> mProtoLiteVersionedCacheRepository;

    public AdaptivePageCloudRepository(VersionedCache versionedCache, MusicCloud musicCloud, Clock clock) {
        this.mProtoLiteVersionedCacheRepository = new ProtoLiteVersionedCacheRepository<>(new PageDataSource(musicCloud), versionedCache, clock);
    }

    public VersionedResponse<PagesV1Proto.Page> getPage(ClientContextV1Proto.ClientType clientType, ResourceIdV1Proto.ResourceId resourceId, boolean allowStale) throws IOException {
        return this.mProtoLiteVersionedCacheRepository.get(PageRequest.create(clientType, resourceId), allowStale);
    }

    public VersionedResponse<PagesV1Proto.Page> getPageByVersion(ClientContextV1Proto.ClientType clientType, ResourceIdV1Proto.ResourceId resourceId, String version) {
        return this.mProtoLiteVersionedCacheRepository.getByVersion(PageRequest.create(clientType, resourceId), version);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static abstract class PageRequest {
        public abstract ClientContextV1Proto.ClientType clientType();

        public abstract ResourceIdV1Proto.ResourceId resourceId();

        public static PageRequest create(ClientContextV1Proto.ClientType clientType, ResourceIdV1Proto.ResourceId resourceId) {
            return new AutoValue_AdaptivePageCloudRepository_PageRequest(clientType, resourceId);
        }
    }

    /* loaded from: classes.dex */
    private static final class PageDataSource implements ProtoLiteVersionedCacheRepository.DataSource<PageRequest, PagesV1Proto.Page> {
        private final MusicCloud mMusicCloud;

        public PageDataSource(MusicCloud musicCloud) {
            this.mMusicCloud = musicCloud;
        }

        @Override // com.google.android.music.cache.ProtoLiteVersionedCacheRepository.DataSource
        public PagesV1Proto.Page load(PageRequest params, PagesV1Proto.Page cacheResponse) throws IOException {
            String str;
            if (cacheResponse != null && !TextUtils.isEmpty(cacheResponse.getMetadata().getEtag())) {
                str = cacheResponse.getMetadata().getEtag();
            } else {
                str = null;
            }
            try {
                return this.mMusicCloud.getAdaptivePage(params.clientType(), params.resourceId(), str);
            } catch (InterruptedException e) {
                throw new IOException(e);
            }
        }

        @Override // com.google.android.music.cache.ProtoLiteVersionedCacheRepository.DataSource
        public PagesV1Proto.Page merge(PagesV1Proto.Page newResponse, PagesV1Proto.Page oldResponse) {
            MetadataV1Proto.PageMetadata metadata = newResponse.getMetadata();
            MetadataV1Proto.PageMetadata.Builder builder = oldResponse.getMetadata().toBuilder();
            if (metadata.hasExpirationPolicy()) {
                builder.setExpirationPolicy(metadata.getExpirationPolicy());
            }
            if (!TextUtils.isEmpty(metadata.getDistilledContextToken())) {
                builder.setDistilledContextToken(metadata.getDistilledContextToken());
            }
            if (!TextUtils.isEmpty(metadata.getEtag())) {
                builder.setEtag(metadata.getEtag());
            }
            return oldResponse.toBuilder().setMetadata(builder).build();
        }

        @Override // com.google.android.music.cache.ProtoLiteVersionedCacheRepository.DataSource
        public long getExpirationTimeInMilliseconds(PagesV1Proto.Page response) {
            return PageProtoUtils.getExpirationMillisec(response, 0L);
        }

        @Override // com.google.android.music.cache.ProtoLiteVersionedCacheRepository.DataSource
        public boolean canReplaceExistingCachedResponse(PagesV1Proto.Page newResponse, PagesV1Proto.Page oldResponse) {
            return PageProtoUtils.contentIsNotModified(newResponse);
        }

        @Override // com.google.android.music.cache.ProtoLiteVersionedCacheRepository.DataSource
        public String makeCacheKey(PageRequest params) {
            return String.format("%s-%s-%s", "page", Integer.valueOf(params.clientType().getNumber()), Hashing.sha1().hashBytes(params.resourceId().toByteArray()).toString().substring(0, 5));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.android.music.cache.ProtoLiteVersionedCacheRepository.DataSource
        public PagesV1Proto.Page getDefaultInstance() {
            return PagesV1Proto.Page.getDefaultInstance();
        }
    }
}
