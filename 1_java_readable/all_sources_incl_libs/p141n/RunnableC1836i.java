package p141n;

import android.view.View;
import p138m.InterfaceC1666k;
import p138m.MenuC1668m;

/* renamed from: n.i */
/* loaded from: classes.dex */
public final class RunnableC1836i implements Runnable {

    /* renamed from: b */
    public final C1830g f6352b;

    /* renamed from: c */
    public final /* synthetic */ C1840k f6353c;

    public RunnableC1836i(C1840k c1840k, C1830g c1830g) {
        this.f6353c = c1840k;
        this.f6352b = c1830g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1666k interfaceC1666k;
        C1840k c1840k = this.f6353c;
        MenuC1668m menuC1668m = c1840k.f6363d;
        if (menuC1668m != null && (interfaceC1666k = menuC1668m.f6046e) != null) {
            interfaceC1666k.mo3337k(menuC1668m);
        }
        View view = (View) c1840k.f6368i;
        if (view != null && view.getWindowToken() != null) {
            C1830g c1830g = this.f6352b;
            if (!c1830g.m3776b()) {
                if (c1830g.f6114e != null) {
                    c1830g.m3778d(0, 0, false, false);
                }
            }
            c1840k.f6379t = c1830g;
        }
        c1840k.f6381v = null;
    }
}
