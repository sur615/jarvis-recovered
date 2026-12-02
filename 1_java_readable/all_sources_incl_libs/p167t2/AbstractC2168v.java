package p167t2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1561w;
import kotlin.jvm.internal.C1558t;
import p003A2.C0021e;
import p030H1.C0279A;
import p030H1.C0280B;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p070S2.AbstractC0730a;
import p085X1.AbstractC0910f;
import p085X1.C0906b;
import p085X1.C0914j;
import p089Z.C0958p;
import p099b2.C1171e;
import p099b2.C1176j;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1172f;
import p099b2.InterfaceC1173g;
import p099b2.InterfaceC1174h;
import p099b2.InterfaceC1175i;
import p103c2.EnumC1187a;
import p108d2.AbstractC1377a;
import p108d2.AbstractC1379c;
import p108d2.InterfaceC1380d;
import p133k2.InterfaceC1532p;
import p171u2.C2202b;
import p175v2.AbstractC2221j;
import p175v2.AbstractC2230s;
import p186y2.AbstractC2351a;
import p186y2.C2355e;
import p186y2.C2358h;
import p186y2.C2370t;

/* renamed from: t2.v */
/* loaded from: classes.dex */
public abstract class AbstractC2168v {

    /* renamed from: a */
    public static final C0958p f7092a = new C0958p("RESUME_TOKEN", 4);

    /* renamed from: b */
    public static final C0958p f7093b = new C0958p("REMOVED_TASK", 4);

    /* renamed from: c */
    public static final C0958p f7094c = new C0958p("CLOSED_EMPTY", 4);

    /* renamed from: d */
    public static final C0958p f7095d = new C0958p("COMPLETING_ALREADY", 4);

    /* renamed from: e */
    public static final C0958p f7096e = new C0958p("COMPLETING_WAITING_CHILDREN", 4);

    /* renamed from: f */
    public static final C0958p f7097f = new C0958p("COMPLETING_RETRY", 4);

    /* renamed from: g */
    public static final C0958p f7098g = new C0958p("TOO_LATE_TO_CANCEL", 4);

    /* renamed from: h */
    public static final C0958p f7099h = new C0958p("SEALED", 4);

    /* renamed from: i */
    public static final C2107G f7100i = new C2107G(false);

    /* renamed from: j */
    public static final C2107G f7101j = new C2107G(true);

    /* JADX WARN: Removed duplicated region for block: B:18:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4497A(long j, InterfaceC1532p interfaceC1532p, AbstractC1379c abstractC1379c) {
        C2161r0 c2161r0;
        int i;
        C1558t c1558t;
        if (abstractC1379c instanceof C2161r0) {
            c2161r0 = (C2161r0) abstractC1379c;
            int i3 = c2161r0.f7081d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2161r0.f7081d = i3 - Integer.MIN_VALUE;
                Object obj = c2161r0.f7080c;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i = c2161r0.f7081d;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj);
                    if (j <= 0) {
                        return null;
                    }
                    C1558t c1558t2 = new C1558t();
                    try {
                        c2161r0.f7079b = c1558t2;
                        c2161r0.f7081d = 1;
                        RunnableC2159q0 runnableC2159q0 = new RunnableC2159q0(j, c2161r0);
                        c1558t2.f5536b = runnableC2159q0;
                        obj = m4518u(runnableC2159q0, interfaceC1532p);
                        if (obj == enumC1187a) {
                            return enumC1187a;
                        }
                    } catch (C2157p0 e) {
                        e = e;
                        c1558t = c1558t2;
                        if (e.f7074b != c1558t.f5536b) {
                            return null;
                        }
                        throw e;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c1558t = c2161r0.f7079b;
                    try {
                        AbstractC0730a.m1569P(obj);
                    } catch (C2157p0 e3) {
                        e = e3;
                        if (e.f7074b != c1558t.f5536b) {
                        }
                    }
                }
                return obj;
            }
        }
        c2161r0 = new C2161r0(abstractC1379c);
        Object obj2 = c2161r0.f7080c;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i = c2161r0.f7081d;
        if (i != 0) {
        }
        return obj2;
    }

    /* renamed from: a */
    public static final C2355e m4498a(InterfaceC1175i interfaceC1175i) {
        if (interfaceC1175i.get(C2162s.f7083c) == null) {
            interfaceC1175i = interfaceC1175i.plus(new C2127a0(null));
        }
        return new C2355e(interfaceC1175i);
    }

