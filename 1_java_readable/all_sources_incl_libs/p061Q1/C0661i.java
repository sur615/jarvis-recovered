package p061Q1;

import p006B1.C0057n;
import p070S2.AbstractC0730a;
import p085X1.C0906b;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p135l0.C1606d;
import p167t2.InterfaceC2164t;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;

/* renamed from: Q1.i */
/* loaded from: classes.dex */
public final class C0661i extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2241b;

    /* renamed from: c */
    public final /* synthetic */ C0674v f2242c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0661i(C0674v c0674v, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2242c = c0674v;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0661i(this.f2242c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        ((C0661i) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
        return EnumC1187a.f4024b;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2241b;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
            throw new C0906b();
        }
        AbstractC0730a.m1569P(obj);
        C1606d c1606d = C0057n.f230d;
        C0660h c0660h = new C0660h(this.f2242c, 0);
        this.f2241b = 1;
        ((C2269v) ((InterfaceC2261n) c1606d.f5726c)).mo1952h(c0660h, this);
        return enumC1187a;
    }
}
