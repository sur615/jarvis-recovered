package p182x2;

import p040K2.AbstractC0407d;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p088Y1.C0941u;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p103c2.EnumC1187a;
import p167t2.AbstractC2160r;
import p167t2.AbstractC2168v;
import p167t2.C2171w0;
import p175v2.C2216e;
import p178w2.InterfaceC2252e;
import p186y2.C2358h;

/* renamed from: x2.o */
/* loaded from: classes.dex */
public final class C2314o implements InterfaceC2252e {

    /* renamed from: b */
    public final /* synthetic */ C2216e f7725b;

    /* renamed from: c */
    public final /* synthetic */ int f7726c;

    public C2314o(C2216e c2216e, int i) {
        this.f7725b = c2216e;
        this.f7726c = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0092 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // p178w2.InterfaceC2252e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo698a(Object obj, InterfaceC1170d interfaceC1170d) {
        C2313n c2313n;
        int i;
        C2358h c2358h;
        Object obj2;
        if (interfaceC1170d instanceof C2313n) {
            c2313n = (C2313n) interfaceC1170d;
            int i3 = c2313n.f7724d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2313n.f7724d = i3 - Integer.MIN_VALUE;
                Object obj3 = c2313n.f7722b;
                Object obj4 = EnumC1187a.f4024b;
                i = c2313n.f7724d;
                Object obj5 = C0914j.f3069a;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj3);
                    C0941u c0941u = new C0941u(this.f7726c, obj);
                    c2313n.f7724d = 1;
                    if (this.f7725b.mo4615c(c2313n, c0941u) == obj4) {
                        return obj4;
                    }
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            AbstractC0730a.m1569P(obj3);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0730a.m1569P(obj3);
                }
                c2313n.f7724d = 2;
                InterfaceC1175i context = c2313n.getContext();
                AbstractC2168v.m4505h(context);
                InterfaceC1170d m864S = AbstractC0407d.m864S(c2313n);
                c2358h = m864S instanceof C2358h ? (C2358h) m864S : null;
                if (c2358h != null) {
                    obj2 = obj5;
                } else {
                    AbstractC2160r abstractC2160r = c2358h.f7792e;
                    if (abstractC2160r.mo4494m()) {
                        c2358h.f7794g = obj5;
                        c2358h.f6999d = 1;
                        abstractC2160r.mo82l(context, c2358h);
                    } else {
                        InterfaceC1175i plus = context.plus(new C2171w0(C2171w0.f7104c));
                        c2358h.f7794g = obj5;
                        c2358h.f6999d = 1;
                        abstractC2160r.mo82l(plus, c2358h);
                    }
                    obj2 = obj4;
                }
                if (obj2 != EnumC1187a.f4024b) {
                    obj2 = obj5;
                }
                return obj2 != obj4 ? obj4 : obj5;
            }
        }
        c2313n = new C2313n(this, interfaceC1170d);
        Object obj32 = c2313n.f7722b;
        Object obj42 = EnumC1187a.f4024b;
        i = c2313n.f7724d;
        Object obj52 = C0914j.f3069a;
        if (i != 0) {
        }
        c2313n.f7724d = 2;
        InterfaceC1175i context2 = c2313n.getContext();
        AbstractC2168v.m4505h(context2);
        InterfaceC1170d m864S2 = AbstractC0407d.m864S(c2313n);
        if (m864S2 instanceof C2358h) {
        }
        if (c2358h != null) {
        }
        if (obj2 != EnumC1187a.f4024b) {
        }
        if (obj2 != obj42) {
        }
    }
}
