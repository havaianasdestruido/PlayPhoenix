package com.google.android.music.ui.cardlib.model;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.app.Activity;
import android.view.View;
import com.google.android.music.document.Document;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.ui.DocumentListActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class MoreClusterClickHandler implements View.OnClickListener {
    private final Activity mActivity;
    private final String mCollectionId;
    private final ContainerDescriptor mContainerDescriptor;
    private final ArrayList<Document> mDocList;
    private final boolean mIsEmulateRadio;
    private final boolean mIsVideoMutant;
    private final PlayMusicLogClient.PlaylogMusicClientExtension.Section mNavBarSection;
    private final boolean mPlayAll;
    private final String mTitle;
    private final Document.Type mType;

    public MoreClusterClickHandler(Activity activity, String title, ArrayList<Document> docList, Document.Type type, boolean isEmulateRadio, boolean playAll, ContainerDescriptor containerDescriptor, boolean isVideoMutant, PlayMusicLogClient.PlaylogMusicClientExtension.Section navBarSection, String collectionId) {
        this.mActivity = activity;
        this.mTitle = title;
        this.mDocList = docList;
        this.mType = type;
        this.mIsEmulateRadio = isEmulateRadio;
        this.mPlayAll = playAll;
        this.mContainerDescriptor = containerDescriptor;
        this.mIsVideoMutant = isVideoMutant;
        this.mNavBarSection = navBarSection;
        this.mCollectionId = collectionId;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        ArrayList<Document> arrayList = this.mDocList;
        if (arrayList != null && !arrayList.isEmpty()) {
            this.mActivity.startActivity(DocumentListActivity.buildStartIntent(this.mActivity, this.mTitle, this.mDocList, this.mType, this.mIsEmulateRadio, this.mPlayAll, this.mContainerDescriptor, this.mIsVideoMutant, this.mNavBarSection, this.mCollectionId, true));
        }
    }
}
