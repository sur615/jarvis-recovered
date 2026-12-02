package p061Q1;

import p070S2.AbstractC0730a;
import p085X1.C0908d;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1533q;

/* renamed from: Q1.j */
/* loaded from: classes.dex */
public final class C0662j extends AbstractC1384h implements InterfaceC1533q {

    /* renamed from: b */
    public /* synthetic */ boolean f2243b;

    /* renamed from: c */
    public /* synthetic */ boolean f2244c;

    @Override // p133k2.InterfaceC1533q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean booleanValue2 = ((Boolean) obj2).booleanValue();
        C0662j c0662j = new C0662j(3, (InterfaceC1170d) obj3);
        c0662j.f2243b = booleanValue;
        c0662j.f2244c = booleanValue2;
        return c0662j.invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        return new C0908d(Boolean.valueOf(this.f2243b), Boolean.valueOf(this.f2244c));
    }
}
