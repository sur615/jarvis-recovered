package p167t2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.AbstractC1547i;
import p088Y1.C0927g;
import p089Z.C0958p;
import p099b2.InterfaceC1175i;
import p186y2.C2349A;
import p186y2.C2364n;

/* renamed from: t2.L */
/* loaded from: classes.dex */
public abstract class AbstractC2112L extends AbstractC2113M implements InterfaceC2173y {

    /* renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7012h = AtomicReferenceFieldUpdater.newUpdater(AbstractC2112L.class, Object.class, "_queue$volatile");

    /* renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7013i = AtomicReferenceFieldUpdater.newUpdater(AbstractC2112L.class, Object.class, "_delayed$volatile");

    /* renamed from: j */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7014j = AtomicIntegerFieldUpdater.newUpdater(AbstractC2112L.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    @Override // p167t2.InterfaceC2173y
    /* renamed from: f */
    public InterfaceC2105E mo4416f(long j, RunnableC2159q0 runnableC2159q0, InterfaceC1175i interfaceC1175i) {
        return AbstractC2172x.f7105a.mo4416f(j, runnableC2159q0, interfaceC1175i);
    }

    @Override // p167t2.InterfaceC2173y
    /* renamed from: g */
    public final void mo4417g(long j, C2138g c2138g) {
        long j3 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j3 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            C2108H c2108h = new C2108H(this, j3 + nanoTime, c2138g);
            m4423z(nanoTime, c2108h);
            c2138g.m4460u(new C2134e(2, c2108h));
        }
    }

    @Override // p167t2.AbstractC2160r
    /* renamed from: k */
    public final void mo81k(InterfaceC1175i interfaceC1175i, Runnable runnable) {
        mo4420w(runnable);
    }

