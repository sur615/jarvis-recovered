package p120h;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import p102c1.AbstractC1186f;
import p189z1.C2402e;

/* renamed from: h.y */
/* loaded from: classes.dex */
public final class C1446y extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ int f5361a;

    /* renamed from: b */
    public final /* synthetic */ Object f5362b;

    public /* synthetic */ C1446y(int i, Object obj) {
        this.f5361a = i;
        this.f5362b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action;
        switch (this.f5361a) {
            case 0:
                ((AbstractC1186f) this.f5362b).mo2551l();
                break;
            default:
                if (intent != null && (action = intent.getAction()) != null) {
                    Log.d("HeadsetAudioRouter", "Audio broadcast received: ".concat(action));
                    boolean equals = action.equals("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
                    C2402e c2402e = (C2402e) this.f5362b;
                    if (!equals) {
                        if (!action.equals("android.intent.action.HEADSET_PLUG")) {
                            c2402e.m4966b();
                            break;
                        } else {
                            Log.i("HeadsetAudioRouter", "Wired headset plug state changed: state=" + intent.getIntExtra("state", -1));
                            c2402e.m4966b();
                            break;
                        }
                    } else {
                        int intExtra = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
                        if (intExtra == 0) {
                            Log.i("HeadsetAudioRouter", "Bluetooth SCO disconnected.");
                            c2402e.m4966b();
                            break;
                        } else if (intExtra == 1) {
                            Log.i("HeadsetAudioRouter", "Bluetooth SCO connected: microphone active on Bluetooth headset.");
                            break;
                        }
                    }
                }
                break;
        }
    }
}
