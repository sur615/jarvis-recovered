package p182x2;

import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p103c2.EnumC1187a;
import p178w2.InterfaceC2252e;
import p186y2.AbstractC2351a;

/* renamed from: x2.D */
/* loaded from: classes.dex */
public final class C2299D implements InterfaceC2252e {

    /* renamed from: b */
    public final InterfaceC1175i f7683b;

    /* renamed from: c */
    public final Object f7684c;

    /* renamed from: d */
    public final C2298C f7685d;

    public C2299D(InterfaceC2252e interfaceC2252e, InterfaceC1175i interfaceC1175i) {
        this.f7683b = interfaceC1175i;
        this.f7684c = AbstractC2351a.m4906l(interfaceC1175i);
        this.f7685d = new C2298C(interfaceC2252e, null);
    }

    @Override // p178w2.InterfaceC2252e
    /* renamed from: a */
    public final Object mo698a(Object obj, InterfaceC1170d interfaceC1170d) {
        Object m4844b = AbstractC2302c.m4844b(this.f7683b, obj, this.f7684c, this.f7685d, interfaceC1170d);
        return m4844b == EnumC1187a.f4024b ? m4844b : C0914j.f3069a;
    }
}
