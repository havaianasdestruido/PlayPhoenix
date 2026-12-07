package com.google.android.music.wear;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.google.android.wearable.datatransfer.ConnectionService;
import com.google.common.base.Preconditions;
import com.google.common.io.ByteStreams;
import com.google.common.io.Closeables;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class WearDataTransferConnectionController {
    private final Executor mBackgroundExecutor;
    private final WearMusicDataProvider mDataProvider;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WearDataTransferConnectionController(WearMusicDataProvider dataProvider, Executor backgroundExecutor) {
        this.mDataProvider = (WearMusicDataProvider) Preconditions.checkNotNull(dataProvider, "dataProvider cannot be null");
        this.mBackgroundExecutor = (Executor) Preconditions.checkNotNull(backgroundExecutor, "backgroundExecutor cannot be null");
    }

    public ConnectionService.OpenFileDescriptorResult openFileDescriptor(String resourcePath) {
        if (Log.isLoggable("WearTransferController", 3)) {
            String valueOf = String.valueOf(resourcePath);
            Log.d("WearTransferController", valueOf.length() != 0 ? "Open connection with path: ".concat(valueOf) : new String("Open connection with path: "));
        }
        String[] split = resourcePath.split("/");
        if (split.length != 2) {
            String valueOf2 = String.valueOf(resourcePath);
            Log.e("WearTransferController", valueOf2.length() != 0 ? "Malformed path: ".concat(valueOf2) : new String("Malformed path: "));
            return ConnectionService.OpenFileDescriptorResult.forFailure(0);
        }
        String str = split[0];
        try {
            long parseLong = Long.parseLong(split[1]);
            if ("tracks".equals(str)) {
                return getFdForTrack(parseLong);
            }
            if (!"artwork".equals(str)) {
                String valueOf3 = String.valueOf(resourcePath);
                Log.e("WearTransferController", valueOf3.length() != 0 ? "Unknown entity type: ".concat(valueOf3) : new String("Unknown entity type: "));
                return ConnectionService.OpenFileDescriptorResult.forFailure(0);
            }
            return getFdForArtwork(parseLong);
        } catch (NumberFormatException e) {
            String valueOf4 = String.valueOf(resourcePath);
            Log.e("WearTransferController", valueOf4.length() != 0 ? "Malformed entity ID: ".concat(valueOf4) : new String("Malformed entity ID: "));
            return ConnectionService.OpenFileDescriptorResult.forFailure(0);
        }
    }

    private ConnectionService.OpenFileDescriptorResult getFdForTrack(long trackId) {
        InputStream decryptedInputStream = this.mDataProvider.getDecryptedInputStream(trackId);
        if (decryptedInputStream == null) {
            return ConnectionService.OpenFileDescriptorResult.forFailure(0);
        }
        StringBuilder sb = new StringBuilder(26);
        sb.append("track ");
        sb.append(trackId);
        return createFdForInputStream(decryptedInputStream, sb.toString());
    }

    private ConnectionService.OpenFileDescriptorResult getFdForArtwork(long artworkId) {
        ParcelFileDescriptor artworkFile = this.mDataProvider.getArtworkFile(artworkId);
        if (artworkFile != null) {
            return ConnectionService.OpenFileDescriptorResult.forSuccess(artworkFile);
        }
        StringBuilder sb = new StringBuilder(51);
        sb.append("Artwork file doesn't exist for ");
        sb.append(artworkId);
        Log.e("WearTransferController", sb.toString());
        return ConnectionService.OpenFileDescriptorResult.forFailure(0);
    }

    private ConnectionService.OpenFileDescriptorResult createFdForInputStream(InputStream inputStream, String description) {
        try {
            ParcelFileDescriptor[] createPipe = ParcelFileDescriptor.createPipe();
            ParcelFileDescriptor parcelFileDescriptor = createPipe[0];
            this.mBackgroundExecutor.execute(new StreamCopyRunnable(inputStream, new ParcelFileDescriptor.AutoCloseOutputStream(createPipe[1]), description));
            return ConnectionService.OpenFileDescriptorResult.forSuccess(parcelFileDescriptor);
        } catch (IOException e) {
            Log.e("WearTransferController", "Failed to open PFD pipe", e);
            return ConnectionService.OpenFileDescriptorResult.forFailure(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class StreamCopyRunnable implements Runnable {
        private final String mDescription;
        private final InputStream mInputStream;
        private final OutputStream mOutputStream;

        public StreamCopyRunnable(InputStream inputStream, OutputStream outputStream, String description) {
            this.mInputStream = (InputStream) Preconditions.checkNotNull(inputStream, "inputStream cannot be null");
            this.mOutputStream = (OutputStream) Preconditions.checkNotNull(outputStream, "outputStream cannot be null");
            this.mDescription = (String) Preconditions.checkNotNull(description, "description cannot be null");
        }

        @Override // java.lang.Runnable
        public void run() {
            IOException e = null;
            String valueOf;
            String str;
            String str2;
            try {
                try {
                    ByteStreams.copy(this.mInputStream, this.mOutputStream);
                    Closeables.closeQuietly(this.mInputStream);
                    try {
                        this.mOutputStream.close();
                    } catch (IOException e_caught) {
                        e_caught = e_caught;
                        valueOf = String.valueOf(this.mDescription);
                        if (valueOf.length() == 0) {
                            str = new String("IOException while closing output stream for ");
                            str2 = str;
                            Log.e("WearTransferController", str2, e_caught);
                        }
                        str2 = "IOException while closing output stream for ".concat(valueOf);
                        Log.e("WearTransferController", str2, e_caught);
                    }
                } catch (IOException e2) {
                    String str3 = this.mDescription;
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 40);
                    sb.append("Exception when copying ");
                    sb.append(str3);
                    sb.append(" to output stream");
                    Log.e("WearTransferController", sb.toString(), e2);
                    Closeables.closeQuietly(this.mInputStream);
                    try {
                        this.mOutputStream.close();
                    } catch (IOException e3) {
                        valueOf = String.valueOf(this.mDescription);
                        if (valueOf.length() == 0) {
                            str = new String("IOException while closing output stream for ");
                            str2 = str;
                            Log.e("WearTransferController", str2, e);
                        }
                        str2 = "IOException while closing output stream for ".concat(valueOf);
                        Log.e("WearTransferController", str2, e);
                    }
                }
            } catch (Throwable th) {
                Closeables.closeQuietly(this.mInputStream);
                try {
                    this.mOutputStream.close();
                } catch (IOException e4) {
                    String valueOf2 = String.valueOf(this.mDescription);
                    Log.e("WearTransferController", valueOf2.length() != 0 ? "IOException while closing output stream for ".concat(valueOf2) : new String("IOException while closing output stream for "), e4);
                }
                throw th;
            }
        }
    }
}
