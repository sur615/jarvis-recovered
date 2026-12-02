package p182x2;

import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;
import p178w2.C2254g;
import p178w2.InterfaceC2252e;

/* renamed from: x2.h */
/* loaded from: classes.dex */
public final class C2307h extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f7703b;

    /* renamed from: c */
    public final /* synthetic */ C2311l f7704c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC2252e f7705d;

    /* renamed from: e */
    public final /* synthetic */ Object f7706e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2307h(C2311l c2311l, InterfaceC2252e interfaceC2252e, Object obj, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f7704c = c2311l;
        this.f7705d = interfaceC2252e;
        this.f7706e = obj;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C2307h(this.f7704c, this.f7705d, this.f7706e, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C2307h) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f7703b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C2254g c2254g = this.f7704c.f7721g;
            this.f7703b = 1;
            if (c2254g.invoke(this.f7705d, this.f7706e, this) == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        return C0914j.f3069a;
    }
}
