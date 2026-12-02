package p006B1;

import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;

/* renamed from: B1.j */
/* loaded from: classes.dex */
public final class C0053j extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public /* synthetic */ long f208b;

    /* renamed from: c */
    public final /* synthetic */ long f209c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0053j(long j, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f209c = j;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C0053j c0053j = new C0053j(this.f209c, interfaceC1170d);
        c0053j.f208b = ((Number) obj).longValue();
        return c0053j;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0053j) create(Long.valueOf(((Number) obj).longValue()), (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        return Boolean.valueOf(this.f208b != this.f209c);
    }
}