    /* renamed from: b */
    public static C2153n0 m4499b() {
        return new C2153n0(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m4500c(AbstractC1379c abstractC1379c) {
        C2174z c2174z;
        int i;
        if (abstractC1379c instanceof C2174z) {
            c2174z = (C2174z) abstractC1379c;
            int i3 = c2174z.f7107c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2174z.f7107c = i3 - Integer.MIN_VALUE;
                Object obj = c2174z.f7106b;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i = c2174z.f7107c;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj);
                    c2174z.f7107c = 1;
                    C2138g c2138g = new C2138g(1, AbstractC0407d.m864S(c2174z));
                    c2138g.m4457r();
                    if (c2138g.m4456q() == enumC1187a) {
                        return;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0730a.m1569P(obj);
                }
                throw new C0906b();
            }
        }
        c2174z = new C2174z(abstractC1379c);
        Object obj2 = c2174z.f7106b;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i = c2174z.f7107c;
        if (i != 0) {
        }
        throw new C0906b();
    }

    /* renamed from: d */
    public static final void m4501d(InterfaceC1175i interfaceC1175i, CancellationException cancellationException) {
        InterfaceC2123X interfaceC2123X = (InterfaceC2123X) interfaceC1175i.get(C2162s.f7083c);
        if (interfaceC2123X != null) {
            interfaceC2123X.mo4431a(cancellationException);
        }
    }

    /* renamed from: f */
    public static final Object m4503f(InterfaceC1532p interfaceC1532p, AbstractC1379c abstractC1379c) {
        C2370t c2370t = new C2370t(abstractC1379c, abstractC1379c.getContext());
        Object m4647c = AbstractC2230s.m4647c(c2370t, c2370t, interfaceC1532p);
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        return m4647c;
    }

    /* renamed from: g */
    public static final Object m4504g(long j, InterfaceC1170d interfaceC1170d) {
        C0914j c0914j = C0914j.f3069a;
        if (j <= 0) {
            return c0914j;
        }
        C2138g c2138g = new C2138g(1, AbstractC0407d.m864S(interfaceC1170d));
        c2138g.m4457r();
        if (j < Long.MAX_VALUE) {
            m4507j(c2138g.f7052f).mo4417g(j, c2138g);
        }
        Object m4456q = c2138g.m4456q();
        return m4456q == EnumC1187a.f4024b ? m4456q : c0914j;
    }

    /* renamed from: h */
    public static final void m4505h(InterfaceC1175i interfaceC1175i) {
        InterfaceC2123X interfaceC2123X = (InterfaceC2123X) interfaceC1175i.get(C2162s.f7083c);
        if (interfaceC2123X != null && !interfaceC2123X.mo4432b()) {
            throw ((C2139g0) interfaceC2123X).m4488w();
        }
    }

