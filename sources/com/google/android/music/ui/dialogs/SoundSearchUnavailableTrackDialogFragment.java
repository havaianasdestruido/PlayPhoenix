package com.google.android.music.ui.dialogs;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.support.v7.app.AlertDialog;
import android.text.Html;
import android.text.TextUtils;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.purchase.Finsky;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class SoundSearchUnavailableTrackDialogFragment extends DialogFragment {
    private Document mDocument;

    public static SoundSearchUnavailableTrackDialogFragment newInstance(Document document) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("document", document);
        SoundSearchUnavailableTrackDialogFragment soundSearchUnavailableTrackDialogFragment = new SoundSearchUnavailableTrackDialogFragment();
        soundSearchUnavailableTrackDialogFragment.setArguments(bundle);
        return soundSearchUnavailableTrackDialogFragment;
    }

    private void initFromArgs() {
        Bundle arguments = getArguments();
        Preconditions.checkArgument(arguments.containsKey("document"), "Document must be provided to instantiate dialog");
        Document document = (Document) arguments.getParcelable("document");
        this.mDocument = document;
        Preconditions.checkState(!TextUtils.isEmpty(document.getTitle()), "Document title must not be empty");
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initFromArgs();
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(R.string.non_streamable_sound_search_result_dialog_title);
        String string = getResources().getString(R.string.non_streamable_sound_search_result_dialog_explanation, this.mDocument.getTitle());
        if (this.mDocument.isAvailableForPurchase()) {
            String valueOf = String.valueOf(String.valueOf(string).concat(" "));
            String valueOf2 = String.valueOf(getResources().getString(R.string.non_streamable_sound_search_result_dialog_purchase_explanation));
            string = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
        }
        builder.setMessage(Html.fromHtml(string));
        if (this.mDocument.isAvailableForPurchase() && !TextUtils.isEmpty(this.mDocument.getTrackMetajamId()) && !TextUtils.isEmpty(this.mDocument.getAlbumMetajamId())) {
            builder.setPositiveButton(R.string.non_streamable_sound_search_result_dialog_play_store_button, new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.dialogs.SoundSearchUnavailableTrackDialogFragment.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    Finsky.startBuyTrackActivity(SoundSearchUnavailableTrackDialogFragment.this.getContext(), SoundSearchUnavailableTrackDialogFragment.this.mDocument.getTrackMetajamId(), SoundSearchUnavailableTrackDialogFragment.this.mDocument.getAlbumMetajamId());
                    SoundSearchUnavailableTrackDialogFragment.this.dismiss();
                }
            });
        }
        builder.setNegativeButton(R.string.positive_button_text, new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.dialogs.SoundSearchUnavailableTrackDialogFragment.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                SoundSearchUnavailableTrackDialogFragment.this.dismiss();
            }
        });
        AlertDialog create = builder.create();
        create.setCanceledOnTouchOutside(true);
        return create;
    }
}
