package com.google.android.music.ui;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.google.android.music.document.Document;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.ui.cardlib.layout.PlayCardClusterMetadata;
import com.google.android.music.ui.cardlib.model.MoreClusterClickHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public class Cluster {
    private final Activity mActivity;
    private final PlayCardClusterMetadata.CardMetadata mCardType;
    private final String mCollectionId;
    private final ContainerDescriptor mContainerDescriptor;
    private final ArrayList<Document> mContent;
    private final Document.Type mDocType;
    private final boolean mIsEmulateRadio;
    private final boolean mIsVideoMutant;
    private final View.OnClickListener mItemClickListener;
    private final String mMoreTitle;
    private final PlayMusicLogClient.PlaylogMusicClientExtension.Section mNavBarSection;
    private final int mNbColumns;
    private final int mNbRows;
    private final String mTitle;

    public Cluster(Activity activity, PlayCardClusterMetadata.CardMetadata cardType, String title, String moreTitle, ArrayList<Document> content, Document.Type docType, int nbColumns, int nbRows, View.OnClickListener itemClickListener, ContainerDescriptor containerDescriptor, PlayMusicLogClient.PlaylogMusicClientExtension.Section navBarSection, String collectionId) {
        this(activity, cardType, title, moreTitle, content, docType, nbColumns, nbRows, itemClickListener, false, containerDescriptor, false, navBarSection, collectionId);
    }

    public Cluster(Activity activity, PlayCardClusterMetadata.CardMetadata cardType, String title, String moreTitle, ArrayList<Document> content, Document.Type docType, int nbColumns, int nbRows, View.OnClickListener itemClickListener, boolean isEmulateRadio, ContainerDescriptor containerDescriptor, boolean isVideoMutant, PlayMusicLogClient.PlaylogMusicClientExtension.Section navBarSection, String collectionId) {
        this.mActivity = activity;
        this.mCardType = cardType;
        this.mTitle = title;
        this.mMoreTitle = moreTitle;
        this.mContent = content;
        this.mDocType = docType;
        this.mNbColumns = nbColumns;
        this.mNbRows = nbRows;
        this.mItemClickListener = itemClickListener;
        this.mIsEmulateRadio = isEmulateRadio;
        this.mContainerDescriptor = containerDescriptor;
        this.mIsVideoMutant = isVideoMutant;
        this.mNavBarSection = navBarSection;
        this.mCollectionId = collectionId;
    }

    public PlayCardClusterMetadata.CardMetadata getCardType() {
        return this.mCardType;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public List<Document> getVisibleContent() {
        return Collections.unmodifiableList(this.mContent).subList(0, Math.min(this.mContent.size(), this.mNbColumns * this.mNbRows));
    }

    public List<Document> getFullContent() {
        return Collections.unmodifiableList(this.mContent);
    }

    public View.OnClickListener getItemOnClickListener() {
        return this.mItemClickListener;
    }

    public MoreClusterClickHandler getMoreOnClickListener() {
        return new MoreClusterClickHandler(this.mActivity, !TextUtils.isEmpty(this.mMoreTitle) ? this.mMoreTitle : this.mTitle, this.mContent, this.mDocType, this.mIsEmulateRadio, this.mItemClickListener != null, this.mContainerDescriptor, this.mIsVideoMutant, this.mNavBarSection, this.mCollectionId);
    }

    public int getNbColumns() {
        return this.mNbColumns;
    }
}
