package p061Q1;

import p070S2.AbstractC0730a;
import p085X1.C0906b;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;

/* renamed from: Q1.n */
/* loaded from: classes.dex */
public final class C0666n extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2250b;

    /* renamed from: c */
    public final /* synthetic */ C0674v f2251c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0666n(C0674v c0674v, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2251c = c0674v;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0666n(this.f2251c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        ((C0666n) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
        return EnumC1187a.f4024b;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f2250b;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
            throw new C0906b();
        }
        AbstractC0730a.m1569P(obj);
        C0674v c0674v = this.f2251c;
        C0650V m1441T = c0674v.m1441T();
        C0660h c0660h = new C0660h(c0674v, 3);
        this.f2250b = 1;
        ((C2269v) ((InterfaceC2261n) m1441T.f2203f.f5726c)).mo1952h(c0660h, this);
        return enumC1187a;
    }
}
