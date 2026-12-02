package p182x2;

import kotlin.jvm.internal.AbstractC1547i;
import p085X1.C0914j;
import p089Z.AbstractC0949g;
import p099b2.C1171e;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;
import p167t2.AbstractC2168v;
import p167t2.C2154o;
import p175v2.EnumC2212a;
import p175v2.InterfaceC2232u;
import p178w2.C2254g;
import p178w2.InterfaceC2251d;
import p178w2.InterfaceC2252e;
import p186y2.AbstractC2351a;

/* renamed from: x2.l */
/* loaded from: classes.dex */
public final class C2311l extends AbstractC0949g {

    /* renamed from: f */
    public final InterfaceC2251d f7720f;

    /* renamed from: g */
    public final C2254g f7721g;

    public C2311l(C2254g c2254g, InterfaceC2251d interfaceC2251d, InterfaceC1175i interfaceC1175i, int i, EnumC2212a enumC2212a) {
        super(interfaceC1175i, i, enumC2212a);
        this.f7720f = interfaceC2251d;
        this.f7721g = c2254g;
    }

    @Override // p089Z.AbstractC0949g
    /* renamed from: a */
    public final Object mo1946a(InterfaceC2232u interfaceC2232u, InterfaceC1170d interfaceC1170d) {
        Object m4845s = m4845s(new C2296A(interfaceC2232u), (AbstractC1379c) interfaceC1170d);
        return m4845s == EnumC1187a.f4024b ? m4845s : C0914j.f3069a;
    }

    @Override // p089Z.AbstractC0949g, p178w2.InterfaceC2251d
    /* renamed from: h */
    public final Object mo1952h(InterfaceC2252e interfaceC2252e, InterfaceC1170d interfaceC1170d) {
        Object mo1952h;
        C0914j c0914j = C0914j.f3069a;
        if (this.f3137c == -3) {
            InterfaceC1175i context = interfaceC1170d.getContext();
            Boolean bool = Boolean.FALSE;
            C2154o c2154o = C2154o.f7070d;
            InterfaceC1175i interfaceC1175i = (InterfaceC1175i) this.f3138d;
            InterfaceC1175i plus = !((Boolean) interfaceC1175i.fold(bool, c2154o)).booleanValue() ? context.plus(interfaceC1175i) : AbstractC2168v.m4506i(context, interfaceC1175i, false);
            if (AbstractC1547i.m3501a(plus, context)) {
                mo1952h = m4845s(interfaceC2252e, (AbstractC1379c) interfaceC1170d);
                if (mo1952h != EnumC1187a.f4024b) {
                    return c0914j;
                }
            } else {
                C1171e c1171e = C1171e.f4006b;
                if (AbstractC1547i.m3501a(plus.get(c1171e), context.get(c1171e))) {
                    InterfaceC1175i context2 = interfaceC1170d.getContext();
                    if (!(interfaceC2252e instanceof C2296A ? true : interfaceC2252e instanceof C2320u)) {
                        interfaceC2252e = new C2299D(interfaceC2252e, context2);
                    }
                    mo1952h = AbstractC2302c.m4844b(plus, interfaceC2252e, AbstractC2351a.m4906l(plus), new C2306g(this, null), interfaceC1170d);
                    if (mo1952h != EnumC1187a.f4024b) {
                        return c0914j;
                    }
                }
            }
            return mo1952h;
        }
        mo1952h = super.mo1952h(interfaceC2252e, interfaceC1170d);
        if (mo1952h != EnumC1187a.f4024b) {
            return c0914j;
        }
        return mo1952h;
    }

    /* renamed from: s */
    public final Object m4845s(InterfaceC2252e interfaceC2252e, AbstractC1379c abstractC1379c) {
        Object m4503f = AbstractC2168v.m4503f(new C2310k(this, interfaceC2252e, null), abstractC1379c);
        return m4503f == EnumC1187a.f4024b ? m4503f : C0914j.f3069a;
    }

    @Override // p089Z.AbstractC0949g
    public final String toString() {
        return this.f7720f + " -> " + super.toString();
    }
}
