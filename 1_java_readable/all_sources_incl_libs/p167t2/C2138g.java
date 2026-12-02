package p167t2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p085X1.AbstractC0910f;
import p085X1.C0906b;
import p085X1.C0914j;
import p089Z.C0958p;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p103c2.EnumC1187a;
import p108d2.InterfaceC1380d;
import p133k2.InterfaceC1528l;
import p186y2.AbstractC2351a;
import p186y2.AbstractC2371u;
import p186y2.C2358h;

/* renamed from: t2.g */
/* loaded from: classes.dex */
public final class C2138g extends AbstractC2102B implements InterfaceC2136f, InterfaceC1380d, InterfaceC2169v0 {

    /* renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7048g = AtomicIntegerFieldUpdater.newUpdater(C2138g.class, "_decisionAndIndex$volatile");

    /* renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7049h = AtomicReferenceFieldUpdater.newUpdater(C2138g.class, Object.class, "_state$volatile");

    /* renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7050i = AtomicReferenceFieldUpdater.newUpdater(C2138g.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: e */
    public final InterfaceC1170d f7051e;

    /* renamed from: f */
    public final InterfaceC1175i f7052f;

    public C2138g(int i, InterfaceC1170d interfaceC1170d) {
        super(i);
        this.f7051e = interfaceC1170d;
        this.f7052f = interfaceC1170d.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C2128b.f7029a;
    }

    /* renamed from: A */
    public static Object m4449A(InterfaceC2147k0 interfaceC2147k0, Object obj, int i, InterfaceC1528l interfaceC1528l) {
        if ((obj instanceof C2150m) || !AbstractC2168v.m4513p(i)) {
            return obj;
        }
        if (interfaceC1528l != null || (interfaceC2147k0 instanceof C2134e)) {
            return new C2148l(obj, interfaceC2147k0 instanceof C2134e ? (C2134e) interfaceC2147k0 : null, interfaceC1528l, (CancellationException) null, 16);
        }
        return obj;
    }

