package p006B1;

import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1528l;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;

/* renamed from: B1.q */
/* loaded from: classes.dex */
public final class C0060q extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f260b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC1528l f261c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0060q(InterfaceC1528l interfaceC1528l, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f261c = interfaceC1528l;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0060q(this.f261c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0060q) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f260b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            this.f260b = 1;
            obj = this.f261c.invoke(this);
            if (obj == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        return obj;
    }
}
