package p007B2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p085X1.C0914j;
import p089Z.C0958p;
import p133k2.InterfaceC1528l;
import p167t2.InterfaceC2136f;
import p186y2.AbstractC2351a;
import p186y2.AbstractC2371u;

/* renamed from: B2.i */
/* loaded from: classes.dex */
public class C0075i {

    /* renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f320b = AtomicReferenceFieldUpdater.newUpdater(C0075i.class, Object.class, "head$volatile");

    /* renamed from: c */
    public static final /* synthetic */ AtomicLongFieldUpdater f321c = AtomicLongFieldUpdater.newUpdater(C0075i.class, "deqIdx$volatile");

    /* renamed from: d */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f322d = AtomicReferenceFieldUpdater.newUpdater(C0075i.class, Object.class, "tail$volatile");

    /* renamed from: e */
    public static final /* synthetic */ AtomicLongFieldUpdater f323e = AtomicLongFieldUpdater.newUpdater(C0075i.class, "enqIdx$volatile");

    /* renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f324f = AtomicIntegerFieldUpdater.newUpdater(C0075i.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* renamed from: a */
    public final C0073g f325a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public C0075i(int i) {
        if (i < 0 || i > 1) {
            throw new IllegalArgumentException("The number of acquired permits should be in 0..1".toString());
        }
        C0077k c0077k = new C0077k(0L, null, 2);
        this.head$volatile = c0077k;
        this.tail$volatile = c0077k;
        this._availablePermits$volatile = 1 - i;
        this.f325a = new C0073g(0, this);
    }

    /* renamed from: a */
    public final void m211a(C0069c c0069c) {
        Object m4896b;
        C0072f c0072f;
        long j;
        while (true) {
            int andDecrement = f324f.getAndDecrement(this);
            if (andDecrement <= 1) {
                Object obj = C0914j.f3069a;
                InterfaceC1528l interfaceC1528l = this.f325a;
                if (andDecrement > 0) {
                    c0069c.mo205j(obj, interfaceC1528l);
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f322d;
                C0077k c0077k = (C0077k) atomicReferenceFieldUpdater.get(this);
                long andIncrement = f323e.getAndIncrement(this);
                C0072f c0072f2 = C0072f.f316b;
                long j3 = andIncrement / AbstractC0076j.f331f;
                while (true) {
                    m4896b = AbstractC2351a.m4896b(c0077k, j3, c0072f2);
                    if (!AbstractC2351a.m4899e(m4896b)) {
                        AbstractC2371u m4897c = AbstractC2351a.m4897c(m4896b);
                        while (true) {
                            AbstractC2371u abstractC2371u = (AbstractC2371u) atomicReferenceFieldUpdater.get(this);
                            c0072f = c0072f2;
                            j = j3;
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
                                    c0072f2 = c0072f;
                                    j3 = j;
                                }
                            }
                            if (abstractC2371u.m4930e()) {
                                abstractC2371u.m4912d();
                            }
                        }
                    } else {
                        break;
                    }
                    c0072f2 = c0072f;
                    j3 = j;
                }
                C0077k c0077k2 = (C0077k) AbstractC2351a.m4897c(m4896b);
                int i = (int) (andIncrement % AbstractC0076j.f331f);
                AtomicReferenceArray atomicReferenceArray = c0077k2.f332e;
                while (!atomicReferenceArray.compareAndSet(i, null, c0069c)) {
                    if (atomicReferenceArray.get(i) != null) {
                        C0958p c0958p = AbstractC0076j.f327b;
                        C0958p c0958p2 = AbstractC0076j.f328c;
                        while (!atomicReferenceArray.compareAndSet(i, c0958p, c0958p2)) {
                            if (atomicReferenceArray.get(i) != c0958p) {
                                break;
                            }
                        }
                        c0069c.mo205j(obj, interfaceC1528l);
                        return;
                    }
                }
                c0069c.mo202a(c0077k2, i);
                return;
            }
        }
    }

    /* renamed from: b */
    public final void m212b() {
        boolean z2;
        int i;
        Object m4896b;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f324f;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            z2 = true;
            if (andIncrement >= 1) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 1));
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f320b;
            C0077k c0077k = (C0077k) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f321c.getAndIncrement(this);
            long j = andIncrement2 / AbstractC0076j.f331f;
            C0074h c0074h = C0074h.f319b;
            while (true) {
                m4896b = AbstractC2351a.m4896b(c0077k, j, c0074h);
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
            C0077k c0077k2 = (C0077k) AbstractC2351a.m4897c(m4896b);
            c0077k2.m4909a();
            boolean z3 = false;
            if (c0077k2.f7821c <= j) {
                int i3 = (int) (andIncrement2 % AbstractC0076j.f331f);
                C0958p c0958p = AbstractC0076j.f327b;
                AtomicReferenceArray atomicReferenceArray = c0077k2.f332e;
                Object andSet = atomicReferenceArray.getAndSet(i3, c0958p);
                if (andSet == null) {
                    int i4 = AbstractC0076j.f326a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= i4) {
                            C0958p c0958p2 = AbstractC0076j.f327b;
                            C0958p c0958p3 = AbstractC0076j.f329d;
                            while (true) {
                                if (atomicReferenceArray.compareAndSet(i3, c0958p2, c0958p3)) {
                                    z3 = true;
                                    break;
                                } else if (atomicReferenceArray.get(i3) != c0958p2) {
                                    break;
                                }
                            }
                            z2 = true ^ z3;
                        } else if (atomicReferenceArray.get(i3) == AbstractC0076j.f328c) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                } else if (andSet != AbstractC0076j.f330e) {
                    if (!(andSet instanceof InterfaceC2136f)) {
                        throw new IllegalStateException(("unexpected: " + andSet).toString());
                    }
                    InterfaceC2136f interfaceC2136f = (InterfaceC2136f) andSet;
                    C0958p mo204i = interfaceC2136f.mo204i(C0914j.f3069a, this.f325a);
                    if (mo204i != null) {
                        interfaceC2136f.mo203h(mo204i);
                    }
                }
            }
            z2 = false;
        } while (!z2);
    }
}
