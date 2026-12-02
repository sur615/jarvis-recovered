package p052O0;

import android.view.View;
import java.util.WeakHashMap;
import p055P.AbstractC0508C;
import p055P.AbstractC0521P;

/* renamed from: O0.l */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0497l implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.removeOnAttachStateChangeListener(this);
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        AbstractC0508C.m1141c(view);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
