package p186y2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p003A2.C0029m;
import p012D.RunnableC0142c;
import p099b2.InterfaceC1175i;
import p167t2.AbstractC2160r;
import p167t2.AbstractC2172x;
import p167t2.C2138g;
import p167t2.InterfaceC2105E;
import p167t2.InterfaceC2173y;
import p167t2.RunnableC2159q0;

/* renamed from: y2.i */
/* loaded from: classes.dex */
public final class C2359i extends AbstractC2160r implements InterfaceC2173y {

    /* renamed from: i */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7796i = AtomicIntegerFieldUpdater.newUpdater(C2359i.class, "runningWorkers$volatile");

    /* renamed from: d */
    public final C0029m f7797d;

    /* renamed from: e */
    public final int f7798e;

    /* renamed from: f */
    public final /* synthetic */ InterfaceC2173y f7799f;

    /* renamed from: g */
    public final C2362l f7800g;

    /* renamed from: h */
    public final Object f7801h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public C2359i(C0029m c0029m, int i) {
        this.f7797d = c0029m;
        this.f7798e = i;
        InterfaceC2173y interfaceC2173y = c0029m instanceof InterfaceC2173y ? (InterfaceC2173y) c0029m : null;
        this.f7799f = interfaceC2173y == null ? AbstractC2172x.f7105a : interfaceC2173y;
        this.f7800g = new C2362l();
        this.f7801h = new Object();
    }

    @Override // p167t2.InterfaceC2173y
    /* renamed from: f */
    public final InterfaceC2105E mo4416f(long j, RunnableC2159q0 runnableC2159q0, InterfaceC1175i interfaceC1175i) {
        return this.f7799f.mo4416f(j, runnableC2159q0, interfaceC1175i);
    }

    @Override // p167t2.InterfaceC2173y
    /* renamed from: g */
    public final void mo4417g(long j, C2138g c2138g) {
        this.f7799f.mo4417g(j, c2138g);
    }

    @Override // p167t2.AbstractC2160r
    /* renamed from: k */
    public final void mo81k(InterfaceC1175i interfaceC1175i, Runnable runnable) {
        Runnable m4913n;
        this.f7800g.m4919a(runnable);
        if (f7796i.get(this) >= this.f7798e || !m4914o() || (m4913n = m4913n()) == null) {
            return;
        }
        this.f7797d.mo81k(this, new RunnableC0142c(this, m4913n, 8, false));
    }

    @Override // p167t2.AbstractC2160r
    /* renamed from: l */
    public final void mo82l(InterfaceC1175i interfaceC1175i, Runnable runnable) {
        Runnable m4913n;
        this.f7800g.m4919a(runnable);
        if (f7796i.get(this) >= this.f7798e || !m4914o() || (m4913n = m4913n()) == null) {
            return;
        }
        this.f7797d.mo82l(this, new RunnableC0142c(this, m4913n, 8, false));
    }

    /* renamed from: n */
    public final Runnable m4913n() {
        while (true) {
            Runnable runnable = (Runnable) this.f7800g.m4922d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f7801h) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7796i;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f7800g.m4921c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    /* renamed from: o */
    public final boolean m4914o() {
        synchronized (this.f7801h) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7796i;
            if (atomicIntegerFieldUpdater.get(this) >= this.f7798e) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }
}
