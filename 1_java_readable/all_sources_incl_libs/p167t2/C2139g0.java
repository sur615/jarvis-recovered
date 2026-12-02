package p167t2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC1547i;
import p040K2.AbstractC0415l;
import p070S2.AbstractC0730a;
import p085X1.C0906b;
import p089Z.C0958p;
import p099b2.InterfaceC1173g;
import p099b2.InterfaceC1174h;
import p099b2.InterfaceC1175i;
import p133k2.InterfaceC1532p;
import p186y2.AbstractC2367q;
import p186y2.C2361k;

/* renamed from: t2.g0 */
/* loaded from: classes.dex */
public class C2139g0 implements InterfaceC2123X, InterfaceC2149l0 {

    /* renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7053b = AtomicReferenceFieldUpdater.newUpdater(C2139g0.class, Object.class, "_state$volatile");

    /* renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7054c = AtomicReferenceFieldUpdater.newUpdater(C2139g0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public C2139g0(boolean z2) {
        this._state$volatile = z2 ? AbstractC2168v.f7101j : AbstractC2168v.f7100i;
    }

    /* renamed from: J */
    public static C2146k m4465J(C2361k c2361k) {
        while (c2361k.mo4490j()) {
            C2361k m4915f = c2361k.m4915f();
            if (m4915f == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C2361k.f7803c;
                Object obj = atomicReferenceFieldUpdater.get(c2361k);
                while (true) {
                    c2361k = (C2361k) obj;
                    if (!c2361k.mo4490j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(c2361k);
                }
            } else {
                c2361k = m4915f;
            }
        }
        while (true) {
            c2361k = c2361k.m4918i();
            if (!c2361k.mo4490j()) {
                if (c2361k instanceof C2146k) {
                    return (C2146k) c2361k;
                }
                if (c2361k instanceof C2143i0) {
                    return null;
                }
            }
        }
    }

    /* renamed from: P */
    public static String m4466P(Object obj) {
        if (!(obj instanceof C2135e0)) {
            return obj instanceof InterfaceC2118S ? ((InterfaceC2118S) obj).mo4412b() ? "Active" : "New" : obj instanceof C2150m ? "Cancelled" : "Completed";
        }
        C2135e0 c2135e0 = (C2135e0) obj;
        return c2135e0.m4444d() ? "Cancelling" : c2135e0.m4445f() ? "Completing" : "Active";
    }

    /* renamed from: A */
    public final C2143i0 m4467A(InterfaceC2118S interfaceC2118S) {
        C2143i0 mo4413e = interfaceC2118S.mo4413e();
        if (mo4413e != null) {
            return mo4413e;
        }
        if (interfaceC2118S instanceof C2107G) {
            return new C2143i0();
        }
        if (interfaceC2118S instanceof AbstractC2131c0) {
            m4477N((AbstractC2131c0) interfaceC2118S);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC2118S).toString());
    }

    /* renamed from: B */
    public final Object m4468B() {
        while (true) {
            Object obj = f7053b.get(this);
            if (!(obj instanceof AbstractC2367q)) {
                return obj;
            }
            ((AbstractC2367q) obj).mo4908a(this);
        }
    }

    /* renamed from: C */
    public boolean mo4469C(Throwable th) {
        return false;
    }

    /* renamed from: D */
    public void mo4433D(C0906b c0906b) {
        throw c0906b;
    }

    /* renamed from: E */
    public final void m4470E(InterfaceC2123X interfaceC2123X) {
        int m4478O;
        C2145j0 c2145j0 = C2145j0.f7058b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7054c;
        if (interfaceC2123X == null) {
            atomicReferenceFieldUpdater.set(this, c2145j0);
            return;
        }
        C2139g0 c2139g0 = (C2139g0) interfaceC2123X;
        do {
            m4478O = c2139g0.m4478O(c2139g0.m4468B());
            if (m4478O == 0) {
                break;
            }
        } while (m4478O != 1);
        InterfaceC2144j interfaceC2144j = (InterfaceC2144j) AbstractC2168v.m4511n(c2139g0, true, new C2146k(this), 2);
        atomicReferenceFieldUpdater.set(this, interfaceC2144j);
        if (m4468B() instanceof InterfaceC2118S) {
            return;
        }
        interfaceC2144j.mo4410a();
        atomicReferenceFieldUpdater.set(this, c2145j0);
    }

