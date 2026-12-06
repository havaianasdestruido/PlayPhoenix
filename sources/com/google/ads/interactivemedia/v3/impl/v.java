package com.google.ads.interactivemedia.v3.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.google.ads.interactivemedia.v3.impl.data.CompanionData;
import java.io.IOException;
import java.net.URL;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class v extends ImageView implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private final CompanionData f164a;
    private final x b;
    private final String c;

    public v(Context context, x xVar, CompanionData companionData, String str) {
        super(context);
        this.b = xVar;
        this.f164a = companionData;
        this.c = str;
        setOnClickListener(this);
    }

    Bitmap a(String str) throws IOException {
        return BitmapFactory.decodeStream(new URL(str).openConnection().getInputStream());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.ads.interactivemedia.v3.impl.v$1] */
    public void a() {
        new AsyncTask<Void, Void, Bitmap>() { // from class: com.google.ads.interactivemedia.v3.impl.v.1

            /* renamed from: a  reason: collision with root package name */
            Exception f165a = null;

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* renamed from: a */
            public Bitmap doInBackground(Void... voidArr) {
                try {
                    return v.this.a(v.this.f164a.src());
                } catch (IOException e) {
                    this.f165a = e;
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* renamed from: a */
            public void onPostExecute(Bitmap bitmap) {
                if (bitmap == null) {
                    String valueOf = String.valueOf(v.this.f164a.src());
                    String valueOf2 = String.valueOf(this.f165a);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 33 + String.valueOf(valueOf2).length());
                    sb.append("Loading image companion ");
                    sb.append(valueOf);
                    sb.append(" failed: ");
                    sb.append(valueOf2);
                    Log.e("IMASDK", sb.toString());
                    return;
                }
                v.this.b();
                v.this.setImageBitmap(bitmap);
            }
        }.execute(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        this.b.a(this.f164a.companionId(), this.c);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.b.d(this.f164a.clickThroughUrl());
    }
}
