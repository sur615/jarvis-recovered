package p175v2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p007B2.C0073g;
import p089Z.C0958p;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p103c2.EnumC1187a;
import p167t2.AbstractC2126a;
import p167t2.AbstractC2168v;
import p167t2.C2124Y;
import p167t2.C2135e0;
import p167t2.C2150m;
import p182x2.C2316q;

/* renamed from: v2.t */
/* loaded from: classes.dex */
public final class C2231t extends AbstractC2126a implements InterfaceC2232u, InterfaceC2220i {

    /* renamed from: e */
    public final C2216e f7327e;

    public C2231t(InterfaceC1175i interfaceC1175i, C2216e c2216e) {
        super(interfaceC1175i, true);
        this.f7327e = c2216e;
    }

    @Override // p167t2.AbstractC2126a
    /* renamed from: R */
    public final void mo4435R(Throwable th, boolean z2) {
        if (this.f7327e.m4620j(th, false) || z2) {
            return;
        }
        AbstractC2168v.m4510m(this.f7027d, th);
    }

    @Override // p167t2.AbstractC2126a
    /* renamed from: S */
    public final void mo4436S(Object obj) {
        this.f7327e.m4620j(null, false);
    }

    /* renamed from: U */
    public final void m4648U(C0073g c0073g) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C2216e c2216e = this.f7327e;
        c2216e.getClass();
        do {
            atomicReferenceFieldUpdater = C2216e.f7292l;
            if (atomicReferenceFieldUpdater.compareAndSet(c2216e, null, c0073g)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(c2216e) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(c2216e);
            C0958p c0958p = AbstractC2218g.f7312q;
            if (obj != c0958p) {
                if (obj == AbstractC2218g.f7313r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            C0958p c0958p2 = AbstractC2218g.f7313r;
            while (!atomicReferenceFieldUpdater.compareAndSet(c2216e, c0958p, c0958p2)) {
                if (atomicReferenceFieldUpdater.get(c2216e) != c0958p) {
                    break;
                }
            }
            c0073g.invoke(c2216e.m4625o());
            return;
        }
    }

    @Override // p167t2.C2139g0, p167t2.InterfaceC2123X
    /* renamed from: a */
    public final void mo4431a(CancellationException cancellationException) {
        Object m4468B = m4468B();
        if (m4468B instanceof C2150m) {
            return;
        }
        if ((m4468B instanceof C2135e0) && ((C2135e0) m4468B).m4444d()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C2124Y(mo4438r(), null, this);
        }
        mo4482p(cancellationException);
    }

    @Override // p175v2.InterfaceC2235x
    /* renamed from: c */
    public final Object mo4615c(InterfaceC1170d interfaceC1170d, Object obj) {
        return this.f7327e.mo4615c(interfaceC1170d, obj);
    }

    @Override // p175v2.InterfaceC2234w
    /* renamed from: d */
    public final Object mo4616d(C2316q c2316q) {
        C2216e c2216e = this.f7327e;
        c2216e.getClass();
        Object m4608y = C2216e.m4608y(c2216e, c2316q);
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        return m4608y;
    }

    @Override // p175v2.InterfaceC2234w
    /* renamed from: e */
    public final Object mo4617e() {
        return this.f7327e.mo4617e();
    }

    @Override // p175v2.InterfaceC2235x
    /* renamed from: f */
    public final Object mo4618f(Object obj) {
        return this.f7327e.mo4618f(obj);
    }

    @Override // p175v2.InterfaceC2234w
    public final C2213b iterator() {
        C2216e c2216e = this.f7327e;
        c2216e.getClass();
        return new C2213b(c2216e);
    }

    @Override // p167t2.C2139g0
    /* renamed from: p */
    public final void mo4482p(CancellationException cancellationException) {
        this.f7327e.m4620j(cancellationException, true);
        m4481o(cancellationException);
    }
}
