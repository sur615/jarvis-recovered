package p167t2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p089Z.C0958p;
import p186y2.C2349A;

/* renamed from: t2.J */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC2110J implements Runnable, Comparable, InterfaceC2105E {
    private volatile Object _heap;

    /* renamed from: b */
    public long f7009b;

    /* renamed from: c */
    public int f7010c = -1;

    public AbstractRunnableC2110J(long j) {
        this.f7009b = j;
    }

    @Override // p167t2.InterfaceC2105E
    /* renamed from: a */
    public final void mo4410a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                C0958p c0958p = AbstractC2168v.f7093b;
                if (obj == c0958p) {
                    return;
                }
                C2111K c2111k = obj instanceof C2111K ? (C2111K) obj : null;
                if (c2111k != null) {
                    synchronized (c2111k) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof C2349A ? (C2349A) obj2 : null) != null) {
                            c2111k.m4892b(this.f7010c);
                        }
                    }
                }
                this._heap = c0958p;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final int m4414b(long j, C2111K c2111k, AbstractC2112L abstractC2112L) {
        synchronized (this) {
            if (this._heap == AbstractC2168v.f7093b) {
                return 2;
            }
            synchronized (c2111k) {
                try {
                    AbstractRunnableC2110J[] abstractRunnableC2110JArr = c2111k.f7773a;
                    AbstractRunnableC2110J abstractRunnableC2110J = abstractRunnableC2110JArr != null ? abstractRunnableC2110JArr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC2112L.f7012h;
                    abstractC2112L.getClass();
                    if (AbstractC2112L.f7014j.get(abstractC2112L) != 0) {
                        return 1;
                    }
                    if (abstractRunnableC2110J == null) {
                        c2111k.f7011c = j;
                    } else {
                        long j3 = abstractRunnableC2110J.f7009b;
                        if (j3 - j < 0) {
                            j = j3;
                        }
                        if (j - c2111k.f7011c > 0) {
                            c2111k.f7011c = j;
                        }
                    }
                    long j4 = this.f7009b;
                    long j5 = c2111k.f7011c;
                    if (j4 - j5 < 0) {
                        this.f7009b = j5;
                    }
                    c2111k.m4891a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.f7009b - ((AbstractRunnableC2110J) obj).f7009b;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    /* renamed from: d */
    public final void m4415d(C2111K c2111k) {
        if (this._heap == AbstractC2168v.f7093b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = c2111k;
    }

    public String toString() {
        return "Delayed[nanos=" + this.f7009b + ']';
    }
}
