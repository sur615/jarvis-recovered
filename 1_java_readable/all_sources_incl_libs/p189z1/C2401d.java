package p189z1;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.util.Log;

/* renamed from: z1.d */
/* loaded from: classes.dex */
public final class C2401d extends AudioDeviceCallback {

    /* renamed from: a */
    public final /* synthetic */ C2402e f8117a;

    public C2401d(C2402e c2402e) {
        this.f8117a = c2402e;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        Log.d("HeadsetAudioRouter", "Audio device added, re-routing audio...");
        this.f8117a.m4966b();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        Log.d("HeadsetAudioRouter", "Audio device removed, re-routing audio...");
        this.f8117a.m4966b();
    }
}