    @Override // p167t2.AbstractC2113M
    /* renamed from: s */
    public final long mo4418s() {
        Runnable runnable;
        AbstractRunnableC2110J abstractRunnableC2110J;
        AbstractRunnableC2110J m4892b;
        if (m4429t()) {
            return 0L;
        }
        C2111K c2111k = (C2111K) f7013i.get(this);
        if (c2111k != null && C2349A.f7772b.get(c2111k) != 0) {
            long nanoTime = System.nanoTime();
            do {
                synchronized (c2111k) {
                    try {
                        AbstractRunnableC2110J[] abstractRunnableC2110JArr = c2111k.f7773a;
                        AbstractRunnableC2110J abstractRunnableC2110J2 = abstractRunnableC2110JArr != null ? abstractRunnableC2110JArr[0] : null;
                        if (abstractRunnableC2110J2 == null) {
                            m4892b = null;
                        } else {
                            m4892b = ((nanoTime - abstractRunnableC2110J2.f7009b) > 0L ? 1 : ((nanoTime - abstractRunnableC2110J2.f7009b) == 0L ? 0 : -1)) >= 0 ? m4421x(abstractRunnableC2110J2) : false ? c2111k.m4892b(0) : null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } while (m4892b != null);
        }
        loop1: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7012h;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                break;
            }
            if (!(obj instanceof C2364n)) {
                if (obj != AbstractC2168v.f7094c) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    runnable = (Runnable) obj;
                    break loop1;
                }
                break;
            }
            C2364n c2364n = (C2364n) obj;
            Object m4926d = c2364n.m4926d();
            if (m4926d != C2364n.f7809g) {
                runnable = (Runnable) m4926d;
                break;
            }
            C2364n m4925c = c2364n.m4925c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, m4925c) && atomicReferenceFieldUpdater.get(this) == obj) {
            }
        }
        runnable = null;
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        C0927g c0927g = this.f7018f;
        if (((c0927g == null || c0927g.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj2 = f7012h.get(this);
        if (obj2 != null) {
            if (!(obj2 instanceof C2364n)) {
                if (obj2 != AbstractC2168v.f7094c) {
                    return 0L;
                }
                return Long.MAX_VALUE;
            }
            long j = C2364n.f7808f.get((C2364n) obj2);
            if (!(((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30)))) {
                return 0L;
            }
        }
        C2111K c2111k2 = (C2111K) f7013i.get(this);
        if (c2111k2 != null) {
            synchronized (c2111k2) {
                AbstractRunnableC2110J[] abstractRunnableC2110JArr2 = c2111k2.f7773a;
                abstractRunnableC2110J = abstractRunnableC2110JArr2 != null ? abstractRunnableC2110JArr2[0] : null;
            }
            if (abstractRunnableC2110J != null) {
                long nanoTime2 = abstractRunnableC2110J.f7009b - System.nanoTime();
                if (nanoTime2 < 0) {
                    return 0L;
                }
                return nanoTime2;
            }
        }
        return Long.MAX_VALUE;
    }

    @Override // p167t2.AbstractC2113M
    /* renamed from: v */
    public void mo4419v() {
        AbstractRunnableC2110J m4892b;
        AbstractC2155o0.f7072a.set(null);
        f7014j.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7012h;
            Object obj = atomicReferenceFieldUpdater.get(this);
            C0958p c0958p = AbstractC2168v.f7094c;
            if (obj != null) {
                if (!(obj instanceof C2364n)) {
                    if (obj != c0958p) {
                        C2364n c2364n = new C2364n(8, true);
                        c2364n.m4923a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c2364n)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((C2364n) obj).m4924b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, c0958p)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        while (mo4418s() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            C2111K c2111k = (C2111K) f7013i.get(this);
            if (c2111k == null) {
                return;
            }
            synchronized (c2111k) {
                m4892b = C2349A.f7772b.get(c2111k) > 0 ? c2111k.m4892b(0) : null;
            }
            if (m4892b == null) {
                return;
            } else {
                mo4430u(nanoTime, m4892b);
            }
        }
    }

    /* renamed from: w */
    public void mo4420w(Runnable runnable) {
        if (!m4421x(runnable)) {
            RunnableC2170w.f7102k.mo4420w(runnable);
            return;
        }
        Thread mo4426p = mo4426p();
        if (Thread.currentThread() != mo4426p) {
            LockSupport.unpark(mo4426p);
        }
    }

    /* renamed from: x */
    public final boolean m4421x(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7012h;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f7014j.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                return true;
            }
            if (!(obj instanceof C2364n)) {
                if (obj == AbstractC2168v.f7094c) {
                    return false;
                }
                C2364n c2364n = new C2364n(8, true);
                c2364n.m4923a((Runnable) obj);
                c2364n.m4923a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c2364n)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return true;
            }
            C2364n c2364n2 = (C2364n) obj;
            int m4923a = c2364n2.m4923a(runnable);
            if (m4923a == 0) {
                return true;
            }
            if (m4923a == 1) {
                C2364n m4925c = c2364n2.m4925c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, m4925c) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (m4923a == 2) {
                return false;
            }
        }
    }

    /* renamed from: y */
    public final boolean m4422y() {
        C0927g c0927g = this.f7018f;
        if (!(c0927g != null ? c0927g.isEmpty() : true)) {
            return false;
        }
        C2111K c2111k = (C2111K) f7013i.get(this);
        if (c2111k != null && C2349A.f7772b.get(c2111k) != 0) {
            return false;
        }
        Object obj = f7012h.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof C2364n) {
            long j = C2364n.f7808f.get((C2364n) obj);
            if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == AbstractC2168v.f7094c) {
            return true;
        }
        return false;
    }

    /* renamed from: z */
    public final void m4423z(long j, AbstractRunnableC2110J abstractRunnableC2110J) {
        int m4414b;
        Thread mo4426p;
        boolean z2 = f7014j.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7013i;
        if (z2) {
            m4414b = 1;
        } else {
            C2111K c2111k = (C2111K) atomicReferenceFieldUpdater.get(this);
            if (c2111k == null) {
                C2111K c2111k2 = new C2111K();
                c2111k2.f7011c = j;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, c2111k2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                AbstractC1547i.m3502b(obj);
                c2111k = (C2111K) obj;
            }
            m4414b = abstractRunnableC2110J.m4414b(j, c2111k, this);
        }
        if (m4414b != 0) {
            if (m4414b == 1) {
                mo4430u(j, abstractRunnableC2110J);
                return;
            } else {
                if (m4414b != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        C2111K c2111k3 = (C2111K) atomicReferenceFieldUpdater.get(this);
        if (c2111k3 != null) {
            synchronized (c2111k3) {
                AbstractRunnableC2110J[] abstractRunnableC2110JArr = c2111k3.f7773a;
                r4 = abstractRunnableC2110JArr != null ? abstractRunnableC2110JArr[0] : null;
            }
        }
        if (r4 != abstractRunnableC2110J || Thread.currentThread() == (mo4426p = mo4426p())) {
            return;
        }
        LockSupport.unpark(mo4426p);
    }
}
