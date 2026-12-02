package androidx.lifecycle;

import p003A2.C0021e;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;
import p171u2.C2204d;
import p186y2.AbstractC2365o;

/* renamed from: androidx.lifecycle.P */
/* loaded from: classes.dex */
public final class C1015P extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f3604b;

    /* renamed from: c */
    public /* synthetic */ Object f3605c;

    /* renamed from: d */
    public final /* synthetic */ C1057x f3606d;

    /* renamed from: e */
    public final /* synthetic */ AbstractC1384h f3607e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1015P(C1057x c1057x, InterfaceC1532p interfaceC1532p, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f3606d = c1057x;
        this.f3607e = (AbstractC1384h) interfaceC1532p;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [d2.h, k2.p] */
    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        C1015P c1015p = new C1015P(this.f3606d, this.f3607e, interfaceC1170d);
        c1015p.f3605c = obj;
        return c1015p;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C1015P) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [d2.h, k2.p] */
    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.f3604b;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            InterfaceC2164t interfaceC2164t = (InterfaceC2164t) this.f3605c;
            C0021e c0021e = AbstractC2103C.f7000a;
            C2204d c2204d = AbstractC2365o.f7814a.f7249g;
            C1014O c1014o = new C1014O(this.f3606d, interfaceC2164t, this.f3607e, null);
            this.f3604b = 1;
            if (AbstractC2168v.m4522y(c2204d, c1014o, this) == enumC1187a) {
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
