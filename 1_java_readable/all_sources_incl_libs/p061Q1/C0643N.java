package p061Q1;

import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1533q;

/* renamed from: Q1.N */
/* loaded from: classes.dex */
public final class C0643N extends AbstractC1384h implements InterfaceC1533q {

    /* renamed from: b */
    public /* synthetic */ boolean f2183b;

    /* renamed from: c */
    public /* synthetic */ String f2184c;

    @Override // p133k2.InterfaceC1533q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        C0643N c0643n = new C0643N(3, (InterfaceC1170d) obj3);
        c0643n.f2183b = booleanValue;
        c0643n.f2184c = (String) obj2;
        return c0643n.invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        return this.f2183b ? "STANDBY" : this.f2184c;
    }
}
