package com.google.a.a;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.UUID;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public abstract class d implements c {

    /* renamed from: a  reason: collision with root package name */
    protected MotionEvent f22a;
    protected DisplayMetrics b;
    protected i c;
    private j d;

    protected abstract void b(Context context);

    protected abstract void c(Context context);

    /* JADX INFO: Access modifiers changed from: protected */
    public d(Context context, i iVar, j jVar) {
        this.c = iVar;
        this.d = jVar;
        try {
            this.b = context.getResources().getDisplayMetrics();
        } catch (UnsupportedOperationException e) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            this.b = displayMetrics;
            displayMetrics.density = 1.0f;
        }
    }

    @Override // com.google.a.a.c
    public String a(Context context) {
        return a(context, null, false);
    }

    @Override // com.google.a.a.c
    public String a(Context context, String str) {
        return a(context, str, true);
    }

    private String a(Context context, String str, boolean z) {
        byte[] b;
        try {
            synchronized (this) {
                a();
                if (z) {
                    c(context);
                } else {
                    b(context);
                }
                b = b();
            }
            if (b.length == 0) {
                return Integer.toString(5);
            }
            return a(b, str);
        } catch (UnsupportedEncodingException e) {
            return Integer.toString(7);
        } catch (IOException e2) {
            return Integer.toString(3);
        } catch (NoSuchAlgorithmException e3) {
            return Integer.toString(7);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(int i, long j) throws IOException {
        this.d.a(i, j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(int i, String str) throws IOException {
        this.d.a(i, str);
    }

    private void a() {
        this.d.a();
    }

    private byte[] b() throws IOException {
        return this.d.b();
    }

    String a(byte[] bArr, String str) throws NoSuchAlgorithmException, UnsupportedEncodingException, IOException {
        byte[] array;
        if (bArr.length > 239) {
            a();
            a(20, 1L);
            bArr = b();
        }
        if (bArr.length < 239) {
            byte[] bArr2 = new byte[239 - bArr.length];
            new SecureRandom().nextBytes(bArr2);
            array = ByteBuffer.allocate(240).put((byte) bArr.length).put(bArr).put(bArr2).array();
        } else {
            array = ByteBuffer.allocate(240).put((byte) bArr.length).put(bArr).array();
        }
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        messageDigest.update(array);
        byte[] array2 = ByteBuffer.allocate(256).put(messageDigest.digest()).put(array).array();
        byte[] bArr3 = new byte[256];
        new b().a(array2, bArr3);
        if (str != null && str.length() > 0) {
            a(str, bArr3);
        }
        return this.c.a(bArr3, true);
    }

    void a(String str, byte[] bArr) throws UnsupportedEncodingException {
        if (str.length() > 32) {
            str = str.substring(0, 32);
        }
        new com.google.d.a.a(str.getBytes("UTF-8")).a(bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String a(String str) {
        if (str != null && str.matches("^[a-fA-F0-9]{8}-([a-fA-F0-9]{4}-){3}[a-fA-F0-9]{12}$")) {
            UUID fromString = UUID.fromString(str);
            byte[] bArr = new byte[16];
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            wrap.putLong(fromString.getMostSignificantBits());
            wrap.putLong(fromString.getLeastSignificantBits());
            return this.c.a(bArr, true);
        }
        return str;
    }
}
