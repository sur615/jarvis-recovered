package p002A1;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityService$TakeScreenshotCallback;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import android.util.Log;
import kotlin.jvm.internal.AbstractC1547i;
import p164t.AbstractC2059a;

/* renamed from: A1.m */
/* loaded from: classes.dex */
public final class C0016m implements AccessibilityService$TakeScreenshotCallback {

    /* renamed from: a */
    public final /* synthetic */ C0009f f44a;

    public C0016m(C0009f c0009f) {
        this.f44a = c0009f;
    }

    public final void onFailure(int i) {
        Log.w("JarvisAccessibility", "takeScreenshot failed with errorCode: " + i);
        this.f44a.invoke(null);
    }

    public final void onSuccess(AccessibilityService.ScreenshotResult screenshotResult) {
        HardwareBuffer hardwareBuffer;
        ColorSpace colorSpace;
        Bitmap wrapHardwareBuffer;
        AbstractC1547i.m3505e("screenshotResult", screenshotResult);
        try {
            hardwareBuffer = screenshotResult.getHardwareBuffer();
            AbstractC1547i.m3504d("getHardwareBuffer(...)", hardwareBuffer);
            colorSpace = screenshotResult.getColorSpace();
            AbstractC1547i.m3504d("getColorSpace(...)", colorSpace);
            wrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, colorSpace);
            Bitmap copy = wrapHardwareBuffer != null ? wrapHardwareBuffer.copy(Bitmap.Config.ARGB_8888, false) : null;
            hardwareBuffer.close();
            if (wrapHardwareBuffer != null) {
                wrapHardwareBuffer.recycle();
            }
            this.f44a.invoke(copy);
        } catch (Exception e) {
            AbstractC2059a.m4319c("Error wrapping hardware buffer screenshot: ", e.getMessage(), "JarvisAccessibility");
            this.f44a.invoke(null);
        }
    }
}
