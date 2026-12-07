package com.google.android.music.dial;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.common.collect.ImmutableList;
import com.google.common.io.Closeables;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.TrustManager;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class WebSocket {
    private static SSLContext sSSLContext;
    private final int mBufferSize;
    private final Charset mCharset;
    private final CharsetDecoder mCharsetDecoder;
    private int mCloseCode;
    private long mConnectStartTime;
    private long mConnectTimeout;
    private final Context mContext;
    private long mDisconnectStartTime;
    private final long mDisconnectTimeout;
    private boolean mDisconnecting;
    private boolean mInitialSSLHandshakeComplete;
    private boolean mIsInitiatorOfDisconnect;
    private boolean mIsSecure;
    private Listener mListener;
    private final int mMaxMessageLength;
    private final WebSocketMultiplexer mMuxer;
    private final String mOrigin;
    private byte[] mPingData;
    private boolean mPingReceived;
    private boolean mPongReceived;
    private int mPort;
    private byte mPrevDataOpcode;
    private String mProtocol;
    private CircularByteBuffer mReadBuffer;
    private InetSocketAddress mRemoteAddress;
    private ByteBuffer mSSLChannelReadBuffer;
    private ByteBuffer mSSLChannelWriteBuffer;
    private SSLEngine mSSLEngine;
    private SSLEngineResult.HandshakeStatus mSSLHandshakeStatus;
    private SocketChannel mSocket;
    private int mState;
    private boolean mTornDown;
    private Uri mUri;
    private final String mUserAgentHeaderValue;
    private boolean mWebSocketClosingHandshakeReceived;
    private boolean mWebSocketClosingHandshakeSent;
    private String mWebSocketKey;
    private String mWebSocketProtocol;
    private CircularByteBuffer mWriteBuffer;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DIAL_MRP_COMMUNICATION);
    private static final ByteBuffer[] ZERO_SIZE_BYTE_BUFFER = {ByteBuffer.allocate(0)};
    private static final byte[] CRLF_PAIR = {13, 10, 13, 10};
    public static final List<String> SSL_PROTOCOL_VERSIONS = ImmutableList.of("TLSv1.2", "TLSv1.1", "TLS");

    /* loaded from: classes.dex */
    public interface Listener {
        void onConnected();

        void onConnectionFailed(int error);

        void onContinuationMessageReceived(String message, boolean isFinal);

        void onContinuationMessageReceived(byte[] message, boolean isFinal);

        void onDisconnected(int error, int closeCode, boolean isInitator);

        void onMessageReceived(String message, boolean isFinal);

        void onMessageReceived(byte[] message, boolean isFinal);
    }

    public WebSocket(Context context, String origin, String protocol) throws IllegalArgumentException {
        this(context, origin, protocol, 32768);
    }

    public WebSocket(Context context, String origin, String protocol, int bufferSize) throws IllegalArgumentException {
        if (context == null) {
            throw new IllegalArgumentException("context cannot be null");
        }
        if (bufferSize < 1024) {
            throw new IllegalArgumentException("bufferSize < MIN_BUFFER_SIZE");
        }
        this.mContext = context;
        this.mState = 0;
        this.mOrigin = origin;
        this.mProtocol = protocol;
        WebSocketMultiplexer webSocketMultiplexer = WebSocketMultiplexer.getInstance(context);
        this.mMuxer = webSocketMultiplexer;
        this.mBufferSize = bufferSize;
        this.mMaxMessageLength = bufferSize - 14;
        Charset charset = webSocketMultiplexer.getCharset();
        this.mCharset = charset;
        this.mCharsetDecoder = charset.newDecoder();
        this.mDisconnectTimeout = 2000L;
        this.mUserAgentHeaderValue = String.format("GooglePlayMusic/%s (Android)", getUserAgentAppVersionInfo(this.mContext));
        resetState();
    }

    private synchronized void resetState() {
        if (this.mReadBuffer != null) {
            this.mReadBuffer.clear();
        }
        if (this.mWriteBuffer != null) {
            this.mWriteBuffer.clear();
        }
        this.mState = 0;
        this.mInitialSSLHandshakeComplete = false;
        this.mDisconnecting = false;
        this.mIsInitiatorOfDisconnect = false;
        this.mSSLEngine = null;
        this.mTornDown = false;
    }

    public synchronized void setListener(Listener listener) {
        this.mListener = listener;
    }

    public synchronized void clearListener() {
        this.mListener = null;
    }

    public synchronized void connect(Uri uri, int connectTimeout) throws IOException {
        InetAddress inetAddress;
        this.mUri = uri;
        this.mPort = uri.getPort();
        String scheme = uri.getScheme();
        if ("ws".equals(scheme)) {
            if (this.mPort == -1) {
                this.mPort = 80;
            }
            this.mIsSecure = false;
        } else if ("wss".equals(scheme)) {
            if (this.mPort == -1) {
                this.mPort = 443;
            }
            this.mIsSecure = true;
        } else {
            String valueOf = String.valueOf(scheme);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "scheme not valid for websocket ".concat(valueOf) : new String("scheme not valid for websocket "));
        }
        this.mMuxer.start();
        resetState();
        try {
            inetAddress = createInetAddressObject(this.mUri.getHost());
        } catch (Exception e) {
            Log.e("DIAL:WebSocket", "Unable to create InetAddress object.", e);
            inetAddress = null;
        }
        this.mRemoteAddress = inetAddress != null ? new InetSocketAddress(inetAddress, this.mPort) : new InetSocketAddress(this.mUri.getHost(), this.mPort);
        this.mConnectTimeout = connectTimeout >= 1000 ? connectTimeout : 1000L;
        this.mState = 1;
        this.mPrevDataOpcode = (byte) -1;
        this.mWebSocketClosingHandshakeSent = false;
        this.mWebSocketClosingHandshakeReceived = false;
        this.mPingReceived = false;
        this.mPongReceived = false;
        this.mPingData = null;
        this.mCloseCode = 0;
        this.mMuxer.addSocket(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized SocketChannel startConnect() throws IOException, KeyManagementException, NoSuchAlgorithmException, UnsupportedSslProtocolsException {
        if (LOGV) {
            Log.d("DIAL:WebSocket", "startConnect");
        }
        this.mConnectStartTime = SystemClock.elapsedRealtime();
        SocketChannel open = SocketChannel.open();
        this.mSocket = open;
        open.configureBlocking(false);
        this.mSocket.socket().setSoLinger(true, 2);
        this.mReadBuffer = new CircularByteBuffer(this.mBufferSize);
        this.mWriteBuffer = new CircularByteBuffer(this.mBufferSize);
        if (this.mIsSecure) {
            SSLEngine createSSLEngine = getSSLContext(this.mContext).createSSLEngine();
            this.mSSLEngine = createSSLEngine;
            createSSLEngine.setUseClientMode(true);
            int packetBufferSize = this.mSSLEngine.getSession().getPacketBufferSize();
            this.mSSLChannelReadBuffer = ByteBuffer.allocate(packetBufferSize);
            this.mSSLChannelWriteBuffer = ByteBuffer.allocate(packetBufferSize);
            this.mSSLHandshakeStatus = SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
            this.mInitialSSLHandshakeComplete = false;
            this.mDisconnecting = false;
        }
        if (this.mSocket.connect(this.mRemoteAddress)) {
            if (this.mSSLEngine != null) {
                this.mSSLEngine.beginHandshake();
                this.mSSLHandshakeStatus = this.mSSLEngine.getHandshakeStatus();
            } else {
                writeWebSocketOpeningHandshake();
            }
        }
        return this.mSocket;
    }

    public synchronized void disconnect() throws IOException {
        this.mDisconnectStartTime = SystemClock.elapsedRealtime();
        this.mIsInitiatorOfDisconnect = true;
        if (this.mState == 3) {
            this.mState = 4;
            if (!this.mWebSocketClosingHandshakeSent) {
                writeWebSocketClosingHandshake((short) 1000);
            }
            this.mMuxer.wakeup();
        } else {
            if (LOGV) {
                Log.v("DIAL:WebSocket", "force-closing in disconnect()");
            }
            doTeardown(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void shutdown(int reason) {
        doTeardown(reason);
    }

    public synchronized void sendMessage(String message) throws IOException {
        if (message == null) {
            throw new IllegalArgumentException("message cannot be null");
        }
        checkConnected();
        if (LOGV) {
            String valueOf = String.valueOf(message);
            Log.d("DIAL:WebSocket", valueOf.length() != 0 ? "Sending ".concat(valueOf) : new String("Sending "));
        }
        writeMessage((byte) 1, message.getBytes(this.mCharset), true);
    }

    private static InetAddress createInetAddressObject(String host) throws ClassNotFoundException, IOException {
        InetAddress byName = InetAddress.getByName(host);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(byName);
        objectOutputStream.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byte[] bArr = new byte[byteArray.length + 2];
        int length = byteArray.length - 2;
        System.arraycopy(byteArray, 0, bArr, 0, length);
        int i = length + 1;
        bArr[length] = 116;
        int i2 = i + 1;
        bArr[i] = 0;
        bArr[i2] = 0;
        bArr[i2 + 1] = 120;
        ObjectInputStream objectInputStream = new ObjectInputStream(new ByteArrayInputStream(bArr));
        Inet4Address inet4Address = (Inet4Address) objectInputStream.readObject();
        objectInputStream.close();
        return inet4Address;
    }

    private synchronized void writeWebSocketOpeningHandshake() throws IOException {
        this.mState = 2;
        this.mWebSocketKey = this.mMuxer.generateRandomKey();
        this.mWebSocketProtocol = "v0.api.smartspeaker.audio";
        StringBuilder sb = new StringBuilder();
        String query = this.mUri.getQuery();
        String path = this.mUri.getPath();
        if (TextUtils.isEmpty(path)) {
            path = "/";
        }
        Object[] objArr = new Object[7];
        if (query != null) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(path).length() + 1 + String.valueOf(query).length());
            sb2.append(path);
            sb2.append("?");
            sb2.append(query);
            path = sb2.toString();
        }
        objArr[0] = path;
        String host = this.mUri.getHost();
        int i = this.mPort;
        StringBuilder sb3 = new StringBuilder(String.valueOf(host).length() + 12);
        sb3.append(host);
        sb3.append(":");
        sb3.append(i);
        objArr[1] = sb3.toString();
        objArr[2] = this.mUserAgentHeaderValue;
        objArr[3] = this.mWebSocketKey;
        objArr[4] = this.mWebSocketProtocol;
        objArr[5] = this.mOrigin;
        objArr[6] = Utils.getSonosApiKey(this.mContext);
        sb.append(String.format("GET %s HTTP/1.1\r\nHost: %s\r\nUser-Agent: %s\r\nUpgrade: WebSocket\r\nConnection: Upgrade\r\nSec-WebSocket-Key: %s\r\nSec-WebSocket-Protocol: %s\r\nOrigin: %s\r\nX-Sonos-Api-Key: %s\r\nSec-WebSocket-Version: 13\r\n", objArr));
        if (!TextUtils.isEmpty(this.mProtocol)) {
            sb.append("Sec-WebSocket-Protocol");
            sb.append(": ");
            sb.append(this.mProtocol);
            sb.append("\r\n");
        }
        sb.append("\r\n");
        String sb4 = sb.toString();
        if (LOGV) {
            String valueOf = String.valueOf(sb4);
            Log.d("DIAL:WebSocket", valueOf.length() != 0 ? "sending WebSocket handshake:\n".concat(valueOf) : new String("sending WebSocket handshake:\n"));
        }
        byte[] bytes = sb4.getBytes(this.mCharset);
        if (this.mWriteBuffer.availableToWrite() < bytes.length) {
            throw new IOException("no room in buffer");
        }
        this.mWriteBuffer.writeBytes(bytes, null);
        this.mMuxer.wakeup();
    }

    private synchronized boolean readWebSocketOpeningHandshakeReply() throws IOException {
        int peekBytes = this.mReadBuffer.peekBytes(CRLF_PAIR);
        if (peekBytes < 0) {
            return true;
        }
        try {
            String readString = this.mReadBuffer.readString(peekBytes, null, this.mCharsetDecoder);
            if (readString == null) {
                throw new IOException("Invalid opening handshake reply");
            }
            if (LOGV) {
                String valueOf = String.valueOf(readString);
                Log.d("DIAL:WebSocket", valueOf.length() != 0 ? "WebSocket handshake reply:\n ".concat(valueOf) : new String("WebSocket handshake reply:\n "));
            }
            String[] split = readString.split("\r\n");
            if (split.length == 0) {
                throw new IOException("WebSocket Invalid opening handshake reply");
            }
            if (!split[0].toUpperCase().matches("^HTTP\\/[0-9\\.]+\\s+101\\s+.*$")) {
                String valueOf2 = String.valueOf(split[0]);
                Log.w("DIAL:WebSocket", valueOf2.length() != 0 ? "WebSocket handshake unexpected HTTP status: ".concat(valueOf2) : new String("WebSocket handshake unexpected HTTP status: "));
                return false;
            }
            boolean z = false;
            for (int i = 1; i < split.length; i++) {
                String lowerCase = split[i].toLowerCase();
                if (lowerCase.startsWith("sec-websocket-accept: ")) {
                    String trim = split[i].substring("sec-websocket-accept: ".length()).trim();
                    String generateAcceptValue = generateAcceptValue(this.mWebSocketKey, this.mCharset);
                    if (trim.equals(generateAcceptValue)) {
                        z = true;
                    } else {
                        StringBuilder sb = new StringBuilder(String.valueOf(generateAcceptValue).length() + 31 + String.valueOf(trim).length());
                        sb.append("Expected accept value ");
                        sb.append(generateAcceptValue);
                        sb.append(" but got ");
                        sb.append(trim);
                        Log.w("DIAL:WebSocket", sb.toString());
                    }
                } else if (lowerCase.startsWith("sec-websocket-protocol: ")) {
                    this.mProtocol = split[i].substring("sec-websocket-protocol: ".length()).trim();
                }
            }
            if (z) {
                this.mState = 3;
                if (LOGV) {
                    Log.d("DIAL:WebSocket", "WebSocket connected");
                }
                if (this.mListener != null) {
                    this.mListener.onConnected();
                }
            }
            if (LOGV) {
                Log.d("DIAL:WebSocket", String.format("WebSocket accepted %b.", Boolean.valueOf(z)));
            }
            return z;
        } catch (UnsupportedEncodingException e) {
            throw new DataFormatException(e.toString());
        }
    }

    public synchronized void writePing() throws IOException {
        if (LOGV) {
            Log.d("DIAL:WebSocket", "Writing Ping.");
        }
        checkConnected();
        this.mPongReceived = false;
        writeMessage((byte) 9, null, true);
    }

    public synchronized boolean isReceiverAlive() {
        return this.mPongReceived;
    }

    private synchronized void writePong() throws IOException {
        if (LOGV) {
            Log.d("DIAL:WebSocket", String.format("Writing Pong with %d bytes data", Integer.valueOf(this.mPingData.length)));
        }
        checkConnected();
        writeMessage((byte) 10, this.mPingData, true);
        this.mPingData = null;
    }

    private synchronized void writeWebSocketClosingHandshake(short status) throws IOException {
        if (LOGV) {
            Log.d("DIAL:WebSocket", "writing WebSocket closing handshake");
        }
        writeMessage((byte) 8, new byte[]{(byte) ((status >> 8) & 255), (byte) (status & 255)}, true);
        this.mWebSocketClosingHandshakeSent = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d A[Catch: all -> 0x0232, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x001d, B:9:0x0025, B:12:0x0036, B:16:0x0048, B:19:0x0054, B:23:0x005f, B:25:0x006c, B:28:0x0078, B:36:0x0096, B:38:0x009d, B:40:0x00a3, B:44:0x00b2, B:52:0x00c6, B:53:0x00c9, B:56:0x00d5, B:58:0x00db, B:61:0x00e9, B:63:0x00ed, B:64:0x0100, B:65:0x0106, B:68:0x0116, B:70:0x011c, B:71:0x012f, B:72:0x0133, B:74:0x0137, B:77:0x0143, B:79:0x014d, B:82:0x0159, B:86:0x0161, B:89:0x016f, B:91:0x0173, B:92:0x0178, B:93:0x017c, B:95:0x0180, B:96:0x01ac, B:99:0x01b9, B:101:0x01bd, B:102:0x01c2, B:103:0x01c5, B:105:0x01c9, B:108:0x01d6, B:110:0x01da, B:112:0x01e0, B:114:0x01e4, B:117:0x01f1, B:119:0x01f5, B:122:0x01fd, B:123:0x0204, B:124:0x0205, B:125:0x0222, B:31:0x0084, B:34:0x0090, B:127:0x0225, B:128:0x022b), top: B:136:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized boolean readMessages() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 578
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.dial.WebSocket.readMessages():boolean");
    }

    private synchronized void writeMessage(byte opcode, byte[] data, boolean isFinal) throws IOException {
        if (this.mWriteBuffer.availableToWrite() < (data == null ? 0 : data.length) + 14) {
            throw new IOException("no room in buffer");
        }
        if (isFinal) {
            opcode = (byte) (opcode | Byte.MIN_VALUE);
        }
        this.mWriteBuffer.writeByte(opcode);
        if (data == null) {
            this.mWriteBuffer.writeByte(Byte.MIN_VALUE);
        } else if (data.length < 126) {
            this.mWriteBuffer.writeByte((byte) ((-128) | data.length));
        } else if (data.length < 65536) {
            this.mWriteBuffer.writeByte((byte) -2);
            this.mWriteBuffer.writeShort(data.length);
        } else {
            this.mWriteBuffer.writeByte((byte) -1);
            this.mWriteBuffer.writeLong(data.length);
        }
        byte[] generateMask = this.mMuxer.generateMask();
        this.mWriteBuffer.writeBytes(generateMask, null);
        if (data != null) {
            this.mWriteBuffer.writeBytes(data, generateMask);
        }
        this.mMuxer.wakeup();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047 A[Catch: all -> 0x0060, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x001a, B:8:0x0021, B:11:0x0028, B:12:0x002a, B:14:0x0032, B:19:0x003b, B:21:0x0047, B:23:0x004b, B:24:0x0051, B:26:0x0055), top: B:32:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0051 A[Catch: all -> 0x0060, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x001a, B:8:0x0021, B:11:0x0028, B:12:0x002a, B:14:0x0032, B:19:0x003b, B:21:0x0047, B:23:0x004b, B:24:0x0051, B:26:0x0055), top: B:32:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized void doTeardown(int r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = com.google.android.music.dial.WebSocket.LOGV     // Catch: java.lang.Throwable -> L60
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L1a
            java.lang.String r0 = "DIAL:WebSocket"
            java.lang.String r3 = "doTeardown with reason=%d"
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L60
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L60
            r4[r1] = r5     // Catch: java.lang.Throwable -> L60
            java.lang.String r3 = java.lang.String.format(r3, r4)     // Catch: java.lang.Throwable -> L60
            android.util.Log.d(r0, r3)     // Catch: java.lang.Throwable -> L60
        L1a:
            r0 = 0
            r6.mSSLEngine = r0     // Catch: java.lang.Throwable -> L60
            java.nio.channels.SocketChannel r3 = r6.mSocket     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L2a
            java.nio.channels.SocketChannel r3 = r6.mSocket     // Catch: java.io.IOException -> L27 java.lang.Throwable -> L60
            r3.close()     // Catch: java.io.IOException -> L27 java.lang.Throwable -> L60
            goto L28
        L27:
            r3 = move-exception
        L28:
            r6.mSocket = r0     // Catch: java.lang.Throwable -> L60
        L2a:
            r6.mReadBuffer = r0     // Catch: java.lang.Throwable -> L60
            r6.mWriteBuffer = r0     // Catch: java.lang.Throwable -> L60
            int r0 = r6.mState     // Catch: java.lang.Throwable -> L60
            if (r0 == r2) goto L3a
            int r0 = r6.mState     // Catch: java.lang.Throwable -> L60
            r3 = 2
            if (r0 != r3) goto L38
            goto L3a
        L38:
            r0 = 0
            goto L3b
        L3a:
            r0 = 1
        L3b:
            r6.mState = r1     // Catch: java.lang.Throwable -> L60
            r3 = 0
            r6.mDisconnectStartTime = r3     // Catch: java.lang.Throwable -> L60
            r6.mConnectStartTime = r3     // Catch: java.lang.Throwable -> L60
            r6.mTornDown = r2     // Catch: java.lang.Throwable -> L60
            if (r0 == 0) goto L51
            com.google.android.music.dial.WebSocket$Listener r0 = r6.mListener     // Catch: java.lang.Throwable -> L60
            if (r0 == 0) goto L5e
            com.google.android.music.dial.WebSocket$Listener r0 = r6.mListener     // Catch: java.lang.Throwable -> L60
            r0.onConnectionFailed(r7)     // Catch: java.lang.Throwable -> L60
            goto L5e
        L51:
            com.google.android.music.dial.WebSocket$Listener r0 = r6.mListener     // Catch: java.lang.Throwable -> L60
            if (r0 == 0) goto L5e
            com.google.android.music.dial.WebSocket$Listener r0 = r6.mListener     // Catch: java.lang.Throwable -> L60
            int r1 = r6.mCloseCode     // Catch: java.lang.Throwable -> L60
            boolean r2 = r6.mIsInitiatorOfDisconnect     // Catch: java.lang.Throwable -> L60
            r0.onDisconnected(r7, r1, r2)     // Catch: java.lang.Throwable -> L60
        L5e:
            monitor-exit(r6)
            return
        L60:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.dial.WebSocket.doTeardown(int):void");
    }

    private synchronized void checkConnected() throws IllegalStateException {
        if (this.mState != 3) {
            throw new IllegalStateException(String.format("not connected; state=%d, mTornDown=%b", Integer.valueOf(this.mState), Boolean.valueOf(this.mTornDown)));
        }
    }

    static String generateAcceptValue(String key, Charset charset) {
        try {
            String valueOf = String.valueOf(key);
            String valueOf2 = String.valueOf("258EAFA5-E914-47DA-95CA-C5AB0DC85B11");
            String concat = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(concat.getBytes(charset));
            byte[] digest = messageDigest.digest();
            return Base64.encodeToString(digest, 0, digest.length, 2);
        } catch (NoSuchAlgorithmException e) {
            Log.e("DIAL:WebSocket", "unexpected Base64 encoding error", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized int updateSelectionKey(SelectionKey key, long now) {
        int i = 0;
        if (LOGV) {
            Log.d("DIAL:WebSocket", String.format("updateSelectionKey when state=%d", Integer.valueOf(this.mState)));
        }
        if (this.mTornDown) {
            Log.w("DIAL:WebSocket", "Socket is no longer connected");
            this.mTornDown = false;
            return 0;
        }
        int i2 = this.mState;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    i = 0 | getBasicOps();
                } else if (i2 != 4) {
                    return 0;
                } else {
                    if (now - this.mDisconnectStartTime >= this.mDisconnectTimeout) {
                        return 0;
                    }
                    i = 0 | getBasicOps();
                }
            } else if (now - this.mConnectStartTime >= this.mConnectTimeout) {
                if (LOGV) {
                    Log.d("DIAL:WebSocket", "Connect timed out.");
                }
                return 3;
            } else {
                i = 0 | getBasicOps();
            }
        } else if (now - this.mConnectStartTime >= this.mConnectTimeout) {
            if (LOGV) {
                Log.d("DIAL:WebSocket", "Connect timed out.");
            }
            return 3;
        } else if (!this.mSocket.isConnected()) {
            i = 8;
        } else if (this.mSSLEngine != null) {
            i = 0 | getSSLInterestSet();
        }
        key.interestOps(i);
        return -1;
    }

    private int getBasicOps() {
        if (this.mSSLEngine != null) {
            return getSSLInterestSet() | 0;
        }
        int i = !this.mReadBuffer.isFull() ? 1 : 0;
        if (!this.mWriteBuffer.isEmpty() || this.mPingReceived) {
            return i | 4;
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003c, code lost:
        if (r4.mWriteBuffer.isEmpty() == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized int getSSLInterestSet() {
        /*
            r4 = this;
            monitor-enter(r4)
            r0 = 0
            boolean r1 = r4.sslEngineCanRead()     // Catch: java.lang.Throwable -> L42
            r2 = 1
            if (r1 == 0) goto L12
            com.google.android.music.dial.CircularByteBuffer r1 = r4.mReadBuffer     // Catch: java.lang.Throwable -> L42
            boolean r1 = r1.isFull()     // Catch: java.lang.Throwable -> L42
            if (r1 != 0) goto L12
            r0 = 1
        L12:
            boolean r1 = r4.sslEngineCanWrite()     // Catch: java.lang.Throwable -> L42
            if (r1 == 0) goto L40
            boolean r1 = r4.mDisconnecting     // Catch: java.lang.Throwable -> L42
            if (r1 != 0) goto L3e
            boolean r1 = r4.mPingReceived     // Catch: java.lang.Throwable -> L42
            if (r1 != 0) goto L3e
            javax.net.ssl.SSLEngineResult$HandshakeStatus r1 = r4.mSSLHandshakeStatus     // Catch: java.lang.Throwable -> L42
            javax.net.ssl.SSLEngineResult$HandshakeStatus r3 = javax.net.ssl.SSLEngineResult.HandshakeStatus.NEED_WRAP     // Catch: java.lang.Throwable -> L42
            if (r1 == r3) goto L3e
            int r1 = r4.mState     // Catch: java.lang.Throwable -> L42
            if (r1 != r2) goto L2e
            boolean r1 = r4.mInitialSSLHandshakeComplete     // Catch: java.lang.Throwable -> L42
            if (r1 != 0) goto L3e
        L2e:
            java.nio.ByteBuffer r1 = r4.mSSLChannelWriteBuffer     // Catch: java.lang.Throwable -> L42
            int r1 = r1.position()     // Catch: java.lang.Throwable -> L42
            if (r1 > 0) goto L3e
            com.google.android.music.dial.CircularByteBuffer r1 = r4.mWriteBuffer     // Catch: java.lang.Throwable -> L42
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L42
            if (r1 != 0) goto L40
        L3e:
            r0 = r0 | 4
        L40:
            monitor-exit(r4)
            return r0
        L42:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.dial.WebSocket.getSSLInterestSet():int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized int onConnectable() {
        if (LOGV) {
            Log.d("DIAL:WebSocket", "onConnectable");
        }
        if (this.mState != 1) {
            return 0;
        }
        try {
            if (false) { throw (SSLException) null; }
            try {
                this.mSocket.finishConnect();
                if (this.mSSLEngine != null) {
                    this.mSSLEngine.beginHandshake();
                    this.mSSLHandshakeStatus = this.mSSLEngine.getHandshakeStatus();
                    if (LOGV) {
                        Log.d("DIAL:WebSocket", "connectable. SSL handshake done");
                    }
                } else {
                    writeWebSocketOpeningHandshake();
                }
                return -1;
            } catch (IOException e) {
                Log.e("DIAL:WebSocket", "exception in onConnectable", e);
                return 2;
            }
        } catch (SSLException e2) {
            Log.e("DIAL:WebSocket", "exception in onConnectable", e2);
            return 4;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized int onReadable() {
        if (LOGV) {
            Log.d("DIAL:WebSocket", String.format("onReadable when state is %d", Integer.valueOf(this.mState)));
        }
        try {
            if (false) { throw (SSLException) null; }
            try {
                if (false) { throw (ClosedChannelException) null; }
                try {
                    if (this.mSSLEngine != null) {
                        handleSSLRead();
                    } else {
                        this.mReadBuffer.readFromSocketChannel(this.mSocket);
                    }
                    if (this.mState == 2) {
                        if (!readWebSocketOpeningHandshakeReply()) {
                            Log.w("DIAL:WebSocket", "Error reading WebSocket opening handshake reply.  Tearing down...");
                            doTeardown(5);
                            return 5;
                        }
                    } else if (!readMessages()) {
                        if (LOGV) {
                            Log.d("DIAL:WebSocket", "readMessages() returned false");
                        }
                        if (this.mSSLEngine != null) {
                            this.mDisconnecting = true;
                            try {
                                this.mSSLEngine.closeInbound();
                            } catch (SSLException e) {
                            }
                        }
                        return this.mState != 4 ? 1 : 0;
                    }
                    return -1;
                } catch (IOException e2) {
                    Log.e("DIAL:WebSocket", "onReadable IOException.", e2);
                    return 2;
                }
            } catch (ClosedChannelException e3) {
                Log.e("DIAL:WebSocket", String.format("ClosedChannelException when state was %d", Integer.valueOf(this.mState)));
                return 1;
            }
        } catch (SSLException e4) {
            Log.e("DIAL:WebSocket", "onReadable SSLException.", e4);
            return 4;
        }
    }

    private synchronized void writeMessages() throws IOException {
        if (LOGV) {
            Log.d("DIAL:WebSocket", String.format("writeMessages when state is %d", Integer.valueOf(this.mState)));
        }
        int i = this.mState;
        if (i != 3) {
            if (i == 4 && !this.mWebSocketClosingHandshakeSent) {
                writeWebSocketClosingHandshake((short) 1000);
            }
        } else if (this.mPingReceived) {
            writePong();
            this.mPingReceived = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized int onWritable() {
        if (LOGV) {
            Log.d("DIAL:WebSocket", String.format("onWritable when state is %d", Integer.valueOf(this.mState)));
        }
        try {
            if (false) { throw (ClosedChannelException) null; }
            try {
                try {
                    writeMessages();
                    if (this.mSSLEngine != null) {
                        handleSSLWrite();
                    } else {
                        this.mWriteBuffer.writeToSocketChannel(this.mSocket);
                    }
                    if (this.mWriteBuffer.isEmpty() && this.mState == 4) {
                        if (this.mWebSocketClosingHandshakeReceived) {
                            return 0;
                        }
                    }
                    return -1;
                } catch (SSLException e) {
                    Log.e("DIAL:WebSocket", "onWritable SSLException.", e);
                    return 4;
                }
            } catch (IOException e2) {
                Log.e("DIAL:WebSocket", "onWritable IOException.", e2);
                return 2;
            }
        } catch (ClosedChannelException e3) {
            Log.e("DIAL:WebSocket", String.format("ClosedChannelException when state was %d", Integer.valueOf(this.mState)));
            return 1;
        }
    }

    private synchronized void processHandshakeStatus(SSLEngineResult result) throws IOException {
        this.mSSLHandshakeStatus = result.getHandshakeStatus();
        int i = AnonymousClass1.$SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[this.mSSLHandshakeStatus.ordinal()];
        if (i == 1 || i == 2) {
            this.mInitialSSLHandshakeComplete = true;
            if (LOGV) {
                Log.d("DIAL:WebSocket", "Initial SSL Handshake complete");
            }
            if (this.mState == 1 && this.mInitialSSLHandshakeComplete) {
                writeWebSocketOpeningHandshake();
            }
        } else if (i == 3) {
            while (true) {
                Runnable delegatedTask = this.mSSLEngine.getDelegatedTask();
                if (delegatedTask == null) {
                    break;
                }
                delegatedTask.run();
            }
            this.mSSLHandshakeStatus = this.mSSLEngine.getHandshakeStatus();
        }
    }

    private synchronized boolean sslEngineCanRead() {
        boolean z = false;
        if (!this.mSSLEngine.isInboundDone()) {
            z = this.mSSLEngine.isOutboundDone() ? false : true;
        }
        return z;
    }

    private synchronized void handleSSLRead() throws IOException {
        if (!sslEngineCanRead()) {
            throw new ClosedChannelException();
        }
        if (readFromChannel()) {
            this.mSSLChannelReadBuffer.flip();
            while (this.mSSLChannelReadBuffer.remaining() > 0) {
                ByteBuffer[] writableRegions = this.mReadBuffer.getWritableRegions();
                if (writableRegions == null) {
                    throw new IOException("Trying to read into a full buffer.");
                }
                SSLEngineResult unwrap = this.mSSLEngine.unwrap(this.mSSLChannelReadBuffer, writableRegions);
                if (LOGV) {
                    Log.d("DIAL:WebSocket", String.format("<<<<<< handleRead called SSLEngine.unwrap: status=%s handshakeStatus=%s bytesConsumed=%d bytesProduced=%d", unwrap.getStatus(), unwrap.getHandshakeStatus(), Integer.valueOf(unwrap.bytesConsumed()), Integer.valueOf(unwrap.bytesProduced())));
                }
                processHandshakeStatus(unwrap);
                this.mReadBuffer.updateWritePos(unwrap.bytesProduced());
                int i = AnonymousClass1.$SwitchMap$javax$net$ssl$SSLEngineResult$Status[unwrap.getStatus().ordinal()];
                if (i == 1) {
                    this.mSSLChannelReadBuffer.compact();
                    return;
                } else if (i == 2) {
                    throw new IOException("unexpected buffer overflow condition.");
                } else {
                    if (i == 3) {
                        throw new ClosedChannelException();
                    }
                }
            }
            this.mSSLChannelReadBuffer.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.dial.WebSocket$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus;
        static final /* synthetic */ int[] $SwitchMap$javax$net$ssl$SSLEngineResult$Status;

        static {
            int[] iArr = new int[SSLEngineResult.Status.values().length];
            $SwitchMap$javax$net$ssl$SSLEngineResult$Status = iArr;
            try {
                iArr[SSLEngineResult.Status.BUFFER_UNDERFLOW.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$javax$net$ssl$SSLEngineResult$Status[SSLEngineResult.Status.BUFFER_OVERFLOW.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$javax$net$ssl$SSLEngineResult$Status[SSLEngineResult.Status.CLOSED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$javax$net$ssl$SSLEngineResult$Status[SSLEngineResult.Status.OK.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            int[] iArr2 = new int[SSLEngineResult.HandshakeStatus.values().length];
            $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus = iArr2;
            try {
                iArr2[SSLEngineResult.HandshakeStatus.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SSLEngineResult.HandshakeStatus.NEED_TASK.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
        }
    }

    private synchronized boolean sslEngineCanWrite() {
        boolean z = false;
        if (!this.mSSLEngine.isOutboundDone()) {
            z = this.mSSLEngine.isInboundDone() ? false : true;
        }
        return z;
    }

    private synchronized void handleSSLWrite() throws IOException {
        if (!sslEngineCanWrite()) {
            throw new ClosedChannelException();
        }
        if (this.mSSLChannelWriteBuffer.position() > 0) {
            writeToChannel();
            return;
        }
        while (true) {
            ByteBuffer[] readableRegions = this.mWriteBuffer.getReadableRegions();
            if (readableRegions == null) {
                if (LOGV) {
                    boolean z = this.mDisconnecting;
                    StringBuilder sb = new StringBuilder(47);
                    sb.append("There is nothing to write. disconnecting? ");
                    sb.append(z);
                    Log.d("DIAL:WebSocket", sb.toString());
                }
                if (this.mDisconnecting) {
                    this.mSSLEngine.closeOutbound();
                    return;
                }
                readableRegions = ZERO_SIZE_BYTE_BUFFER;
            }
            SSLEngineResult wrap = this.mSSLEngine.wrap(readableRegions, this.mSSLChannelWriteBuffer);
            if (LOGV) {
                Log.v("DIAL:WebSocket", String.format(">>>>>> handleWrite called SSLEngine.wrap: status=%s handshakeStatus=%s bytesConsumed=%d bytesProduced=%d", wrap.getStatus(), wrap.getHandshakeStatus(), Integer.valueOf(wrap.bytesConsumed()), Integer.valueOf(wrap.bytesProduced())));
            }
            processHandshakeStatus(wrap);
            this.mWriteBuffer.updateReadPos(wrap.bytesConsumed());
            int i = AnonymousClass1.$SwitchMap$javax$net$ssl$SSLEngineResult$Status[wrap.getStatus().ordinal()];
            if (i == 1) {
                throw new IOException("unexpected buffer underflow condition.");
            }
            if (i == 2) {
                throw new IOException("unexpected buffer overflow condition.");
            }
            if (i == 3) {
                throw new ClosedChannelException();
            }
            if (this.mSSLChannelWriteBuffer.position() > 0) {
                writeToChannel();
            }
            if (this.mWriteBuffer.isEmpty() && this.mSSLHandshakeStatus != SSLEngineResult.HandshakeStatus.NEED_WRAP) {
                return;
            }
        }
    }

    private synchronized boolean readFromChannel() throws IOException {
        int read;
        read = this.mSocket.read(this.mSSLChannelReadBuffer);
        if (read < 0) {
            if (LOGV) {
                Log.d("DIAL:WebSocket", String.format("readFromChannel: count %d; throwing ClosedChannelException", Integer.valueOf(read)));
            }
            throw new ClosedChannelException();
        }
        if (LOGV) {
            Log.d("DIAL:WebSocket", String.format("readFromChannel: count %d", Integer.valueOf(read)));
        }
        return read > 0;
    }

    private synchronized void writeToChannel() throws IOException {
        this.mSSLChannelWriteBuffer.flip();
        int write = this.mSocket.write(this.mSSLChannelWriteBuffer);
        if (write < 0) {
            if (LOGV) {
                Log.d("DIAL:WebSocket", "writeToChannel: throwing ClosedChannelException");
            }
            throw new ClosedChannelException();
        }
        if (LOGV) {
            Log.d("DIAL:WebSocket", String.format("writeToChannel: count %d", Integer.valueOf(write)));
        }
        this.mSSLChannelWriteBuffer.compact();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized SocketChannel getSocketChannel() {
        return this.mSocket;
    }

    public synchronized boolean isConnecting() {
        boolean z;
        z = true;
        if (this.mState != 1) {
            if (this.mState != 2) {
                z = false;
            }
        }
        return z;
    }

    public synchronized boolean isConnected() {
        return this.mState == 3;
    }

    public synchronized boolean isDisconnecting() {
        return this.mState == 4;
    }

    private static synchronized SSLContext getSSLContext(Context context) throws KeyManagementException, UnsupportedSslProtocolsException {
        TrustManager[] trustManagerArr;
        synchronized (WebSocket.class) {
            if (sSSLContext != null) {
                return sSSLContext;
            }
            for (String str : SSL_PROTOCOL_VERSIONS) {
                try {
                    sSSLContext = SSLContext.getInstance(str);
                    if (!LOGV) {
                        break;
                    }
                    String valueOf = String.valueOf(str);
                    Log.d("DIAL:WebSocket", valueOf.length() != 0 ? "got SSLContext instance for ".concat(valueOf) : new String("got SSLContext instance for "));
                    break;
                } catch (NoSuchAlgorithmException e) {
                    if (LOGV) {
                        String valueOf2 = String.valueOf(str);
                        Log.d("DIAL:WebSocket", valueOf2.length() != 0 ? "SSL protocol version not supported.  ".concat(valueOf2) : new String("SSL protocol version not supported.  "));
                    }
                }
            }
            if (sSSLContext == null) {
                Log.e("DIAL:WebSocket", "Error creating SSLContext.  No supported protocol versions.");
                throw new UnsupportedSslProtocolsException("Protocol versions not supported");
            }
            DialTrustManager dialTrustManager = getDialTrustManager(context);
            if (dialTrustManager != null) {
                trustManagerArr = new TrustManager[]{dialTrustManager};
            } else {
                Log.w("DIAL:WebSocket", "No TrustManager while initializing SSLContext");
                trustManagerArr = null;
            }
            sSSLContext.init(null, trustManagerArr, new SecureRandom());
            return sSSLContext;
        }
    }

    private static DialTrustManager getDialTrustManager(Context context) {
        String[] list;
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null, null);
            AssetManager assets = context.getAssets();
            for (String str : assets.list("dial/certs")) {
                if (!str.equals("README")) {
                    String path = new File("dial/certs", str).getPath();
                    X509Certificate x509Certificate = (X509Certificate) loadCertificate(certificateFactory, assets, path);
                    if (x509Certificate != null) {
                        keyStore.setCertificateEntry(path, x509Certificate);
                        String valueOf = String.valueOf(path);
                        Log.i("DIAL:WebSocket", valueOf.length() != 0 ? "Loaded CA cert file ".concat(valueOf) : new String("Loaded CA cert file "));
                    } else {
                        String valueOf2 = String.valueOf(path);
                        Log.e("DIAL:WebSocket", valueOf2.length() != 0 ? "Error loading CA cert file ".concat(valueOf2) : new String("Error loading CA cert file "));
                    }
                }
            }
            DialTrustManager dialTrustManager = new DialTrustManager();
            dialTrustManager.init(keyStore);
            return dialTrustManager;
        } catch (IOException e) {
            Log.e("DIAL:WebSocket", "Error creating DialTrustManager", e);
            return null;
        } catch (KeyStoreException e2) {
            Log.e("DIAL:WebSocket", "Error creating DialTrustManager", e2);
            return null;
        } catch (NoSuchAlgorithmException e3) {
            Log.e("DIAL:WebSocket", "Error creating DialTrustManager", e3);
            return null;
        } catch (CertificateException e4) {
            Log.e("DIAL:WebSocket", "Error creating DialTrustManager", e4);
            return null;
        }
    }

    private static Certificate loadCertificate(CertificateFactory certificateFactory, AssetManager assetMgr, String fileName) {
        try {
            InputStream open = assetMgr.open(fileName);
            try {
                return certificateFactory.generateCertificate(open);
            } finally {
                Closeables.closeQuietly(open);
            }
        } catch (IOException e) {
            String valueOf = String.valueOf(fileName);
            Log.e("DIAL:WebSocket", valueOf.length() != 0 ? "Error loading certificate ".concat(valueOf) : new String("Error loading certificate "), e);
            return null;
        } catch (CertificateException e2) {
            String valueOf2 = String.valueOf(fileName);
            Log.e("DIAL:WebSocket", valueOf2.length() != 0 ? "Error loading certificate ".concat(valueOf2) : new String("Error loading certificate "), e2);
            return null;
        }
    }

    private static String getUserAgentAppVersionInfo(Context context) {
        String webSocketUserAgentVersionOverride = Utils.getWebSocketUserAgentVersionOverride(context);
        if (!TextUtils.isEmpty(webSocketUserAgentVersionOverride)) {
            return webSocketUserAgentVersionOverride;
        }
        try {
            return String.valueOf(MusicUtils.getBuildNumber(context));
        } catch (RuntimeException e) {
            Log.w("DIAL:WebSocket", "Error while getting GPM app version.");
            return "unknown";
        }
    }
}
