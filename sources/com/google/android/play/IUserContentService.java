package com.google.android.play;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.aidl.BaseStub;
import java.util.List;

/* loaded from: classes2.dex */
public interface IUserContentService extends IInterface {
    List<Bundle> getDocuments(int dataTypeToFetch, int numItemsToReturn) throws RemoteException;

    /* loaded from: classes2.dex */
    public static abstract class Stub extends BaseStub implements IUserContentService {
        public Stub() {
            super("com.google.android.play.IUserContentService");
        }

        @Override // com.google.android.aidl.BaseStub
        protected boolean dispatchTransaction(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code == 1) {
                List<Bundle> documents = getDocuments(data.readInt(), data.readInt());
                reply.writeNoException();
                reply.writeTypedList(documents);
                return true;
            }
            return false;
        }
    }
}
