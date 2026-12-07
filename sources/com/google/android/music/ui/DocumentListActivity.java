package com.google.android.music.ui;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.music.document.Document;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.ui.common.DocumentListFragment;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class DocumentListActivity extends BaseActivity {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        setTitle(intent.getStringExtra("title"));
        if (getContent() == null) {
            int intExtra = intent.getIntExtra("docType", -1);
            if (intExtra == -1) {
                Log.w("DocumentListActivity", "Document type not specified");
                finish();
                return;
            }
            Document.Type type = Document.Type.values()[intExtra];
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("documentList");
            if (parcelableArrayListExtra == null) {
                Log.w("DocumentListActivity", "Document list not specified");
                finish();
                return;
            }
            boolean booleanExtra = intent.getBooleanExtra("isEmulatedRadio", false);
            replaceContent(DocumentListFragment.newInstance(parcelableArrayListExtra, type, intent.getBooleanExtra("playAll", false), (ContainerDescriptor) IntentUtils.getParcelable(intent, "containerDescriptor"), booleanExtra, intent.getBooleanExtra("isVideoMutant", false), getNavBarSectionFromIntent(intent), intent.getStringExtra("collectionId"), intent.getBooleanExtra("enablePhll", true)), false);
        }
    }

    private PlayMusicLogClient.PlaylogMusicClientExtension.Section getNavBarSectionFromIntent(Intent i) {
        return PlayMusicLogClient.PlaylogMusicClientExtension.Section.forNumber(i.getIntExtra("navBarSection", 0));
    }

    public static final Intent buildStartIntent(Context context, String title, ArrayList<Document> docList, Document.Type type, boolean isEmulatedRadio, boolean playAll, ContainerDescriptor containerDescriptor, boolean isVideoMutant, PlayMusicLogClient.PlaylogMusicClientExtension.Section navBarSection, String collectionId, boolean enablePhll) {
        if (docList != null && docList.size() > 150) {
            ArrayList<Document> arrayList = new ArrayList<>();
            arrayList.addAll(docList);
            arrayList.subList(150, arrayList.size()).clear();
            docList = arrayList;
        }
        Intent intent = new Intent(context, DocumentListActivity.class);
        intent.putExtra("title", title);
        intent.putParcelableArrayListExtra("documentList", docList);
        intent.putExtra("docType", type.ordinal());
        intent.putExtra("isEmulatedRadio", isEmulatedRadio);
        intent.putExtra("playAll", playAll);
        IntentUtils.setParcelable(intent, "containerDescriptor", containerDescriptor);
        intent.putExtra("isVideoMutant", isVideoMutant);
        intent.putExtra("navBarSection", navBarSection.getNumber());
        intent.putExtra("collectionId", collectionId);
        intent.putExtra("enablePhll", enablePhll);
        return intent;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // com.google.android.music.ui.BaseActivity
    protected boolean useActionBarHamburger() {
        return false;
    }
}
