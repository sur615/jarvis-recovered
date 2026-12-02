package p084X0;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import java.util.WeakHashMap;
import p055P.AbstractC0508C;
import p055P.AbstractC0521P;
import p059Q.AccessibilityManagerTouchExplorationStateChangeListenerC0612b;
import p061Q1.C0654b;
import p138m.ViewOnKeyListenerC1654D;
import p138m.ViewOnKeyListenerC1662g;

/* renamed from: X0.l */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0890l implements View.OnAttachStateChangeListener {

    /* renamed from: b */
    public final /* synthetic */ int f2963b;

    /* renamed from: c */
    public final /* synthetic */ Object f2964c;

    public /* synthetic */ ViewOnAttachStateChangeListenerC0890l(int i, Object obj) {
        this.f2963b = i;
        this.f2964c = obj;
    }

    /* renamed from: a */
    private final void m1806a(View view) {
    }

    /* renamed from: b */
    private final void m1807b(View view) {
    }

    /* renamed from: c */
    private final void m1808c(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager;
        Object obj = this.f2964c;
        switch (this.f2963b) {
            case 0:
                C0892n c0892n = (C0892n) obj;
                if (c0892n.f2989v != null && (accessibilityManager = c0892n.f2988u) != null) {
                    WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                    if (c0892n.isAttachedToWindow()) {
                        accessibilityManager.addTouchExplorationStateChangeListener(new AccessibilityManagerTouchExplorationStateChangeListenerC0612b(c0892n.f2989v));
                        break;
                    }
                }
                break;
            case 1:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
                AbstractC0508C.m1141c(view2);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        switch (this.f2963b) {
            case 0:
                C0892n c0892n = (C0892n) this.f2964c;
                C0654b c0654b = c0892n.f2989v;
                if (c0654b != null && (accessibilityManager = c0892n.f2988u) != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(new AccessibilityManagerTouchExplorationStateChangeListenerC0612b(c0654b));
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                ViewOnKeyListenerC1662g viewOnKeyListenerC1662g = (ViewOnKeyListenerC1662g) this.f2964c;
                ViewTreeObserver viewTreeObserver = viewOnKeyListenerC1662g.f6025y;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        viewOnKeyListenerC1662g.f6025y = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC1662g.f6025y.removeGlobalOnLayoutListener(viewOnKeyListenerC1662g.f6010j);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                ViewOnKeyListenerC1654D viewOnKeyListenerC1654D = (ViewOnKeyListenerC1654D) this.f2964c;
                ViewTreeObserver viewTreeObserver2 = viewOnKeyListenerC1654D.f5967p;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        viewOnKeyListenerC1654D.f5967p = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC1654D.f5967p.removeGlobalOnLayoutListener(viewOnKeyListenerC1654D.f5961j);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }
}
