package p055P;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* renamed from: P.D */
/* loaded from: classes.dex */
public final class ViewOnApplyWindowInsetsListenerC0509D implements View.OnApplyWindowInsetsListener {

    /* renamed from: a */
    public C0574v0 f1908a = null;

    /* renamed from: b */
    public final /* synthetic */ View f1909b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC0561p f1910c;

    public ViewOnApplyWindowInsetsListenerC0509D(View view, InterfaceC0561p interfaceC0561p) {
        this.f1909b = view;
        this.f1910c = interfaceC0561p;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        C0574v0 m1338g = C0574v0.m1338g(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        InterfaceC0561p interfaceC0561p = this.f1910c;
        if (i < 30) {
            AbstractC0510E.m1142a(windowInsets, this.f1909b);
            if (m1338g.equals(this.f1908a)) {
                return interfaceC0561p.mo91f(view, m1338g).m1343f();
            }
        }
        this.f1908a = m1338g;
        C0574v0 mo91f = interfaceC0561p.mo91f(view, m1338g);
        if (i >= 30) {
            return mo91f.m1343f();
        }
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        AbstractC0508C.m1141c(view);
        return mo91f.m1343f();
    }
}
