package p175v2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1561w;
import p010C1.AbstractC0087a;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p070S2.AbstractC0730a;
import p085X1.C0906b;
import p085X1.C0914j;
import p088Y1.AbstractC0930j;
import p089Z.C0958p;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;
import p133k2.InterfaceC1528l;
import p163s2.AbstractC2049j;
import p167t2.AbstractC2168v;
import p167t2.C2138g;
import p167t2.InterfaceC2136f;
import p167t2.InterfaceC2169v0;
import p182x2.C2316q;
import p186y2.AbstractC2351a;
import p186y2.AbstractC2354d;
import p186y2.AbstractC2371u;
import p186y2.C2366p;

/* renamed from: v2.e */
/* loaded from: classes.dex */
public class C2216e implements InterfaceC2220i {

    /* renamed from: d */
    public static final /* synthetic */ AtomicLongFieldUpdater f7284d = AtomicLongFieldUpdater.newUpdater(C2216e.class, "sendersAndCloseStatus$volatile");

    /* renamed from: e */
    public static final /* synthetic */ AtomicLongFieldUpdater f7285e = AtomicLongFieldUpdater.newUpdater(C2216e.class, "receivers$volatile");

    /* renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f7286f = AtomicLongFieldUpdater.newUpdater(C2216e.class, "bufferEnd$volatile");

    /* renamed from: g */
    public static final /* synthetic */ AtomicLongFieldUpdater f7287g = AtomicLongFieldUpdater.newUpdater(C2216e.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7288h = AtomicReferenceFieldUpdater.newUpdater(C2216e.class, Object.class, "sendSegment$volatile");

    /* renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7289i = AtomicReferenceFieldUpdater.newUpdater(C2216e.class, Object.class, "receiveSegment$volatile");

    /* renamed from: j */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7290j = AtomicReferenceFieldUpdater.newUpdater(C2216e.class, Object.class, "bufferEndSegment$volatile");

    /* renamed from: k */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7291k = AtomicReferenceFieldUpdater.newUpdater(C2216e.class, Object.class, "_closeCause$volatile");

    /* renamed from: l */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7292l = AtomicReferenceFieldUpdater.newUpdater(C2216e.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* renamed from: b */
    public final int f7293b;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    /* renamed from: c */
    public final InterfaceC1528l f7294c;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public C2216e(int i, InterfaceC1528l interfaceC1528l) {
        this.f7293b = i;
        this.f7294c = interfaceC1528l;
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC0087a.m238k(i, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        C2225n c2225n = AbstractC2218g.f7296a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f7286f.get(this);
        C2225n c2225n2 = new C2225n(0L, null, this, 3);
        this.sendSegment$volatile = c2225n2;
        this.receiveSegment$volatile = c2225n2;
        if (m4631v()) {
            c2225n2 = AbstractC2218g.f7296a;
            AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>", c2225n2);
        }
        this.bufferEndSegment$volatile = c2225n2;
        this._closeCause$volatile = AbstractC2218g.f7314s;
    }

    /* renamed from: C */
    public static boolean m4603C(Object obj) {
        if (obj instanceof InterfaceC2136f) {
            AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>", obj);
            return AbstractC2218g.m4635a((InterfaceC2136f) obj, C0914j.f3069a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    /* renamed from: b */
    public static final C2225n m4604b(C2216e c2216e, long j, C2225n c2225n) {
        Object m4896b;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        long j4;
        c2216e.getClass();
        C2225n c2225n2 = AbstractC2218g.f7296a;
        C2217f c2217f = C2217f.f7295b;
        loop0: while (true) {
            m4896b = AbstractC2351a.m4896b(c2225n, j, c2217f);
            if (!AbstractC2351a.m4899e(m4896b)) {
                AbstractC2371u m4897c = AbstractC2351a.m4897c(m4896b);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7288h;
                    AbstractC2371u abstractC2371u = (AbstractC2371u) atomicReferenceFieldUpdater.get(c2216e);
                    if (abstractC2371u.f7821c >= m4897c.f7821c) {
                        break loop0;
                    }
                    if (!m4897c.m4932i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c2216e, abstractC2371u, m4897c)) {
                        if (atomicReferenceFieldUpdater.get(c2216e) != abstractC2371u) {
                            if (m4897c.m4930e()) {
                                m4897c.m4912d();
                            }
                        }
                    }
                    if (abstractC2371u.m4930e()) {
                        abstractC2371u.m4912d();
                    }
                }
            } else {
                break;
            }
        }
        boolean m4899e = AbstractC2351a.m4899e(m4896b);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f7285e;
        if (m4899e) {
            c2216e.m4629t();
            if (c2225n.f7821c * AbstractC2218g.f7297b >= atomicLongFieldUpdater2.get(c2216e)) {
                return null;
            }
            c2225n.m4909a();
            return null;
        }
        C2225n c2225n3 = (C2225n) AbstractC2351a.m4897c(m4896b);
        long j5 = c2225n3.f7821c;
        if (j5 <= j) {
            return c2225n3;
        }
        long j6 = AbstractC2218g.f7297b * j5;
        do {
            atomicLongFieldUpdater = f7284d;
            j3 = atomicLongFieldUpdater.get(c2216e);
            j4 = 1152921504606846975L & j3;
            if (j4 >= j6) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(c2216e, j3, j4 + (((int) (j3 >> 60)) << 60)));
        if (j5 * AbstractC2218g.f7297b >= atomicLongFieldUpdater2.get(c2216e)) {
            return null;
        }
        c2225n3.m4909a();
        return null;
    }

    /* renamed from: g */
    public static final void m4605g(C2216e c2216e, Object obj, C2138g c2138g) {
        C0906b m4895a;
        InterfaceC1528l interfaceC1528l = c2216e.f7294c;
        if (interfaceC1528l != null && (m4895a = AbstractC2351a.m4895a(interfaceC1528l, obj, null)) != null) {
            AbstractC2168v.m4510m(c2138g.f7052f, m4895a);
        }
        c2138g.resumeWith(AbstractC0730a.m1591s(c2216e.m4626p()));
    }

    /* renamed from: h */
    public static final int m4606h(C2216e c2216e, C2225n c2225n, int i, Object obj, long j, Object obj2, boolean z2) {
        c2216e.getClass();
        c2225n.m4642m(i, obj);
        if (z2) {
            return c2216e.m4612E(c2225n, i, obj, j, obj2, z2);
        }
        Object m4640k = c2225n.m4640k(i);
        if (m4640k == null) {
            if (c2216e.m4619i(j)) {
                if (c2225n.m4639j(null, i, AbstractC2218g.f7299d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (c2225n.m4639j(null, i, obj2)) {
                    return 2;
                }
            }
        } else if (m4640k instanceof InterfaceC2169v0) {
            c2225n.m4642m(i, null);
            if (c2216e.m4610B(m4640k, obj)) {
                c2225n.m4643n(i, AbstractC2218g.f7304i);
                return 0;
            }
            C0958p c0958p = AbstractC2218g.f7306k;
            if (c2225n.f7322f.getAndSet((i * 2) + 1, c0958p) != c0958p) {
                c2225n.m4641l(i, true);
            }
            return 5;
        }
        return c2216e.m4612E(c2225n, i, obj, j, obj2, z2);
    }

    /* renamed from: r */
    public static void m4607r(C2216e c2216e) {
        c2216e.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f7287g;
        if ((atomicLongFieldUpdater.addAndGet(c2216e, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(c2216e) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m4608y(C2216e c2216e, AbstractC1379c abstractC1379c) {
        C2214c c2214c;
        int i;
        Object m4634z;
        if (abstractC1379c instanceof C2214c) {
            c2214c = (C2214c) abstractC1379c;
            int i3 = c2214c.f7280d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2214c.f7280d = i3 - Integer.MIN_VALUE;
                C2214c c2214c2 = c2214c;
                Object obj = c2214c2.f7278b;
                Object obj2 = EnumC1187a.f4024b;
                i = c2214c2.f7280d;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj);
                    C2225n c2225n = (C2225n) f7289i.get(c2216e);
                    while (true) {
                        c2216e.getClass();
                        if (c2216e.m4628s(f7284d.get(c2216e), true)) {
                            return new C2222k(c2216e.m4625o());
                        }
                        long andIncrement = f7285e.getAndIncrement(c2216e);
                        long j = AbstractC2218g.f7297b;
                        long j3 = andIncrement / j;
                        int i4 = (int) (andIncrement % j);
                        if (c2225n.f7821c != j3) {
                            C2225n m4624n = c2216e.m4624n(j3, c2225n);
                            if (m4624n == null) {
                                continue;
                            } else {
                                c2225n = m4624n;
                            }
                        }
                        Object m4611D = c2216e.m4611D(c2225n, i4, andIncrement, null);
                        if (m4611D == AbstractC2218g.f7308m) {
                            throw new IllegalStateException("unexpected");
                        }
                        if (m4611D == AbstractC2218g.f7310o) {
                            if (andIncrement < c2216e.m4627q()) {
                                c2225n.m4909a();
                            }
                        } else {
                            if (m4611D != AbstractC2218g.f7309n) {
                                c2225n.m4909a();
                                return m4611D;
                            }
                            c2214c2.f7280d = 1;
                            m4634z = c2216e.m4634z(c2225n, i4, andIncrement, c2214c2);
                            if (m4634z == obj2) {
                                return obj2;
                            }
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0730a.m1569P(obj);
                    m4634z = ((C2224m) obj).f7320a;
                }
                return m4634z;
            }
        }
        c2214c = new C2214c(c2216e, abstractC1379c);
        C2214c c2214c22 = c2214c;
        Object obj3 = c2214c22.f7278b;
        Object obj22 = EnumC1187a.f4024b;
        i = c2214c22.f7280d;
        if (i != 0) {
        }
        return m4634z;
    }

    /* renamed from: A */
    public final void m4609A(InterfaceC2169v0 interfaceC2169v0, boolean z2) {
        Throwable m4626p;
        if (interfaceC2169v0 instanceof InterfaceC2136f) {
            InterfaceC1170d interfaceC1170d = (InterfaceC1170d) interfaceC2169v0;
            if (z2) {
                m4626p = m4625o();
                if (m4626p == null) {
                    m4626p = new C2226o("Channel was closed");
                }
            } else {
                m4626p = m4626p();
            }
            interfaceC1170d.resumeWith(AbstractC0730a.m1591s(m4626p));
            return;
        }
        if (interfaceC2169v0 instanceof C2233v) {
            ((C2233v) interfaceC2169v0).f7328b.resumeWith(new C2224m(new C2222k(m4625o())));
            return;
        }
        if (!(interfaceC2169v0 instanceof C2213b)) {
            throw new IllegalStateException(("Unexpected waiter: " + interfaceC2169v0).toString());
        }
        C2213b c2213b = (C2213b) interfaceC2169v0;
        C2138g c2138g = c2213b.f7276c;
        AbstractC1547i.m3502b(c2138g);
        c2213b.f7276c = null;
        c2213b.f7275b = AbstractC2218g.f7307l;
        Throwable m4625o = c2213b.f7277d.m4625o();
        if (m4625o == null) {
            c2138g.resumeWith(Boolean.FALSE);
        } else {
            c2138g.resumeWith(AbstractC0730a.m1591s(m4625o));
        }
    }

    /* renamed from: B */
    public final boolean m4610B(Object obj, Object obj2) {
        boolean z2 = obj instanceof C2233v;
        InterfaceC1528l interfaceC1528l = this.f7294c;
        if (z2) {
            AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>", obj);
            C2138g c2138g = ((C2233v) obj).f7328b;
            return AbstractC2218g.m4635a(c2138g, new C2224m(obj2), interfaceC1528l != null ? new C2366p(interfaceC1528l, obj2, c2138g.f7052f) : null);
        }
        if (!(obj instanceof C2213b)) {
            if (obj instanceof InterfaceC2136f) {
                AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>", obj);
                InterfaceC2136f interfaceC2136f = (InterfaceC2136f) obj;
                return AbstractC2218g.m4635a(interfaceC2136f, obj2, interfaceC1528l != null ? new C2366p(interfaceC1528l, obj2, interfaceC2136f.getContext()) : null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>", obj);
        C2213b c2213b = (C2213b) obj;
        C2138g c2138g2 = c2213b.f7276c;
        AbstractC1547i.m3502b(c2138g2);
        c2213b.f7276c = null;
        c2213b.f7275b = obj2;
        Boolean bool = Boolean.TRUE;
        InterfaceC1528l interfaceC1528l2 = c2213b.f7277d.f7294c;
        return AbstractC2218g.m4635a(c2138g2, bool, interfaceC1528l2 != null ? new C2366p(interfaceC1528l2, obj2, c2138g2.f7052f) : null);
    }

    /* renamed from: D */
    public final Object m4611D(C2225n c2225n, int i, long j, Object obj) {
        Object m4640k = c2225n.m4640k(i);
        AtomicReferenceArray atomicReferenceArray = c2225n.f7322f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f7284d;
        if (m4640k == null) {
            if (j >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return AbstractC2218g.f7309n;
                }
                if (c2225n.m4639j(m4640k, i, obj)) {
                    m4623m();
                    return AbstractC2218g.f7308m;
                }
            }
        } else if (m4640k == AbstractC2218g.f7299d && c2225n.m4639j(m4640k, i, AbstractC2218g.f7304i)) {
            m4623m();
            Object obj2 = atomicReferenceArray.get(i * 2);
            c2225n.m4642m(i, null);
            return obj2;
        }
        while (true) {
            Object m4640k2 = c2225n.m4640k(i);
            if (m4640k2 == null || m4640k2 == AbstractC2218g.f7300e) {
                if (j < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (c2225n.m4639j(m4640k2, i, AbstractC2218g.f7303h)) {
                        m4623m();
                        return AbstractC2218g.f7310o;
                    }
                } else {
                    if (obj == null) {
                        return AbstractC2218g.f7309n;
                    }
                    if (c2225n.m4639j(m4640k2, i, obj)) {
                        m4623m();
                        return AbstractC2218g.f7308m;
                    }
                }
            } else {
                if (m4640k2 != AbstractC2218g.f7299d) {
                    C0958p c0958p = AbstractC2218g.f7305j;
                    if (m4640k2 != c0958p && m4640k2 != AbstractC2218g.f7303h) {
                        if (m4640k2 == AbstractC2218g.f7307l) {
                            m4623m();
                            return AbstractC2218g.f7310o;
                        }
                        if (m4640k2 != AbstractC2218g.f7302g && c2225n.m4639j(m4640k2, i, AbstractC2218g.f7301f)) {
                            boolean z2 = m4640k2 instanceof C2236y;
                            if (z2) {
                                m4640k2 = ((C2236y) m4640k2).f7329a;
                            }
                            if (m4603C(m4640k2)) {
                                c2225n.m4643n(i, AbstractC2218g.f7304i);
                                m4623m();
                                Object obj3 = atomicReferenceArray.get(i * 2);
                                c2225n.m4642m(i, null);
                                return obj3;
                            }
                            c2225n.m4643n(i, c0958p);
                            c2225n.m4931h();
                            if (z2) {
                                m4623m();
                            }
                            return AbstractC2218g.f7310o;
                        }
                    }
                    return AbstractC2218g.f7310o;
                }
                if (c2225n.m4639j(m4640k2, i, AbstractC2218g.f7304i)) {
                    m4623m();
                    Object obj4 = atomicReferenceArray.get(i * 2);
                    c2225n.m4642m(i, null);
                    return obj4;
                }
            }
        }
    }

    /* renamed from: E */
    public final int m4612E(C2225n c2225n, int i, Object obj, long j, Object obj2, boolean z2) {
        while (true) {
            Object m4640k = c2225n.m4640k(i);
            if (m4640k == null) {
                if (!m4619i(j) || z2) {
                    if (z2) {
                        if (c2225n.m4639j(null, i, AbstractC2218g.f7305j)) {
                            c2225n.m4931h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (c2225n.m4639j(null, i, obj2)) {
                            return 2;
                        }
                    }
                } else if (c2225n.m4639j(null, i, AbstractC2218g.f7299d)) {
                    return 1;
                }
            } else {
                if (m4640k != AbstractC2218g.f7300e) {
                    C0958p c0958p = AbstractC2218g.f7306k;
                    if (m4640k == c0958p) {
                        c2225n.m4642m(i, null);
                        return 5;
                    }
                    if (m4640k == AbstractC2218g.f7303h) {
                        c2225n.m4642m(i, null);
                        return 5;
                    }
                    if (m4640k == AbstractC2218g.f7307l) {
                        c2225n.m4642m(i, null);
                        m4629t();
                        return 4;
                    }
                    c2225n.m4642m(i, null);
                    if (m4640k instanceof C2236y) {
                        m4640k = ((C2236y) m4640k).f7329a;
                    }
                    if (m4610B(m4640k, obj)) {
                        c2225n.m4643n(i, AbstractC2218g.f7304i);
                        return 0;
                    }
                    if (c2225n.f7322f.getAndSet((i * 2) + 1, c0958p) == c0958p) {
                        return 5;
                    }
                    c2225n.m4641l(i, true);
                    return 5;
                }
                if (c2225n.m4639j(m4640k, i, AbstractC2218g.f7299d)) {
                    return 1;
                }
            }
        }
    }

    /* renamed from: F */
    public final void m4613F(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        long j4;
        if (m4631v()) {
            return;
        }
        do {
            atomicLongFieldUpdater = f7286f;
        } while (atomicLongFieldUpdater.get(this) <= j);
        int i = AbstractC2218g.f7298c;
        int i3 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f7287g;
            if (i3 >= i) {
                do {
                    j3 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j3, 4611686018427387904L + (j3 & 4611686018427387903L)));
                while (true) {
                    long j5 = atomicLongFieldUpdater.get(this);
                    long j6 = atomicLongFieldUpdater2.get(this);
                    long j7 = j6 & 4611686018427387903L;
                    boolean z2 = (j6 & 4611686018427387904L) != 0;
                    if (j5 == j7 && j5 == atomicLongFieldUpdater.get(this)) {
                        break;
                    } else if (!z2) {
                        atomicLongFieldUpdater2.compareAndSet(this, j6, j7 + 4611686018427387904L);
                    }
                }
                do {
                    j4 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j4, j4 & 4611686018427387903L));
                return;
            }
            long j8 = atomicLongFieldUpdater.get(this);
            if (j8 == (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) && j8 == atomicLongFieldUpdater.get(this)) {
                return;
            } else {
                i3++;
            }
        }
    }

    @Override // p175v2.InterfaceC2234w
    /* renamed from: a */
    public final void mo4614a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        m4620j(cancellationException, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f0, code lost:
    
        r5 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f2, code lost:
    
        m4605g(r26, r28, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f5, code lost:
    
        r1 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00fa, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fb, code lost:
    
        r1 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01bc, code lost:
    
        r1.m4462x();
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01bf, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0142, code lost:
    
        if (r23 >= r5.get(r26)) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0144, code lost:
    
        r21.m4909a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0147, code lost:
    
        r1 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0149, code lost:
    
        m4605g(r26, r28, r1);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    @Override // p175v2.InterfaceC2235x
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo4615c(InterfaceC1170d interfaceC1170d, Object obj) {
        C2225n c2225n;
        Object obj2;
        C2138g c2138g;
        C2138g c2138g2;
        C0914j c0914j;
        EnumC1187a enumC1187a;
        C2138g c2138g3;
        C2225n c2225n2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7288h;
        C2225n c2225n3 = (C2225n) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f7284d;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean m4628s = m4628s(andIncrement, false);
            int i = AbstractC2218g.f7297b;
            long j3 = i;
            long j4 = j / j3;
            int i3 = (int) (j % j3);
            long j5 = c2225n3.f7821c;
            C0914j c0914j2 = C0914j.f3069a;
            if (j5 != j4) {
                C2225n m4604b = m4604b(this, j4, c2225n3);
                if (m4604b != null) {
                    c2225n = m4604b;
                } else if (m4628s) {
                    obj2 = m4633x(interfaceC1170d, obj);
                    if (obj2 != EnumC1187a.f4024b) {
                        return c0914j2;
                    }
                }
            } else {
                c2225n = c2225n3;
            }
            C2225n c2225n4 = c2225n;
            int m4606h = m4606h(this, c2225n, i3, obj, j, null, m4628s);
            if (m4606h == 0) {
                c2225n4.m4909a();
                return c0914j2;
            }
            if (m4606h == 1) {
                break;
            }
            if (m4606h != 2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f7285e;
                if (m4606h == 3) {
                    C2138g m4509l = AbstractC2168v.m4509l(AbstractC0407d.m864S(interfaceC1170d));
                    try {
                        int m4606h2 = m4606h(this, c2225n4, i3, obj, j, m4509l, false);
                        try {
                            if (m4606h2 != 0) {
                                if (m4606h2 != 1) {
                                    if (m4606h2 == 2) {
                                        c2138g2 = m4509l;
                                        c0914j = c0914j2;
                                        c2138g2.mo202a(c2225n4, i3 + i);
                                    } else if (m4606h2 == 4) {
                                        c2138g2 = m4509l;
                                        c0914j = c0914j2;
                                        if (j < atomicLongFieldUpdater2.get(this)) {
                                            c2225n4.m4909a();
                                        }
                                        m4605g(this, obj, c2138g2);
                                    } else {
                                        if (m4606h2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c2225n4.m4909a();
                                        C2225n c2225n5 = (C2225n) atomicReferenceFieldUpdater.get(this);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                            long j6 = andIncrement2 & 1152921504606846975L;
                                            boolean m4628s2 = m4628s(andIncrement2, false);
                                            int i4 = AbstractC2218g.f7297b;
                                            long j7 = i4;
                                            long j8 = j6 / j7;
                                            int i5 = (int) (j6 % j7);
                                            if (c2225n5.f7821c != j8) {
                                                try {
                                                    C2225n m4604b2 = m4604b(this, j8, c2225n5);
                                                    if (m4604b2 != null) {
                                                        c2138g3 = m4509l;
                                                        c2225n2 = m4604b2;
                                                    } else if (m4628s2) {
                                                        break;
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    C2138g c2138g4 = m4509l;
                                                }
                                            } else {
                                                c2138g3 = m4509l;
                                                c2225n2 = c2225n5;
                                            }
                                            m4509l = c2138g3;
                                            C2225n c2225n6 = c2225n2;
                                            int m4606h3 = m4606h(this, c2225n2, i5, obj, j6, m4509l, m4628s2);
                                            if (m4606h3 == 0) {
                                                c2138g2 = m4509l;
                                                c0914j = c0914j2;
                                                c2225n6.m4909a();
                                                break;
                                            }
                                            if (m4606h3 == 1) {
                                                break;
                                            }
                                            if (m4606h3 == 2) {
                                                c2138g2 = m4509l;
                                                if (m4628s2) {
                                                    c2225n6.m4931h();
                                                } else {
                                                    c2138g2.mo202a(c2225n6, i5 + i4);
                                                }
                                            } else {
                                                if (m4606h3 == 3) {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                                if (m4606h3 == 4) {
                                                    break;
                                                }
                                                if (m4606h3 == 5) {
                                                    c2225n6.m4909a();
                                                }
                                                c2225n5 = c2225n6;
                                            }
                                        }
                                        c0914j = c0914j2;
                                    }
                                    obj2 = c2138g2.m4456q();
                                    enumC1187a = EnumC1187a.f4024b;
                                    if (obj2 != enumC1187a) {
                                        obj2 = c0914j;
                                    }
                                    if (obj2 != enumC1187a) {
                                        return c0914j;
                                    }
                                }
                                c2138g2 = m4509l;
                                c0914j = c0914j2;
                                c2138g2.resumeWith(c0914j);
                                obj2 = c2138g2.m4456q();
                                enumC1187a = EnumC1187a.f4024b;
                                if (obj2 != enumC1187a) {
                                }
                                if (obj2 != enumC1187a) {
                                }
                            } else {
                                c2138g2 = m4509l;
                                c0914j = c0914j2;
                                c2225n4.m4909a();
                            }
                            c2138g2.resumeWith(c0914j);
                            obj2 = c2138g2.m4456q();
                            enumC1187a = EnumC1187a.f4024b;
                            if (obj2 != enumC1187a) {
                            }
                            if (obj2 != enumC1187a) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            c2138g = m4606h2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        c2138g = m4509l;
                    }
                } else if (m4606h != 4) {
                    if (m4606h == 5) {
                        c2225n4.m4909a();
                    }
                    c2225n3 = c2225n4;
                } else {
                    if (j < atomicLongFieldUpdater2.get(this)) {
                        c2225n4.m4909a();
                    }
                    Object m4633x = m4633x(interfaceC1170d, obj);
                    if (m4633x == EnumC1187a.f4024b) {
                        return m4633x;
                    }
                }
            } else {
                if (!m4628s) {
                    return c0914j2;
                }
                c2225n4.m4931h();
                obj2 = m4633x(interfaceC1170d, obj);
                if (obj2 != EnumC1187a.f4024b) {
                    return c0914j2;
                }
            }
        }
        return obj2;
    }

    @Override // p175v2.InterfaceC2234w
    /* renamed from: d */
    public final Object mo4616d(C2316q c2316q) {
        return m4608y(this, c2316q);
    }

    @Override // p175v2.InterfaceC2234w
    /* renamed from: e */
    public final Object mo4617e() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f7285e;
        long j = atomicLongFieldUpdater.get(this);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f7284d;
        long j3 = atomicLongFieldUpdater2.get(this);
        if (m4628s(j3, true)) {
            return new C2222k(m4625o());
        }
        long j4 = j3 & 1152921504606846975L;
        Object obj = C2224m.f7319b;
        if (j >= j4) {
            return obj;
        }
        Object obj2 = AbstractC2218g.f7306k;
        C2225n c2225n = (C2225n) f7289i.get(this);
        while (!m4628s(atomicLongFieldUpdater2.get(this), true)) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j5 = AbstractC2218g.f7297b;
            long j6 = andIncrement / j5;
            int i = (int) (andIncrement % j5);
            if (c2225n.f7821c != j6) {
                C2225n m4624n = m4624n(j6, c2225n);
                if (m4624n == null) {
                    continue;
                } else {
                    c2225n = m4624n;
                }
            }
            Object m4611D = m4611D(c2225n, i, andIncrement, obj2);
            if (m4611D == AbstractC2218g.f7308m) {
                InterfaceC2169v0 interfaceC2169v0 = obj2 instanceof InterfaceC2169v0 ? (InterfaceC2169v0) obj2 : null;
                if (interfaceC2169v0 != null) {
                    interfaceC2169v0.mo202a(c2225n, i);
                }
                m4613F(andIncrement);
                c2225n.m4931h();
            } else if (m4611D == AbstractC2218g.f7310o) {
                if (andIncrement < m4627q()) {
                    c2225n.m4909a();
                }
            } else {
                if (m4611D == AbstractC2218g.f7309n) {
                    throw new IllegalStateException("unexpected");
                }
                c2225n.m4909a();
                obj = m4611D;
            }
            return obj;
        }
        return new C2222k(m4625o());
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
    
        return r1;
     */
    @Override // p175v2.InterfaceC2235x
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo4618f(Object obj) {
        C2225n c2225n;
        C2225n c2225n2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f7284d;
        boolean z2 = m4628s(atomicLongFieldUpdater.get(this), false) ? false : !m4619i(r0 & 1152921504606846975L);
        C2223l c2223l = C2224m.f7319b;
        if (!z2) {
            Object obj2 = AbstractC2218g.f7305j;
            C2225n c2225n3 = (C2225n) f7288h.get(this);
            while (true) {
                long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
                long j = andIncrement & 1152921504606846975L;
                boolean m4628s = m4628s(andIncrement, false);
                int i = AbstractC2218g.f7297b;
                long j3 = i;
                long j4 = j / j3;
                int i3 = (int) (j % j3);
                if (c2225n3.f7821c != j4) {
                    C2225n m4604b = m4604b(this, j4, c2225n3);
                    if (m4604b != null) {
                        c2225n = m4604b;
                    } else if (m4628s) {
                        return new C2222k(m4626p());
                    }
                } else {
                    c2225n = c2225n3;
                }
                C2225n c2225n4 = c2225n;
                int m4606h = m4606h(this, c2225n, i3, obj, j, obj2, m4628s);
                C0914j c0914j = C0914j.f3069a;
                if (m4606h == 0) {
                    c2225n4.m4909a();
                    break;
                }
                if (m4606h == 1) {
                    break;
                }
                if (m4606h == 2) {
                    if (m4628s) {
                        c2225n4.m4931h();
                        return new C2222k(m4626p());
                    }
                    InterfaceC2169v0 interfaceC2169v0 = obj2 instanceof InterfaceC2169v0 ? (InterfaceC2169v0) obj2 : null;
                    if (interfaceC2169v0 != null) {
                        c2225n2 = c2225n4;
                        interfaceC2169v0.mo202a(c2225n2, i3 + i);
                    } else {
                        c2225n2 = c2225n4;
                    }
                    c2225n2.m4931h();
                    return c2223l;
                }
                if (m4606h == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (m4606h == 4) {
                    if (j < f7285e.get(this)) {
                        c2225n4.m4909a();
                    }
                    return new C2222k(m4626p());
                }
                if (m4606h == 5) {
                    c2225n4.m4909a();
                }
                c2225n3 = c2225n4;
            }
        } else {
            return c2223l;
        }
    }

    /* renamed from: i */
    public final boolean m4619i(long j) {
        return j < f7286f.get(this) || j < f7285e.get(this) + ((long) this.f7293b);
    }

    @Override // p175v2.InterfaceC2234w
    public final C2213b iterator() {
        return new C2213b(this);
    }

    /* renamed from: j */
    public final boolean m4620j(Throwable th, boolean z2) {
        boolean z3;
        long j;
        long j3;
        long j4;
        Object obj;
        long j5;
        long j6;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f7284d;
        if (z2) {
            do {
                j6 = atomicLongFieldUpdater.get(this);
                if (((int) (j6 >> 60)) != 0) {
                    break;
                }
                C2225n c2225n = AbstractC2218g.f7296a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j6, (1 << 60) + (j6 & 1152921504606846975L)));
        }
        C0958p c0958p = AbstractC2218g.f7314s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7291k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, c0958p, th)) {
                z3 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != c0958p) {
                z3 = false;
                break;
            }
        }
        if (z2) {
            do {
                j5 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j5, (3 << 60) + (j5 & 1152921504606846975L)));
        } else {
            do {
                j = atomicLongFieldUpdater.get(this);
                int i = (int) (j >> 60);
                if (i == 0) {
                    j3 = j & 1152921504606846975L;
                    j4 = 2;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j3 = j & 1152921504606846975L;
                    j4 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j, (j4 << 60) + j3));
        }
        m4629t();
        if (z3) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f7292l;
                obj = atomicReferenceFieldUpdater2.get(this);
                C0958p c0958p2 = obj == null ? AbstractC2218g.f7312q : AbstractC2218g.f7313r;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, c0958p2)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        break;
                    }
                }
            }
            if (obj != null) {
                AbstractC1561w.m3513a(1, obj);
                ((InterfaceC1528l) obj).invoke(m4625o());
            }
        }
        return z3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x008f, code lost:
    
        r1 = (p175v2.C2225n) ((p186y2.AbstractC2354d) p186y2.AbstractC2354d.f7787b.get(r1));
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2225n m4621k(long j) {
        Object obj;
        long j3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj2 = f7290j.get(this);
        C2225n c2225n = (C2225n) f7288h.get(this);
        if (c2225n.f7821c > ((C2225n) obj2).f7821c) {
            obj2 = c2225n;
        }
        C2225n c2225n2 = (C2225n) f7289i.get(this);
        if (c2225n2.f7821c > ((C2225n) obj2).f7821c) {
            obj2 = c2225n2;
        }
        AbstractC2354d abstractC2354d = (AbstractC2354d) obj2;
        loop0: while (true) {
            abstractC2354d.getClass();
            Object obj3 = AbstractC2354d.f7786a.get(abstractC2354d);
            C0958p c0958p = AbstractC2351a.f7779b;
            obj = null;
            if (obj3 == c0958p) {
                break;
            }
            AbstractC2354d abstractC2354d2 = (AbstractC2354d) obj3;
            if (abstractC2354d2 == null) {
                do {
                    atomicReferenceFieldUpdater = AbstractC2354d.f7786a;
                    if (atomicReferenceFieldUpdater.compareAndSet(abstractC2354d, null, c0958p)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(abstractC2354d) == null);
            } else {
                abstractC2354d = abstractC2354d2;
            }
        }
        C2225n c2225n3 = (C2225n) abstractC2354d;
        if (mo4630u()) {
            C2225n c2225n4 = c2225n3;
            loop2: do {
                int i = AbstractC2218g.f7297b - 1;
                while (true) {
                    if (-1 >= i) {
                        break;
                    }
                    j3 = (c2225n4.f7821c * AbstractC2218g.f7297b) + i;
                    if (j3 < f7285e.get(this)) {
                        break loop2;
                    }
                    while (true) {
                        Object m4640k = c2225n4.m4640k(i);
                        if (m4640k != null && m4640k != AbstractC2218g.f7300e) {
                            if (m4640k == AbstractC2218g.f7299d) {
                                break loop2;
                            }
                        } else {
                            if (c2225n4.m4639j(m4640k, i, AbstractC2218g.f7307l)) {
                                c2225n4.m4931h();
                                break;
                            }
                        }
                    }
                    i--;
                }
            } while (c2225n4 != null);
            j3 = -1;
            if (j3 != -1) {
                m4622l(j3);
            }
        }
        loop5: for (C2225n c2225n5 = c2225n3; c2225n5 != null; c2225n5 = (C2225n) ((AbstractC2354d) AbstractC2354d.f7787b.get(c2225n5))) {
            for (int i3 = AbstractC2218g.f7297b - 1; -1 < i3; i3--) {
                if ((c2225n5.f7821c * AbstractC2218g.f7297b) + i3 < j) {
                    break loop5;
                }
                while (true) {
                    Object m4640k2 = c2225n5.m4640k(i3);
                    if (m4640k2 != null && m4640k2 != AbstractC2218g.f7300e) {
                        if (!(m4640k2 instanceof C2236y)) {
                            if (!(m4640k2 instanceof InterfaceC2169v0)) {
                                break;
                            }
                            if (c2225n5.m4639j(m4640k2, i3, AbstractC2218g.f7307l)) {
                                obj = AbstractC2351a.m4900f(obj, m4640k2);
                                c2225n5.m4641l(i3, true);
                                break;
                            }
                        } else {
                            if (c2225n5.m4639j(m4640k2, i3, AbstractC2218g.f7307l)) {
                                obj = AbstractC2351a.m4900f(obj, ((C2236y) m4640k2).f7329a);
                                c2225n5.m4641l(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (c2225n5.m4639j(m4640k2, i3, AbstractC2218g.f7307l)) {
                            c2225n5.m4931h();
                            break;
                        }
                    }
                }
            }
        }
        if (obj != null) {
            if (obj instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) obj;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    m4609A((InterfaceC2169v0) arrayList.get(size), true);
                }
            } else {
                m4609A((InterfaceC2169v0) obj, true);
            }
        }
        return c2225n3;
    }

    /* renamed from: l */
    public final void m4622l(long j) {
        C0906b m4895a;
        C2225n c2225n = (C2225n) f7289i.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f7285e;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(this.f7293b + j3, f7286f.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j3, j3 + 1)) {
                long j4 = AbstractC2218g.f7297b;
                long j5 = j3 / j4;
                int i = (int) (j3 % j4);
                if (c2225n.f7821c != j5) {
                    C2225n m4624n = m4624n(j5, c2225n);
                    if (m4624n == null) {
                        continue;
                    } else {
                        c2225n = m4624n;
                    }
                }
                Object m4611D = m4611D(c2225n, i, j3, null);
                if (m4611D != AbstractC2218g.f7310o) {
                    c2225n.m4909a();
                    InterfaceC1528l interfaceC1528l = this.f7294c;
                    if (interfaceC1528l != null && (m4895a = AbstractC2351a.m4895a(interfaceC1528l, m4611D, null)) != null) {
                        throw m4895a;
                    }
                } else if (j3 < m4627q()) {
                    c2225n.m4909a();
                }
            }
        }
    }

    /* renamed from: m */
    public final void m4623m() {
        Object m4896b;
        if (m4631v()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7290j;
        C2225n c2225n = (C2225n) atomicReferenceFieldUpdater.get(this);
        loop0: while (true) {
            long andIncrement = f7286f.getAndIncrement(this);
            long j = andIncrement / AbstractC2218g.f7297b;
            if (m4627q() <= andIncrement) {
                if (c2225n.f7821c < j && c2225n.m4910b() != null) {
                    m4632w(j, c2225n);
                }
                m4607r(this);
                return;
            }
            if (c2225n.f7821c != j) {
                C2217f c2217f = C2217f.f7295b;
                while (true) {
                    m4896b = AbstractC2351a.m4896b(c2225n, j, c2217f);
                    if (!AbstractC2351a.m4899e(m4896b)) {
                        AbstractC2371u m4897c = AbstractC2351a.m4897c(m4896b);
                        while (true) {
                            AbstractC2371u abstractC2371u = (AbstractC2371u) atomicReferenceFieldUpdater.get(this);
                            if (abstractC2371u.f7821c >= m4897c.f7821c) {
                                break;
                            }
                            if (!m4897c.m4932i()) {
                                break;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, abstractC2371u, m4897c)) {
                                if (atomicReferenceFieldUpdater.get(this) != abstractC2371u) {
                                    if (m4897c.m4930e()) {
                                        m4897c.m4912d();
                                    }
                                }
                            }
                            if (abstractC2371u.m4930e()) {
                                abstractC2371u.m4912d();
                            }
                        }
                    } else {
                        break;
                    }
                }
                C2225n c2225n2 = null;
                if (AbstractC2351a.m4899e(m4896b)) {
                    m4629t();
                    m4632w(j, c2225n);
                    m4607r(this);
                } else {
                    C2225n c2225n3 = (C2225n) AbstractC2351a.m4897c(m4896b);
                    long j3 = c2225n3.f7821c;
                    if (j3 > j) {
                        long j4 = j3 * AbstractC2218g.f7297b;
                        if (f7286f.compareAndSet(this, andIncrement + 1, j4)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f7287g;
                            if ((atomicLongFieldUpdater.addAndGet(this, j4 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            m4607r(this);
                        }
                    } else {
                        c2225n2 = c2225n3;
                    }
                }
                if (c2225n2 == null) {
                    continue;
                } else {
                    c2225n = c2225n2;
                }
            }
            int i = (int) (andIncrement % AbstractC2218g.f7297b);
            Object m4640k = c2225n.m4640k(i);
            boolean z2 = m4640k instanceof InterfaceC2169v0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f7285e;
            if (!z2 || andIncrement < atomicLongFieldUpdater2.get(this) || !c2225n.m4639j(m4640k, i, AbstractC2218g.f7302g)) {
                while (true) {
                    Object m4640k2 = c2225n.m4640k(i);
                    if (!(m4640k2 instanceof InterfaceC2169v0)) {
                        if (m4640k2 != AbstractC2218g.f7305j) {
                            if (m4640k2 != null) {
                                if (m4640k2 == AbstractC2218g.f7299d || m4640k2 == AbstractC2218g.f7303h || m4640k2 == AbstractC2218g.f7304i || m4640k2 == AbstractC2218g.f7306k || m4640k2 == AbstractC2218g.f7307l) {
                                    break loop0;
                                }
                                if (m4640k2 != AbstractC2218g.f7301f) {
                                    throw new IllegalStateException(("Unexpected cell state: " + m4640k2).toString());
                                }
                            } else if (c2225n.m4639j(m4640k2, i, AbstractC2218g.f7300e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                        if (c2225n.m4639j(m4640k2, i, new C2236y((InterfaceC2169v0) m4640k2))) {
                            break loop0;
                        }
                    } else if (c2225n.m4639j(m4640k2, i, AbstractC2218g.f7302g)) {
                        if (m4603C(m4640k2)) {
                            c2225n.m4643n(i, AbstractC2218g.f7299d);
                            break;
                        } else {
                            c2225n.m4643n(i, AbstractC2218g.f7305j);
                            c2225n.m4931h();
                        }
                    }
                }
            } else if (m4603C(m4640k)) {
                c2225n.m4643n(i, AbstractC2218g.f7299d);
                break;
            } else {
                c2225n.m4643n(i, AbstractC2218g.f7305j);
                c2225n.m4931h();
                m4607r(this);
            }
        }
        m4607r(this);
    }

    /* renamed from: n */
    public final C2225n m4624n(long j, C2225n c2225n) {
        Object m4896b;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        C2225n c2225n2 = AbstractC2218g.f7296a;
        C2217f c2217f = C2217f.f7295b;
        loop0: while (true) {
            m4896b = AbstractC2351a.m4896b(c2225n, j, c2217f);
            if (!AbstractC2351a.m4899e(m4896b)) {
                AbstractC2371u m4897c = AbstractC2351a.m4897c(m4896b);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7289i;
                    AbstractC2371u abstractC2371u = (AbstractC2371u) atomicReferenceFieldUpdater.get(this);
                    if (abstractC2371u.f7821c >= m4897c.f7821c) {
                        break loop0;
                    }
                    if (!m4897c.m4932i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, abstractC2371u, m4897c)) {
                        if (atomicReferenceFieldUpdater.get(this) != abstractC2371u) {
                            if (m4897c.m4930e()) {
                                m4897c.m4912d();
                            }
                        }
                    }
                    if (abstractC2371u.m4930e()) {
                        abstractC2371u.m4912d();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC2351a.m4899e(m4896b)) {
            m4629t();
            if (c2225n.f7821c * AbstractC2218g.f7297b >= m4627q()) {
                return null;
            }
            c2225n.m4909a();
            return null;
        }
        C2225n c2225n3 = (C2225n) AbstractC2351a.m4897c(m4896b);
        boolean m4631v = m4631v();
        long j4 = c2225n3.f7821c;
        if (!m4631v && j <= f7286f.get(this) / AbstractC2218g.f7297b) {
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f7290j;
                AbstractC2371u abstractC2371u2 = (AbstractC2371u) atomicReferenceFieldUpdater2.get(this);
                if (abstractC2371u2.f7821c >= j4 || !c2225n3.m4932i()) {
                    break;
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, abstractC2371u2, c2225n3)) {
                    if (atomicReferenceFieldUpdater2.get(this) != abstractC2371u2) {
                        if (c2225n3.m4930e()) {
                            c2225n3.m4912d();
                        }
                    }
                }
                if (abstractC2371u2.m4930e()) {
                    abstractC2371u2.m4912d();
                }
            }
        }
        if (j4 <= j) {
            return c2225n3;
        }
        long j5 = AbstractC2218g.f7297b * j4;
        do {
            atomicLongFieldUpdater = f7285e;
            j3 = atomicLongFieldUpdater.get(this);
            if (j3 >= j5) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j3, j5));
        if (j4 * AbstractC2218g.f7297b >= m4627q()) {
            return null;
        }
        c2225n3.m4909a();
        return null;
    }

    /* renamed from: o */
    public final Throwable m4625o() {
        return (Throwable) f7291k.get(this);
    }

    /* renamed from: p */
    public final Throwable m4626p() {
        Throwable m4625o = m4625o();
        return m4625o == null ? new C2227p("Channel was closed") : m4625o;
    }

    /* renamed from: q */
    public final long m4627q() {
        return f7284d.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x00c6, code lost:
    
        r0 = (p175v2.C2225n) ((p186y2.AbstractC2354d) p186y2.AbstractC2354d.f7787b.get(r0));
     */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m4628s(long j, boolean z2) {
        int i = (int) (j >> 60);
        if (i == 0 || i == 1) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f7285e;
        if (i == 2) {
            m4621k(j & 1152921504606846975L);
            if (z2) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7289i;
                    C2225n c2225n = (C2225n) atomicReferenceFieldUpdater.get(this);
                    long j3 = atomicLongFieldUpdater.get(this);
                    if (m4627q() <= j3) {
                        break;
                    }
                    long j4 = AbstractC2218g.f7297b;
                    long j5 = j3 / j4;
                    if (c2225n.f7821c != j5 && (c2225n = m4624n(j5, c2225n)) == null) {
                        if (((C2225n) atomicReferenceFieldUpdater.get(this)).f7821c < j5) {
                            break;
                        }
                    } else {
                        c2225n.m4909a();
                        int i3 = (int) (j3 % j4);
                        while (true) {
                            Object m4640k = c2225n.m4640k(i3);
                            if (m4640k == null || m4640k == AbstractC2218g.f7300e) {
                                if (c2225n.m4639j(m4640k, i3, AbstractC2218g.f7303h)) {
                                    m4623m();
                                    break;
                                }
                            } else {
                                if (m4640k == AbstractC2218g.f7299d) {
                                    return false;
                                }
                                if (m4640k != AbstractC2218g.f7305j && m4640k != AbstractC2218g.f7307l && m4640k != AbstractC2218g.f7304i && m4640k != AbstractC2218g.f7303h) {
                                    if (m4640k == AbstractC2218g.f7302g) {
                                        return false;
                                    }
                                    if (m4640k != AbstractC2218g.f7301f && j3 == atomicLongFieldUpdater.get(this)) {
                                        return false;
                                    }
                                }
                            }
                        }
                        f7285e.compareAndSet(this, j3, j3 + 1);
                    }
                }
            }
        } else {
            if (i != 3) {
                throw new IllegalStateException(AbstractC0087a.m237j(i, "unexpected close status: ").toString());
            }
            C2225n m4621k = m4621k(j & 1152921504606846975L);
            C0906b c0906b = null;
            Object obj = null;
            loop0: do {
                int i4 = AbstractC2218g.f7297b - 1;
                while (true) {
                    if (-1 >= i4) {
                        break;
                    }
                    long j6 = (m4621k.f7821c * AbstractC2218g.f7297b) + i4;
                    while (true) {
                        Object m4640k2 = m4621k.m4640k(i4);
                        if (m4640k2 == AbstractC2218g.f7304i) {
                            break loop0;
                        }
                        C0958p c0958p = AbstractC2218g.f7299d;
                        AtomicReferenceArray atomicReferenceArray = m4621k.f7322f;
                        InterfaceC1528l interfaceC1528l = this.f7294c;
                        if (m4640k2 == c0958p) {
                            if (j6 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            if (m4621k.m4639j(m4640k2, i4, AbstractC2218g.f7307l)) {
                                if (interfaceC1528l != null) {
                                    c0906b = AbstractC2351a.m4895a(interfaceC1528l, atomicReferenceArray.get(i4 * 2), c0906b);
                                }
                                m4621k.m4642m(i4, null);
                                m4621k.m4931h();
                            }
                        } else if (m4640k2 == AbstractC2218g.f7300e || m4640k2 == null) {
                            if (m4621k.m4639j(m4640k2, i4, AbstractC2218g.f7307l)) {
                                m4621k.m4931h();
                                break;
                            }
                        } else if (!(m4640k2 instanceof InterfaceC2169v0) && !(m4640k2 instanceof C2236y)) {
                            C0958p c0958p2 = AbstractC2218g.f7302g;
                            if (m4640k2 == c0958p2 || m4640k2 == AbstractC2218g.f7301f) {
                                break loop0;
                            }
                            if (m4640k2 != c0958p2) {
                                break;
                            }
                        } else {
                            if (j6 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            InterfaceC2169v0 interfaceC2169v0 = m4640k2 instanceof C2236y ? ((C2236y) m4640k2).f7329a : (InterfaceC2169v0) m4640k2;
                            if (m4621k.m4639j(m4640k2, i4, AbstractC2218g.f7307l)) {
                                if (interfaceC1528l != null) {
                                    c0906b = AbstractC2351a.m4895a(interfaceC1528l, atomicReferenceArray.get(i4 * 2), c0906b);
                                }
                                obj = AbstractC2351a.m4900f(obj, interfaceC2169v0);
                                m4621k.m4642m(i4, null);
                                m4621k.m4931h();
                            }
                        }
                    }
                    i4--;
                }
            } while (m4621k != null);
            if (obj != null) {
                if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    for (int size = arrayList.size() - 1; -1 < size; size--) {
                        m4609A((InterfaceC2169v0) arrayList.get(size), false);
                    }
                } else {
                    m4609A((InterfaceC2169v0) obj, false);
                }
            }
            if (c0906b != null) {
                throw c0906b;
            }
        }
        return true;
    }

    /* renamed from: t */
    public final boolean m4629t() {
        return m4628s(f7284d.get(this), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01a2, code lost:
    
        r3 = (p175v2.C2225n) r3.m4910b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01a9, code lost:
    
        if (r3 != null) goto L85;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String obj;
        StringBuilder sb = new StringBuilder();
        int i = (int) (f7284d.get(this) >> 60);
        if (i == 2) {
            sb.append("closed,");
        } else if (i == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f7293b + ',');
        sb.append("data=[");
        int i3 = 0;
        List m1931g0 = AbstractC0930j.m1931g0(f7289i.get(this), f7288h.get(this), f7290j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : m1931g0) {
            if (((C2225n) obj2) != AbstractC2218g.f7296a) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((C2225n) next).f7821c;
            do {
                Object next2 = it.next();
                long j3 = ((C2225n) next2).f7821c;
                if (j > j3) {
                    next = next2;
                    j = j3;
                }
            } while (it.hasNext());
        }
        C2225n c2225n = (C2225n) next;
        long j4 = f7285e.get(this);
        long m4627q = m4627q();
        loop2: while (true) {
            int i4 = AbstractC2218g.f7297b;
            int i5 = i3;
            while (true) {
                if (i5 >= i4) {
                    break;
                }
                long j5 = (c2225n.f7821c * AbstractC2218g.f7297b) + i5;
                if (j5 >= m4627q && j5 >= j4) {
                    break loop2;
                }
                Object m4640k = c2225n.m4640k(i5);
                Object obj3 = c2225n.f7322f.get(i5 * 2);
                if (m4640k instanceof InterfaceC2136f) {
                    obj = (j5 >= j4 || j5 < m4627q) ? (j5 >= m4627q || j5 < j4) ? "cont" : "send" : "receive";
                } else if (m4640k instanceof C2233v) {
                    obj = "receiveCatching";
                } else if (m4640k instanceof C2236y) {
                    obj = "EB(" + m4640k + ')';
                } else if (AbstractC1547i.m3501a(m4640k, AbstractC2218g.f7301f) ? true : AbstractC1547i.m3501a(m4640k, AbstractC2218g.f7302g)) {
                    obj = "resuming_sender";
                } else if (m4640k == null ? true : m4640k.equals(AbstractC2218g.f7300e) ? true : AbstractC1547i.m3501a(m4640k, AbstractC2218g.f7304i) ? true : AbstractC1547i.m3501a(m4640k, AbstractC2218g.f7303h) ? true : AbstractC1547i.m3501a(m4640k, AbstractC2218g.f7306k) ? true : AbstractC1547i.m3501a(m4640k, AbstractC2218g.f7305j) ? true : AbstractC1547i.m3501a(m4640k, AbstractC2218g.f7307l)) {
                    i5++;
                } else {
                    obj = m4640k.toString();
                }
                if (obj3 != null) {
                    sb.append("(" + obj + ',' + obj3 + "),");
                } else {
                    sb.append(obj + ',');
                }
                i5++;
            }
            i3 = 0;
        }
        if (AbstractC2049j.m4287R0(sb) == ',') {
            AbstractC1547i.m3504d("deleteCharAt(...)", sb.deleteCharAt(sb.length() - 1));
        }
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: u */
    public boolean mo4630u() {
        return false;
    }

    /* renamed from: v */
    public final boolean m4631v() {
        long j = f7286f.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m4632w(long j, C2225n c2225n) {
        C2225n c2225n2;
        C2225n c2225n3;
        while (c2225n.f7821c < j && (c2225n3 = (C2225n) c2225n.m4910b()) != null) {
            c2225n = c2225n3;
        }
        while (true) {
            if (!c2225n.mo4911c() || (c2225n2 = (C2225n) c2225n.m4910b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7290j;
                    AbstractC2371u abstractC2371u = (AbstractC2371u) atomicReferenceFieldUpdater.get(this);
                    if (abstractC2371u.f7821c >= c2225n.f7821c) {
                        return;
                    }
                    if (!c2225n.m4932i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, abstractC2371u, c2225n)) {
                        if (atomicReferenceFieldUpdater.get(this) != abstractC2371u) {
                            if (c2225n.m4930e()) {
                                c2225n.m4912d();
                            }
                        }
                    }
                    if (abstractC2371u.m4930e()) {
                        abstractC2371u.m4912d();
                        return;
                    }
                    return;
                }
            }
            c2225n = c2225n2;
        }
    }

    /* renamed from: x */
    public final Object m4633x(InterfaceC1170d interfaceC1170d, Object obj) {
        C0906b m4895a;
        C2138g c2138g = new C2138g(1, AbstractC0407d.m864S(interfaceC1170d));
        c2138g.m4457r();
        InterfaceC1528l interfaceC1528l = this.f7294c;
        if (interfaceC1528l == null || (m4895a = AbstractC2351a.m4895a(interfaceC1528l, obj, null)) == null) {
            c2138g.resumeWith(AbstractC0730a.m1591s(m4626p()));
        } else {
            AbstractC0415l.m956a(m4895a, m4626p());
            c2138g.resumeWith(AbstractC0730a.m1591s(m4895a));
        }
        Object m4456q = c2138g.m4456q();
        return m4456q == EnumC1187a.f4024b ? m4456q : C0914j.f3069a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4634z(C2225n c2225n, int i, long j, AbstractC1379c abstractC1379c) {
        C2215d c2215d;
        int i3;
        C2224m c2224m;
        C2366p c2366p;
        C2225n c2225n2;
        if (abstractC1379c instanceof C2215d) {
            c2215d = (C2215d) abstractC1379c;
            int i4 = c2215d.f7283d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2215d.f7283d = i4 - Integer.MIN_VALUE;
                Object obj = c2215d.f7281b;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i3 = c2215d.f7283d;
                boolean z2 = true;
                if (i3 != 0) {
                    AbstractC0730a.m1569P(obj);
                    c2215d.f7283d = 1;
                    C2138g m4509l = AbstractC2168v.m4509l(AbstractC0407d.m864S(c2215d));
                    try {
                        C2233v c2233v = new C2233v(m4509l);
                        Object m4611D = m4611D(c2225n, i, j, c2233v);
                        if (m4611D == AbstractC2218g.f7308m) {
                            c2233v.mo202a(c2225n, i);
                        } else {
                            Object obj2 = AbstractC2218g.f7310o;
                            InterfaceC1528l interfaceC1528l = this.f7294c;
                            InterfaceC1175i interfaceC1175i = m4509l.f7052f;
                            if (m4611D == obj2) {
                                if (j < m4627q()) {
                                    c2225n.m4909a();
                                }
                                C2225n c2225n3 = (C2225n) f7289i.get(this);
                                while (true) {
                                    if (m4628s(f7284d.get(this), z2)) {
                                        m4509l.resumeWith(new C2224m(new C2222k(m4625o())));
                                        break;
                                    }
                                    long andIncrement = f7285e.getAndIncrement(this);
                                    long j3 = AbstractC2218g.f7297b;
                                    long j4 = andIncrement / j3;
                                    int i5 = (int) (andIncrement % j3);
                                    if (c2225n3.f7821c != j4) {
                                        C2225n m4624n = m4624n(j4, c2225n3);
                                        if (m4624n != null) {
                                            c2225n2 = m4624n;
                                        }
                                    } else {
                                        c2225n2 = c2225n3;
                                    }
                                    C2225n c2225n4 = c2225n2;
                                    Object m4611D2 = m4611D(c2225n2, i5, andIncrement, c2233v);
                                    if (m4611D2 == AbstractC2218g.f7308m) {
                                        c2233v.mo202a(c2225n4, i5);
                                        break;
                                    }
                                    if (m4611D2 == AbstractC2218g.f7310o) {
                                        if (andIncrement < m4627q()) {
                                            c2225n4.m4909a();
                                        }
                                        c2225n3 = c2225n4;
                                        z2 = true;
                                    } else {
                                        if (m4611D2 == AbstractC2218g.f7309n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c2225n4.m4909a();
                                        c2224m = new C2224m(m4611D2);
                                        c2366p = interfaceC1528l != null ? new C2366p(interfaceC1528l, m4611D2, interfaceC1175i) : null;
                                    }
                                }
                            } else {
                                c2225n.m4909a();
                                c2224m = new C2224m(m4611D);
                                c2366p = interfaceC1528l != null ? new C2366p(interfaceC1528l, m4611D, interfaceC1175i) : null;
                            }
                            m4509l.mo205j(c2224m, c2366p);
                        }
                        obj = m4509l.m4456q();
                        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
                        if (obj == enumC1187a) {
                            return enumC1187a;
                        }
                    } catch (Throwable th) {
                        m4509l.m4462x();
                        throw th;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0730a.m1569P(obj);
                }
                return ((C2224m) obj).f7320a;
            }
        }
        c2215d = new C2215d(this, abstractC1379c);
        Object obj3 = c2215d.f7281b;
        EnumC1187a enumC1187a3 = EnumC1187a.f4024b;
        i3 = c2215d.f7283d;
        boolean z22 = true;
        if (i3 != 0) {
        }
        return ((C2224m) obj3).f7320a;
    }
}
