package p006B1;

import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1528l;

/* renamed from: B1.l */
/* loaded from: classes.dex */
public final class C0055l extends AbstractC1384h implements InterfaceC1528l {

    /* renamed from: b */
    public int f217b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC1528l f218c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0055l(InterfaceC1528l interfaceC1528l, InterfaceC1170d interfaceC1170d) {
        super(1, interfaceC1170d);
        this.f218c = interfaceC1528l;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(InterfaceC1170d interfaceC1170d) {
        return new C0055l(this.f218c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(Object obj) {
        return ((C0055l) create((InterfaceC1170d) obj)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        boolean z2;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f217b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C0057n c0057n = C0057n.f227a;
            this.f217b = 1;
            obj = c0057n.m178a(this);
            if (obj == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0730a.m1569P(obj);
                z2 = ((Boolean) obj).booleanValue();
                return Boolean.valueOf(z2);
            }
            AbstractC0730a.m1569P(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            z2 = false;
            return Boolean.valueOf(z2);
        }
        this.f217b = 2;
        obj = this.f218c.invoke(this);
        if (obj == enumC1187a) {
            return enumC1187a;
        }
        z2 = ((Boolean) obj).booleanValue();
        return Boolean.valueOf(z2);
    }
}
