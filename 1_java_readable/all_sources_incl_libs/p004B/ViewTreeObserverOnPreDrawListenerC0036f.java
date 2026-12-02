package p004B;

import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: B.f */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0036f implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: b */
    public final /* synthetic */ CoordinatorLayout f112b;

    public ViewTreeObserverOnPreDrawListenerC0036f(CoordinatorLayout coordinatorLayout) {
        this.f112b = coordinatorLayout;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.f112b.m2165p(0);
        return true;
    }
}
