package com.google.android.music.store;

/* loaded from: classes2.dex */
public class PlayList extends Syncable {
    private String mArtworkLocation;
    private String mDescription;
    private String mEditorArtworkUrl;
    private long mId;
    private long mMediaStoreId;
    private String mName;
    private String mOwnerName;
    private String mOwnerProfilePhotoUrl;
    private String mShareToken;
    private int mType = 0;

    @Override // com.google.android.music.store.Syncable
    public void reset() {
        super.reset();
        this.mId = 0L;
        this.mMediaStoreId = 0L;
        this.mName = null;
        this.mType = 0;
        this.mArtworkLocation = null;
        this.mShareToken = null;
        this.mOwnerName = null;
        this.mDescription = null;
        this.mOwnerProfilePhotoUrl = null;
    }

    public void setId(long id) {
        this.mId = id;
    }

    public long getId() {
        return this.mId;
    }

    public String getName() {
        return this.mName;
    }

    public void setName(String name) {
        this.mName = name;
    }

    public int getType() {
        return this.mType;
    }

    public void setType(int type) {
        this.mType = type;
    }

    public String getArtworkLocation() {
        return this.mArtworkLocation;
    }

    public void setArtworkLocation(String artworkLocation) {
        this.mArtworkLocation = artworkLocation;
    }

    public long getMediaStoreId() {
        return this.mMediaStoreId;
    }

    public void setMediaStoreId(long mediaStoreId) {
        this.mMediaStoreId = mediaStoreId;
    }

    public String getShareToken() {
        return this.mShareToken;
    }

    public void setShareToken(String shareToken) {
        this.mShareToken = shareToken;
    }

    public String getOwnerName() {
        return this.mOwnerName;
    }

    public void setOwnerName(String ownerName) {
        this.mOwnerName = ownerName;
    }

    public String getDescription() {
        return this.mDescription;
    }

    public void setDescription(String description) {
        this.mDescription = description;
    }

    public String getOwnerProfilePhotoUrl() {
        return this.mOwnerProfilePhotoUrl;
    }

    public void setOwnerProfilePhotoUrl(String ownerProfilePhotoUrl) {
        this.mOwnerProfilePhotoUrl = ownerProfilePhotoUrl;
    }

    public void setEditorArtworkUrl(String editorArtworkUrl) {
        this.mEditorArtworkUrl = editorArtworkUrl;
    }
}
