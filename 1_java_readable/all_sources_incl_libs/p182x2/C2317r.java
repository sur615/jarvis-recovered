package p182x2;

import p099b2.InterfaceC1173g;
import p099b2.InterfaceC1174h;
import p099b2.InterfaceC1175i;
import p133k2.InterfaceC1532p;

/* renamed from: x2.r */
/* loaded from: classes.dex */
public final class C2317r implements InterfaceC1175i {

    /* renamed from: b */
    public final Throwable f7741b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC1175i f7742c;

    public C2317r(InterfaceC1175i interfaceC1175i, Throwable th) {
        this.f7741b = th;
        this.f7742c = interfaceC1175i;
    }

    @Override // p099b2.InterfaceC1175i
    public final Object fold(Object obj, InterfaceC1532p interfaceC1532p) {
        return this.f7742c.fold(obj, interfaceC1532p);
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1173g get(InterfaceC1174h interfaceC1174h) {
        return this.f7742c.get(interfaceC1174h);
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1175i minusKey(InterfaceC1174h interfaceC1174h) {
        return this.f7742c.minusKey(interfaceC1174h);
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1175i plus(InterfaceC1175i interfaceC1175i) {
        return this.f7742c.plus(interfaceC1175i);
    }
}
