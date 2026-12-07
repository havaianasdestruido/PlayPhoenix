package com.google.android.music;

import android.content.Context;
import android.database.AbstractCursor;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Message;
import android.util.Log;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.LoggableHandler;
import com.google.android.music.utils.MusicUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public class AsyncCursor extends AbstractCursor {
    Context mContext;
    private final StackTraceElement[] mCreatedFromTrace;
    Cursor mCurrentRowCursor;
    int mCurrentRowCursorOffset;
    private final boolean mIncludeExternal;
    private boolean mIsHighPriority;
    String[] mProjection;
    String mSelection;
    String[] mSelectionArgs;
    private final boolean mShouldFilter;
    String mSortOrder;
    Uri mUri;
    CursorFragmentObserver mUriObserver;
    private static final String[] sCountProjection = {"count(*)"};
    static AsyncCursorHandler sHandler = new AsyncCursorHandler();
    static final boolean LOG = Log.isLoggable("AsyncCursor", 2);
    static Object mSqlSerializer = new Object();
    int mLastFetchOffset = -1;
    ArrayList<CursorFragment> mFragments = new ArrayList<>();
    Cursor mEmptyCursor = new EmptyCursor();
    volatile boolean mHaveExactSize = false;
    private int mAsyncCommandsExecuted = 0;
    int mNewSize = 0;
    int mSize = 0;

    void printf(String message) {
        String uri = this.mUri.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(uri).length() + 2 + String.valueOf(message).length());
        sb.append(uri);
        sb.append(": ");
        sb.append(message);
        Log.i("AsyncCursor", sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class CursorFragment {
        public Cursor cursor;
        public boolean fresh = true;
        public int offset;

        CursorFragment(int o, Cursor c) {
            this.offset = o;
            this.cursor = c;
        }
    }

    /* loaded from: classes.dex */
    private static final class CursorFragmentObserver extends ContentObserver {
        String mLogTag;
        WeakReference<AsyncCursor> mOwner;

        private CursorFragmentObserver(AsyncCursor owner) {
            super(AsyncCursor.sHandler);
            this.mOwner = new WeakReference<>(owner);
            this.mLogTag = "AsyncCursor";
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            AsyncCursor asyncCursor = this.mOwner.get();
            if (asyncCursor == null) {
                Log.e(this.mLogTag, "Cursor disappeared");
                return;
            }
            synchronized (asyncCursor) {
                if (AsyncCursor.LOG) {
                    asyncCursor.printf("onChange received on cursor");
                }
                asyncCursor.mHaveExactSize = false;
                asyncCursor.mLastFetchOffset = -1;
                asyncCursor.sendMessageToHandler(3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMessageToHandler(int what) {
        sendMessageToHandler(sHandler.obtainMessage(what));
    }

    private void sendMessageToHandler(Message msg) {
        msg.obj = this;
        if (this.mAsyncCommandsExecuted < 3) {
            if (this.mIsHighPriority) {
                sHandler.sendMessageAtFrontOfQueue(msg);
            } else {
                sHandler.sendMessageDelayed(msg, 50L);
            }
        } else {
            sHandler.sendMessage(msg);
        }
        this.mAsyncCommandsExecuted++;
    }

    private static String arrayToStr(String[] input) {
        StringBuilder sb = new StringBuilder();
        if (input != null) {
            for (int i = 0; i < input.length; i++) {
                if (i > 0) {
                    sb.append("#");
                }
                sb.append(input[i]);
            }
        }
        return sb.toString();
    }

    public AsyncCursor(Context context, Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder, boolean highPriority, boolean shouldFilter, boolean includeExternal) {
        this.mContext = context.getApplicationContext();
        this.mUri = uri;
        this.mProjection = projection;
        this.mSelection = selection;
        this.mSelectionArgs = selectionArgs;
        this.mSortOrder = sortOrder;
        this.mIsHighPriority = highPriority;
        this.mShouldFilter = shouldFilter;
        this.mIncludeExternal = includeExternal;
        if (LOG) {
            String valueOf = String.valueOf(uri);
            String arrayToStr = arrayToStr(projection);
            String arrays = Arrays.toString(selectionArgs);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 69 + String.valueOf(arrayToStr).length() + String.valueOf(selection).length() + String.valueOf(arrays).length() + String.valueOf(sortOrder).length());
            sb.append("Initialized for ");
            sb.append(valueOf);
            sb.append(", proj:");
            sb.append(arrayToStr);
            sb.append(", sel: '");
            sb.append(selection);
            sb.append("', args: ");
            sb.append(arrays);
            sb.append(", order: ");
            sb.append(sortOrder);
            sb.append("high priority: ");
            sb.append(highPriority);
            printf(sb.toString());
        }
        sendMessageToHandler(1);
        this.mUriObserver = new CursorFragmentObserver(this);
        this.mContext.getContentResolver().registerContentObserver(uri, true, this.mUriObserver);
        this.mCreatedFromTrace = new Throwable().getStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class AsyncCursorHandler extends LoggableHandler {
        String mLogTag;

        public AsyncCursorHandler() {
            super("AsyncCursor");
            this.mLogTag = "AsyncCursor";
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            AsyncCursor asyncCursor = (AsyncCursor) msg.obj;
            if (asyncCursor == null) {
                Log.e(this.mLogTag, "Cursor disappeared, quitting");
                quit();
                return;
            }
            int i = msg.what;
            if (i == 1) {
                asyncCursor.doCount();
            } else if (i == 2) {
                asyncCursor.doFetch(msg.arg1, msg.arg2);
            } else if (i == 3) {
                asyncCursor.doFreshen();
            } else if (i == 4) {
                asyncCursor.doClose();
            }
        }
    }

    @Override // android.database.AbstractCursor
    protected void finalize() {
        StackTraceElement[] stackTraceElementArr;
        try {
            if (!isClosed()) {
                StringBuilder sb = new StringBuilder();
                sb.append("AsyncCursor created from:");
                for (StackTraceElement stackTraceElement : this.mCreatedFromTrace) {
                    sb.append("\n\tat ");
                    sb.append(stackTraceElement);
                }
                Log.e("AsyncCursor", "not closed in finalizer, exiting thread");
                Log.e("AsyncCursor", sb.toString());
            }
        } finally {
            super.finalize();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doCount() {
        synchronized (mSqlSerializer) {
            try {
                if (LOG) {
                    printf("getting size");
                }
                System.currentTimeMillis();
                ColumnIndexableCursor query = MusicUtils.query(this.mContext, this.mUri, sCountProjection, this.mSelection, this.mSelectionArgs, null, this.mShouldFilter, this.mIncludeExternal);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            synchronized (this) {
                                this.mNewSize = query.getInt(0);
                            }
                        }
                    } finally {
                        if (query != null) {
                            query.close();
                        }
                    }
                }
            } catch (UnsupportedOperationException e) {
            }
            if (LOG) {
                int i = this.mNewSize;
                StringBuilder sb = new StringBuilder(19);
                sb.append("size is ");
                sb.append(i);
                printf(sb.toString());
            }
            onChange(false);
        }
    }

    private void queueFetch(int offset) {
        if (LOG) {
            StringBuilder sb = new StringBuilder(35);
            sb.append("queuing fetch at offset ");
            sb.append(offset);
            printf(sb.toString());
        }
        if (offset != this.mLastFetchOffset) {
            sendMessageToHandler(sHandler.obtainMessage(2, offset, 50));
            this.mLastFetchOffset = offset;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doFetch(int offset, int length) {
        synchronized (mSqlSerializer) {
            if (LOG) {
                StringBuilder sb = new StringBuilder(36);
                sb.append("starting fetch at offset ");
                sb.append(offset);
                printf(sb.toString());
            }
            Uri addLimitParam = MusicContent.addLimitParam(this.mUri, offset, length);
            System.currentTimeMillis();
            ColumnIndexableCursor query = MusicUtils.query(this.mContext, addLimitParam, this.mProjection, this.mSelection, this.mSelectionArgs, this.mSortOrder, this.mShouldFilter, this.mIncludeExternal);
            if (query != null) {
                int count = query.getCount();
                if (count != 0) {
                    synchronized (this) {
                        CursorFragment fragmentForPosition = fragmentForPosition(offset);
                        if (fragmentForPosition != null) {
                            if (fragmentForPosition.fresh) {
                                printf("possible unnecessary query: fragment was fresh");
                            }
                            if (this.mCurrentRowCursor == fragmentForPosition.cursor) {
                                this.mCurrentRowCursor = this.mEmptyCursor;
                            }
                            fragmentForPosition.cursor.close();
                            this.mFragments.remove(fragmentForPosition);
                        }
                        this.mFragments.add(new CursorFragment(offset, query));
                        int position = getPosition();
                        if (position >= offset && position < offset + length) {
                            onMove(-1, getPosition());
                        }
                    }
                }
                if (LOG) {
                    StringBuilder sb2 = new StringBuilder(48);
                    sb2.append("Fetched ");
                    sb2.append(count);
                    sb2.append(" rows (");
                    sb2.append(length);
                    sb2.append(" requested)");
                    printf(sb2.toString());
                }
                if (count == 0) {
                    this.mNewSize = offset;
                    moveToPosition(offset - 1);
                    if (LOG) {
                        int i = this.mNewSize;
                        StringBuilder sb3 = new StringBuilder(30);
                        sb3.append("new size estimate: ");
                        sb3.append(i);
                        printf(sb3.toString());
                    }
                } else if (count < length && !this.mHaveExactSize) {
                    this.mNewSize = offset + count;
                    this.mHaveExactSize = true;
                    if (LOG) {
                        int i2 = this.mSize;
                        int i3 = this.mNewSize;
                        StringBuilder sb4 = new StringBuilder(46);
                        sb4.append("Adjusting size from ");
                        sb4.append(i2);
                        sb4.append(" to ");
                        sb4.append(i3);
                        printf(sb4.toString());
                    }
                }
                onChange(false);
            } else {
                printf("Got null Cursor");
            }
        }
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public void registerDataSetObserver(DataSetObserver observer) {
        super.registerDataSetObserver(observer);
        onChange(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doFreshen() {
        synchronized (this) {
            int size = this.mFragments.size();
            for (int i = 0; i < size; i++) {
                this.mFragments.get(i).fresh = false;
            }
            sendMessageToHandler(1);
        }
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public boolean requery() {
        if (LOG) {
            printf("requery");
        }
        synchronized (this) {
            int position = getPosition();
            CursorFragment fragmentForPosition = fragmentForPosition(position);
            if (fragmentForPosition != null) {
                this.mCurrentRowCursor = fragmentForPosition.cursor;
                this.mCurrentRowCursorOffset = fragmentForPosition.offset;
                this.mCurrentRowCursor.moveToPosition(position - fragmentForPosition.offset);
            } else {
                this.mCurrentRowCursor = this.mEmptyCursor;
                this.mCurrentRowCursorOffset = (position / 50) * 50;
            }
            if (this.mSize != this.mNewSize) {
                int i = this.mSize;
                this.mSize = this.mNewSize;
                if (position >= i) {
                    moveToPosition(this.mNewSize);
                }
            }
            this.mHaveExactSize = true;
        }
        return super.requery();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (LOG) {
            printf("close");
        }
        this.mContext.getContentResolver().unregisterContentObserver(this.mUriObserver);
        super.close();
        sendMessageToHandler(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doClose() {
        synchronized (this) {
            int size = this.mFragments.size();
            for (int i = 0; i < size; i++) {
                this.mFragments.get(i).cursor.close();
            }
            if (LOG) {
                StringBuilder sb = new StringBuilder(26);
                sb.append("closed ");
                sb.append(size);
                sb.append(" cursors");
                printf(sb.toString());
            }
        }
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public String[] getColumnNames() {
        return this.mProjection;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getCount() {
        int i;
        synchronized (this) {
            i = this.mSize;
        }
        return i;
    }

    public boolean hasCount() {
        return this.mHaveExactSize;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public synchronized double getDouble(int column) {
        checkPosition();
        return this.mCurrentRowCursor.getDouble(column);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public synchronized float getFloat(int column) {
        checkPosition();
        return this.mCurrentRowCursor.getFloat(column);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public synchronized int getInt(int column) {
        checkPosition();
        return this.mCurrentRowCursor.getInt(column);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public synchronized long getLong(int column) {
        checkPosition();
        return this.mCurrentRowCursor.getLong(column);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public synchronized short getShort(int column) {
        checkPosition();
        return this.mCurrentRowCursor.getShort(column);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public synchronized String getString(int column) {
        checkPosition();
        return this.mCurrentRowCursor.getString(column);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public synchronized boolean isNull(int column) {
        checkPosition();
        return this.mCurrentRowCursor.isNull(column);
    }

    @Override // android.database.AbstractCursor, android.database.CrossProcessCursor
    public boolean onMove(int oldPosition, int newPosition) {
        synchronized (this) {
            if (this.mCurrentRowCursor != this.mEmptyCursor && oldPosition >= 0 && newPosition >= 0 && oldPosition / 50 == newPosition / 50) {
                boolean moveToPosition = this.mCurrentRowCursor.moveToPosition(newPosition - this.mCurrentRowCursorOffset);
                int i = oldPosition % 50;
                int i2 = newPosition % 50;
                if ((i >= 15 && i2 < 15) || (i <= 35 && i2 > 35)) {
                    fetchMoreIfNeeded(newPosition);
                }
                if (moveToPosition) {
                    return true;
                }
            } else {
                CursorFragment fragmentForPosition = fragmentForPosition(newPosition);
                if (fragmentForPosition != null) {
                    this.mCurrentRowCursor = fragmentForPosition.cursor;
                    this.mCurrentRowCursorOffset = fragmentForPosition.offset;
                    boolean moveToPosition2 = fragmentForPosition.cursor.moveToPosition(newPosition - fragmentForPosition.offset);
                    fetchMoreIfNeeded(newPosition);
                    if (moveToPosition2) {
                        return true;
                    }
                }
            }
            Cursor cursor = this.mEmptyCursor;
            this.mCurrentRowCursor = cursor;
            this.mCurrentRowCursorOffset = (newPosition / 50) * 50;
            cursor.moveToPosition(newPosition % 50);
            fetchMoreIfNeeded(newPosition);
            return true;
        }
    }

    private CursorFragment fragmentForPosition(int position) {
        int size = this.mFragments.size();
        for (int i = 0; i < size; i++) {
            CursorFragment cursorFragment = this.mFragments.get(i);
            int i2 = cursorFragment.offset;
            if (cursorFragment.cursor.isClosed()) {
                return null;
            }
            int count = cursorFragment.cursor.getCount() + i2;
            if (position >= i2 && position < count) {
                if (!cursorFragment.fresh) {
                    queueFetch(i2);
                }
                return cursorFragment;
            }
        }
        return null;
    }

    private void fetchMoreIfNeeded(int position) {
        int i = position / 50;
        int i2 = position % 50;
        if (fragmentForPosition(position) == null) {
            queueFetch(i * 50);
            return;
        }
        if (i2 < 15 && i > 0) {
            int i3 = (i - 1) * 50;
            if (fragmentForPosition(i3) == null) {
                queueFetch(i3);
                return;
            }
        }
        int i4 = (this.mSize - 1) / 50;
        if (i2 > 35 && i < i4) {
            int i5 = (i + 1) * 50;
            if (fragmentForPosition(i5) == null) {
                queueFetch(i5);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class EmptyCursor extends AbstractCursor {
        EmptyCursor() {
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 50;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int column) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int column) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int column) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int column) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int column) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int column) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int column) {
            return true;
        }
    }
}
