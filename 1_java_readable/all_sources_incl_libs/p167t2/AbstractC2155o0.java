package p167t2;

/* renamed from: t2.o0 */
/* loaded from: classes.dex */
public abstract class AbstractC2155o0 {

    /* renamed from: a */
    public static final ThreadLocal f7072a = new ThreadLocal();

    /* renamed from: a */
    public static AbstractC2113M m4493a() {
        ThreadLocal threadLocal = f7072a;
        AbstractC2113M abstractC2113M = (AbstractC2113M) threadLocal.get();
        if (abstractC2113M != null) {
            return abstractC2113M;
        }
        C2132d c2132d = new C2132d(Thread.currentThread());
        threadLocal.set(c2132d);
        return c2132d;
    }
}
