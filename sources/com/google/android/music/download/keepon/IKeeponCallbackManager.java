package com.google.android.music.download.keepon;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.aidl.BaseProxy;
import com.google.android.aidl.BaseStub;
import com.google.android.aidl.Codecs;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.IDownloadProgressListener;

/* loaded from: classes2.dex */
public interface IKeeponCallbackManager extends IInterface {
    boolean addDownloadProgressListener(ContentIdentifier songId, IDownloadProgressListener listener) throws RemoteException;

    void removeDownloadProgressListener(IDownloadProgressListener listener) throws RemoteException;

    void startDownloads(boolean userInitiated) throws RemoteException;

    /* loaded from: classes2.dex */
    public static abstract class Stub extends BaseStub implements IKeeponCallbackManager {
        public Stub() {
            super("com.google.android.music.download.keepon.IKeeponCallbackManager");
        }

        public static IKeeponCallbackManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface queryLocalInterface = obj.queryLocalInterface("com.google.android.music.download.keepon.IKeeponCallbackManager");
            if (queryLocalInterface instanceof IKeeponCallbackManager) {
                return (IKeeponCallbackManager) queryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // com.google.android.aidl.BaseStub
        protected boolean dispatchTransaction(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code == 1) {
                boolean addDownloadProgressListener = addDownloadProgressListener((ContentIdentifier) Codecs.createParcelable(data, ContentIdentifier.CREATOR), IDownloadProgressListener.Stub.asInterface(data.readStrongBinder()));
                reply.writeNoException();
                Codecs.writeBoolean(reply, addDownloadProgressListener);
            } else if (code == 2) {
                removeDownloadProgressListener(IDownloadProgressListener.Stub.asInterface(data.readStrongBinder()));
                reply.writeNoException();
            } else if (code == 3) {
                startDownloads(Codecs.createBoolean(data));
                reply.writeNoException();
            } else {
                return false;
            }
            return true;
        }

        /* loaded from: classes2.dex */
        public static class Proxy extends BaseProxy implements IKeeponCallbackManager {
            Proxy(IBinder remote) {
                super(remote, "com.google.android.music.download.keepon.IKeeponCallbackManager");
            }

            @Override // com.google.android.music.download.keepon.IKeeponCallbackManager
            public boolean addDownloadProgressListener(ContentIdentifier songId, IDownloadProgressListener listener) throws RemoteException {
                Parcel obtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
                Codecs.writeParcelable(obtainAndWriteInterfaceToken, songId);
                Codecs.writeStrongBinder(obtainAndWriteInterfaceToken, listener);
                Parcel transactAndReadException = transactAndReadException(1, obtainAndWriteInterfaceToken);
                boolean createBoolean = Codecs.createBoolean(transactAndReadException);
                transactAndReadException.recycle();
                return createBoolean;
            }

            @Override // com.google.android.music.download.keepon.IKeeponCallbackManager
            public void removeDownloadProgressListener(IDownloadProgressListener listener) throws RemoteException {
                Parcel obtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
                Codecs.writeStrongBinder(obtainAndWriteInterfaceToken, listener);
                transactAndReadExceptionReturnVoid(2, obtainAndWriteInterfaceToken);
            }

            @Override // com.google.android.music.download.keepon.IKeeponCallbackManager
            public void startDownloads(boolean userInitiated) throws RemoteException {
                Parcel obtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
                Codecs.writeBoolean(obtainAndWriteInterfaceToken, userInitiated);
                transactAndReadExceptionReturnVoid(3, obtainAndWriteInterfaceToken);
            }
        }
    }
}
