package com.google.android.music.dial;

import android.util.Log;
import com.google.android.music.dial.SsdpListener;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

/* loaded from: classes.dex */
public class SsdpReader implements Runnable {
    private volatile boolean mDone = false;
    private final SsdpListener mListener;
    private final DatagramSocket mSocket;

    public SsdpReader(DatagramSocket socket, SsdpListener listener) {
        this.mSocket = socket;
        this.mListener = listener;
    }

    public void setDone() {
        this.mDone = true;
    }

    private boolean isDone() {
        return this.mDone;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = null;
        DatagramPacket datagramPacket = new DatagramPacket(new byte[65536], 65536);
        while (!isDone()) {
            try {
                this.mSocket.receive(datagramPacket);
            } catch (InterruptedIOException e) {
                Log.e("DIAL:SsdpReader", "Receive interrupted", e);
                SsdpListener ssdpListener = this.mListener;
                if (ssdpListener != null) {
                    ssdpListener.onScanError(SsdpListener.ScanError.RECEIVE_INTERRUPTED);
                }
            } catch (IOException e2) {
                if (!this.mDone) {
                    Log.e("DIAL:SsdpReader", "Error on receiving datagram", e2);
                }
                SsdpListener ssdpListener2 = this.mListener;
                if (ssdpListener2 != null) {
                    ssdpListener2.onScanError(SsdpListener.ScanError.ERROR_RECEIVING_MESSAGE);
                }
            }
            if (!isDone()) {
                try {
                    str = new String(datagramPacket.getData(), 0, datagramPacket.getLength(), "UTF-8");
                } catch (UnsupportedEncodingException e3) {
                    Log.e("DIAL:SsdpReader", "Error on converting received datagram to a string encoded in UTF-8.  Ignoring.", e3);
                }
                if (!isDone()) {
                    SsdpMessage fromString = SsdpMessage.fromString(str);
                    if (fromString == null) {
                        Log.e("DIAL:SsdpReader", "Could not create SsdpMessage from the received string.  Ignoring.");
                    } else {
                        SsdpListener ssdpListener3 = this.mListener;
                        if (ssdpListener3 != null) {
                            ssdpListener3.onSsdpMessage(fromString);
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
