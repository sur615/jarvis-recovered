package p061Q1;

import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p178w2.InterfaceC2252e;

/* renamed from: Q1.K */
/* loaded from: classes.dex */
public final class C0640K implements InterfaceC2252e {

    /* renamed from: b */
    public final /* synthetic */ int f2177b;

    /* renamed from: c */
    public final /* synthetic */ C0650V f2178c;

    public /* synthetic */ C0640K(C0650V c0650v, int i) {
        this.f2177b = i;
        this.f2178c = c0650v;
    }

    @Override // p178w2.InterfaceC2252e
    /* renamed from: a */
    public final Object mo698a(Object obj, InterfaceC1170d interfaceC1170d) {
        switch (this.f2177b) {
            case 0:
                Object mo698a = this.f2178c.f2212o.mo698a((String) obj, interfaceC1170d);
                if (mo698a != EnumC1187a.f4024b) {
                    break;
                }
                break;
            case 1:
                Object mo698a2 = this.f2178c.f2212o.mo698a("Wake word detected", interfaceC1170d);
                if (mo698a2 != EnumC1187a.f4024b) {
                    break;
                }
                break;
            default:
                this.f2178c.f2208k.m4751g((String) obj);
                break;
        }
        return C0914j.f3069a;
    }
}
