package p164t;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p040K2.AbstractC0415l;

/* renamed from: t.e */
/* loaded from: classes.dex */
public final class C2063e extends AbstractC0415l {

    /* renamed from: c */
    public final AtomicReferenceFieldUpdater f6882c;

    /* renamed from: d */
    public final AtomicReferenceFieldUpdater f6883d;

    /* renamed from: e */
    public final AtomicReferenceFieldUpdater f6884e;

    /* renamed from: f */
    public final AtomicReferenceFieldUpdater f6885f;

    /* renamed from: g */
    public final AtomicReferenceFieldUpdater f6886g;

    public C2063e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f6882c = atomicReferenceFieldUpdater;
        this.f6883d = atomicReferenceFieldUpdater2;
        this.f6884e = atomicReferenceFieldUpdater3;
        this.f6885f = atomicReferenceFieldUpdater4;
        this.f6886g = atomicReferenceFieldUpdater5;
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: d */
    public final boolean mo1000d(AbstractFutureC2066h abstractFutureC2066h, C2062d c2062d) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C2062d c2062d2 = C2062d.f6880b;
        do {
            atomicReferenceFieldUpdater = this.f6885f;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractFutureC2066h, c2062d, c2062d2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractFutureC2066h) == c2062d);
        return false;
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: e */
    public final boolean mo1001e(AbstractFutureC2066h abstractFutureC2066h, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f6886g;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractFutureC2066h, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractFutureC2066h) == obj);
        return false;
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: f */
    public final boolean mo1003f(AbstractFutureC2066h abstractFutureC2066h, C2065g c2065g, C2065g c2065g2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f6884e;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractFutureC2066h, c2065g, c2065g2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractFutureC2066h) == c2065g);
        return false;
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: v0 */
    public final void mo1006v0(C2065g c2065g, C2065g c2065g2) {
        this.f6883d.lazySet(c2065g, c2065g2);
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: w0 */
    public final void mo1007w0(C2065g c2065g, Thread thread) {
        this.f6882c.lazySet(c2065g, thread);
    }
}
