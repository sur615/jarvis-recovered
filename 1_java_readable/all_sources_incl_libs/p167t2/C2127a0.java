package p167t2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: t2.a0 */
/* loaded from: classes.dex */
public class C2127a0 extends C2139g0 {

    /* renamed from: d */
    public final boolean f7028d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2127a0(InterfaceC2123X interfaceC2123X) {
        super(true);
        boolean z2 = true;
        m4470E(interfaceC2123X);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C2139g0.f7054c;
        InterfaceC2144j interfaceC2144j = (InterfaceC2144j) atomicReferenceFieldUpdater.get(this);
        C2146k c2146k = interfaceC2144j instanceof C2146k ? (C2146k) interfaceC2144j : null;
        if (c2146k != null) {
            C2139g0 m4441k = c2146k.m4441k();
            while (!m4441k.mo4439y()) {
                InterfaceC2144j interfaceC2144j2 = (InterfaceC2144j) atomicReferenceFieldUpdater.get(m4441k);
                C2146k c2146k2 = interfaceC2144j2 instanceof C2146k ? (C2146k) interfaceC2144j2 : null;
                if (c2146k2 != null) {
                    m4441k = c2146k2.m4441k();
                }
            }
            this.f7028d = z2;
        }
        z2 = false;
        this.f7028d = z2;
    }

    @Override // p167t2.C2139g0
    /* renamed from: y */
    public final boolean mo4439y() {
        return this.f7028d;
    }

    @Override // p167t2.C2139g0
    /* renamed from: z */
    public final boolean mo4440z() {
        return true;
    }
}
