package com.google.android.music.ui.youtube;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.support.v7.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.art.ArtType;
import com.google.android.music.document.Document;
import com.google.android.music.lifecycle.LifecycleLoggedActivity;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.art.SimpleArtView;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.youtube.YouTubeUtils;
import com.google.android.music.youtube.YouTubeVideo;
import java.util.List;

/* loaded from: classes2.dex */
public class VideoSearchActivity extends LifecycleLoggedActivity {
    YouTubeQueryAsyncTask mAsyncTask;
    private Context mContext;
    private ListView mList;
    View mListContainer;
    boolean mListShown;
    View mProgressContainer;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class YouTubeQueryAsyncTask extends AsyncTask<String, Void, List<YouTubeVideo>> {
        private YouTubeQueryAsyncTask() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public List<YouTubeVideo> doInBackground(String... params) {
            String str = params[0];
            String str2 = params[1];
            if (!str2.isEmpty()) {
                String valueOf = String.valueOf(str);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 1 + String.valueOf(str2).length());
                sb.append(valueOf);
                sb.append(" ");
                sb.append(str2);
                str = sb.toString();
            }
            return YouTubeUtils.searchForMatchingVideos(str.replaceAll("[,&\\-\\|\\s]+", " "), 1, 5);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(List<YouTubeVideo> videos) {
            if (!videos.isEmpty()) {
                if (videos.size() == 1) {
                    MusicUtils.startVideoPlayerActivity(VideoSearchActivity.this.mContext, videos.get(0).getId());
                    VideoSearchActivity.this.finish();
                    return;
                }
                ListView listView = VideoSearchActivity.this.mList;
                VideoSearchActivity videoSearchActivity = VideoSearchActivity.this;
                listView.setAdapter((ListAdapter) new VideoListAdapter(videoSearchActivity.mContext, R.layout.video_search, videos));
                VideoSearchActivity.this.makeListShown();
                return;
            }
            VideoSearchActivity.this.makeListShown();
            AlertDialog.Builder negativeButton = new AlertDialog.Builder(VideoSearchActivity.this.mContext).setMessage(VideoSearchActivity.this.getString(R.string.no_videos_for_track)).setNegativeButton(R.string.positive_button_text, (DialogInterface.OnClickListener) null);
            if (Build.VERSION.SDK_INT >= 17) {
                negativeButton.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.google.android.music.ui.youtube.VideoSearchActivity.YouTubeQueryAsyncTask.1
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialog) {
                        VideoSearchActivity.this.finish();
                    }
                });
            }
            negativeButton.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class VideoListAdapter extends ArrayAdapter<YouTubeVideo> {
        private final LayoutInflater mInflater;

        /* loaded from: classes2.dex */
        private class ViewHolder {
            public final TextView mAuthor;
            public final TextView mDetails;
            public final SimpleArtView mThumbnail;
            public final TextView mTitle;

            public ViewHolder(View view) {
                this.mThumbnail = (SimpleArtView) view.findViewById(R.id.thumbnail);
                this.mTitle = (TextView) view.findViewById(R.id.title);
                this.mAuthor = (TextView) view.findViewById(R.id.author);
                this.mDetails = (TextView) view.findViewById(R.id.details);
            }

            public void show(YouTubeVideo video) {
                String thumbnailUrl = video.getThumbnailUrl();
                Document document = new Document();
                document.setType(Document.Type.VIDEO);
                document.setVideoThumbnailUrl(thumbnailUrl);
                this.mThumbnail.bind(document, ArtType.PLAY_CARD);
                this.mTitle.setText(video.getTitle());
                this.mAuthor.setText(video.getAuthor());
                this.mDetails.setText(String.format(VideoSearchActivity.this.getString(video.isHd() ? R.string.youtube_video_details_hd : R.string.youtube_video_details_nonhd), YouTubeUtils.formatDurationSeconds(VideoSearchActivity.this.mContext, video.getDurationSeconds()), Long.valueOf(video.getViewCount())));
            }
        }

        public VideoListAdapter(Context context, int textViewResourceId, List<YouTubeVideo> objects) {
            super(context, textViewResourceId, objects);
            this.mInflater = LayoutInflater.from(context);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = this.mInflater.inflate(R.layout.video_item, parent, false);
                convertView.setTag(new ViewHolder(convertView));
            }
            ((ViewHolder) convertView.getTag()).show(getItem(position));
            return convertView;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mContext = this;
        setContentView(R.layout.video_search);
        this.mProgressContainer = findViewById(R.id.progressContainer);
        this.mListContainer = findViewById(R.id.listContainer);
        ListView listView = (ListView) findViewById(R.id.list);
        this.mList = listView;
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.google.android.music.ui.youtube.VideoSearchActivity.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                MusicUtils.startVideoPlayerActivity(VideoSearchActivity.this.mContext, ((YouTubeVideo) parent.getItemAtPosition(position)).getId());
                VideoSearchActivity.this.finish();
            }
        });
        getWindow().setLayout(-1, -2);
        runQuery();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        runQuery();
        UIStateManager.getInstance().onResume();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        stopQueryIfRunning();
        UIStateManager.getInstance().onPause();
    }

    void makeListShown() {
        if (!this.mListShown) {
            this.mListShown = true;
            this.mProgressContainer.startAnimation(AnimationUtils.loadAnimation(this, 17432577));
            this.mProgressContainer.setVisibility(8);
            this.mListContainer.startAnimation(AnimationUtils.loadAnimation(this, 17432576));
            this.mListContainer.setVisibility(0);
        }
    }

    private void stopQueryIfRunning() {
        YouTubeQueryAsyncTask youTubeQueryAsyncTask = this.mAsyncTask;
        if (youTubeQueryAsyncTask != null && !youTubeQueryAsyncTask.isCancelled()) {
            this.mAsyncTask.cancel(true);
        }
    }

    private void runQuery() {
        stopQueryIfRunning();
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("trackName");
        String stringExtra2 = intent.getStringExtra("artistName");
        if (stringExtra2.equalsIgnoreCase(this.mContext.getString(R.string.unknown_artist_name))) {
            stringExtra2 = "";
        }
        YouTubeQueryAsyncTask youTubeQueryAsyncTask = new YouTubeQueryAsyncTask();
        this.mAsyncTask = youTubeQueryAsyncTask;
        youTubeQueryAsyncTask.execute(stringExtra, stringExtra2);
    }
}
