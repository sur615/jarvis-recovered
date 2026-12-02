package p096b;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.AbstractC1547i;
import p012D.RunnableC0140a;
import p120h.AbstractActivityC1430i;

/* renamed from: b.k */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnDrawListenerC1116k implements ViewTreeObserver.OnDrawListener, Runnable, Executor {

    /* renamed from: b */
    public final long f3851b = SystemClock.uptimeMillis() + 10000;

    /* renamed from: c */
    public Runnable f3852c;

    /* renamed from: d */
    public boolean f3853d;

    /* renamed from: e */
    public final /* synthetic */ AbstractActivityC1430i f3854e;

    public ViewTreeObserverOnDrawListenerC1116k(AbstractActivityC1430i abstractActivityC1430i) {
        this.f3854e = abstractActivityC1430i;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        AbstractC1547i.m3505e("runnable", runnable);
        this.f3852c = runnable;
        View decorView = this.f3854e.getWindow().getDecorView();
        AbstractC1547i.m3504d("window.decorView", decorView);
        if (!this.f3853d) {
            decorView.postOnAnimation(new RunnableC0140a(14, this));
        } else if (AbstractC1547i.m3501a(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z2;
        Runnable runnable = this.f3852c;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f3851b) {
                this.f3853d = false;
                this.f3854e.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f3852c = null;
        C1122q c1122q = (C1122q) this.f3854e.f3876h.getValue();
        synchronized (c1122q.f3892a) {
            z2 = c1122q.f3893b;
        }
        if (z2) {
            this.f3853d = false;
            this.f3854e.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3854e.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
