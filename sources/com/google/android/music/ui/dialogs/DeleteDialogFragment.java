package com.google.android.music.ui.dialogs;

import android.app.Dialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.FragmentActivity;
import android.support.v7.app.AlertDialog;
import android.text.Html;
import com.google.android.gsf.Gservices;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class DeleteDialogFragment extends DialogFragment {
    private long mDeleteId;
    private Document.Type mDeleteType;
    private String mDialogTitle;
    private String mMessage;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.dialogs.DeleteDialogFragment$3  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$document$Document$Type;

        static {
            int[] iArr = new int[Document.Type.values().length];
            $SwitchMap$com$google$android$music$document$Document$Type = iArr;
            try {
                iArr[Document.Type.PLAYLIST.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.RADIO.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.TRACK.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    public static DeleteDialogFragment newInstance(Context context, Document doc, boolean hasRemote) {
        Bundle deletePlaylistOrRadioArguments;
        int i = AnonymousClass3.$SwitchMap$com$google$android$music$document$Document$Type[doc.getType().ordinal()];
        if (i == 1 || i == 2) {
            deletePlaylistOrRadioArguments = getDeletePlaylistOrRadioArguments(context, doc);
        } else {
            deletePlaylistOrRadioArguments = i != 3 ? null : getDeleteTrackArguments(context, doc, hasRemote);
        }
        if (deletePlaylistOrRadioArguments == null) {
            String valueOf = String.valueOf(doc.getType());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 26);
            sb.append("Unsupported document type=");
            sb.append(valueOf);
            throw new IllegalArgumentException(sb.toString());
        }
        DeleteDialogFragment deleteDialogFragment = new DeleteDialogFragment();
        deleteDialogFragment.setArguments(deletePlaylistOrRadioArguments);
        return deleteDialogFragment;
    }

    private static Bundle getDeletePlaylistOrRadioArguments(Context context, Document doc) {
        String string;
        boolean z = doc.getType() == Document.Type.PLAYLIST || doc.getType() == Document.Type.RADIO;
        String valueOf = String.valueOf(doc.getType());
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
        sb.append("invalid doc type: ");
        sb.append(valueOf);
        Preconditions.checkArgument(z, sb.toString());
        String title = doc.getTitle();
        if (doc.getType() == Document.Type.PLAYLIST && doc.getPlaylistType() == 71) {
            string = context.getString(R.string.playlist_unsubscribe_confirmation, title);
        } else {
            string = context.getString(R.string.confirm_delete_local_only, title);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("deleteType", doc.getType().ordinal());
        bundle.putLong("deleteId", doc.getId());
        bundle.putString("message", string);
        return bundle;
    }

    private static Bundle getDeleteTrackArguments(Context context, Document doc, boolean hasRemote) {
        String string;
        boolean z = doc.getType() == Document.Type.TRACK;
        String valueOf = String.valueOf(doc.getType());
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 66);
        sb.append("getDeleteTrackArguments only handles deleting tracks, was given a ");
        sb.append(valueOf);
        Preconditions.checkArgument(z, sb.toString());
        String title = doc.getTitle();
        String artistName = doc.getArtistName();
        boolean z2 = Gservices.getBoolean(context.getContentResolver(), "music_enable_tracks_upsync_deletion", false);
        String str = null;
        Resources resources = context.getResources();
        if (hasRemote && !z2) {
            string = resources.getString(R.string.confirm_delete_has_remote, title);
        } else if (hasRemote) {
            str = resources.getString(R.string.dialog_delete_title);
            string = Html.fromHtml(String.format("<b>%s<br/>%s</b><br/><br/>%s", title, artistName, resources.getString(R.string.dialog_delete_message))).toString();
        } else {
            string = resources.getString(R.string.confirm_delete_local_only, title);
        }
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString("dialogTitle", str);
        }
        bundle.putString("message", string);
        bundle.putInt("deleteType", Document.Type.TRACK.ordinal());
        bundle.putLong("deleteId", doc.getId());
        return bundle;
    }

    private void initFromArgs() {
        Bundle arguments = getArguments();
        if (arguments.containsKey("dialogTitle")) {
            String string = arguments.getString("dialogTitle");
            this.mDialogTitle = string;
            Preconditions.checkNotNull(string, "dialog title must not be null if provided");
        }
        Preconditions.checkArgument(arguments.containsKey("message"));
        this.mMessage = arguments.getString("message");
        Preconditions.checkArgument(arguments.containsKey("deleteType"));
        this.mDeleteType = Document.Type.fromOrdinal(arguments.getInt("deleteType"));
        Preconditions.checkArgument(arguments.containsKey("deleteId"));
        this.mDeleteId = arguments.getLong("deleteId");
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initFromArgs();
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        final FragmentActivity activity = (FragmentActivity) getActivity();
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle(this.mDialogTitle);
        builder.setMessage(this.mMessage);
        builder.setPositiveButton(activity.getString(17039370), new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.dialogs.DeleteDialogFragment.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DeleteDialogFragment.this.onOkClicked(activity);
            }
        });
        builder.setNegativeButton(activity.getString(17039360), (DialogInterface.OnClickListener) null);
        return builder.create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onOkClicked(final Context context) {
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.dialogs.DeleteDialogFragment.2
            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                if (MusicUtils.isContextValid(context)) {
                    ContentResolver contentResolver = context.getContentResolver();
                    int i = AnonymousClass3.$SwitchMap$com$google$android$music$document$Document$Type[DeleteDialogFragment.this.mDeleteType.ordinal()];
                    Uri audioUri = i != 1 ? i != 2 ? i != 3 ? null : AudioContract.getAudioUri(DeleteDialogFragment.this.mDeleteId) : MusicContent.RadioStations.getRadioStationUri(DeleteDialogFragment.this.mDeleteId) : MusicContent.Playlists.getPlaylistUri(DeleteDialogFragment.this.mDeleteId);
                    Preconditions.checkNotNull(audioUri);
                    contentResolver.delete(audioUri, null, null);
                }
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                DeleteDialogFragment.this.dismiss();
            }
        });
    }
}
