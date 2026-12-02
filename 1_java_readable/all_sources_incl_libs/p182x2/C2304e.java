package p182x2;

import p003A2.C0021e;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p089Z.AbstractC0949g;
import p099b2.C1171e;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.EnumC2166u;
import p167t2.InterfaceC2164t;
import p175v2.AbstractC2221j;
import p175v2.C2216e;
import p175v2.C2231t;
import p175v2.EnumC2212a;
import p178w2.AbstractC2265r;
import p178w2.InterfaceC2252e;

/* renamed from: x2.e */
/* loaded from: classes.dex */
public final class C2304e extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f7693b;

    /* renamed from: c */
    public /* synthetic */ Object f7694c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC2252e f7695d;

    /* renamed from: e */
    public final /* synthetic */ AbstractC0949g f7696e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2304e(InterfaceC2252e interfaceC2252e, AbstractC0949g abstractC0949g, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f7695d = interfaceC2252e;
        this.f7696e = abstractC0949g;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C2304e c2304e = new C2304e(this.f7695d, this.f7696e, interfaceC1170d);
        c2304e.f7694c = obj;
        return c2304e;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C2304e) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f7693b;
        C0914j c0914j = C0914j.f3069a;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            InterfaceC2164t interfaceC2164t = (InterfaceC2164t) this.f7694c;
            AbstractC0949g abstractC0949g = this.f7696e;
            int i3 = abstractC0949g.f3137c;
            if (i3 == -3) {
                i3 = -2;
            }
            EnumC2166u enumC2166u = EnumC2166u.f7088d;
            InterfaceC1532p c2305f = new C2305f(abstractC0949g, null);
            C2216e m4636a = AbstractC2221j.m4636a(i3, 4, (EnumC2212a) abstractC0949g.f3139e);
            InterfaceC1175i m4506i = AbstractC2168v.m4506i(interfaceC2164t.mo2239g(), (InterfaceC1175i) abstractC0949g.f3138d, true);
            C0021e c0021e = AbstractC2103C.f7000a;
            if (m4506i != c0021e && m4506i.get(C1171e.f4006b) == null) {
                m4506i = m4506i.plus(c0021e);
            }
            C2231t c2231t = new C2231t(m4506i, m4636a);
            c2231t.m4437T(enumC2166u, c2231t, c2305f);
            this.f7693b = 1;
            Object m4746d = AbstractC2265r.m4746d(this.f7695d, c2231t, true, this);
            if (m4746d != enumC1187a) {
                m4746d = c0914j;
            }
            if (m4746d == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        return c0914j;
    }
}
