package com.google.android.music.browse.config;

import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.MediaBrowserServiceCompat;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.utils.DebugUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class ClientConfiguration {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.BROWSE);
    private static final String TAG = ClientConfiguration.class.getSimpleName();
    private final int mApplicableStatus;
    private final boolean mCanPlayFolders;
    private final boolean mHideEmptyFolders;
    private final boolean mIncludeArt;
    private final boolean mIncludeTracks;
    private final String mPackage;
    private BrowseItem mRoot;

    public ClientConfiguration(String pkg, String applicableStatus, String includeTracks, String includeArt, String hideEmptyFolders, String canPlayFolders) {
        if (TextUtils.isEmpty(pkg)) {
            throw new IllegalArgumentException("package is a required attribute for client config");
        }
        this.mPackage = pkg;
        this.mApplicableStatus = mapStatusStringToInt(applicableStatus);
        this.mIncludeTracks = includeTracks == null || Boolean.parseBoolean(includeTracks);
        this.mIncludeArt = Boolean.parseBoolean(includeArt);
        this.mHideEmptyFolders = Boolean.parseBoolean(hideEmptyFolders);
        this.mCanPlayFolders = Boolean.parseBoolean(canPlayFolders);
        if (LOGV) {
            Log.v(TAG, String.format("Parsed client config: pkg=%s, status=%s, includeTracks=%s, includeArt=%s, hideEmptyFolders=%s, canPlayFolders=%s", pkg, applicableStatus, Boolean.valueOf(this.mIncludeTracks), Boolean.valueOf(this.mIncludeArt), Boolean.valueOf(this.mHideEmptyFolders), Boolean.valueOf(this.mCanPlayFolders)));
        }
    }

    public BrowseItem getRoot() {
        return this.mRoot;
    }

    public MediaBrowserServiceCompat.BrowserRoot getBrowserRoot(Bundle extras) {
        String str = this.mPackage;
        String id = this.mRoot.getId();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(id).length());
        sb.append(str);
        sb.append("/");
        sb.append(id);
        return new MediaBrowserServiceCompat.BrowserRoot(sb.toString(), extras);
    }

    public String getPackage() {
        return this.mPackage;
    }

    public int getApplicableStatusFlags() {
        return this.mApplicableStatus;
    }

    public boolean includeTracks() {
        return this.mIncludeTracks;
    }

    public boolean includeArt() {
        return this.mIncludeArt;
    }

    public boolean hideEmptyFolders() {
        return this.mHideEmptyFolders;
    }

    public boolean canPlayFolders() {
        return this.mCanPlayFolders;
    }

    private int mapStatusStringToInt(String applicableStatus) {
        if (TextUtils.isEmpty(applicableStatus)) {
            return 0;
        }
        String[] split = applicableStatus.split("\\|");
        int i = containsAttribute(split, "concierge") ? 1 : 0;
        if (containsAttribute(split, "nautilus")) {
            return i | 2;
        }
        return i;
    }

    private boolean containsAttribute(String[] attributes, String neededAttribute) {
        for (String str : attributes) {
            if (neededAttribute.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public void setRoot(BrowseItem item) {
        this.mRoot = item;
    }

    public BrowseItem getItemById(String packageName, Uri uri) {
        if (packageName == null || !packageName.equals(this.mPackage)) {
            Log.e(TAG, "Loading item from wrong package!");
            return null;
        }
        Iterator<String> it = uri.getPathSegments().subList(1, uri.getPathSegments().size()).iterator();
        if (!it.hasNext()) {
            return this.mRoot;
        }
        if (!it.next().equals(this.mRoot.getId())) {
            return null;
        }
        return this.mRoot.getItemById(it);
    }

    public static Uri getUriFromClientConfiguration(String config) {
        if (TextUtils.isEmpty(config)) {
            Log.e(TAG, "config is empty");
            return null;
        }
        Uri parse = Uri.parse(config);
        List<String> pathSegments = parse.getPathSegments();
        if (pathSegments == null || pathSegments.size() <= 1) {
            String str = TAG;
            String valueOf = String.valueOf(config);
            Log.e(str, valueOf.length() != 0 ? "Malformed media id for browsing ".concat(valueOf) : new String("Malformed media id for browsing "));
            return null;
        }
        return parse;
    }

    public static String getPackageFromClientConfiguration(String config) {
        return getPackageFromClientConfigurationUri(getUriFromClientConfiguration(config));
    }

    public static String getPackageFromClientConfigurationUri(Uri uri) {
        if (uri == null) {
            return null;
        }
        return uri.getPathSegments().get(0);
    }

    /* loaded from: classes.dex */
    public static class BrowseItem {
        private int mContentStyle;
        private int mDisplayResourceId;
        private final String mFullId;
        private final String mId;
        private List<Content> mContent = new ArrayList();
        private List<BrowseItem> mItems = new ArrayList();

        public BrowseItem(String id, String fullId, int contentStyle) {
            this.mId = id;
            this.mFullId = fullId;
            this.mContentStyle = contentStyle;
        }

        public String getFullId() {
            return this.mFullId;
        }

        public int getDisplayResourceId() {
            return this.mDisplayResourceId;
        }

        public void setDisplay(int resourceId) {
            this.mDisplayResourceId = resourceId;
        }

        public int getContentStyle() {
            return this.mContentStyle;
        }

        public List<Content> getContent() {
            return this.mContent;
        }

        public List<BrowseItem> getItems() {
            return this.mItems;
        }

        public void addItem(BrowseItem item) {
            if (item != null) {
                this.mItems.add(item);
            }
        }

        public void addContent(String content, int max) {
            if (content != null) {
                this.mContent.add(new Content(content, max));
            }
        }

        public String getId() {
            return this.mId;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public BrowseItem getItemById(Iterator<String> iter) {
            if (!iter.hasNext()) {
                return this;
            }
            String next = iter.next();
            for (BrowseItem browseItem : this.mItems) {
                if (browseItem.getId().equals(next)) {
                    return browseItem.getItemById(iter);
                }
            }
            return null;
        }

        /* loaded from: classes.dex */
        public static class Content {
            private final String mContent;
            private final int mMax;

            public Content(String content, int max) {
                this.mContent = content;
                this.mMax = max;
            }

            public int getMax() {
                return this.mMax;
            }

            public String getContentType() {
                return this.mContent;
            }
        }
    }
}
