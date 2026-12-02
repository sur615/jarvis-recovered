package p167t2;

import p070S2.AbstractC0730a;
import p099b2.InterfaceC1173g;
import p099b2.InterfaceC1174h;
import p099b2.InterfaceC1175i;
import p133k2.InterfaceC1532p;

/* renamed from: t2.u0 */
/* loaded from: classes.dex */
public final class C2167u0 implements InterfaceC1173g, InterfaceC1174h {

    /* renamed from: b */
    public static final C2167u0 f7091b = new C2167u0();

    @Override // p099b2.InterfaceC1175i
    public final Object fold(Object obj, InterfaceC1532p interfaceC1532p) {
        return interfaceC1532p.invoke(obj, this);
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1173g get(InterfaceC1174h interfaceC1174h) {
        return AbstractC0730a.m1594v(this, interfaceC1174h);
    }

    @Override // p099b2.InterfaceC1173g
    public final InterfaceC1174h getKey() {
        return this;
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1175i minusKey(InterfaceC1174h interfaceC1174h) {
        return AbstractC0730a.m1561H(this, interfaceC1174h);
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1175i plus(InterfaceC1175i interfaceC1175i) {
        return AbstractC0730a.m1566M(this, interfaceC1175i);
    }
}
