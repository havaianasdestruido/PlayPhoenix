package com.google.android.music.ui;

import android.util.Log;
import android.view.View;
import com.google.android.music.document.Document;
import com.google.android.music.medialist.NautilusSelectedSongList;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.store.ContainerDescriptor;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class PlayTrackDocumentsClickListener implements View.OnClickListener {
    private ContainerDescriptor mContainerDescriptor;
    private List<Document> mTrackList;

    public PlayTrackDocumentsClickListener(List<Document> docList, ContainerDescriptor containerDescriptor) {
        this.mTrackList = docList;
        this.mContainerDescriptor = containerDescriptor;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Document document;
        boolean z;
        if (v.getTag() instanceof Document) {
            document = (Document) v.getTag();
        } else if (!(v.getTag() instanceof PlayCardViewHolder)) {
            document = null;
        } else {
            document = ((PlayCardViewHolder) v.getTag()).document;
        }
        if (document != null) {
            Iterator<Document> it = this.mTrackList.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (it.next().equals(document)) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            if (z) {
                int size = this.mTrackList.size();
                String[] strArr = new String[size];
                for (int i2 = 0; i2 < size; i2++) {
                    strArr[i2] = this.mTrackList.get(i2).getTrackMetajamId();
                }
                PlaybackClient.getInstance(v.getContext()).playSongList(new NautilusSelectedSongList(this.mContainerDescriptor, strArr), i);
                return;
            }
            String valueOf = String.valueOf(document);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 49);
            sb.append("Couldn't find the selected Document in the list: ");
            sb.append(valueOf);
            Log.w("PlTrackDocClickListener", sb.toString());
            return;
        }
        String valueOf2 = String.valueOf(v);
        String valueOf3 = String.valueOf(v.getTag());
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 46 + String.valueOf(valueOf3).length());
        sb2.append("Couldn't find a document from the view v=");
        sb2.append(valueOf2);
        sb2.append(" tag=");
        sb2.append(valueOf3);
        Log.w("PlTrackDocClickListener", sb2.toString());
    }
}
