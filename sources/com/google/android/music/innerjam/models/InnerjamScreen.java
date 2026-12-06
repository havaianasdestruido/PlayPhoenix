package com.google.android.music.innerjam.models;

import android.content.Context;
import android.util.Log;
import com.google.android.music.innerjam.InnerjamDocumentBuilder;
import com.google.android.music.innerjam.models.AutoValue_InnerjamScreen;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DebugUtils;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class InnerjamScreen {
    private static final boolean DEBUG = DebugUtils.isLoggable(DebugUtils.MusicTag.INNERJAM);

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract InnerjamScreen build();

        public abstract Builder setInitialPageIndex(int initialPageIndex);

        public abstract Builder setIsStale(boolean isStale);

        public abstract Builder setPageList(List<InnerjamPage> pageList);

        public abstract Builder setVersion(String version);
    }

    public abstract int getInitialPageIndex();

    public abstract boolean getIsStale();

    public abstract List<InnerjamPage> getPageList();

    public abstract String getVersion();

    public static InnerjamScreen newInstance(Context context, ColumnIndexableCursor cursor) {
        Preconditions.checkNotNull(cursor);
        ArrayList<InnerjamPage> pageListFromCursor = getPageListFromCursor(cursor);
        Preconditions.checkNotNull(pageListFromCursor);
        for (int i = 0; i < pageListFromCursor.size(); i++) {
            InnerjamPage innerjamPage = pageListFromCursor.get(i);
            Preconditions.checkNotNull(innerjamPage);
            for (int i2 = 0; i2 < innerjamPage.getClusterList().size(); i2++) {
                InnerjamCluster innerjamCluster = innerjamPage.getClusterList().get(i2);
                List<InnerjamDocument> documentsForCluster = getDocumentsForCluster(context, innerjamCluster, cursor);
                InnerjamCluster build = innerjamCluster.toBuilder().setDocumentList(documentsForCluster).build();
                innerjamPage.getClusterList().set(i2, build);
                if (DEBUG && build.getClusterDisplayType() == 3) {
                    String valueOf = String.valueOf(getVersionFromCursor(cursor));
                    Log.d("IJScreen", valueOf.length() != 0 ? "AH-version: ".concat(valueOf) : new String("AH-version: "));
                    for (InnerjamDocument innerjamDocument : documentsForCluster) {
                        String token = innerjamDocument.getModuleHeader() != null ? innerjamDocument.getModuleHeader().getToken() : "<null>";
                        String title = innerjamDocument.getTitle();
                        StringBuilder sb = new StringBuilder(String.valueOf(title).length() + 1 + String.valueOf(token).length());
                        sb.append(title);
                        sb.append(" ");
                        sb.append(token);
                        Log.d("IJScreen", sb.toString());
                    }
                }
            }
        }
        int initialPageIndexFromCursor = getInitialPageIndexFromCursor(cursor);
        if (initialPageIndexFromCursor > pageListFromCursor.size() - 1) {
            Log.e("IJScreen", "page index was greater than page list size");
            initialPageIndexFromCursor = 0;
        }
        return builder().setPageList(pageListFromCursor).setInitialPageIndex(initialPageIndexFromCursor).setIsStale(getIsStaleFromCursor(cursor)).setVersion(getVersionFromCursor(cursor)).build();
    }

    public static Builder builder() {
        return new AutoValue_InnerjamScreen.Builder();
    }

    public int getPageCount() {
        return getPageList().size();
    }

    public InnerjamPage getPage(int pageIndex) {
        if (pageIndex < 0 || pageIndex >= getPageCount()) {
            return null;
        }
        return getPageList().get(pageIndex);
    }

    public int getPageIndex(String moduleToken) {
        for (int i = 0; i < getPageCount(); i++) {
            if (moduleToken.equals(getPage(i).getModuleToken())) {
                return i;
            }
        }
        return -1;
    }

    private static List<InnerjamDocument> getDocumentsForCluster(Context context, InnerjamCluster cluster, ColumnIndexableCursor documentsCursor) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (InnerjamItem innerjamItem : cluster.getItemList()) {
            documentsCursor.moveToPosition(innerjamItem.getCursorIndex());
            InnerjamDocument document = InnerjamDocumentBuilder.getDocument(context, documentsCursor);
            if (document != null) {
                builder.add((ImmutableList.Builder) document);
            }
        }
        return builder.build();
    }

    public static void setPageListOnCursor(ColumnIndexableCursor c, List<InnerjamPage> pageList) {
        Preconditions.checkNotNull(c);
        Preconditions.checkNotNull(pageList);
        Preconditions.checkArgument(pageList.size() > 0);
        c.getOrCreateExtras().putParcelableArrayList("pageList", new ArrayList<>(pageList));
    }

    public static ArrayList<InnerjamPage> getPageListFromCursor(ColumnIndexableCursor c) {
        Preconditions.checkNotNull(c);
        c.getExtras().setClassLoader(AutoValue_InnerjamPage.class.getClassLoader());
        return c.getExtras().getParcelableArrayList("pageList");
    }

    public static void setInitialPageIndexOnCursor(ColumnIndexableCursor c, int index) {
        Preconditions.checkNotNull(c);
        c.getOrCreateExtras().putInt("initialPageIndex", index);
    }

    public static int getInitialPageIndexFromCursor(ColumnIndexableCursor c) {
        Preconditions.checkNotNull(c);
        return c.getExtras().getInt("initialPageIndex", 0);
    }

    public static void setIsStaleOnCursor(ColumnIndexableCursor c, boolean isStale) {
        Preconditions.checkNotNull(c);
        c.getExtras().putBoolean("isStale", isStale);
    }

    public static boolean getIsStaleFromCursor(ColumnIndexableCursor c) {
        Preconditions.checkNotNull(c);
        return c.getExtras().getBoolean("isStale");
    }

    public static void setVersionOnCursor(ColumnIndexableCursor c, String version) {
        Preconditions.checkNotNull(version);
        c.getExtras().putString("version", version);
    }

    public static String getVersionFromCursor(ColumnIndexableCursor c) {
        Preconditions.checkNotNull(c);
        return c.getExtras().getString("version");
    }
}
