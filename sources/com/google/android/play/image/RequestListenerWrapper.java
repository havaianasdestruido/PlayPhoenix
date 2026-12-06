package com.google.android.play.image;

import android.graphics.Bitmap;
import com.android.volley.Request;
import com.google.android.play.image.BitmapLoader;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class RequestListenerWrapper {
    private final List<BitmapLoader.BitmapContainer> mBitmapContainers;
    private Request<?> mRequest;
    private Bitmap mResponseBitmap;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestListenerWrapper(Request<?> request, BitmapLoader.BitmapContainer container) {
        ArrayList arrayList = new ArrayList();
        this.mBitmapContainers = arrayList;
        this.mRequest = request;
        arrayList.add(container);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Request<?> getRequest() {
        return this.mRequest;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setResponseBitmap(Bitmap responseBitmap) {
        this.mResponseBitmap = responseBitmap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bitmap getResponseBitmap() {
        return this.mResponseBitmap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<BitmapLoader.BitmapContainer> getBitmapContainers() {
        return this.mBitmapContainers;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addHandler(BitmapLoader.BitmapContainer container) {
        this.mBitmapContainers.add(container);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean removeHandlerAndCancelIfNecessary(BitmapLoader.BitmapContainer container) {
        this.mBitmapContainers.remove(container);
        if (this.mBitmapContainers.size() == 0) {
            Request<?> request = this.mRequest;
            if (request != null) {
                request.cancel();
                this.mRequest = null;
                return true;
            }
            return true;
        }
        return false;
    }
}
