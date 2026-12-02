package p167t2;

import p085X1.C0908d;
import p099b2.C1171e;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p186y2.AbstractC2351a;
import p186y2.C2370t;

/* renamed from: t2.t0 */
/* loaded from: classes.dex */
public final class C2165t0 extends C2370t {

    /* renamed from: f */
    public final ThreadLocal f7085f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2165t0(InterfaceC1170d interfaceC1170d, InterfaceC1175i interfaceC1175i) {
        super(interfaceC1170d, interfaceC1175i.get(r0) == null ? interfaceC1175i.plus(r0) : interfaceC1175i);
        C2167u0 c2167u0 = C2167u0.f7091b;
        this.f7085f = new ThreadLocal();
        if (interfaceC1170d.getContext().get(C1171e.f4006b) instanceof AbstractC2160r) {
            return;
        }
        Object m4907m = AbstractC2351a.m4907m(interfaceC1175i, null);
        AbstractC2351a.m4901g(interfaceC1175i, m4907m);
        m4496V(interfaceC1175i, m4907m);
    }

    /* renamed from: U */
    public final boolean m4495U() {
        boolean z2 = this.threadLocalIsSet && this.f7085f.get() == null;
        this.f7085f.remove();
        return !z2;
    }

    /* renamed from: V */
    public final void m4496V(InterfaceC1175i interfaceC1175i, Object obj) {
        this.threadLocalIsSet = true;
        this.f7085f.set(new C0908d(interfaceC1175i, obj));
    }

    @Override // p186y2.C2370t, p167t2.C2139g0
    /* renamed from: n */
    public final void mo4403n(Object obj) {
        if (this.threadLocalIsSet) {
            C0908d c0908d = (C0908d) this.f7085f.get();
            if (c0908d != null) {
                AbstractC2351a.m4901g((InterfaceC1175i) c0908d.f3059b, c0908d.f3060c);
            }
            this.f7085f.remove();
        }
        Object m4515r = AbstractC2168v.m4515r(obj);
        InterfaceC1170d interfaceC1170d = this.f7819e;
        InterfaceC1175i context = interfaceC1170d.getContext();
        Object m4907m = AbstractC2351a.m4907m(context, null);
        C2165t0 m4521x = m4907m != AbstractC2351a.f7783f ? AbstractC2168v.m4521x(interfaceC1170d, context, m4907m) : null;
        try {
            this.f7819e.resumeWith(m4515r);
        } finally {
            if (m4521x == null || m4521x.m4495U()) {
                AbstractC2351a.m4901g(context, m4907m);
            }
        }
    }
}
