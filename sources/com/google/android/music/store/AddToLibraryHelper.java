package com.google.android.music.store;

import android.content.Context;
import android.widget.Toast;
import com.google.android.music.R;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.ExternalSongList;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.medialist.NautilusRadioStationSongList;
import com.google.android.music.medialist.RadioStationSongList;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.AutoValue_AddToLibraryHelper_Result;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class AddToLibraryHelper {

    /* loaded from: classes2.dex */
    public static abstract class Result {

        /* loaded from: classes2.dex */
        public static abstract class Builder {
            public abstract Result build();

            public abstract Builder setErrorMessage(String errorMessage);

            public abstract Builder setInformationalMessage(String informationalMessage);

            public abstract Builder setOperationWasSuccessful(boolean operationWasSuccessful);
        }

        public abstract String getErrorMessage();

        public abstract String getInformationalMessage();

        public abstract boolean getOperationWasSuccessful();

        public static Builder newBuilder() {
            return new AutoValue_AddToLibraryHelper_Result.Builder();
        }

        public void showAnyMessageAsToast(final Context context) {
            String errorMessage = getErrorMessage();
            if (errorMessage == null) {
                errorMessage = getInformationalMessage();
            }
            if (errorMessage != null) {
                final String finalErrorMessage = errorMessage;
                MusicUtils.runOnUiThread(new Runnable() { // from class: com.google.android.music.store.AddToLibraryHelper.Result.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (MusicUtils.isContextValid(context)) {
                            Toast.makeText(context, finalErrorMessage, 0).show();
                        }
                    }
                }, context);
            }
        }
    }

    public static Result addToLibrary(final Context context, final MediaList medialist) {
        if (medialist == null) {
            Log.w("ActionButton", "MediaList is null");
            return Result.newBuilder().setOperationWasSuccessful(false).build();
        } else if (medialist instanceof NautilusRadioStationSongList) {
            NautilusRadioStationSongList nautilusRadioStationSongList = (NautilusRadioStationSongList) medialist;
            long radioIdIfAvailable = MusicContent.RadioStations.getRadioIdIfAvailable(context, nautilusRadioStationSongList.getNautilusId(), nautilusRadioStationSongList.getRadioStationSeedType());
            if (!(radioIdIfAvailable != -1 ? MusicContent.RadioStations.addRadioToLibrary(context.getContentResolver(), radioIdIfAvailable) : false)) {
                return newCouldNotAddToLibraryResult(context);
            }
            return newAddedRadioToLibraryResult(context, medialist);
        } else if (medialist instanceof ExternalSongList) {
            long[] addToStore = ((ExternalSongList) medialist).addToStore(context, true);
            if (addToStore == null || addToStore.length == 0) {
                return newCouldNotAddToLibraryResult(context);
            }
            int length = addToStore.length;
            return Result.newBuilder().setOperationWasSuccessful(true).setInformationalMessage(context.getResources().getQuantityString(R.plurals.NNNtrackstolibrary, length, Integer.valueOf(length))).build();
        } else if (!(medialist instanceof RadioStationSongList)) {
            Log.wtf("ActionButton", "The MediaList was not ExternalSongList");
            return Result.newBuilder().setOperationWasSuccessful(false).build();
        } else if (!MusicContent.RadioStations.addRadioToLibrary(context.getContentResolver(), ((RadioStationSongList) medialist).getId())) {
            return newCouldNotAddToLibraryResult(context);
        } else {
            return newAddedRadioToLibraryResult(context, medialist);
        }
    }

    private static Result newCouldNotAddToLibraryResult(Context context) {
        return Result.newBuilder().setOperationWasSuccessful(false).setErrorMessage(context.getString(R.string.could_not_add_to_library)).build();
    }

    private static Result newAddedRadioToLibraryResult(Context context, MediaList mediaList) {
        int i;
        Object obj = new Object();
        try {
            boolean displayRadioAsInstantMix = MusicPreferences.getMusicPreferences(context, obj).displayRadioAsInstantMix();
            MusicPreferences.releaseMusicPreferences(obj);
            Result.Builder operationWasSuccessful = Result.newBuilder().setOperationWasSuccessful(true);
            if (displayRadioAsInstantMix) {
                i = R.string.instant_mix_added_to_library;
            } else {
                i = R.string.radio_added_to_library;
            }
            return operationWasSuccessful.setInformationalMessage(context.getString(i, mediaList.getName(context))).build();
        } catch (Throwable th) {
            MusicPreferences.releaseMusicPreferences(obj);
            throw th;
        }
    }
}
