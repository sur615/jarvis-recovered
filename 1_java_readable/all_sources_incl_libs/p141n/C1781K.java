package p141n;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import p138m.ViewTreeObserverOnGlobalLayoutListenerC1659d;

/* renamed from: n.K */
/* loaded from: classes.dex */
public final class C1781K implements PopupWindow.OnDismissListener {

    /* renamed from: b */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC1659d f6228b;

    /* renamed from: c */
    public final /* synthetic */ C1783L f6229c;

    public C1781K(C1783L c1783l, ViewTreeObserverOnGlobalLayoutListenerC1659d viewTreeObserverOnGlobalLayoutListenerC1659d) {
        this.f6229c = c1783l;
        this.f6228b = viewTreeObserverOnGlobalLayoutListenerC1659d;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.f6229c.f6234H.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f6228b);
        }
    }
}
