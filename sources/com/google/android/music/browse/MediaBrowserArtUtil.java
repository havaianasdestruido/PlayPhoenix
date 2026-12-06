package com.google.android.music.browse;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.support.v4.content.ContextCompat;
import android.support.v7.content.res.AppCompatResources;
import android.util.Log;
import com.google.android.music.R;
import com.google.common.base.Preconditions;

/* loaded from: classes.dex */
public final class MediaBrowserArtUtil {

    /* loaded from: classes.dex */
    public static abstract class ConfigData {
        public abstract int folderType();

        public abstract int iconId();

        public abstract int mediaItemType();

        public static ConfigData create(int iconId, int folderType, int mediaItemType) {
            return new AutoValue_MediaBrowserArtUtil_ConfigData(iconId, folderType, mediaItemType);
        }
    }

    public static Bitmap getRecentsBitmap(Context context, int uiModeType) {
        return getBitmapByResourceId(context, resolveConfig("recents").iconId(), uiModeType, null, null, false);
    }

    public static Bitmap getMyLibraryBitmap(Context context, int uiModeType) {
        return getBitmapByResourceId(context, resolveConfig("my_library").iconId(), uiModeType, null, null, false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ConfigData resolveConfig(String config) {
        char c;
        int i;
        int i2 = 0;
        int i3 = 7;
        switch (config.hashCode()) {
            case -1719598202:
                if (config.equals("driving_situation")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -1415163932:
                if (config.equals("albums")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1374327512:
                if (config.equals("my_library")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -732362228:
                if (config.equals("artists")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 108270587:
                if (config.equals("radio")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 227593663:
                if (config.equals("working_out_situation")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 874228830:
                if (config.equals("listen_now")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 1082295672:
                if (config.equals("recents")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 1816596733:
                if (config.equals("allsongs")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1879474642:
                if (config.equals("playlist")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 2042219538:
                if (config.equals("podcast_series")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                i = R.drawable.ic_mbs_white_album;
                i2 = 2;
                break;
            case 1:
                i = R.drawable.ic_mbs_white_artist;
                i2 = 3;
                break;
            case 2:
                i = R.drawable.ic_mbs_white_music_note;
                i2 = 1;
                break;
            case 3:
                i = R.drawable.ic_mbs_white_playlist;
                i2 = 5;
                break;
            case 4:
                i = R.drawable.ic_mbs_white_radio;
                break;
            case 5:
                i = R.drawable.ic_mbs_white_home;
                i3 = 0;
                break;
            case 6:
                i = R.drawable.ic_mbs_white_history;
                break;
            case 7:
                i = R.drawable.ic_mbs_white_direction_run;
                i3 = 0;
                break;
            case '\b':
                i = R.drawable.ic_mbs_white_library_music;
                break;
            case '\t':
                i = R.drawable.ic_mbs_white_directions_car;
                i3 = 0;
                break;
            case '\n':
                i = R.drawable.ic_mbs_white_podcast;
                i3 = 0;
                break;
            default:
                i = R.drawable.ic_mbs_white_music_note;
                i3 = 0;
                break;
        }
        return ConfigData.create(i, i2, i3);
    }

    public static Bitmap getBitmapByResourceId(Context context, int iconId, int uiModeType, Integer iconSize, LayerDrawable circleIcon, boolean isTopLevelIcon) {
        Drawable drawable = AppCompatResources.getDrawable(context, iconId);
        if (drawable == null) {
            Log.e("MediaBrowserArt", "Failed to retrieve icon drawable.");
            return null;
        }
        Resources resources = context.getResources();
        int i = 0;
        if (uiModeType == 6) {
            if (circleIcon == null) {
                circleIcon = (LayerDrawable) resources.getDrawable(R.drawable.mbs_browse_icon_bg_watch, null);
            }
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mbs_browse_icon_size_watch);
            circleIcon.setDrawableByLayerId(R.id.icon, drawable);
            return createBitmapFromDrawable(dimensionPixelSize, dimensionPixelSize, circleIcon, 0);
        }
        if (iconSize == null) {
            iconSize = Integer.valueOf(resources.getDimensionPixelSize(R.dimen.mbs_browse_icon_size));
        }
        drawable.setTint(ContextCompat.getColor(context, R.color.mbs_icon_color));
        if (MediaBrowserService.isTvUiMode(resources) && isTopLevelIcon) {
            i = (iconSize.intValue() - resources.getDimensionPixelSize(R.dimen.mbs_browse_icon_tv_size)) / 2;
        }
        return createBitmapFromDrawable(iconSize.intValue(), iconSize.intValue(), drawable, i);
    }

    private static Bitmap createBitmapFromDrawable(int width, int height, Drawable drawable, int iconMargin) {
        Preconditions.checkArgument(iconMargin >= 0, "'iconMargin' must have positive value or 0");
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setFilterBitmap(true);
        drawable.setBounds(iconMargin, iconMargin, canvas.getWidth() - iconMargin, canvas.getHeight() - iconMargin);
        drawable.draw(canvas);
        return createBitmap;
    }
}
