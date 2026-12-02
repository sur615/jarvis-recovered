package p082W1;

import p002A1.C0012i;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;

/* renamed from: W1.x */
/* loaded from: classes.dex */
public final class C0872x extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public /* synthetic */ Object f2907b;

    /* renamed from: c */
    public final /* synthetic */ long f2908c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0872x(long j, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2908c = j;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C0872x c0872x = new C0872x(this.f2908c, interfaceC1170d);
        c0872x.f2907b = obj;
        return c0872x;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0872x) create((C0012i) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        return Boolean.valueOf(((C0012i) this.f2907b).f31a > this.f2908c);
    }
}
