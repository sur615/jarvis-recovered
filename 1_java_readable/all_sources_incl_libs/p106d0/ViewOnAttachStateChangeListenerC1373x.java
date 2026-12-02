package p106d0;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: d0.x */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC1373x implements View.OnAttachStateChangeListener {

    /* renamed from: b */
    public final /* synthetic */ C1343O f5070b;

    /* renamed from: c */
    public final /* synthetic */ LayoutInflaterFactory2C1374y f5071c;

    public ViewOnAttachStateChangeListenerC1373x(LayoutInflaterFactory2C1374y layoutInflaterFactory2C1374y, C1343O c1343o) {
        this.f5071c = layoutInflaterFactory2C1374y;
        this.f5070b = c1343o;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        C1343O c1343o = this.f5070b;
        c1343o.m3234k();
        C1357h.m3257f((ViewGroup) c1343o.f4892c.f5018F.getParent(), this.f5071c.f5072b.m3175E()).m3262e();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
