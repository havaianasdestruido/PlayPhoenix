package com.google.android.wear.intentstarter;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.NotificationCompat;
import com.google.android.gms.wearable.DataMap;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.UnmodifiableIterator;

/* loaded from: classes2.dex */
public final class SendableIntent {
    public final String action;
    public final ImmutableSet<String> categories;
    public final String data;
    public final int flags;
    public final String intentType;
    private final Bundle mExtras;
    public final String packageName;
    public final String type;

    private SendableIntent(String intentType, String action, String packageName, ImmutableSet<String> categories, String data, String type, int flags, Bundle extras) {
        this.intentType = (String) Preconditions.checkNotNull(intentType);
        this.action = action;
        this.packageName = packageName;
        this.categories = categories;
        this.flags = flags;
        this.data = data;
        this.type = type;
        this.mExtras = extras == null ? null : (Bundle) extras.clone();
    }

    public boolean isForActivityStart() {
        return "activity".equals(this.intentType);
    }

    public boolean isForServiceStart() {
        return NotificationCompat.CATEGORY_SERVICE.equals(this.intentType);
    }

    public boolean isForBroadcastSend() {
        return "broadcast".equals(this.intentType);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Intent asIntent() {
        Intent intent = new Intent();
        String str = this.action;
        if (str != null) {
            intent.setAction(str);
        }
        String str2 = this.packageName;
        if (str2 != null) {
            intent.setPackage(str2);
        }
        ImmutableSet<String> immutableSet = this.categories;
        if (immutableSet != null) {
            UnmodifiableIterator<String> it = immutableSet.iterator();
            while (it.hasNext()) {
                intent.addCategory(it.next());
            }
        }
        String str3 = this.data;
        if (str3 != null) {
            intent.setData(Uri.parse(str3));
        }
        String str4 = this.type;
        if (str4 != null) {
            intent.setType(str4);
        }
        Bundle bundle = this.mExtras;
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.addFlags(this.flags);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SendableIntent fromByteArray(byte[] array) {
        ImmutableSet immutableSet;
        Bundle bundle;
        DataMap fromByteArray = DataMap.fromByteArray(array);
        if (!fromByteArray.containsKey("intent_type")) {
            throw new IllegalArgumentException("Supplied data does not contain type key");
        }
        String string = fromByteArray.getString("intent_type");
        String string2 = fromByteArray.getString("action");
        String string3 = fromByteArray.getString("package");
        if (fromByteArray.containsKey("categories")) {
            immutableSet = ImmutableSet.copyOf(fromByteArray.getStringArray("categories"));
        } else {
            immutableSet = null;
        }
        String string4 = fromByteArray.getString("data");
        String string5 = fromByteArray.getString("type");
        int i = fromByteArray.getInt("flags");
        if (fromByteArray.containsKey("extras")) {
            bundle = fromByteArray.getDataMap("extras").toBundle();
        } else {
            bundle = null;
        }
        return new SendableIntent(string, string2, string3, immutableSet, string4, string5, i, bundle);
    }
}
