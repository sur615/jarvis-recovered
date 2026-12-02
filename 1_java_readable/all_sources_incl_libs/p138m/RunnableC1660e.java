package p138m;

import p135l0.C1606d;

/* renamed from: m.e */
/* loaded from: classes.dex */
public final class RunnableC1660e implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ C1661f f5995b;

    /* renamed from: c */
    public final /* synthetic */ C1670o f5996c;

    /* renamed from: d */
    public final /* synthetic */ MenuC1668m f5997d;

    /* renamed from: e */
    public final /* synthetic */ C1606d f5998e;

    public RunnableC1660e(C1606d c1606d, C1661f c1661f, C1670o c1670o, MenuC1668m menuC1668m) {
        this.f5998e = c1606d;
        this.f5995b = c1661f;
        this.f5996c = c1670o;
        this.f5997d = menuC1668m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1661f c1661f = this.f5995b;
        if (c1661f != null) {
            C1606d c1606d = this.f5998e;
            ((ViewOnKeyListenerC1662g) c1606d.f5726c).f6002A = true;
            c1661f.f6000b.m3755c(false);
            ((ViewOnKeyListenerC1662g) c1606d.f5726c).f6002A = false;
        }
        C1670o c1670o = this.f5996c;
        if (c1670o.isEnabled() && c1670o.hasSubMenu()) {
            this.f5997d.m3761q(c1670o, null, 4);
        }
    }
}