    /* renamed from: i */
    public static final InterfaceC1175i m4506i(InterfaceC1175i interfaceC1175i, InterfaceC1175i interfaceC1175i2, boolean z2) {
        Boolean bool = Boolean.FALSE;
        C2154o c2154o = C2154o.f7070d;
        boolean booleanValue = ((Boolean) interfaceC1175i.fold(bool, c2154o)).booleanValue();
        boolean booleanValue2 = ((Boolean) interfaceC1175i2.fold(bool, c2154o)).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return interfaceC1175i.plus(interfaceC1175i2);
        }
        C1176j c1176j = C1176j.f4007b;
        InterfaceC1175i interfaceC1175i3 = (InterfaceC1175i) interfaceC1175i.fold(c1176j, new C2154o(2, 2));
        Object obj = interfaceC1175i2;
        if (booleanValue2) {
            obj = interfaceC1175i2.fold(c1176j, C2154o.f7069c);
        }
        return interfaceC1175i3.plus((InterfaceC1175i) obj);
    }

    /* renamed from: j */
    public static final InterfaceC2173y m4507j(InterfaceC1175i interfaceC1175i) {
        InterfaceC1173g interfaceC1173g = interfaceC1175i.get(C1171e.f4006b);
        InterfaceC2173y interfaceC2173y = interfaceC1173g instanceof InterfaceC2173y ? (InterfaceC2173y) interfaceC1173g : null;
        return interfaceC2173y == null ? AbstractC2172x.f7105a : interfaceC2173y;
    }

    /* renamed from: k */
    public static final String m4508k(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* renamed from: l */
    public static final C2138g m4509l(InterfaceC1170d interfaceC1170d) {
        C2138g c2138g;
        C2138g c2138g2;
        if (!(interfaceC1170d instanceof C2358h)) {
            return new C2138g(1, interfaceC1170d);
        }
        C2358h c2358h = (C2358h) interfaceC1170d;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C2358h.f7791i;
            Object obj = atomicReferenceFieldUpdater.get(c2358h);
            C0958p c0958p = AbstractC2351a.f7781d;
            c2138g = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(c2358h, c0958p);
                c2138g2 = null;
                break;
            }
            if (obj instanceof C2138g) {
                while (!atomicReferenceFieldUpdater.compareAndSet(c2358h, obj, c0958p)) {
                    if (atomicReferenceFieldUpdater.get(c2358h) != obj) {
                        break;
                    }
                }
                c2138g2 = (C2138g) obj;
                break loop0;
            }
            if (obj != c0958p && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c2138g2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C2138g.f7049h;
            Object obj2 = atomicReferenceFieldUpdater2.get(c2138g2);
            if (!(obj2 instanceof C2148l) || ((C2148l) obj2).f7063d == null) {
                C2138g.f7048g.set(c2138g2, 536870911);
                atomicReferenceFieldUpdater2.set(c2138g2, C2128b.f7029a);
                c2138g = c2138g2;
            } else {
                c2138g2.m4454o();
            }
            if (c2138g != null) {
                return c2138g;
            }
        }
        return new C2138g(2, interfaceC1170d);
    }

    /* renamed from: m */
    public static final void m4510m(InterfaceC1175i interfaceC1175i, Throwable th) {
        try {
            C2202b c2202b = (C2202b) interfaceC1175i.get(C2162s.f7082b);
            if (c2202b != null) {
                c2202b.m4589k(interfaceC1175i, th);
            } else {
                AbstractC2351a.m4898d(interfaceC1175i, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                AbstractC0415l.m956a(runtimeException, th);
                th = runtimeException;
            }
            AbstractC2351a.m4898d(interfaceC1175i, th);
        }
    }

    /* renamed from: n */
    public static InterfaceC2105E m4511n(InterfaceC2123X interfaceC2123X, boolean z2, AbstractC2131c0 abstractC2131c0, int i) {
        if ((i & 1) != 0) {
            z2 = false;
        }
        boolean z3 = (i & 2) != 0;
        if (interfaceC2123X instanceof C2139g0) {
            return ((C2139g0) interfaceC2123X).m4471F(z2, z3, abstractC2131c0);
        }
        C2129b0 c2129b0 = new C2129b0(1, abstractC2131c0, InterfaceC2121V.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        C2139g0 c2139g0 = (C2139g0) interfaceC2123X;
        c2139g0.getClass();
        return c2139g0.m4471F(z2, z3, new C2120U(c2129b0));
    }

    /* renamed from: o */
    public static final boolean m4512o(InterfaceC2164t interfaceC2164t) {
        InterfaceC2123X interfaceC2123X = (InterfaceC2123X) interfaceC2164t.mo2239g().get(C2162s.f7083c);
        if (interfaceC2123X != null) {
            return interfaceC2123X.mo4432b();
        }
        return true;
    }

    /* renamed from: p */
    public static final boolean m4513p(int i) {
        return i == 1 || i == 2;
    }

    /* renamed from: q */
    public static C2151m0 m4514q(InterfaceC2164t interfaceC2164t, InterfaceC1172f interfaceC1172f, EnumC2166u enumC2166u, InterfaceC1532p interfaceC1532p, int i) {
        InterfaceC1175i interfaceC1175i = interfaceC1172f;
        if ((i & 1) != 0) {
            interfaceC1175i = C1176j.f4007b;
        }
        if ((i & 2) != 0) {
            enumC2166u = EnumC2166u.f7086b;
        }
        InterfaceC1175i m4506i = m4506i(interfaceC2164t.mo2239g(), interfaceC1175i, true);
        C0021e c0021e = AbstractC2103C.f7000a;
        if (m4506i != c0021e && m4506i.get(C1171e.f4006b) == null) {
            m4506i = m4506i.plus(c0021e);
        }
        enumC2166u.getClass();
        C2151m0 c2141h0 = enumC2166u == EnumC2166u.f7087c ? new C2141h0(m4506i, interfaceC1532p) : new C2151m0(m4506i, true);
        c2141h0.m4437T(enumC2166u, c2141h0, interfaceC1532p);
        return c2141h0;
    }

    /* renamed from: r */
    public static final Object m4515r(Object obj) {
        return obj instanceof C2150m ? AbstractC0730a.m1591s(((C2150m) obj).f7066a) : obj;
    }

    /* renamed from: s */
    public static final void m4516s(C2138g c2138g, InterfaceC1170d interfaceC1170d, boolean z2) {
        Object obj = C2138g.f7049h.get(c2138g);
        Throwable mo4406d = c2138g.mo4406d(obj);
        Object m1591s = mo4406d != null ? AbstractC0730a.m1591s(mo4406d) : c2138g.mo4407e(obj);
        if (!z2) {
            interfaceC1170d.resumeWith(m1591s);
            return;
        }
        AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>", interfaceC1170d);
        C2358h c2358h = (C2358h) interfaceC1170d;
        AbstractC1379c abstractC1379c = c2358h.f7793f;
        InterfaceC1175i context = abstractC1379c.getContext();
        Object m4907m = AbstractC2351a.m4907m(context, c2358h.f7795h);
        C2165t0 m4521x = m4907m != AbstractC2351a.f7783f ? m4521x(abstractC1379c, context, m4907m) : null;
        try {
            abstractC1379c.resumeWith(m1591s);
        } finally {
            if (m4521x == null || m4521x.m4495U()) {
                AbstractC2351a.m4901g(context, m4907m);
            }
        }
    }

    /* renamed from: t */
    public static final void m4517t(InterfaceC1175i interfaceC1175i, InterfaceC1532p interfaceC1532p) {
        AbstractC2113M abstractC2113M;
        InterfaceC1175i m4506i;
        Thread currentThread = Thread.currentThread();
        InterfaceC1174h interfaceC1174h = C1171e.f4006b;
        InterfaceC1172f interfaceC1172f = (InterfaceC1172f) interfaceC1175i.get(interfaceC1174h);
        C1176j c1176j = C1176j.f4007b;
        if (interfaceC1172f == null) {
            abstractC2113M = AbstractC2155o0.m4493a();
            m4506i = m4506i(c1176j, interfaceC1175i.plus(abstractC2113M), true);
            C0021e c0021e = AbstractC2103C.f7000a;
            if (m4506i != c0021e && m4506i.get(interfaceC1174h) == null) {
                m4506i = m4506i.plus(c0021e);
            }
        } else {
            if (interfaceC1172f instanceof AbstractC2113M) {
            }
            abstractC2113M = (AbstractC2113M) AbstractC2155o0.f7072a.get();
            m4506i = m4506i(c1176j, interfaceC1175i, true);
            C0021e c0021e2 = AbstractC2103C.f7000a;
            if (m4506i != c0021e2 && m4506i.get(interfaceC1174h) == null) {
                m4506i = m4506i.plus(c0021e2);
            }
        }
        C2130c c2130c = new C2130c(m4506i, currentThread, abstractC2113M);
        c2130c.m4437T(EnumC2166u.f7086b, c2130c, interfaceC1532p);
        AbstractC2113M abstractC2113M2 = c2130c.f7031f;
        if (abstractC2113M2 != null) {
            int i = AbstractC2113M.f7015g;
            abstractC2113M2.m4427q(false);
        }
        while (!Thread.interrupted()) {
            try {
                long mo4418s = abstractC2113M2 != null ? abstractC2113M2.mo4418s() : Long.MAX_VALUE;
                if (!(c2130c.m4468B() instanceof InterfaceC2118S)) {
                    if (abstractC2113M2 != null) {
                        int i3 = AbstractC2113M.f7015g;
                        abstractC2113M2.m4424n(false);
                    }
                    Object m4520w = m4520w(c2130c.m4468B());
                    C2150m c2150m = m4520w instanceof C2150m ? (C2150m) m4520w : null;
                    if (c2150m != null) {
                        throw c2150m.f7066a;
                    }
                    return;
                }
                LockSupport.parkNanos(c2130c, mo4418s);
            } catch (Throwable th) {
                if (abstractC2113M2 != null) {
                    int i4 = AbstractC2113M.f7015g;
                    abstractC2113M2.m4424n(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c2130c.m4481o(interruptedException);
        throw interruptedException;
    }

    /* renamed from: u */
    public static final Object m4518u(RunnableC2159q0 runnableC2159q0, InterfaceC1532p interfaceC1532p) {
        Object c2150m;
        Object m4473H;
        m4511n(runnableC2159q0, false, new C2106F(0, m4507j(runnableC2159q0.f7819e.getContext()).mo4416f(runnableC2159q0.f7077f, runnableC2159q0, runnableC2159q0.f7027d)), 3);
        try {
            if (interfaceC1532p instanceof AbstractC1377a) {
                AbstractC1561w.m3513a(2, interfaceC1532p);
                c2150m = interfaceC1532p.invoke(runnableC2159q0, runnableC2159q0);
            } else {
                c2150m = AbstractC0407d.m891t0(interfaceC1532p, runnableC2159q0, runnableC2159q0);
            }
        } catch (Throwable th) {
            c2150m = new C2150m(th, false);
        }
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        if (c2150m == enumC1187a || (m4473H = runnableC2159q0.m4473H(c2150m)) == f7096e) {
            return enumC1187a;
        }
        if (m4473H instanceof C2150m) {
            Throwable th2 = ((C2150m) m4473H).f7066a;
            if (!(th2 instanceof C2157p0)) {
                throw th2;
            }
            if (((C2157p0) th2).f7074b != runnableC2159q0) {
                throw th2;
            }
            if (c2150m instanceof C2150m) {
                throw ((C2150m) c2150m).f7066a;
            }
        } else {
            c2150m = m4520w(m4473H);
        }
        return c2150m;
    }

    /* renamed from: v */
    public static final String m4519v(InterfaceC1170d interfaceC1170d) {
        Object m1591s;
        if (interfaceC1170d instanceof C2358h) {
            return interfaceC1170d.toString();
        }
        try {
            m1591s = interfaceC1170d + '@' + m4508k(interfaceC1170d);
        } catch (Throwable th) {
            m1591s = AbstractC0730a.m1591s(th);
        }
        if (AbstractC0910f.m1862a(m1591s) != null) {
            m1591s = interfaceC1170d.getClass().getName() + '@' + m4508k(interfaceC1170d);
        }
        return (String) m1591s;
    }

    /* renamed from: w */
    public static final Object m4520w(Object obj) {
        InterfaceC2118S interfaceC2118S;
        C2119T c2119t = obj instanceof C2119T ? (C2119T) obj : null;
        return (c2119t == null || (interfaceC2118S = c2119t.f7022a) == null) ? obj : interfaceC2118S;
    }

    /* renamed from: x */
    public static final C2165t0 m4521x(InterfaceC1170d interfaceC1170d, InterfaceC1175i interfaceC1175i, Object obj) {
        C2165t0 c2165t0 = null;
        if (!(interfaceC1170d instanceof InterfaceC1380d)) {
            return null;
        }
        if (interfaceC1175i.get(C2167u0.f7091b) != null) {
            InterfaceC1380d interfaceC1380d = (InterfaceC1380d) interfaceC1170d;
            while (true) {
                if ((interfaceC1380d instanceof C2101A) || (interfaceC1380d = interfaceC1380d.getCallerFrame()) == null) {
                    break;
                }
                if (interfaceC1380d instanceof C2165t0) {
                    c2165t0 = (C2165t0) interfaceC1380d;
                    break;
                }
            }
            if (c2165t0 != null) {
                c2165t0.m4496V(interfaceC1175i, obj);
            }
        }
        return c2165t0;
    }

    /* renamed from: y */
    public static final Object m4522y(InterfaceC1175i interfaceC1175i, InterfaceC1532p interfaceC1532p, InterfaceC1170d interfaceC1170d) {
        Object m4520w;
        InterfaceC1175i context = interfaceC1170d.getContext();
        InterfaceC1175i plus = !((Boolean) interfaceC1175i.fold(Boolean.FALSE, C2154o.f7070d)).booleanValue() ? context.plus(interfaceC1175i) : m4506i(context, interfaceC1175i, false);
        m4505h(plus);
        if (plus == context) {
            C2370t c2370t = new C2370t(interfaceC1170d, plus);
            m4520w = AbstractC2230s.m4647c(c2370t, c2370t, interfaceC1532p);
        } else {
            C1171e c1171e = C1171e.f4006b;
            if (AbstractC1547i.m3501a(plus.get(c1171e), context.get(c1171e))) {
                C2165t0 c2165t0 = new C2165t0(interfaceC1170d, plus);
                InterfaceC1175i interfaceC1175i2 = c2165t0.f7027d;
                Object m4907m = AbstractC2351a.m4907m(interfaceC1175i2, null);
                try {
                    Object m4647c = AbstractC2230s.m4647c(c2165t0, c2165t0, interfaceC1532p);
                    AbstractC2351a.m4901g(interfaceC1175i2, m4907m);
                    m4520w = m4647c;
                } catch (Throwable th) {
                    AbstractC2351a.m4901g(interfaceC1175i2, m4907m);
                    throw th;
                }
            } else {
                C2101A c2101a = new C2101A(interfaceC1170d, plus);
                AbstractC2221j.m4638c(interfaceC1532p, c2101a, c2101a);
                while (true) {
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C2101A.f6998f;
                    int i = atomicIntegerFieldUpdater.get(c2101a);
                    if (i != 0) {
                        if (i != 2) {
                            throw new IllegalStateException("Already suspended");
                        }
                        m4520w = m4520w(c2101a.m4468B());
                        if (m4520w instanceof C2150m) {
                            throw ((C2150m) m4520w).f7066a;
                        }
                    } else if (atomicIntegerFieldUpdater.compareAndSet(c2101a, 0, 1)) {
                        m4520w = EnumC1187a.f4024b;
                        break;
                    }
                }
            }
        }
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        return m4520w;
    }

    /* renamed from: z */
    public static final Object m4523z(long j, C0279A c0279a, C0280B c0280b) {
        if (j <= 0) {
            throw new C2157p0("Timed out immediately", null);
        }
        Object m4518u = m4518u(new RunnableC2159q0(j, c0280b), c0279a);
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        return m4518u;
    }
}
