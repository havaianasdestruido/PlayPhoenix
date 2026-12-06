package com.google.android.music.download;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.aidl.BaseProxy;
import com.google.android.aidl.BaseStub;
import com.google.android.aidl.Codecs;

/* loaded from: classes.dex */
public interface IDownloadProgressListener extends IInterface {
    void onDownloadProgress(DownloadProgress progress) throws RemoteException;

    /* loaded from: classes.dex */
    public static abstract class Stub extends BaseStub implements IDownloadProgressListener {
        public Stub() {
            super("com.google.android.music.download.IDownloadProgressListener");
        }

        public static IDownloadProgressListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface queryLocalInterface = obj.queryLocalInterface("com.google.android.music.download.IDownloadProgressListener");
            if (queryLocalInterface instanceof IDownloadProgressListener) {
                return (IDownloadProgressListener) queryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // com.google.android.aidl.BaseStub
        protected boolean dispatchTransaction(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code == 1) {
                onDownloadProgress((DownloadProgress) Codecs.createParcelable(data, DownloadProgress.CREATOR));
                reply.writeNoException();
                return true;
            }
            return false;
        }

        /* loaded from: classes.dex */
        public static class Proxy extends BaseProxy implements IDownloadProgressListener {
            Proxy(IBinder remote) {
                super(remote, "com.google.android.music.download.IDownloadProgressListener");
            }

            @Override // com.google.android.music.download.IDownloadProgressListener
            public void onDownloadProgress(DownloadProgress progress) throws RemoteException {
                Parcel obtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
                Codecs.writeParcelable(obtainAndWriteInterfaceToken, progress);
                transactAndReadExceptionReturnVoid(1, obtainAndWriteInterfaceToken);
            }
        }
    }
}
