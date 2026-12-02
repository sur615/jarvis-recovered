package p186y2;

import p040K2.AbstractC0407d;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p108d2.InterfaceC1380d;
import p167t2.AbstractC2126a;
import p167t2.AbstractC2168v;

/* renamed from: y2.t */
/* loaded from: classes.dex */
public class C2370t extends AbstractC2126a implements InterfaceC1380d {

    /* renamed from: e */
    public final InterfaceC1170d f7819e;

    public C2370t(InterfaceC1170d interfaceC1170d, InterfaceC1175i interfaceC1175i) {
        super(interfaceC1175i, true);
        this.f7819e = interfaceC1170d;
    }

    @Override // p167t2.C2139g0
    /* renamed from: G */
    public final boolean mo4472G() {
        return true;
    }

    @Override // p108d2.InterfaceC1380d
    public final InterfaceC1380d getCallerFrame() {
        InterfaceC1170d interfaceC1170d = this.f7819e;
        if (interfaceC1170d instanceof InterfaceC1380d) {
            return (InterfaceC1380d) interfaceC1170d;
        }
        return null;
    }

    @Override // p167t2.C2139g0
    /* renamed from: m */
    public void mo4402m(Object obj) {
        AbstractC2351a.m4902h(AbstractC0407d.m864S(this.f7819e), AbstractC2168v.m4515r(obj), null);
    }

    @Override // p167t2.C2139g0
    /* renamed from: n */
    public void mo4403n(Object obj) {
        this.f7819e.resumeWith(AbstractC2168v.m4515r(obj));
    }
}
