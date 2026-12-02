package p081W0;

import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import p113f0.C1393a;

/* renamed from: W0.g */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0842g implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: b */
    public final WeakReference f2685b;

    /* renamed from: c */
    public final WeakReference f2686c;

    public ViewOnAttachStateChangeListenerC0842g(C0845j c0845j, View view) {
        this.f2685b = new WeakReference(c0845j);
        this.f2686c = new WeakReference(view);
    }

    /* renamed from: a */
    public final void m1728a() {
        WeakReference weakReference = this.f2686c;
        if (weakReference.get() != null) {
            ((View) weakReference.get()).removeOnAttachStateChangeListener(this);
            View view = (View) weakReference.get();
            if (view != null) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
        weakReference.clear();
        this.f2685b.clear();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        WeakReference weakReference = this.f2685b;
        if (weakReference.get() == null) {
            m1728a();
            return;
        }
        AbstractC0844i abstractC0844i = (AbstractC0844i) weakReference.get();
        C1393a c1393a = AbstractC0844i.f2701w;
        abstractC0844i.getClass();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        if (this.f2685b.get() == null) {
            m1728a();
        } else if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        if (this.f2685b.get() == null) {
            m1728a();
        } else if (view != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }
}
