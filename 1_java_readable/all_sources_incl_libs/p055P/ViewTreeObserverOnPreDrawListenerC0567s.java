package p055P;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: P.s */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0567s implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: b */
    public final View f2008b;

    /* renamed from: c */
    public ViewTreeObserver f2009c;

    /* renamed from: d */
    public final Runnable f2010d;

    public ViewTreeObserverOnPreDrawListenerC0567s(View view, Runnable runnable) {
        this.f2008b = view;
        this.f2009c = view.getViewTreeObserver();
        this.f2010d = runnable;
    }

    /* renamed from: a */
    public static void m1332a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        ViewTreeObserverOnPreDrawListenerC0567s viewTreeObserverOnPreDrawListenerC0567s = new ViewTreeObserverOnPreDrawListenerC0567s(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0567s);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC0567s);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean isAlive = this.f2009c.isAlive();
        View view = this.f2008b;
        if (isAlive) {
            this.f2009c.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f2010d.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f2009c = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean isAlive = this.f2009c.isAlive();
        View view2 = this.f2008b;
        if (isAlive) {
            this.f2009c.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
