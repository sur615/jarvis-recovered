package p003A2;

import java.util.concurrent.Executor;
import p010C1.AbstractC0087a;
import p099b2.C1176j;
import p099b2.InterfaceC1175i;
import p167t2.AbstractC2114N;
import p167t2.AbstractC2160r;
import p186y2.AbstractC2351a;
import p186y2.AbstractC2373w;
import p186y2.C2359i;

/* renamed from: A2.d */
/* loaded from: classes.dex */
public final class ExecutorC0020d extends AbstractC2114N implements Executor {

    /* renamed from: d */
    public static final ExecutorC0020d f71d = new ExecutorC0020d();

    /* renamed from: e */
    public static final AbstractC2160r f72e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [y2.i] */
    static {
        C0029m c0029m = C0029m.f88d;
        int i = AbstractC2373w.f7823a;
        if (64 >= i) {
            i = 64;
        }
        int m4905k = AbstractC2351a.m4905k("kotlinx.coroutines.io.parallelism", i, 0, 0, 12);
        c0029m.getClass();
        if (m4905k < 1) {
            throw new IllegalArgumentException(AbstractC0087a.m237j(m4905k, "Expected positive parallelism level, but got ").toString());
        }
        if (m4905k < AbstractC0028l.f83d) {
            if (m4905k < 1) {
                throw new IllegalArgumentException(AbstractC0087a.m237j(m4905k, "Expected positive parallelism level, but got ").toString());
            }
            c0029m = new C2359i(c0029m, m4905k);
        }
        f72e = c0029m;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        mo81k(C1176j.f4007b, runnable);
    }

    @Override // p167t2.AbstractC2160r
    /* renamed from: k */
    public final void mo81k(InterfaceC1175i interfaceC1175i, Runnable runnable) {
        f72e.mo81k(interfaceC1175i, runnable);
    }

    @Override // p167t2.AbstractC2160r
    /* renamed from: l */
    public final void mo82l(InterfaceC1175i interfaceC1175i, Runnable runnable) {
        f72e.mo82l(interfaceC1175i, runnable);
    }

    @Override // p167t2.AbstractC2160r
    public final String toString() {
        return "Dispatchers.IO";
    }
}