    /* renamed from: w */
    public static void m4450w(InterfaceC2147k0 interfaceC2147k0, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + interfaceC2147k0 + ", already has " + obj).toString());
    }

    @Override // p167t2.InterfaceC2169v0
    /* renamed from: a */
    public final void mo202a(AbstractC2371u abstractC2371u, int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f7048g;
            i3 = atomicIntegerFieldUpdater.get(this);
            if ((i3 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, ((i3 >> 29) << 29) + i));
        m4460u(abstractC2371u);
    }

    @Override // p167t2.AbstractC2102B
    /* renamed from: b */
    public final void mo4404b(Object obj, CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7049h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC2147k0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof C2150m) {
                return;
            }
            if (!(obj2 instanceof C2148l)) {
                C2148l c2148l = new C2148l(obj2, (C2134e) null, (InterfaceC1528l) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c2148l)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                return;
            }
            C2148l c2148l2 = (C2148l) obj2;
            if (c2148l2.f7064e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C2148l m4492a = C2148l.m4492a(c2148l2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, m4492a)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            C2134e c2134e = c2148l2.f7061b;
            if (c2134e != null) {
                m4451l(c2134e, cancellationException);
            }
            InterfaceC1528l interfaceC1528l = c2148l2.f7062c;
            if (interfaceC1528l != null) {
                m4452m(interfaceC1528l, cancellationException);
                return;
            }
            return;
        }
    }

    @Override // p167t2.AbstractC2102B
    /* renamed from: c */
    public final InterfaceC1170d mo4405c() {
        return this.f7051e;
    }

    @Override // p167t2.AbstractC2102B
    /* renamed from: d */
    public final Throwable mo4406d(Object obj) {
        Throwable mo4406d = super.mo4406d(obj);
        if (mo4406d != null) {
            return mo4406d;
        }
        return null;
    }

    @Override // p167t2.AbstractC2102B
    /* renamed from: e */
    public final Object mo4407e(Object obj) {
        return obj instanceof C2148l ? ((C2148l) obj).f7060a : obj;
    }

    @Override // p167t2.AbstractC2102B
    /* renamed from: g */
    public final Object mo4409g() {
        return f7049h.get(this);
    }

    @Override // p108d2.InterfaceC1380d
    public final InterfaceC1380d getCallerFrame() {
        InterfaceC1170d interfaceC1170d = this.f7051e;
        if (interfaceC1170d instanceof InterfaceC1380d) {
            return (InterfaceC1380d) interfaceC1170d;
        }
        return null;
    }

    @Override // p099b2.InterfaceC1170d
    public final InterfaceC1175i getContext() {
        return this.f7052f;
    }

    @Override // p167t2.InterfaceC2136f
    /* renamed from: h */
    public final void mo203h(Object obj) {
        m4455p(this.f6999d);
    }

    @Override // p167t2.InterfaceC2136f
    /* renamed from: i */
    public final C0958p mo204i(Object obj, InterfaceC1528l interfaceC1528l) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7049h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z2 = obj2 instanceof InterfaceC2147k0;
            C0958p c0958p = AbstractC2168v.f7092a;
            if (!z2) {
                boolean z3 = obj2 instanceof C2148l;
                return null;
            }
            Object m4449A = m4449A((InterfaceC2147k0) obj2, obj, this.f6999d, interfaceC1528l);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, m4449A)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            if (m4461v()) {
                return c0958p;
            }
            m4454o();
            return c0958p;
        }
    }

    @Override // p167t2.InterfaceC2136f
    /* renamed from: j */
    public final void mo205j(Object obj, InterfaceC1528l interfaceC1528l) {
        m4463y(obj, this.f6999d, interfaceC1528l);
    }

    @Override // p167t2.InterfaceC2136f
    /* renamed from: k */
    public final boolean mo206k(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7049h;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC2147k0)) {
                return false;
            }
            C2140h c2140h = new C2140h(this, th, (obj instanceof C2134e) || (obj instanceof AbstractC2371u));
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c2140h)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            InterfaceC2147k0 interfaceC2147k0 = (InterfaceC2147k0) obj;
            if (interfaceC2147k0 instanceof C2134e) {
                m4451l((C2134e) obj, th);
            } else if (interfaceC2147k0 instanceof AbstractC2371u) {
                m4453n((AbstractC2371u) obj, th);
            }
            if (!m4461v()) {
                m4454o();
            }
            m4455p(this.f6999d);
            return true;
        }
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [k2.l, kotlin.jvm.internal.j] */
    /* renamed from: l */
    public final void m4451l(C2134e c2134e, Throwable th) {
        try {
            switch (c2134e.f7038a) {
                case 0:
                    if (th != null) {
                        ((ScheduledFuture) c2134e.f7039b).cancel(false);
                        break;
                    }
                    break;
                case 1:
                    ((AbstractC1548j) c2134e.f7039b).invoke(th);
                    break;
                default:
                    ((InterfaceC2105E) c2134e.f7039b).mo4410a();
                    break;
            }
        } catch (Throwable th2) {
            AbstractC2168v.m4510m(this.f7052f, new C0906b("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    /* renamed from: m */
    public final void m4452m(InterfaceC1528l interfaceC1528l, Throwable th) {
        try {
            interfaceC1528l.invoke(th);
        } catch (Throwable th2) {
            AbstractC2168v.m4510m(this.f7052f, new C0906b("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    /* renamed from: n */
    public final void m4453n(AbstractC2371u abstractC2371u, Throwable th) {
        InterfaceC1175i interfaceC1175i = this.f7052f;
        int i = f7048g.get(this) & 536870911;
        if (i == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            abstractC2371u.mo214g(i, interfaceC1175i);
        } catch (Throwable th2) {
            AbstractC2168v.m4510m(interfaceC1175i, new C0906b("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    /* renamed from: o */
    public final void m4454o() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7050i;
        InterfaceC2105E interfaceC2105E = (InterfaceC2105E) atomicReferenceFieldUpdater.get(this);
        if (interfaceC2105E == null) {
            return;
        }
        interfaceC2105E.mo4410a();
        atomicReferenceFieldUpdater.set(this, C2145j0.f7058b);
    }

    /* renamed from: p */
    public final void m4455p(int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f7048g;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z2 = i == 4;
                InterfaceC1170d interfaceC1170d = this.f7051e;
                if (z2 || !(interfaceC1170d instanceof C2358h) || AbstractC2168v.m4513p(i) != AbstractC2168v.m4513p(this.f6999d)) {
                    AbstractC2168v.m4516s(this, interfaceC1170d, z2);
                    return;
                }
                AbstractC2160r abstractC2160r = ((C2358h) interfaceC1170d).f7792e;
                InterfaceC1175i context = ((C2358h) interfaceC1170d).f7793f.getContext();
                if (abstractC2160r.mo4494m()) {
                    abstractC2160r.mo81k(context, this);
                    return;
                }
                AbstractC2113M m4493a = AbstractC2155o0.m4493a();
                if (m4493a.m4428r()) {
                    m4493a.m4425o(this);
                    return;
                }
                m4493a.m4427q(true);
                try {
                    AbstractC2168v.m4516s(this, interfaceC1170d, true);
                    do {
                    } while (m4493a.m4429t());
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 1073741824 + (536870911 & i3)));
    }

    /* renamed from: q */
    public final Object m4456q() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        boolean m4461v = m4461v();
        do {
            atomicIntegerFieldUpdater = f7048g;
            i = atomicIntegerFieldUpdater.get(this);
            int i3 = i >> 29;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (m4461v) {
                    m4462x();
                }
                Object obj = f7049h.get(this);
                if (obj instanceof C2150m) {
                    throw ((C2150m) obj).f7066a;
                }
                if (AbstractC2168v.m4513p(this.f6999d)) {
                    InterfaceC2123X interfaceC2123X = (InterfaceC2123X) this.f7052f.get(C2162s.f7083c);
                    if (interfaceC2123X != null && !interfaceC2123X.mo4432b()) {
                        CancellationException m4488w = ((C2139g0) interfaceC2123X).m4488w();
                        mo4404b(obj, m4488w);
                        throw m4488w;
                    }
                }
                return mo4407e(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 536870912 + (536870911 & i)));
        if (((InterfaceC2105E) f7050i.get(this)) == null) {
            m4458s();
        }
        if (m4461v) {
            m4462x();
        }
        return EnumC1187a.f4024b;
    }

    /* renamed from: r */
    public final void m4457r() {
        InterfaceC2105E m4458s = m4458s();
        if (m4458s == null || (f7049h.get(this) instanceof InterfaceC2147k0)) {
            return;
        }
        m4458s.mo4410a();
        f7050i.set(this, C2145j0.f7058b);
    }

    @Override // p099b2.InterfaceC1170d
    public final void resumeWith(Object obj) {
        Throwable m1862a = AbstractC0910f.m1862a(obj);
        if (m1862a != null) {
            obj = new C2150m(m1862a, false);
        }
        m4463y(obj, this.f6999d, null);
    }

    /* renamed from: s */
    public final InterfaceC2105E m4458s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC2123X interfaceC2123X = (InterfaceC2123X) this.f7052f.get(C2162s.f7083c);
        if (interfaceC2123X == null) {
            return null;
        }
        InterfaceC2105E m4511n = AbstractC2168v.m4511n(interfaceC2123X, true, new C2142i(this), 2);
        do {
            atomicReferenceFieldUpdater = f7050i;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, m4511n)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return m4511n;
    }

    /* renamed from: t */
    public final void m4459t(InterfaceC1528l interfaceC1528l) {
        m4460u(new C2134e(interfaceC1528l));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CancellableContinuation(");
        sb.append(AbstractC2168v.m4519v(this.f7051e));
        sb.append("){");
        Object obj = f7049h.get(this);
        sb.append(obj instanceof InterfaceC2147k0 ? "Active" : obj instanceof C2140h ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(AbstractC2168v.m4508k(this));
        return sb.toString();
    }

    /* renamed from: u */
    public final void m4460u(InterfaceC2147k0 interfaceC2147k0) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7049h;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C2128b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, interfaceC2147k0)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            if (obj instanceof C2134e ? true : obj instanceof AbstractC2371u) {
                m4450w(interfaceC2147k0, obj);
                throw null;
            }
            if (obj instanceof C2150m) {
                C2150m c2150m = (C2150m) obj;
                c2150m.getClass();
                if (!C2150m.f7065b.compareAndSet(c2150m, 0, 1)) {
                    m4450w(interfaceC2147k0, obj);
                    throw null;
                }
                if (obj instanceof C2140h) {
                    if (!(obj instanceof C2150m)) {
                        c2150m = null;
                    }
                    Throwable th = c2150m != null ? c2150m.f7066a : null;
                    if (interfaceC2147k0 instanceof C2134e) {
                        m4451l((C2134e) interfaceC2147k0, th);
                        return;
                    } else {
                        AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>", interfaceC2147k0);
                        m4453n((AbstractC2371u) interfaceC2147k0, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof C2148l)) {
                if (interfaceC2147k0 instanceof AbstractC2371u) {
                    return;
                }
                AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.CancelHandler", interfaceC2147k0);
                C2148l c2148l = new C2148l(obj, (C2134e) interfaceC2147k0, (InterfaceC1528l) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c2148l)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            C2148l c2148l2 = (C2148l) obj;
            if (c2148l2.f7061b != null) {
                m4450w(interfaceC2147k0, obj);
                throw null;
            }
            if (interfaceC2147k0 instanceof AbstractC2371u) {
                return;
            }
            AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.CancelHandler", interfaceC2147k0);
            C2134e c2134e = (C2134e) interfaceC2147k0;
            Throwable th2 = c2148l2.f7064e;
            if (th2 != null) {
                m4451l(c2134e, th2);
                return;
            }
            C2148l m4492a = C2148l.m4492a(c2148l2, c2134e, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, m4492a)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            return;
        }
    }

    /* renamed from: v */
    public final boolean m4461v() {
        if (this.f6999d == 2) {
            InterfaceC1170d interfaceC1170d = this.f7051e;
            AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>", interfaceC1170d);
            if (C2358h.f7791i.get((C2358h) interfaceC1170d) != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: x */
    public final void m4462x() {
        InterfaceC1170d interfaceC1170d = this.f7051e;
        Throwable th = null;
        C2358h c2358h = interfaceC1170d instanceof C2358h ? (C2358h) interfaceC1170d : null;
        if (c2358h != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C2358h.f7791i;
                Object obj = atomicReferenceFieldUpdater.get(c2358h);
                C0958p c0958p = AbstractC2351a.f7781d;
                if (obj == c0958p) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(c2358h, c0958p, this)) {
                        if (atomicReferenceFieldUpdater.get(c2358h) != c0958p) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c2358h, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(c2358h) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                }
            }
            if (th == null) {
                return;
            }
            m4454o();
            mo206k(th);
        }
    }

    /* renamed from: y */
    public final void m4463y(Object obj, int i, InterfaceC1528l interfaceC1528l) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7049h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC2147k0) {
                Object m4449A = m4449A((InterfaceC2147k0) obj2, obj, i, interfaceC1528l);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, m4449A)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!m4461v()) {
                    m4454o();
                }
                m4455p(i);
                return;
            }
            if (obj2 instanceof C2140h) {
                C2140h c2140h = (C2140h) obj2;
                c2140h.getClass();
                if (C2140h.f7055c.compareAndSet(c2140h, 0, 1)) {
                    if (interfaceC1528l != null) {
                        m4452m(interfaceC1528l, c2140h.f7066a);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }

    /* renamed from: z */
    public final void m4464z(AbstractC2160r abstractC2160r) {
        C0914j c0914j = C0914j.f3069a;
        InterfaceC1170d interfaceC1170d = this.f7051e;
        C2358h c2358h = interfaceC1170d instanceof C2358h ? (C2358h) interfaceC1170d : null;
        m4463y(c0914j, (c2358h != null ? c2358h.f7792e : null) == abstractC2160r ? 4 : this.f6999d, null);
    }
}
