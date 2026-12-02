package p164t;

import p040K2.AbstractC0415l;

/* renamed from: t.f */
/* loaded from: classes.dex */
public final class C2064f extends AbstractC0415l {
    @Override // p040K2.AbstractC0415l
    /* renamed from: d */
    public final boolean mo1000d(AbstractFutureC2066h abstractFutureC2066h, C2062d c2062d) {
        C2062d c2062d2 = C2062d.f6880b;
        synchronized (abstractFutureC2066h) {
            try {
                if (abstractFutureC2066h.f6895b != c2062d) {
                    return false;
                }
                abstractFutureC2066h.f6895b = c2062d2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: e */
    public final boolean mo1001e(AbstractFutureC2066h abstractFutureC2066h, Object obj, Object obj2) {
        synchronized (abstractFutureC2066h) {
            try {
                if (abstractFutureC2066h.f6894a != obj) {
                    return false;
                }
                abstractFutureC2066h.f6894a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: f */
    public final boolean mo1003f(AbstractFutureC2066h abstractFutureC2066h, C2065g c2065g, C2065g c2065g2) {
        synchronized (abstractFutureC2066h) {
            try {
                if (abstractFutureC2066h.f6896c != c2065g) {
                    return false;
                }
                abstractFutureC2066h.f6896c = c2065g2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: v0 */
    public final void mo1006v0(C2065g c2065g, C2065g c2065g2) {
        c2065g.f6889b = c2065g2;
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: w0 */
    public final void mo1007w0(C2065g c2065g, Thread thread) {
        c2065g.f6888a = thread;
    }
}
