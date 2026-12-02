package p189z1;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.util.Log;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p120h.C1446y;

/* renamed from: z1.e */
/* loaded from: classes.dex */
public final class C2402e {

    /* renamed from: a */
    public final Context f8118a;

    /* renamed from: b */
    public final AudioManager f8119b;

    /* renamed from: c */
    public boolean f8120c;

    /* renamed from: d */
    public boolean f8121d;

    /* renamed from: e */
    public volatile boolean f8122e;

    /* renamed from: f */
    public final C1446y f8123f;

    /* renamed from: g */
    public final C2401d f8124g;

    public C2402e(Context context) {
        this.f8118a = context;
        Object systemService = context.getSystemService("audio");
        AbstractC1547i.m3503c("null cannot be cast to non-null type android.media.AudioManager", systemService);
        this.f8119b = (AudioManager) systemService;
        this.f8123f = new C1446y(1, this);
        this.f8124g = new C2401d(this);
    }

    /* renamed from: a */
    public final AudioDeviceInfo m4965a() {
        List availableCommunicationDevices;
        int i = Build.VERSION.SDK_INT;
        Object obj = null;
        AudioManager audioManager = this.f8119b;
        if (i < 31) {
            AudioDeviceInfo[] devices = audioManager.getDevices(1);
            AbstractC1547i.m3502b(devices);
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (audioDeviceInfo.getType() == 7 || audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 22) {
                    return audioDeviceInfo;
                }
            }
            return null;
        }
        availableCommunicationDevices = audioManager.getAvailableCommunicationDevices();
        AbstractC1547i.m3504d("getAvailableCommunicationDevices(...)", availableCommunicationDevices);
        for (Object obj2 : availableCommunicationDevices) {
            AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) obj2;
            if (audioDeviceInfo2.getType() == 26 || audioDeviceInfo2.getType() == 7 || audioDeviceInfo2.getType() == 3 || audioDeviceInfo2.getType() == 22) {
                obj = obj2;
                break;
            }
        }
        return (AudioDeviceInfo) obj;
    }

    /* renamed from: b */
    public final void m4966b() {
        boolean communicationDevice;
        try {
            AudioDeviceInfo m4965a = m4965a();
            this.f8122e = m4965a != null;
            if (m4965a == null) {
                Log.i("HeadsetAudioRouter", "No external headset connected. Routing strictly to LOUDSPEAKER (main speaker).");
                if (Build.VERSION.SDK_INT >= 31) {
                    this.f8119b.clearCommunicationDevice();
                }
                if (this.f8121d) {
                    try {
                        this.f8119b.stopBluetoothSco();
                        this.f8119b.setBluetoothScoOn(false);
                    } catch (Exception unused) {
                    }
                    this.f8121d = false;
                }
                this.f8119b.setMode(0);
                this.f8119b.setSpeakerphoneOn(true);
                return;
            }
            CharSequence productName = m4965a.getProductName();
            Log.i("HeadsetAudioRouter", "External headset detected: " + ((Object) productName) + " (type=" + m4965a.getType() + "). Routing to headset.");
            this.f8119b.setMode(3);
            if (Build.VERSION.SDK_INT >= 31) {
                communicationDevice = this.f8119b.setCommunicationDevice(m4965a);
                Log.i("HeadsetAudioRouter", "setCommunicationDevice: " + ((Object) m4965a.getProductName()) + " -> success=" + communicationDevice);
            } else if (this.f8119b.isBluetoothScoAvailableOffCall() && !this.f8119b.isBluetoothScoOn()) {
                this.f8119b.startBluetoothSco();
                this.f8119b.setBluetoothScoOn(true);
                this.f8121d = true;
            }
            this.f8119b.setSpeakerphoneOn(false);
        } catch (Exception e) {
            Log.w("HeadsetAudioRouter", "Failed in routeToOptimalAudio: " + e.getMessage());
        }
    }
}
