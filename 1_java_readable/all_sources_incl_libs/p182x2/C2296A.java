package p182x2;

import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p175v2.C2231t;
import p175v2.InterfaceC2232u;
import p178w2.InterfaceC2252e;

/* renamed from: x2.A */
/* loaded from: classes.dex */
public final class C2296A implements InterfaceC2252e {

    /* renamed from: b */
    public final InterfaceC2232u f7677b;

    public C2296A(InterfaceC2232u interfaceC2232u) {
        this.f7677b = interfaceC2232u;
    }

    @Override // p178w2.InterfaceC2252e
    /* renamed from: a */
    public final Object mo698a(Object obj, InterfaceC1170d interfaceC1170d) {
        Object mo4615c = ((C2231t) this.f7677b).f7327e.mo4615c(interfaceC1170d, obj);
        return mo4615c == EnumC1187a.f4024b ? mo4615c : C0914j.f3069a;
    }
}
