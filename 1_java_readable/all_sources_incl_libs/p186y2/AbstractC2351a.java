package p186y2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC1547i;
import p040K2.AbstractC0415l;
import p070S2.AbstractC0730a;
import p085X1.AbstractC0910f;
import p085X1.C0906b;
import p089Z.C0958p;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p108d2.AbstractC1379c;
import p133k2.InterfaceC1528l;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2113M;
import p167t2.AbstractC2155o0;
import p167t2.AbstractC2160r;
import p167t2.AbstractC2168v;
import p167t2.C2139g0;
import p167t2.C2150m;
import p167t2.C2152n;
import p167t2.C2162s;
import p167t2.C2165t0;
import p167t2.InterfaceC2123X;
import p171u2.C2202b;

/* renamed from: y2.a */
/* loaded from: classes.dex */
public abstract class AbstractC2351a {

    /* renamed from: a */
    public static final C0958p f7778a = new C0958p("NO_DECISION", 4);

    /* renamed from: b */
    public static final C0958p f7779b = new C0958p("CLOSED", 4);

    /* renamed from: c */
    public static final C0958p f7780c = new C0958p("UNDEFINED", 4);

    /* renamed from: d */
    public static final C0958p f7781d = new C0958p("REUSABLE_CLAIMED", 4);

    /* renamed from: e */
    public static final C0958p f7782e = new C0958p("CONDITION_FALSE", 4);

    /* renamed from: f */
    public static final C0958p f7783f = new C0958p("NO_THREAD_ELEMENTS", 4);

    /* renamed from: a */
    public static final C0906b m4895a(InterfaceC1528l interfaceC1528l, Object obj, C0906b c0906b) {
        try {
            interfaceC1528l.invoke(obj);
        } catch (Throwable th) {
            if (c0906b == null || c0906b.getCause() == th) {
                return new C0906b("Exception in undelivered element handler for " + obj, th);
            }
            AbstractC0415l.m956a(c0906b, th);
        }
        return c0906b;
    }

    /* renamed from: b */
    public static final Object m4896b(AbstractC2371u abstractC2371u, long j, InterfaceC1532p interfaceC1532p) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (abstractC2371u.f7821c >= j && !abstractC2371u.mo4911c()) {
                return abstractC2371u;
            }
            Object obj = AbstractC2354d.f7786a.get(abstractC2371u);
            C0958p c0958p = f7779b;
            if (obj == c0958p) {
                return c0958p;
            }
            AbstractC2371u abstractC2371u2 = (AbstractC2371u) ((AbstractC2354d) obj);
            if (abstractC2371u2 == null) {
                abstractC2371u2 = (AbstractC2371u) interfaceC1532p.invoke(Long.valueOf(abstractC2371u.f7821c + 1), abstractC2371u);
                do {
                    atomicReferenceFieldUpdater = AbstractC2354d.f7786a;
                    if (atomicReferenceFieldUpdater.compareAndSet(abstractC2371u, null, abstractC2371u2)) {
                        if (abstractC2371u.mo4911c()) {
                            abstractC2371u.m4912d();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(abstractC2371u) == null);
            }
            abstractC2371u = abstractC2371u2;
        }
    }

