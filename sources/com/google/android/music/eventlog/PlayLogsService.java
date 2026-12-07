package com.google.android.music.eventlog;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import com.google.android.music.Factory;
import com.google.android.music.lifecycle.LifecycleLoggedService;
import com.google.android.music.utils.LoggableHandler;
import com.google.common.base.Preconditions;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.MessageNano;
import com.google.wireless.android.play.logging.proto.PlayLoggingClient;
import com.google.wireless.android.skyjam.proto.log.client.nano.MusicClientEvent;

/* loaded from: classes2.dex */
public class PlayLogsService extends LifecycleLoggedService {
    private Messenger mIncomingMessenger;

    @Override // com.google.android.music.lifecycle.LifecycleLoggedService, android.app.Service
    public void onCreate() {
        super.onCreate();
        this.mIncomingMessenger = new Messenger(new IncomingHandler("PlayLogsServiceHandler"));
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mIncomingMessenger.getBinder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Bundle asBundle(PlayLoggingClient.ActiveExperiments activeExperiments, MusicClientEvent musicClientEvent, long eventTimeMillis) {
        Bundle bundle = new Bundle();
        if (activeExperiments != null) {
            bundle.putByteArray("activeExperiments", activeExperiments.toByteArray());
        }
        bundle.putByteArray("musicClientEvent", MessageNano.toByteArray(musicClientEvent));
        bundle.putLong("eventTimeMillis", eventTimeMillis);
        return bundle;
    }

    /* loaded from: classes2.dex */
    private class IncomingHandler extends LoggableHandler {
        public IncomingHandler(String name) {
            super(name);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            PlayLoggingClient.ActiveExperiments parseFrom = null;
            Bundle data = msg.getData();
            byte[] byteArray = data.getByteArray("activeExperiments");
            byte[] byteArray2 = data.getByteArray("musicClientEvent");
            long j = data.getLong("eventTimeMillis", 0L);
            Preconditions.checkNotNull(byteArray2);
            try {
                if (byteArray != null) {
                    try {
                        parseFrom = PlayLoggingClient.ActiveExperiments.parseFrom(byteArray, com.google.protobuf.GeneratedExtensionRegistryLoader.load(com.google.protobuf.ExtensionRegistryLite.class));
                    } catch (InvalidProtocolBufferException e) {
                        Log.e("PlayLogsService", "error parsing active experiments");
                    }
                    Factory.getMusicEventLogger(PlayLogsService.this.getBaseContext()).sendToEventLogger(parseFrom, MusicClientEvent.parseFrom(byteArray2), j);
                    return;
                }
                Factory.getMusicEventLogger(PlayLogsService.this.getBaseContext()).sendToEventLogger(parseFrom, MusicClientEvent.parseFrom(byteArray2), j);
                return;
            } catch (InvalidProtocolBufferNanoException e2) {
                Log.e("PlayLogsService", "error parsing music client event. bailing... ");
                return;
            }
            parseFrom = null;
        }
    }
}
