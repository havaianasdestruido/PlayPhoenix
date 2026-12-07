package com.google.android.music.medialist;

import android.content.Context;
import android.database.Cursor;
import android.database.CursorWrapper;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.appdatasearch.DocumentId;
import com.google.android.music.AsyncCursor;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.ExplicitType;
import com.google.android.music.store.MusicContent;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.utils.AidlParcelable;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.ParcelUtils;
import com.google.common.collect.Sets;
import com.google.common.primitives.Longs;
import java.io.PrintWriter;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.TreeSet;
import repackaged.com.google.api.client.json.GenericJson;

/* loaded from: classes2.dex */
public abstract class MediaList implements Parcelable {
    private static final String LOGTAG = "MediaList";
    private static final String NULL = "<null>";
    private static final char NUMERIC_ARRAY_DELIMITER = ':';
    private final ContentIdentifier.Domain mDomain;
    protected final boolean mShouldFilter;
    protected final boolean mShouldIncludeExternal;

    public abstract Uri getContentUri(Context context);

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaList(ContentIdentifier.Domain domain, boolean shouldFilter, boolean shouldIncludeExternal) {
        this.mDomain = domain;
        this.mShouldFilter = shouldFilter;
        this.mShouldIncludeExternal = shouldIncludeExternal;
        if (!isDefaultDomain() && !(this instanceof ExternalSongList) && !(this instanceof NautilusMediaList)) {
            throw new IllegalStateException("Media list must be ExternalSongList or NautilusMediaList if domain is not default");
        }
    }

    public MediaList(Parcel in) {
        this.mDomain = (ContentIdentifier.Domain) in.readSerializable();
        this.mShouldFilter = ParcelUtils.readBoolean(in);
        this.mShouldIncludeExternal = ParcelUtils.readBoolean(in);
    }

