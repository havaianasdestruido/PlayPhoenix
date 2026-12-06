package com.google.android.music.eventlog;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.music.document.Document;
import com.google.android.music.utils.DebugUtils;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class BatchedImpressionHelper {
    private static final boolean DEBUG_LOG = DebugUtils.isLoggable(DebugUtils.MusicTag.EVENT_LOG);
    private final MusicEventLogger mLogger;
    private final HashSet<Document> mAllDocuments = new HashSet<>();
    private final HashSet<Document> mNewDocuments = new HashSet<>();
    private boolean mContinuous = false;
    private Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.google.android.music.eventlog.BatchedImpressionHelper.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 1) {
                BatchedImpressionHelper.this.createEventImpl();
            } else if (i == 2) {
                BatchedImpressionHelper.this.insertDocumentImpl((Document) msg.obj);
            } else if (i == 3) {
                BatchedImpressionHelper.this.mAllDocuments.clear();
                BatchedImpressionHelper.this.mNewDocuments.clear();
                BatchedImpressionHelper.this.mContinuous = false;
            } else {
                Log.wtf("MusicImpressions", "Unexpected message type");
            }
        }
    };

    public BatchedImpressionHelper(MusicEventLogger musicEventLogger) {
        this.mLogger = musicEventLogger;
    }

    public void insertDocument(Document doc) {
        Message obtainMessage = this.mHandler.obtainMessage(2);
        obtainMessage.obj = doc;
        this.mHandler.sendMessage(obtainMessage);
    }

    public void newSession() {
        if (DEBUG_LOG) {
            Log.d("MusicImpressions", "New impression session");
        }
        this.mHandler.sendEmptyMessage(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void insertDocumentImpl(Document doc) {
        if (this.mAllDocuments.contains(doc)) {
            if (DEBUG_LOG) {
                Log.d("MusicImpressions", "Dropping document, already added");
                return;
            }
            return;
        }
        if (DEBUG_LOG) {
            int size = this.mAllDocuments.size();
            int size2 = this.mNewDocuments.size();
            StringBuilder sb = new StringBuilder(53);
            sb.append("Adding new document to sets: ");
            sb.append(size);
            sb.append(", ");
            sb.append(size2);
            Log.d("MusicImpressions", sb.toString());
        }
        this.mAllDocuments.add(doc);
        this.mNewDocuments.add(doc);
        createEventImpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createEventImpl() {
        if (DEBUG_LOG) {
            boolean z = this.mContinuous;
            StringBuilder sb = new StringBuilder(43);
            sb.append("Creating impression event. continuous=");
            sb.append(z);
            Log.d("MusicImpressions", sb.toString());
        }
        HashSet hashSet = new HashSet();
        Iterator<Document> it = this.mNewDocuments.iterator();
        while (it.hasNext()) {
            hashSet.add(new Document(it.next()));
        }
        this.mLogger.logCardsImpressionsAsync(hashSet, this.mContinuous);
        this.mNewDocuments.clear();
        if (!this.mContinuous) {
            this.mContinuous = true;
        }
    }
}
