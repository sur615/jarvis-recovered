package p141n;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* renamed from: n.t0 */
/* loaded from: classes.dex */
public final class RunnableC1859t0 implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f6431b;

    /* renamed from: c */
    public final /* synthetic */ AbstractViewOnTouchListenerC1861u0 f6432c;

    public /* synthetic */ RunnableC1859t0(AbstractViewOnTouchListenerC1861u0 abstractViewOnTouchListenerC1861u0, int i) {
        this.f6431b = i;
        this.f6432c = abstractViewOnTouchListenerC1861u0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6431b) {
            case 0:
                ViewParent parent = this.f6432c.f6442e.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                AbstractViewOnTouchListenerC1861u0 abstractViewOnTouchListenerC1861u0 = this.f6432c;
                abstractViewOnTouchListenerC1861u0.m4118a();
                View view = abstractViewOnTouchListenerC1861u0.f6442e;
                if (view.isEnabled() && !view.isLongClickable() && abstractViewOnTouchListenerC1861u0.mo3743c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    abstractViewOnTouchListenerC1861u0.f6445h = true;
                    break;
                }
                break;
        }
    }
}