    /* renamed from: F */
    public final InterfaceC2105E m4471F(boolean z2, boolean z3, InterfaceC2121V interfaceC2121V) {
        AbstractC2131c0 abstractC2131c0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable th;
        if (z2) {
            abstractC2131c0 = interfaceC2121V instanceof AbstractC2125Z ? (AbstractC2125Z) interfaceC2121V : null;
            if (abstractC2131c0 == null) {
                abstractC2131c0 = new C2122W(interfaceC2121V);
            }
        } else {
            abstractC2131c0 = interfaceC2121V instanceof AbstractC2131c0 ? (AbstractC2131c0) interfaceC2121V : null;
            if (abstractC2131c0 == null) {
                abstractC2131c0 = new C2106F(1, interfaceC2121V);
            }
        }
        abstractC2131c0.f7032e = this;
        while (true) {
            Object m4468B = m4468B();
            if (m4468B instanceof C2107G) {
                C2107G c2107g = (C2107G) m4468B;
                if (c2107g.f7005b) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f7053b;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, m4468B, abstractC2131c0)) {
                        if (atomicReferenceFieldUpdater2.get(this) != m4468B) {
                            break;
                        }
                    }
                    return abstractC2131c0;
                }
                C2143i0 c2143i0 = new C2143i0();
                InterfaceC2118S c2117q = c2107g.f7005b ? c2143i0 : new C2117Q(c2143i0);
                do {
                    atomicReferenceFieldUpdater = f7053b;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, c2107g, c2117q)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == c2107g);
            } else {
                if (!(m4468B instanceof InterfaceC2118S)) {
                    if (z3) {
                        C2150m c2150m = m4468B instanceof C2150m ? (C2150m) m4468B : null;
                        interfaceC2121V.mo4411d(c2150m != null ? c2150m.f7066a : null);
                    }
                    return C2145j0.f7058b;
                }
                C2143i0 mo4413e = ((InterfaceC2118S) m4468B).mo4413e();
                if (mo4413e == null) {
                    AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.JobNode", m4468B);
                    m4477N((AbstractC2131c0) m4468B);
                } else {
                    InterfaceC2105E interfaceC2105E = C2145j0.f7058b;
                    if (z2 && (m4468B instanceof C2135e0)) {
                        synchronized (m4468B) {
                            try {
                                th = ((C2135e0) m4468B).m4443c();
                                if (th != null) {
                                    if ((interfaceC2121V instanceof C2146k) && !((C2135e0) m4468B).m4445f()) {
                                    }
                                }
                                if (m4480l((InterfaceC2118S) m4468B, mo4413e, abstractC2131c0)) {
                                    if (th == null) {
                                        return abstractC2131c0;
                                    }
                                    interfaceC2105E = abstractC2131c0;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } else {
                        th = null;
                    }
                    if (th != null) {
                        if (z3) {
                            interfaceC2121V.mo4411d(th);
                        }
                        return interfaceC2105E;
                    }
                    if (m4480l((InterfaceC2118S) m4468B, mo4413e, abstractC2131c0)) {
                        return abstractC2131c0;
                    }
                }
            }
        }
    }

    /* renamed from: G */
    public boolean mo4472G() {
        return this instanceof C2130c;
    }

    /* renamed from: H */
    public final Object m4473H(Object obj) {
        Object m4479Q;
        do {
            m4479Q = m4479Q(m4468B(), obj);
            if (m4479Q == AbstractC2168v.f7095d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C2150m c2150m = obj instanceof C2150m ? (C2150m) obj : null;
                throw new IllegalStateException(str, c2150m != null ? c2150m.f7066a : null);
            }
        } while (m4479Q == AbstractC2168v.f7097f);
        return m4479Q;
    }

    /* renamed from: I */
    public String mo4474I() {
        return getClass().getSimpleName();
    }

    /* renamed from: K */
    public final void m4475K(C2143i0 c2143i0, Throwable th) {
        Object m4917h = c2143i0.m4917h();
        AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }", m4917h);
        C0906b c0906b = null;
        for (C2361k c2361k = (C2361k) m4917h; !c2361k.equals(c2143i0); c2361k = c2361k.m4918i()) {
            if (c2361k instanceof AbstractC2125Z) {
                AbstractC2131c0 abstractC2131c0 = (AbstractC2131c0) c2361k;
                try {
                    abstractC2131c0.mo4411d(th);
                } catch (Throwable th2) {
                    if (c0906b != null) {
                        AbstractC0415l.m956a(c0906b, th2);
                    } else {
                        c0906b = new C0906b("Exception in completion handler " + abstractC2131c0 + " for " + this, th2);
                    }
                }
            }
        }
        if (c0906b != null) {
            mo4433D(c0906b);
        }
        m4483q(th);
    }

    /* renamed from: L */
    public void mo4434L(Object obj) {
    }

    /* renamed from: M */
    public void mo4476M() {
    }

    /* renamed from: N */
    public final void m4477N(AbstractC2131c0 abstractC2131c0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C2143i0 c2143i0 = new C2143i0();
        abstractC2131c0.getClass();
        C2361k.f7803c.set(c2143i0, abstractC2131c0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C2361k.f7802b;
        atomicReferenceFieldUpdater2.set(c2143i0, abstractC2131c0);
        loop0: while (true) {
            if (abstractC2131c0.m4917h() == abstractC2131c0) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(abstractC2131c0, abstractC2131c0, c2143i0)) {
                    if (atomicReferenceFieldUpdater2.get(abstractC2131c0) != abstractC2131c0) {
                        break;
                    }
                }
                c2143i0.m4916g(abstractC2131c0);
                break loop0;
            }
            break;
        }
        C2361k m4918i = abstractC2131c0.m4918i();
        do {
            atomicReferenceFieldUpdater = f7053b;
            if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC2131c0, m4918i)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == abstractC2131c0);
    }

    /* renamed from: O */
    public final int m4478O(Object obj) {
        boolean z2 = obj instanceof C2107G;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7053b;
        if (z2) {
            if (((C2107G) obj).f7005b) {
                return 0;
            }
            C2107G c2107g = AbstractC2168v.f7101j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c2107g)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            mo4476M();
            return 1;
        }
        if (!(obj instanceof C2117Q)) {
            return 0;
        }
        C2143i0 c2143i0 = ((C2117Q) obj).f7021b;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c2143i0)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        mo4476M();
        return 1;
    }

    /* renamed from: Q */
    public final Object m4479Q(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof InterfaceC2118S)) {
            return AbstractC2168v.f7095d;
        }
        if (((obj instanceof C2107G) || (obj instanceof AbstractC2131c0)) && !(obj instanceof C2146k) && !(obj2 instanceof C2150m)) {
            InterfaceC2118S interfaceC2118S = (InterfaceC2118S) obj;
            Object c2119t = obj2 instanceof InterfaceC2118S ? new C2119T((InterfaceC2118S) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f7053b;
                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC2118S, c2119t)) {
                    mo4434L(obj2);
                    m4485t(interfaceC2118S, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == interfaceC2118S);
            return AbstractC2168v.f7097f;
        }
        InterfaceC2118S interfaceC2118S2 = (InterfaceC2118S) obj;
        C2143i0 m4467A = m4467A(interfaceC2118S2);
        if (m4467A == null) {
            return AbstractC2168v.f7097f;
        }
        C2146k c2146k = null;
        C2135e0 c2135e0 = interfaceC2118S2 instanceof C2135e0 ? (C2135e0) interfaceC2118S2 : null;
        if (c2135e0 == null) {
            c2135e0 = new C2135e0(m4467A, null);
        }
        synchronized (c2135e0) {
            try {
                if (c2135e0.m4445f()) {
                    return AbstractC2168v.f7095d;
                }
                C2135e0.f7040c.set(c2135e0, 1);
                if (c2135e0 != interfaceC2118S2) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f7053b;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, interfaceC2118S2, c2135e0)) {
                        if (atomicReferenceFieldUpdater2.get(this) != interfaceC2118S2) {
                            return AbstractC2168v.f7097f;
                        }
                    }
                }
                boolean m4444d = c2135e0.m4444d();
                C2150m c2150m = obj2 instanceof C2150m ? (C2150m) obj2 : null;
                if (c2150m != null) {
                    c2135e0.m4442a(c2150m.f7066a);
                }
                Throwable m4443c = c2135e0.m4443c();
                if (m4444d) {
                    m4443c = null;
                }
                if (m4443c != null) {
                    m4475K(m4467A, m4443c);
                }
                C2146k c2146k2 = interfaceC2118S2 instanceof C2146k ? (C2146k) interfaceC2118S2 : null;
                if (c2146k2 == null) {
                    C2143i0 mo4413e = interfaceC2118S2.mo4413e();
                    if (mo4413e != null) {
                        c2146k = m4465J(mo4413e);
                    }
                } else {
                    c2146k = c2146k2;
                }
                if (c2146k != null) {
                    while (AbstractC2168v.m4511n(c2146k.f7059f, false, new C2133d0(this, c2135e0, c2146k, obj2), 1) == C2145j0.f7058b) {
                        c2146k = m4465J(c2146k);
                        if (c2146k == null) {
                        }
                    }
                    return AbstractC2168v.f7096e;
                }
                return m4487v(c2135e0, obj2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p167t2.InterfaceC2123X
    /* renamed from: a */
    public void mo4431a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new C2124Y(mo4438r(), null, this);
        }
        mo4482p(cancellationException);
    }

    @Override // p167t2.InterfaceC2123X
    /* renamed from: b */
    public boolean mo4432b() {
        Object m4468B = m4468B();
        return (m4468B instanceof InterfaceC2118S) && ((InterfaceC2118S) m4468B).mo4412b();
    }

    @Override // p099b2.InterfaceC1175i
    public final Object fold(Object obj, InterfaceC1532p interfaceC1532p) {
        return interfaceC1532p.invoke(obj, this);
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1173g get(InterfaceC1174h interfaceC1174h) {
        return AbstractC0730a.m1594v(this, interfaceC1174h);
    }

    @Override // p099b2.InterfaceC1173g
    public final InterfaceC1174h getKey() {
        return C2162s.f7083c;
    }

    /* renamed from: l */
    public final boolean m4480l(InterfaceC2118S interfaceC2118S, C2143i0 c2143i0, AbstractC2131c0 abstractC2131c0) {
        char c3;
        C2137f0 c2137f0 = new C2137f0(abstractC2131c0, this, interfaceC2118S);
        do {
            C2361k m4915f = c2143i0.m4915f();
            if (m4915f == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C2361k.f7803c;
                Object obj = atomicReferenceFieldUpdater.get(c2143i0);
                while (true) {
                    m4915f = (C2361k) obj;
                    if (!m4915f.mo4490j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(m4915f);
                }
            }
            C2361k.f7803c.set(abstractC2131c0, m4915f);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C2361k.f7802b;
            atomicReferenceFieldUpdater2.set(abstractC2131c0, c2143i0);
            c2137f0.f7045c = c2143i0;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(m4915f, c2143i0, c2137f0)) {
                    c3 = c2137f0.mo4908a(m4915f) == null ? (char) 1 : (char) 2;
                } else if (atomicReferenceFieldUpdater2.get(m4915f) != c2143i0) {
                    c3 = 0;
                    break;
                }
            }
            if (c3 == 1) {
                return true;
            }
        } while (c3 != 2);
        return false;
    }

    /* renamed from: m */
    public void mo4402m(Object obj) {
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1175i minusKey(InterfaceC1174h interfaceC1174h) {
        return AbstractC0730a.m1561H(this, interfaceC1174h);
    }

    /* renamed from: n */
    public void mo4403n(Object obj) {
        mo4402m(obj);
    }

    /* renamed from: o */
    public final boolean m4481o(Object obj) {
        C0958p c0958p;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2 = AbstractC2168v.f7095d;
        if (mo4440z()) {
            do {
                Object m4468B = m4468B();
                if (!(m4468B instanceof InterfaceC2118S) || ((m4468B instanceof C2135e0) && ((C2135e0) m4468B).m4445f())) {
                    obj2 = AbstractC2168v.f7095d;
                    break;
                }
                obj2 = m4479Q(m4468B, new C2150m(m4486u(obj), false));
            } while (obj2 == AbstractC2168v.f7097f);
            if (obj2 == AbstractC2168v.f7096e) {
                return true;
            }
        }
        if (obj2 == AbstractC2168v.f7095d) {
            Throwable th = null;
            loop1: while (true) {
                Object m4468B2 = m4468B();
                if (!(m4468B2 instanceof C2135e0)) {
                    if (!(m4468B2 instanceof InterfaceC2118S)) {
                        c0958p = AbstractC2168v.f7098g;
                        break;
                    }
                    if (th == null) {
                        th = m4486u(obj);
                    }
                    InterfaceC2118S interfaceC2118S = (InterfaceC2118S) m4468B2;
                    if (interfaceC2118S.mo4412b()) {
                        C2143i0 m4467A = m4467A(interfaceC2118S);
                        if (m4467A == null) {
                            continue;
                        } else {
                            C2135e0 c2135e0 = new C2135e0(m4467A, th);
                            do {
                                atomicReferenceFieldUpdater = f7053b;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC2118S, c2135e0)) {
                                    m4475K(m4467A, th);
                                    c0958p = AbstractC2168v.f7095d;
                                    break loop1;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == interfaceC2118S);
                        }
                    } else {
                        Object m4479Q = m4479Q(m4468B2, new C2150m(th, false));
                        if (m4479Q == AbstractC2168v.f7095d) {
                            throw new IllegalStateException(("Cannot happen in " + m4468B2).toString());
                        }
                        if (m4479Q != AbstractC2168v.f7097f) {
                            obj2 = m4479Q;
                            break;
                        }
                    }
                } else {
                    synchronized (m4468B2) {
                        try {
                            C2135e0 c2135e02 = (C2135e0) m4468B2;
                            c2135e02.getClass();
                            if (C2135e0.f7042e.get(c2135e02) == AbstractC2168v.f7099h) {
                                c0958p = AbstractC2168v.f7098g;
                            } else {
                                boolean m4444d = ((C2135e0) m4468B2).m4444d();
                                if (th == null) {
                                    th = m4486u(obj);
                                }
                                ((C2135e0) m4468B2).m4442a(th);
                                Throwable m4443c = m4444d ? null : ((C2135e0) m4468B2).m4443c();
                                if (m4443c != null) {
                                    m4475K(((C2135e0) m4468B2).f7043b, m4443c);
                                }
                                c0958p = AbstractC2168v.f7095d;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
            obj2 = c0958p;
        }
        if (obj2 != AbstractC2168v.f7095d && obj2 != AbstractC2168v.f7096e) {
            if (obj2 == AbstractC2168v.f7098g) {
                return false;
            }
            mo4402m(obj2);
        }
        return true;
    }

    /* renamed from: p */
    public void mo4482p(CancellationException cancellationException) {
        m4481o(cancellationException);
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1175i plus(InterfaceC1175i interfaceC1175i) {
        return AbstractC0730a.m1566M(this, interfaceC1175i);
    }

    /* renamed from: q */
    public final boolean m4483q(Throwable th) {
        if (mo4472G()) {
            return true;
        }
        boolean z2 = th instanceof CancellationException;
        InterfaceC2144j interfaceC2144j = (InterfaceC2144j) f7054c.get(this);
        return (interfaceC2144j == null || interfaceC2144j == C2145j0.f7058b) ? z2 : interfaceC2144j.mo4491c(th) || z2;
    }

    /* renamed from: r */
    public String mo4438r() {
        return "Job was cancelled";
    }

    /* renamed from: s */
    public boolean mo4484s(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return m4481o(th) && mo4439y();
    }

    /* renamed from: t */
    public final void m4485t(InterfaceC2118S interfaceC2118S, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7054c;
        InterfaceC2144j interfaceC2144j = (InterfaceC2144j) atomicReferenceFieldUpdater.get(this);
        if (interfaceC2144j != null) {
            interfaceC2144j.mo4410a();
            atomicReferenceFieldUpdater.set(this, C2145j0.f7058b);
        }
        C0906b c0906b = null;
        C2150m c2150m = obj instanceof C2150m ? (C2150m) obj : null;
        Throwable th = c2150m != null ? c2150m.f7066a : null;
        if (interfaceC2118S instanceof AbstractC2131c0) {
            try {
                ((AbstractC2131c0) interfaceC2118S).mo4411d(th);
                return;
            } catch (Throwable th2) {
                mo4433D(new C0906b("Exception in completion handler " + interfaceC2118S + " for " + this, th2));
                return;
            }
        }
        C2143i0 mo4413e = interfaceC2118S.mo4413e();
        if (mo4413e != null) {
            Object m4917h = mo4413e.m4917h();
            AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }", m4917h);
            for (C2361k c2361k = (C2361k) m4917h; !c2361k.equals(mo4413e); c2361k = c2361k.m4918i()) {
                if (c2361k instanceof AbstractC2131c0) {
                    AbstractC2131c0 abstractC2131c0 = (AbstractC2131c0) c2361k;
                    try {
                        abstractC2131c0.mo4411d(th);
                    } catch (Throwable th3) {
                        if (c0906b != null) {
                            AbstractC0415l.m956a(c0906b, th3);
                        } else {
                            c0906b = new C0906b("Exception in completion handler " + abstractC2131c0 + " for " + this, th3);
                        }
                    }
                }
            }
            if (c0906b != null) {
                mo4433D(c0906b);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo4474I() + '{' + m4466P(m4468B()) + '}');
        sb.append('@');
        sb.append(AbstractC2168v.m4508k(this));
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    /* renamed from: u */
    public final Throwable m4486u(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        C2139g0 c2139g0 = (C2139g0) ((InterfaceC2149l0) obj);
        Object m4468B = c2139g0.m4468B();
        if (m4468B instanceof C2135e0) {
            cancellationException = ((C2135e0) m4468B).m4443c();
        } else if (m4468B instanceof C2150m) {
            cancellationException = ((C2150m) m4468B).f7066a;
        } else {
            if (m4468B instanceof InterfaceC2118S) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + m4468B).toString());
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        if (cancellationException2 == null) {
            cancellationException2 = new C2124Y("Parent job is ".concat(m4466P(m4468B)), cancellationException, c2139g0);
        }
        return cancellationException2;
    }

    /* renamed from: v */
    public final Object m4487v(C2135e0 c2135e0, Object obj) {
        Throwable m4489x;
        C2150m c2150m = obj instanceof C2150m ? (C2150m) obj : null;
        Throwable th = c2150m != null ? c2150m.f7066a : null;
        synchronized (c2135e0) {
            c2135e0.m4444d();
            ArrayList<Throwable> m4446g = c2135e0.m4446g(th);
            m4489x = m4489x(c2135e0, m4446g);
            if (m4489x != null && m4446g.size() > 1) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(m4446g.size()));
                for (Throwable th2 : m4446g) {
                    if (th2 != m4489x && th2 != m4489x && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                        AbstractC0415l.m956a(m4489x, th2);
                    }
                }
            }
        }
        if (m4489x != null && m4489x != th) {
            obj = new C2150m(m4489x, false);
        }
        if (m4489x != null && (m4483q(m4489x) || mo4469C(m4489x))) {
            AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally", obj);
            C2150m.f7065b.compareAndSet((C2150m) obj, 0, 1);
        }
        mo4434L(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7053b;
        Object c2119t = obj instanceof InterfaceC2118S ? new C2119T((InterfaceC2118S) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, c2135e0, c2119t) && atomicReferenceFieldUpdater.get(this) == c2135e0) {
        }
        m4485t(c2135e0, obj);
        return obj;
    }

    /* renamed from: w */
    public final CancellationException m4488w() {
        CancellationException cancellationException;
        Object m4468B = m4468B();
        if (!(m4468B instanceof C2135e0)) {
            if (m4468B instanceof InterfaceC2118S) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(m4468B instanceof C2150m)) {
                return new C2124Y(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C2150m) m4468B).f7066a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new C2124Y(mo4438r(), th, this) : cancellationException;
        }
        Throwable m4443c = ((C2135e0) m4468B).m4443c();
        if (m4443c == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = m4443c instanceof CancellationException ? (CancellationException) m4443c : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (concat == null) {
            concat = mo4438r();
        }
        return new C2124Y(concat, m4443c, this);
    }

    /* renamed from: x */
    public final Throwable m4489x(C2135e0 c2135e0, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (c2135e0.m4444d()) {
                return new C2124Y(mo4438r(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof C2157p0) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                Throwable th3 = (Throwable) next;
                if (th3 != th2 && (th3 instanceof C2157p0)) {
                    obj2 = next;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    /* renamed from: y */
    public boolean mo4439y() {
        return true;
    }

    /* renamed from: z */
    public boolean mo4440z() {
        return false;
    }
}
