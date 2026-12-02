package p141n;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: n.D0 */
/* loaded from: classes.dex */
public final class ViewOnTouchListenerC1768D0 implements View.OnTouchListener {

    /* renamed from: b */
    public final /* synthetic */ C1770E0 f6178b;

    public ViewOnTouchListenerC1768D0(C1770E0 c1770e0) {
        this.f6178b = c1770e0;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C1870z c1870z;
        int action = motionEvent.getAction();
        int x3 = (int) motionEvent.getX();
        int y3 = (int) motionEvent.getY();
        C1770E0 c1770e0 = this.f6178b;
        if (action == 0 && (c1870z = c1770e0.f6182A) != null && c1870z.isShowing() && x3 >= 0 && x3 < c1770e0.f6182A.getWidth() && y3 >= 0 && y3 < c1770e0.f6182A.getHeight()) {
            c1770e0.f6204w.postDelayed(c1770e0.f6200s, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        c1770e0.f6204w.removeCallbacks(c1770e0.f6200s);
        return false;
    }
}
