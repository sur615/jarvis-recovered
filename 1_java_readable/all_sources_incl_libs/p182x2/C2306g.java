package p182x2;

import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p178w2.InterfaceC2252e;

/* renamed from: x2.g */
/* loaded from: classes.dex */
public final class C2306g extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f7700b;

    /* renamed from: c */
    public /* synthetic */ Object f7701c;

    /* renamed from: d */
    public final /* synthetic */ C2311l f7702d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2306g(C2311l c2311l, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f7702d = c2311l;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C2306g c2306g = new C2306g(this.f7702d, interfaceC1170d);
        c2306g.f7701c = obj;
        return c2306g;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C2306g) create((InterfaceC2252e) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f7700b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            InterfaceC2252e interfaceC2252e = (InterfaceC2252e) this.f7701c;
            this.f7700b = 1;
            if (this.f7702d.m4845s(interfaceC2252e, this) == enumC1187a) {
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
