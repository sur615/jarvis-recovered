package p061Q1;

import p070S2.AbstractC0730a;
import p082W1.C0852d;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;
import p178w2.C2259l;
import p178w2.InterfaceC2251d;
import p182x2.AbstractC2302c;

/* renamed from: Q1.k */
/* loaded from: classes.dex */
public final class C0663k extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2245b;

    /* renamed from: c */
    public final /* synthetic */ C0674v f2246c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0663k(C0674v c0674v, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2246c = c0674v;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0663k(this.f2246c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0663k) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2245b;
        C0914j c0914j = C0914j.f3069a;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C0852d m1631p = C0852d.f2749s.m1631p();
            C0662j c0662j = new C0662j(3, null);
            C0660h c0660h = new C0660h(this.f2246c, 1);
            this.f2245b = 1;
            Object m4843a = AbstractC2302c.m4843a(c0660h, new InterfaceC2251d[]{m1631p.f2758h, m1631p.f2760j}, new C2259l(c0662j, (InterfaceC1170d) null), this);
            if (m4843a != enumC1187a) {
                m4843a = c0914j;
            }
            if (m4843a == enumC1187a) {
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
