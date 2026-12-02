package p099b2;

import p070S2.AbstractC0730a;
import p133k2.InterfaceC1532p;

/* renamed from: b2.a */
/* loaded from: classes.dex */
public abstract class AbstractC1167a implements InterfaceC1173g {

    /* renamed from: b */
    public final InterfaceC1174h f4000b;

    public AbstractC1167a(InterfaceC1174h interfaceC1174h) {
        this.f4000b = interfaceC1174h;
    }

    @Override // p099b2.InterfaceC1175i
    public final Object fold(Object obj, InterfaceC1532p interfaceC1532p) {
        return interfaceC1532p.invoke(obj, this);
    }

    @Override // p099b2.InterfaceC1175i
    public InterfaceC1173g get(InterfaceC1174h interfaceC1174h) {
        return AbstractC0730a.m1594v(this, interfaceC1174h);
    }

    @Override // p099b2.InterfaceC1173g
    public final InterfaceC1174h getKey() {
        return this.f4000b;
    }

    @Override // p099b2.InterfaceC1175i
    public InterfaceC1175i minusKey(InterfaceC1174h interfaceC1174h) {
        return AbstractC0730a.m1561H(this, interfaceC1174h);
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1175i plus(InterfaceC1175i interfaceC1175i) {
        return AbstractC0730a.m1566M(this, interfaceC1175i);
    }
}
