package p016E;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import p010C1.AbstractC0087a;
import p070S2.AbstractC0730a;

/* renamed from: E.c */
/* loaded from: classes.dex */
public abstract class AbstractC0173c {
    /* renamed from: a */
    public static Intent m396a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i) {
        if ((i & 4) == 0 || str != null) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i & 1);
        }
        String str2 = context.getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (AbstractC0730a.m1582i(context, str2) == 0) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str2, handler);
        }
        throw new RuntimeException(AbstractC0087a.m241n("Permission ", str2, " is required by your application to receive broadcasts, please add it to your manifest"));
    }

    /* renamed from: b */
    public static ComponentName m397b(Context context, Intent intent) {
        return context.startForegroundService(intent);
    }
}
