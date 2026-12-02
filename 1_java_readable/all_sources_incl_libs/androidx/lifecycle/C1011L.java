package androidx.lifecycle;

import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;

/* renamed from: androidx.lifecycle.L */
/* loaded from: classes.dex */
public final class C1011L extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f3583b;

    /* renamed from: c */
    public /* synthetic */ Object f3584c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC1532p f3585d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1011L(InterfaceC1532p interfaceC1532p, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f3585d = interfaceC1532p;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C1011L c1011l = new C1011L(this.f3585d, interfaceC1170d);
        c1011l.f3584c = obj;
        return c1011l;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C1011L) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f3583b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            InterfaceC2164t interfaceC2164t = (InterfaceC2164t) this.f3584c;
            this.f3583b = 1;
            if (this.f3585d.invoke(interfaceC2164t, this) == enumC1187a) {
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
