package com.google.android.music.ui.mylibrary;

import android.content.Context;
import com.google.android.music.R;
import com.google.android.music.log.Log;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.ui.FragmentTabInfo;
import com.google.android.music.ui.explore.DynamicTabbedFragment;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class MyLibraryFragment extends DynamicTabbedFragment {
    @Override // com.google.android.music.ui.explore.DynamicTabbedFragment, com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        getPreferences().setLastVisitedPosInMyLibrary(getCurrentTabIndex());
        super.onStop();
    }

    @Override // com.google.android.music.ui.explore.DynamicTabbedFragment
    protected boolean usePhllBackground() {
        return false;
    }

    @Override // com.google.android.music.ui.explore.DynamicTabbedFragment
    protected void setupFragments() {
        final Context applicationContext = getBaseActivity().getApplicationContext();
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.mylibrary.MyLibraryFragment.1
            private volatile boolean mHasAudio = false;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                this.mHasAudio = AudioContract.hasAudio(applicationContext);
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                String string;
                boolean z = this.mHasAudio;
                StringBuilder sb = new StringBuilder(29);
                sb.append("Task complete. HasAudio=");
                sb.append(z);
                Log.v("MyLibraryFragment", sb.toString());
                if (!MusicUtils.isContextValid(MyLibraryFragment.this.getActivity())) {
                    Log.v("MyLibraryFragment", "Context not valid, dropping result.");
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(new FragmentTabInfo(MyLibraryFragment.this.getString(R.string.playlists_title), PlaylistRecyclerFragment.class, false));
                if (MyLibraryFragment.this.getPreferences().hasStreamingAccount() && MyLibraryFragment.this.getPreferences().isMusicServiceUser()) {
                    if (MyLibraryFragment.this.getPreferences().displayRadioAsInstantMix()) {
                        string = MyLibraryFragment.this.getString(R.string.instant_mixes_title);
                    } else {
                        string = MyLibraryFragment.this.getString(R.string.stations_title);
                    }
                    arrayList.add(new FragmentTabInfo(string, MyRadioFragment.class, false));
                }
                arrayList.add(new FragmentTabInfo(MyLibraryFragment.this.getString(R.string.artists_title), ArtistsGridViewFragment.class, false));
                arrayList.add(new FragmentTabInfo(MyLibraryFragment.this.getString(R.string.albums_title), AlbumsGridViewFragment.class, false));
                arrayList.add(new FragmentTabInfo(MyLibraryFragment.this.getString(R.string.tracks_title), AllTracksFragment.class, false));
                arrayList.add(new FragmentTabInfo(MyLibraryFragment.this.getString(R.string.genres_title), GenreAlbumGridViewFragment.class, false));
                MyLibraryFragment myLibraryFragment = MyLibraryFragment.this;
                myLibraryFragment.initializeTabs(arrayList, myLibraryFragment.getPreferences().getLastVisitedPositionInMyLibrary());
            }
        });
    }
}