    /* renamed from: c */
    public static final AbstractC2371u m4897c(Object obj) {
        if (obj != f7779b) {
            return (AbstractC2371u) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    /* renamed from: d */
    public static final void m4898d(InterfaceC1175i interfaceC1175i, Throwable th) {
        Throwable runtimeException;
        Iterator it = AbstractC2356f.f7789a.iterator();
        while (it.hasNext()) {
            try {
                ((C2202b) it.next()).m4589k(interfaceC1175i, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    AbstractC0415l.m956a(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            AbstractC0415l.m956a(th, new C2357g(interfaceC1175i));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    /* renamed from: e */
    public static final boolean m4899e(Object obj) {
        return obj == f7779b;
    }

    /* renamed from: f */
    public static final Object m4900f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    /* renamed from: g */
    public static final void m4901g(InterfaceC1175i interfaceC1175i, Object obj) {
        if (obj == f7783f) {
            return;
        }
        if (!(obj instanceof C2350B)) {
            Object fold = interfaceC1175i.fold(null, C2374x.f7825d);
            AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>", fold);
            ((C2375y) fold).m4933c(obj);
            return;
        }
        C2350B c2350b = (C2350B) obj;
        C2375y[] c2375yArr = c2350b.f7776c;
        int length = c2375yArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            C2375y c2375y = c2375yArr[length];
            AbstractC1547i.m3502b(c2375y);
            c2375y.m4933c(c2350b.f7775b[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }

    /* renamed from: h */
    public static final void m4902h(InterfaceC1170d interfaceC1170d, Object obj, InterfaceC1528l interfaceC1528l) {
        if (!(interfaceC1170d instanceof C2358h)) {
            interfaceC1170d.resumeWith(obj);
            return;
        }
        C2358h c2358h = (C2358h) interfaceC1170d;
        Throwable m1862a = AbstractC0910f.m1862a(obj);
        Object c2152n = m1862a == null ? interfaceC1528l != null ? new C2152n(obj, interfaceC1528l) : obj : new C2150m(m1862a, false);
        AbstractC1379c abstractC1379c = c2358h.f7793f;
        abstractC1379c.getContext();
        AbstractC2160r abstractC2160r = c2358h.f7792e;
        if (abstractC2160r.mo4494m()) {
            c2358h.f7794g = c2152n;
            c2358h.f6999d = 1;
            abstractC2160r.mo81k(abstractC1379c.getContext(), c2358h);
            return;
        }
        AbstractC2113M m4493a = AbstractC2155o0.m4493a();
        if (m4493a.m4428r()) {
            c2358h.f7794g = c2152n;
            c2358h.f6999d = 1;
            m4493a.m4425o(c2358h);
            return;
        }
        m4493a.m4427q(true);
        try {
            InterfaceC2123X interfaceC2123X = (InterfaceC2123X) abstractC1379c.getContext().get(C2162s.f7083c);
            if (interfaceC2123X == null || interfaceC2123X.mo4432b()) {
                Object obj2 = c2358h.f7795h;
                InterfaceC1175i context = abstractC1379c.getContext();
                Object m4907m = m4907m(context, obj2);
                C2165t0 m4521x = m4907m != f7783f ? AbstractC2168v.m4521x(abstractC1379c, context, m4907m) : null;
                try {
                    abstractC1379c.resumeWith(obj);
                } finally {
                    if (m4521x == null || m4521x.m4495U()) {
                        m4901g(context, m4907m);
                    }
                }
            } else {
                CancellationException m4488w = ((C2139g0) interfaceC2123X).m4488w();
                c2358h.mo4404b(c2152n, m4488w);
                c2358h.resumeWith(AbstractC0730a.m1591s(m4488w));
            }
            while (m4493a.m4429t()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0088  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long m4904j(String str, long j, long j3, long j4) {
        String str2;
        int i;
        Long valueOf;
        long j5;
        int i3 = AbstractC2373w.f7823a;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j;
        }
        AbstractC0730a.m1581h(10);
        int length = str2.length();
        if (length != 0) {
            int i4 = 0;
            char charAt = str2.charAt(0);
            long j6 = -9223372036854775807L;
            if (AbstractC1547i.m3506f(charAt, 48) < 0) {
                if (length != 1) {
                    if (charAt == '+') {
                        i = 0;
                        i4 = 1;
                        long j7 = 0;
                        long j8 = -256204778801521550L;
                        while (i4 < length) {
                            int digit = Character.digit((int) str2.charAt(i4), 10);
                            if (digit >= 0) {
                                if (j7 < j8) {
                                    if (j8 == -256204778801521550L) {
                                        j8 = j6 / 10;
                                        if (j7 < j8) {
                                        }
                                    }
                                }
                                long j9 = j7 * 10;
                                long j10 = digit;
                                if (j9 >= j6 + j10) {
                                    j7 = j9 - j10;
                                    i4++;
                                }
                            }
                        }
                        valueOf = i == 0 ? Long.valueOf(j7) : Long.valueOf(-j7);
                        if (valueOf == null) {
                            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
                        }
                        long longValue = valueOf.longValue();
                        if (j3 <= longValue) {
                            j5 = j4;
                            if (longValue <= j5) {
                                return longValue;
                            }
                        } else {
                            j5 = j4;
                        }
                        throw new IllegalStateException(("System property '" + str + "' should be in range " + j3 + ".." + j5 + ", but is '" + longValue + '\'').toString());
                    }
                    if (charAt == '-') {
                        j6 = Long.MIN_VALUE;
                        i4 = 1;
                    }
                }
            }
            i = i4;
            long j72 = 0;
            long j82 = -256204778801521550L;
            while (i4 < length) {
            }
            valueOf = i == 0 ? Long.valueOf(j72) : Long.valueOf(-j72);
            if (valueOf == null) {
            }
        }
        valueOf = null;
        if (valueOf == null) {
        }
    }

    /* renamed from: k */
    public static int m4905k(String str, int i, int i3, int i4, int i5) {
        if ((i5 & 4) != 0) {
            i3 = 1;
        }
        if ((i5 & 8) != 0) {
            i4 = Integer.MAX_VALUE;
        }
        return (int) m4904j(str, i, i3, i4);
    }

    /* renamed from: l */
    public static final Object m4906l(InterfaceC1175i interfaceC1175i) {
        Object fold = interfaceC1175i.fold(0, C2374x.f7824c);
        AbstractC1547i.m3502b(fold);
        return fold;
    }

    /* renamed from: m */
    public static final Object m4907m(InterfaceC1175i interfaceC1175i, Object obj) {
        if (obj == null) {
            obj = m4906l(interfaceC1175i);
        }
        return obj == 0 ? f7783f : obj instanceof Integer ? interfaceC1175i.fold(new C2350B(((Number) obj).intValue(), interfaceC1175i), C2374x.f7826e) : ((C2375y) obj).m4934d(interfaceC1175i);
    }
}
