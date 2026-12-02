package p061Q1;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.jarvis.assistant.p104ui.home.MainActivity;
import kotlin.jvm.internal.AbstractC1547i;
import p120h.AbstractActivityC1430i;

/* renamed from: Q1.u */
/* loaded from: classes.dex */
public final class C0673u extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: a */
    public final /* synthetic */ C0674v f2262a;

    public C0673u(C0674v c0674v) {
        this.f2262a = c0674v;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        AbstractC1547i.m3505e("e", motionEvent);
        AbstractActivityC1430i m3282g = this.f2262a.m3282g();
        MainActivity mainActivity = m3282g instanceof MainActivity ? (MainActivity) m3282g : null;
        if (mainActivity != null) {
            mainActivity.m3130x();
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        AbstractC1547i.m3505e("e", motionEvent);
        AbstractActivityC1430i m3282g = this.f2262a.m3282g();
        MainActivity mainActivity = m3282g instanceof MainActivity ? (MainActivity) m3282g : null;
        if (mainActivity == null) {
            return true;
        }
        mainActivity.m3131y();
        return true;
    }
}
