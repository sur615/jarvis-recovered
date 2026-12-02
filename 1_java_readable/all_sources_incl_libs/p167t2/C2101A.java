package p167t2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p040K2.AbstractC0407d;
import p186y2.AbstractC2351a;
import p186y2.C2370t;

/* renamed from: t2.A */
/* loaded from: classes.dex */
public final class C2101A extends C2370t {

    /* renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6998f = AtomicIntegerFieldUpdater.newUpdater(C2101A.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // p186y2.C2370t, p167t2.C2139g0
    /* renamed from: m */
    public final void mo4402m(Object obj) {
        mo4403n(obj);
    }

    @Override // p186y2.C2370t, p167t2.C2139g0
    /* renamed from: n */
    public final void mo4403n(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f6998f;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                AbstractC2351a.m4902h(AbstractC0407d.m864S(this.f7819e), AbstractC2168v.m4515r(obj), null);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
