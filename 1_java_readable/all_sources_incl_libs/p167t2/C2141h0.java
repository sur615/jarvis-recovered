package p167t2;

import p040K2.AbstractC0407d;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p133k2.InterfaceC1532p;
import p186y2.AbstractC2351a;

/* renamed from: t2.h0 */
/* loaded from: classes.dex */
public final class C2141h0 extends C2151m0 {

    /* renamed from: e */
    public final InterfaceC1170d f7056e;

    public C2141h0(InterfaceC1175i interfaceC1175i, InterfaceC1532p interfaceC1532p) {
        super(interfaceC1175i, false);
        this.f7056e = AbstractC0407d.m886p(this, this, interfaceC1532p);
    }

    @Override // p167t2.C2139g0
    /* renamed from: M */
    public final void mo4476M() {
        try {
            AbstractC2351a.m4902h(AbstractC0407d.m864S(this.f7056e), C0914j.f3069a, null);
        } catch (Throwable th) {
            resumeWith(AbstractC0730a.m1591s(th));
            throw th;
        }
    }
}
