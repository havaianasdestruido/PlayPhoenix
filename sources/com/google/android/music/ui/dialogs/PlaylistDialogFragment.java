package com.google.android.music.ui.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.LoaderManager;
import android.support.v4.content.CursorLoader;
import android.support.v4.content.Loader;
import android.support.v7.app.AlertDialog;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.store.MusicContent;
import com.google.android.music.ui.MultiAdaptersListAdapter;
import com.google.android.music.ui.PlaylistClustersHelper;
import com.google.android.music.ui.utils.FragmentUtils;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public class PlaylistDialogFragment extends DialogFragment implements LoaderManager.LoaderCallbacks<Cursor> {
    private MultiAdaptersListAdapter mAdapter;
    private boolean mExcludeFollowedPlaylists;
    private long mExcludedPlaylistId;
    private ListView mListView;
    private NewPlaylistClickListener mNewPlaylistListener;
    private AdapterView.OnItemClickListener mOnItemClickListener;
    private String mTitle;
    private static final int[] SECTION_TITLES = {R.string.recent_caps, R.string.all_caps};
    private static final int ITEM_LAYOUT_ID = R.layout.add_to_playlist_item;

    /* loaded from: classes2.dex */
    protected interface NewPlaylistClickListener {
        void onNewPlaylistClicked();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initFromArgs(Bundle args) {
        Preconditions.checkNotNull(args, "arguments must not be null");
        this.mExcludedPlaylistId = args.getLong("excludePlaylist", -1L);
        int i = args.getInt("dialogTitle", -1);
        Preconditions.checkArgument(i != -1, "title must be provided");
        this.mTitle = getString(i);
        Preconditions.checkArgument(args.containsKey("excludeFollowed"), "exclude followed must be provided");
        this.mExcludeFollowedPlaylists = args.getBoolean("excludeFollowed");
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initFromArgs(getArguments());
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Preconditions.checkState(!TextUtils.isEmpty(this.mTitle), "mTitle must be defined by onCreateDialog");
        View inflate = LayoutInflater.from(getActivity()).inflate(R.layout.add_to_playlist_fragment, (ViewGroup) null);
        ListView listView = (ListView) inflate.findViewById(16908298);
        this.mListView = listView;
        listView.setOnItemClickListener(this.mOnItemClickListener);
        this.mAdapter = new MultiAdaptersListAdapter(2);
        for (int i = 0; i < 2; i++) {
            this.mAdapter.addSection(null);
        }
        startLoading();
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        Resources resources = getResources();
        builder.setTitle(this.mTitle);
        if (this.mNewPlaylistListener != null) {
            builder.setPositiveButton(resources.getText(R.string.new_empty_playlist), new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.dialogs.PlaylistDialogFragment.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    Preconditions.checkNotNull(PlaylistDialogFragment.this.mNewPlaylistListener);
                    PlaylistDialogFragment.this.mNewPlaylistListener.onNewPlaylistClicked();
                }
            });
        }
        builder.setNegativeButton(resources.getText(17039360), PlaylistDialogFragment$$Lambda$0.$instance);
        builder.setView(inflate);
        return builder.create();
    }

    @Override // android.support.v4.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        FragmentUtils.sendResult(this, 0, null);
        super.onCancel(dialogInterface);
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public Loader<Cursor> onCreateLoader(int id, Bundle args) {
        Uri recentPlaylistUri;
        if (id == 0) {
            recentPlaylistUri = MusicContent.Playlists.getRecentPlaylistUri(5, this.mExcludeFollowedPlaylists);
        } else if (id == 1) {
            recentPlaylistUri = MusicContent.Playlists.getPlaylistsUri(this.mExcludeFollowedPlaylists);
        } else {
            StringBuilder sb = new StringBuilder(32);
            sb.append("Unexpected loader id=");
            sb.append(id);
            throw new IllegalStateException(sb.toString());
        }
        return new CursorLoader(getActivity(), recentPlaylistUri, PlaylistClustersHelper.CURSOR_COLUMNS, null, null, null);
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader<Cursor> loader, Cursor data) {
        if (data == null || data.isClosed()) {
            return;
        }
        data.moveToPosition(-1);
        int id = loader.getId();
        int count = data.getCount();
        ArrayList arrayList = new ArrayList(count);
        if (id == 0) {
            count = 4;
        }
        int i = 0;
        while (data.moveToNext() && i < count) {
            long j = data.getLong(0);
            if (j != this.mExcludedPlaylistId) {
                arrayList.add(new PlayListInfo(j, data.getString(1)));
                i++;
            }
        }
        this.mAdapter.setSection(id, new HeaderListAdapter(getActivity(), getActivity().getString(SECTION_TITLES[id]), ITEM_LAYOUT_ID, arrayList));
        if (this.mAdapter.hasAllAdapters()) {
            this.mListView.setAdapter((ListAdapter) this.mAdapter);
        }
        this.mAdapter.notifyDataSetChanged();
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<Cursor> arg0) {
    }

    private void startLoading() {
        LoaderManager loaderManager = getLoaderManager();
        for (int i = 0; i < 2; i++) {
            if (loaderManager.getLoader(i) != null) {
                loaderManager.restartLoader(i, null, this);
            } else {
                loaderManager.initLoader(i, null, this);
            }
        }
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.mOnItemClickListener = onItemClickListener;
    }

    public void setNewPlaylistListener(NewPlaylistClickListener listener) {
        this.mNewPlaylistListener = listener;
    }

    public Object getAdapterItem(int position) {
        return this.mAdapter.getItem(position);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public static class PlayListInfo {
        final long id;
        final String name;

        PlayListInfo(long id, String name) {
            this.id = id;
            this.name = name;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public static class HeaderListAdapter extends ArrayAdapter<PlayListInfo> implements MultiAdaptersListAdapter.HeaderAdapter {
        private final String mHeader;
        private final int mLayoutId;

        HeaderListAdapter(Context context, String header, int layoutId, List<PlayListInfo> objects) {
            super(context, layoutId, objects);
            this.mHeader = header;
            this.mLayoutId = layoutId;
        }

        @Override // com.google.android.music.ui.MultiAdaptersListAdapter.HeaderAdapter
        public int getItemLayoutId(int position) {
            return this.mLayoutId;
        }

        @Override // com.google.android.music.ui.MultiAdaptersListAdapter.HeaderAdapter
        public void addLayoutIds(Set<Integer> ids) {
            ids.add(Integer.valueOf(this.mLayoutId));
        }

        @Override // com.google.android.music.ui.MultiAdaptersListAdapter.HeaderAdapter
        public String getHeader() {
            return this.mHeader;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            TextView textView = (TextView) super.getView(position, convertView, parent);
            textView.setText(getItem(position).name);
            return textView;
        }
    }
}