    @Deprecated
    public static MediaList thaw(String args) {
        String[] split;
        Constructor<?> constructor;
        GenericJson parseFromJsonString;
        try {
            int indexOf = args.indexOf(44);
            Class<MediaList> thawClass = thawClass(indexOf > 0 ? args.substring(0, indexOf) : args);
            Constructor<?>[] constructors = thawClass.getConstructors();
            int length = constructors.length;
            if (indexOf < 0) {
                split = null;
            } else {
                split = args.substring(indexOf + 1).split(",", -1);
            }
            if (length == 1) {
                constructor = constructors[0];
            } else {
                TreeSet newTreeSet = Sets.newTreeSet();
                int length2 = split == null ? 0 : split.length;
                Constructor<?> constructor2 = null;
                for (Constructor<?> constructor3 : constructors) {
                    if (constructor3.getParameterTypes().length != 1 || !constructor3.getParameterTypes()[0].equals(Parcel.class)) {
                        int length3 = constructor3.getParameterTypes().length;
                        if (newTreeSet.contains(Integer.valueOf(length3))) {
                            String valueOf = String.valueOf(thawClass);
                            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 81);
                            sb.append("Class: ");
                            sb.append(valueOf);
                            sb.append(" has multiple constructors with the same number of parameters: ");
                            sb.append(length3);
                            throw new IllegalArgumentException(sb.toString());
                        }
                        newTreeSet.add(Integer.valueOf(length3));
                        if (length2 == length3) {
                            constructor2 = constructor3;
                        }
                    }
                }
                if (constructor2 == null) {
                    String valueOf2 = String.valueOf(thawClass);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 67);
                    sb2.append("Could not find a constructor for class: ");
                    sb2.append(valueOf2);
                    sb2.append(" with ");
                    sb2.append(length2);
                    sb2.append(" arguments");
                    throw new IllegalArgumentException(sb2.toString());
                }
                constructor = constructor2;
            }
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            int length4 = parameterTypes.length;
            if (length4 == 0) {
                return (MediaList) constructor.newInstance(null);
            }
            if (indexOf < 0) {
                throw new IllegalArgumentException("no args found");
            }
            if (length4 != split.length) {
                int length5 = split.length;
                StringBuilder sb3 = new StringBuilder(62);
                sb3.append("Argument count mismatch: got ");
                sb3.append(length5);
                sb3.append(", expected ");
                sb3.append(length4);
                Log.e(LOGTAG, sb3.toString());
                return null;
            }
            Object[] objArr = new Object[length4];
            for (int i = 0; i < length4; i++) {
                String decode = Uri.decode(split[i]);
                if (decode.equals(NULL)) {
                    decode = null;
                }
                if (parameterTypes[i] == Long.TYPE) {
                    objArr[i] = Long.valueOf(decode);
                } else if (parameterTypes[i] == String.class) {
                    objArr[i] = decode;
                } else if (parameterTypes[i] == Integer.TYPE) {
                    objArr[i] = Integer.valueOf(decode);
                } else if (parameterTypes[i] == long[].class) {
                    objArr[i] = decodeLongsArg(decode);
                } else if (parameterTypes[i] == String[].class) {
                    objArr[i] = decodeStringsArg(decode);
                } else if (parameterTypes[i] == Boolean.TYPE) {
                    objArr[i] = Boolean.valueOf(decode);
                } else if (parameterTypes[i] == Uri.class) {
                    objArr[i] = decode == null ? null : Uri.parse(decode);
                } else if (parameterTypes[i] == SongData.class) {
                    objArr[i] = decode == null ? null : SongData.parseFromJson(decode);
                } else if (parameterTypes[i] == SongDataList.class) {
                    objArr[i] = decode == null ? null : SongDataList.parseFromJson(decode);
                } else if (parameterTypes[i] == Track.class) {
                    if (decode == null) {
                        parseFromJsonString = null;
                    } else {
                        parseFromJsonString = LegacyJsonUtils.parseFromJsonString(Track.class, decode);
                    }
                    objArr[i] = parseFromJsonString;
                } else if (parameterTypes[i] == ContainerDescriptor.class) {
                    objArr[i] = decode == null ? null : ContainerDescriptor.parseFromExportString(decode);
                } else if (parameterTypes[i] == ExplicitType.class) {
                    objArr[i] = decode == null ? ExplicitType.UNKNOWN : ExplicitType.valueOf(decode);
                }
            }
            return (MediaList) constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.e(LOGTAG, "Error thawing medialist", e);
            return null;
        }
    }

    static Class<MediaList> thawClass(String name) throws ClassNotFoundException {
        try {
            return (Class<? extends MediaList>) Class.forName(name);
        } catch (ClassNotFoundException e) {
            if (name.startsWith("com.android.music.")) {
                String valueOf = String.valueOf(name.substring("com.android.music.".length()));
                return (Class<? extends MediaList>) Class.forName(valueOf.length() != 0 ? "com.google.android.music.".concat(valueOf) : new String("com.google.android.music."));
            }
            throw e;
        }
    }

    public boolean isRewindingSongsAllowed() {
        return true;
    }

    public boolean isAlbumInfoExpandableInMediaPlayback() {
        return true;
    }

    @Deprecated
    public final String freeze() {
        String[] args = getArgs();
        if (args == null || args.length == 0) {
            return getClass().getName();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getName());
        for (String str : args) {
            sb.append(',');
            if (str == null) {
                str = NULL;
            }
            sb.append(Uri.encode(str));
        }
        return sb.toString();
    }

    public void dump(PrintWriter writer) {
        String valueOf = String.valueOf(getClass().getName());
        writer.println(valueOf.length() != 0 ? "  class=".concat(valueOf) : new String("  class="));
        String[] args = getArgs();
        if (args == null || args.length == 0) {
            return;
        }
        for (int i = 0; i < args.length; i++) {
            writer.print("    ");
            writer.print(i);
            writer.print(": ");
            String str = args[i];
            if (str == null) {
                writer.println("    <null>");
            } else {
                writer.println(str);
            }
        }
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        String arrays = Arrays.toString(getArgs());
        StringBuilder sb = new StringBuilder(String.valueOf(simpleName).length() + 2 + String.valueOf(arrays).length());
        sb.append(simpleName);
        sb.append(": ");
        sb.append(arrays);
        return sb.toString();
    }

    public int hashCode() {
        return freeze().hashCode();
    }

    public boolean equals(Object o) {
        if (o == null || !(o instanceof MediaList)) {
            return false;
        }
        if (o == this) {
            return true;
        }
        return ((MediaList) o).freeze().equals(freeze());
    }

    @Deprecated
    public String[] getArgs() {
        return new String[0];
    }

    public ContentIdentifier.Domain getDomain() {
        return this.mDomain;
    }

    public boolean getShouldFilter() {
        return this.mShouldFilter;
    }

    public boolean isDefaultDomain() {
        return this.mDomain == ContentIdentifier.Domain.DEFAULT;
    }

    public boolean isSharedDomain() {
        return this.mDomain == ContentIdentifier.Domain.SHARED;
    }

    public String getName(Context context) {
        return null;
    }

    public String getSecondaryName(Context context) {
        return null;
    }

    public long getAlbumId(Context context) {
        return -1L;
    }

    public long getArtistId(Context context) {
        return -1L;
    }

    public boolean supportsArt() {
        return false;
    }

    public String getDescription(Context context) {
        return null;
    }

    public boolean supportsRemoveFromLibrary() {
        return false;
    }

    public void removeFromLibrary(Context context) {
        throw new UnsupportedOperationException();
    }

    /* loaded from: classes2.dex */
    public static class DescriptionAttribution implements Parcelable {
        public static final Parcelable.Creator<DescriptionAttribution> CREATOR = new Parcelable.Creator<DescriptionAttribution>() { // from class: com.google.android.music.medialist.MediaList.DescriptionAttribution.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public DescriptionAttribution createFromParcel(Parcel in) {
                return new DescriptionAttribution(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public DescriptionAttribution[] newArray(int size) {
                return new DescriptionAttribution[size];
            }
        };
        public final String licenseTitle;
        public final String licenseUrl;
        public final String sourceTitle;
        public final String sourceUrl;

        public DescriptionAttribution(String sourceTitle, String sourceUrl, String licenseTitle, String licenseUrl) {
            this.sourceTitle = sourceTitle;
            this.sourceUrl = sourceUrl;
            this.licenseTitle = licenseTitle;
            this.licenseUrl = licenseUrl;
        }

        public DescriptionAttribution(Parcel in) {
            this.sourceTitle = in.readString();
            this.sourceUrl = in.readString();
            this.licenseTitle = in.readString();
            this.licenseUrl = in.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.sourceTitle);
            dest.writeString(this.sourceUrl);
            dest.writeString(this.licenseTitle);
            dest.writeString(this.licenseUrl);
        }
    }

    public DescriptionAttribution getDescriptionAttribution(Context context) {
        return null;
    }

    public String getStoreUrl() {
        return null;
    }

    public final Uri getFullContentUri(Context context) {
        Uri contentUri = getContentUri(context);
        if (contentUri == null) {
            return null;
        }
        return MusicContent.appendFilter(context, contentUri, this.mShouldFilter, this.mShouldIncludeExternal);
    }

    public DocumentId getSearchDocumentId(Context context) {
        return null;
    }

    public boolean mayIncludeExternalContent() {
        return this.mShouldIncludeExternal;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MediaCursor createMediaCursor(Context context, Cursor cursor) {
        return new MediaCursor(cursor);
    }

    public final MediaCursor getCursor(Context context, String[] cols) {
        return getCursor(context, cols, false);
    }

    public final MediaCursor getCursor(Context context, String[] cols, boolean isHighPriority) {
        Cursor createAsyncCursor = createAsyncCursor(context, cols, isHighPriority);
        if (createAsyncCursor == null) {
            createAsyncCursor = createSyncCursor(context, cols);
        }
        if (createAsyncCursor != null) {
            return createMediaCursor(context, createAsyncCursor);
        }
        return null;
    }

    protected Cursor createSyncCursor(Context context, String[] cols) {
        Uri contentUri = getContentUri(context);
        if (contentUri == null) {
            return null;
        }
        return MusicUtils.query(context, contentUri, cols, null, null, null, this.mShouldFilter, this.mShouldIncludeExternal);
    }

    protected AsyncCursor createAsyncCursor(Context context, String[] cols, boolean isHighPriority) {
        Uri contentUri = getContentUri(context);
        if (contentUri == null) {
            return null;
        }
        return new AsyncCursor(context, contentUri, cols, null, null, null, isHighPriority, this.mShouldFilter, this.mShouldIncludeExternal);
    }

    public final MediaCursor getSyncMediaCursor(Context context, String[] cols) {
        Cursor createSyncCursor = createSyncCursor(context, cols);
        if (createSyncCursor == null) {
            return null;
        }
        return createMediaCursor(context, createSyncCursor);
    }

    public Cursor getSongCursor(Context context, ContentIdentifier songId, String[] cols) {
        if (songId == null) {
            return null;
        }
        return MusicUtils.query(context, AudioContract.getAudioUri(songId.getId()), cols, null, null, null);
    }

    public boolean isEditable() {
        return false;
    }

    /* loaded from: classes2.dex */
    public static class MediaCursor extends CursorWrapper {
        private final Cursor mCursor;

        public MediaCursor(Cursor cursor) {
            super(cursor);
            if (cursor == null) {
                throw new RuntimeException("Wrapped cursor cannot be null");
            }
            this.mCursor = cursor;
        }

        public void moveItem(int from, int to) {
            throw new UnsupportedOperationException();
        }

        public boolean hasCount() {
            Cursor cursor = this.mCursor;
            if (cursor instanceof AsyncCursor) {
                return ((AsyncCursor) cursor).hasCount();
            }
            return true;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        AidlParcelable.writeHeader(dest, this);
        writeToParcelInternal(dest, flags);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void writeToParcelInternal(Parcel dest, int flags) {
        dest.writeSerializable(this.mDomain);
        ParcelUtils.writeBoolean(dest, this.mShouldFilter);
        ParcelUtils.writeBoolean(dest, this.mShouldIncludeExternal);
    }

    public boolean hasDifferentTrackArtists(Context context) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String encodeArg(long[] longs) {
        if (longs == null) {
            return NULL;
        }
        if (longs.length == 0) {
            return "";
        }
        return Longs.join(Character.toString(NUMERIC_ARRAY_DELIMITER), longs);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String encodeArg(String[] strings) {
        return MusicUtils.encodeStringArray(strings);
    }

    private static long[] decodeLongsArg(String encoded) {
        if (encoded == null || NULL.equals(encoded)) {
            return null;
        }
        if (encoded.length() == 0) {
            return new long[0];
        }
        String[] split = encoded.split(Character.toString(NUMERIC_ARRAY_DELIMITER));
        int length = split.length;
        long[] jArr = new long[split.length];
        for (int i = 0; i < length; i++) {
            jArr[i] = Long.parseLong(split[i]);
        }
        return jArr;
    }

    private static String[] decodeStringsArg(String encoded) {
        return MusicUtils.decodeStringArray(encoded);
    }

    public static <T> Parcelable.Creator<T> newParcelableCreator(Class<T> clazz) {
        return new AidlParcelable.Creator(clazz);
    }
}
