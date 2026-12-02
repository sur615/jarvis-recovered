package androidx.lifecycle;

import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: androidx.lifecycle.p */
/* loaded from: classes.dex */
public final class C1049p extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public /* synthetic */ Object f3664b;

    /* renamed from: c */
    public final /* synthetic */ C1050q f3665c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1049p(C1050q c1050q, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f3665c = c1050q;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C1049p c1049p = new C1049p(this.f3665c, interfaceC1170d);
        c1049p.f3664b = obj;
        return c1049p;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        C1049p c1049p = (C1049p) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2);
        C0914j c0914j = C0914j.f3069a;
        c1049p.invokeSuspend(c0914j);
        return c0914j;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        InterfaceC2164t interfaceC2164t = (InterfaceC2164t) this.f3664b;
        C1050q c1050q = this.f3665c;
        C1057x c1057x = c1050q.f3666b;
        if (c1057x.f3674d.compareTo(EnumC1048o.f3659c) >= 0) {
            c1057x.m2241a(c1050q);
        } else {
            AbstractC2168v.m4501d(interfaceC2164t.mo2239g(), null);
        }
        return C0914j.f3069a;
    }
}
