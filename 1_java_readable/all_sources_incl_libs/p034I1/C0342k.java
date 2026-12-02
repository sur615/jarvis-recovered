package p034I1;

import android.util.Log;
import java.util.List;
import p026G1.C0247h;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p088Y1.AbstractC0929i;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p122h1.C1465o;
import p133k2.InterfaceC1532p;
import p135l0.C1606d;
import p167t2.InterfaceC2164t;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;

/* renamed from: I1.k */
/* loaded from: classes.dex */
public final class C0342k extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public final /* synthetic */ C1465o f1184b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0342k(C1465o c1465o, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f1184b = c1465o;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0342k(this.f1184b, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        C0342k c0342k = (C0342k) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2);
        C0914j c0914j = C0914j.f3069a;
        c0342k.invokeSuspend(c0914j);
        return c0914j;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        C1465o c1465o = this.f1184b;
        List m1910B0 = AbstractC0929i.m1910B0((List) ((C2269v) ((InterfaceC2261n) ((C1606d) ((C0247h) c1465o.f5395c).f887d).f5726c)).m4750f(), 30);
        C2269v c2269v = (C2269v) c1465o.f5397e;
        c2269v.m4751g(m1910B0);
        Log.i("MemoryManager", "Preloaded " + ((List) c2269v.m4750f()).size() + " persistent turns into active memory.");
        return C0914j.f3069a;
    }
}
