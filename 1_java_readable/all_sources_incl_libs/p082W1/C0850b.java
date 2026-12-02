package p082W1;

import android.hardware.display.VirtualDisplay;
import android.util.Log;

/* renamed from: W1.b */
/* loaded from: classes.dex */
public final class C0850b extends VirtualDisplay.Callback {
    @Override // android.hardware.display.VirtualDisplay.Callback
    public final void onPaused() {
        Log.d("ScreenCaptureManager", "VirtualDisplay paused");
    }

    @Override // android.hardware.display.VirtualDisplay.Callback
    public final void onResumed() {
        Log.d("ScreenCaptureManager", "VirtualDisplay resumed");
    }

    @Override // android.hardware.display.VirtualDisplay.Callback
    public final void onStopped() {
        Log.d("ScreenCaptureManager", "VirtualDisplay stopped");
    }
}
