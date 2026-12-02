package p167t2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC1547i;
import p089Z.C0958p;
import p099b2.InterfaceC1170d;
import p186y2.AbstractC2351a;
import p186y2.C2358h;

/* renamed from: t2.i */
/* loaded from: classes.dex */
public final class C2142i extends AbstractC2125Z {

    /* renamed from: f */
    public final C2138g f7057f;

    public C2142i(C2138g c2138g) {
        this.f7057f = c2138g;
    }

    @Override // p167t2.InterfaceC2121V
    /* renamed from: d */
    public final void mo4411d(Throwable th) {
        C2139g0 m4441k = m4441k();
        C2138g c2138g = this.f7057f;
        c2138g.getClass();
        CancellationException m4488w = m4441k.m4488w();
        if (c2138g.m4461v()) {
            InterfaceC1170d interfaceC1170d = c2138g.f7051e;
            AbstractC1547i.m3503c("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>", interfaceC1170d);
            C2358h c2358h = (C2358h) interfaceC1170d;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C2358h.f7791i;
                Object obj = atomicReferenceFieldUpdater.get(c2358h);
                C0958p c0958p = AbstractC2351a.f7781d;
                if (!AbstractC1547i.m3501a(obj, c0958p)) {
                    if (!(obj instanceof Throwable)) {
                        while (!atomicReferenceFieldUpdater.compareAndSet(c2358h, obj, null)) {
                            if (atomicReferenceFieldUpdater.get(c2358h) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    return;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(c2358h, c0958p, m4488w)) {
                    if (atomicReferenceFieldUpdater.get(c2358h) != c0958p) {
                        break;
                    }
                }
                return;
            }
        }
        c2138g.mo206k(m4488w);
        if (c2138g.m4461v()) {
            return;
        }
        c2138g.m4454o();
    }
}
