package com.google.android.music.cloudclient;

import android.content.Context;
import com.google.android.music.cloudclient.adaptivehome.GetHomeRequestFactory;
import com.google.android.music.cloudclient.adaptivehome.GetMessagesRequestFactory;
import com.google.android.music.cloudclient.adaptivehome.GetPageRequestFactory;
import com.google.android.music.cloudclient.adaptivehome.dismissals.SubmitDismissalRequestFactory;
import com.google.android.music.preferences.MusicPreferences;

/* loaded from: classes.dex */
public interface MusicCloudFactory {
    MusicCloud newInstance(Context context, MusicPreferences preferences, GetHomeRequestFactory getHomeRequestFactory, GetMessagesRequestFactory getMessagesRequestFactory, GetPageRequestFactory getPageRequestFactory, SubmitDismissalRequestFactory submitDismissalRequestFactory);
}
