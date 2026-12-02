package p018E1;

import android.hardware.camera2.CameraManager;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: E1.b */
/* loaded from: classes.dex */
public final class C0191b extends CameraManager.TorchCallback {

    /* renamed from: a */
    public final /* synthetic */ C0194e f689a;

    public C0191b(C0194e c0194e) {
        this.f689a = c0194e;
    }

    @Override // android.hardware.camera2.CameraManager.TorchCallback
    public final void onTorchModeChanged(String str, boolean z2) {
        AbstractC1547i.m3505e("cameraId", str);
        String m444d = this.f689a.m444d();
        if (m444d == null || str.equals(m444d)) {
            this.f689a.f707e = z2;
        }
    }
}
