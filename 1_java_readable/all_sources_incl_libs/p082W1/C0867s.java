package p082W1;

import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1517a;
import p133k2.InterfaceC1528l;

/* renamed from: W1.s */
/* loaded from: classes.dex */
public final class C0867s extends AbstractC1384h implements InterfaceC1528l {

    /* renamed from: b */
    public final /* synthetic */ InterfaceC1517a f2867b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0867s(InterfaceC1517a interfaceC1517a, InterfaceC1170d interfaceC1170d) {
        super(1, interfaceC1170d);
        this.f2867b = interfaceC1517a;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(InterfaceC1170d interfaceC1170d) {
        return new C0867s(this.f2867b, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(Object obj) {
        return ((C0867s) create((InterfaceC1170d) obj)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        return this.f2867b.invoke();
    }
}
