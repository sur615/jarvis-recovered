package p182x2;

import kotlin.jvm.internal.C1558t;
import p040K2.AbstractC0407d;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p167t2.AbstractC2168v;
import p167t2.C2106F;
import p167t2.C2134e;
import p167t2.C2138g;
import p167t2.C2139g0;
import p167t2.EnumC2166u;
import p167t2.InterfaceC2118S;
import p167t2.InterfaceC2123X;
import p167t2.InterfaceC2164t;
import p178w2.InterfaceC2252e;

/* renamed from: x2.j */
/* loaded from: classes.dex */
public final class C2309j implements InterfaceC2252e {

    /* renamed from: b */
    public final /* synthetic */ C1558t f7712b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC2164t f7713c;

    /* renamed from: d */
    public final /* synthetic */ C2311l f7714d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC2252e f7715e;

    public C2309j(C1558t c1558t, InterfaceC2164t interfaceC2164t, C2311l c2311l, InterfaceC2252e interfaceC2252e) {
        this.f7712b = c1558t;
        this.f7713c = interfaceC2164t;
        this.f7714d = c2311l;
        this.f7715e = interfaceC2252e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0095, code lost:
    
        if (r10 == r0) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // p178w2.InterfaceC2252e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo698a(Object obj, InterfaceC1170d interfaceC1170d) {
        C2308i c2308i;
        int i;
        C2309j c2309j;
        Object obj2;
        if (interfaceC1170d instanceof C2308i) {
            c2308i = (C2308i) interfaceC1170d;
            int i3 = c2308i.f7711f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2308i.f7711f = i3 - Integer.MIN_VALUE;
                Object obj3 = c2308i.f7709d;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i = c2308i.f7711f;
                C0914j c0914j = C0914j.f3069a;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj3);
                    InterfaceC2123X interfaceC2123X = (InterfaceC2123X) this.f7712b.f5536b;
                    if (interfaceC2123X != null) {
                        interfaceC2123X.mo4431a(new C2312m("Child of the scoped flow was cancelled"));
                        c2308i.f7707b = this;
                        c2308i.f7708c = obj;
                        c2308i.f7711f = 1;
                        C2139g0 c2139g0 = (C2139g0) interfaceC2123X;
                        while (true) {
                            Object m4468B = c2139g0.m4468B();
                            if (!(m4468B instanceof InterfaceC2118S)) {
                                AbstractC2168v.m4505h(c2308i.getContext());
                                break;
                            }
                            if (c2139g0.m4478O(m4468B) >= 0) {
                                C2138g c2138g = new C2138g(1, AbstractC0407d.m864S(c2308i));
                                c2138g.m4457r();
                                c2138g.m4460u(new C2134e(2, AbstractC2168v.m4511n(c2139g0, false, new C2106F(2, c2138g), 3)));
                                obj2 = c2138g.m4456q();
                                EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
                                if (obj2 != enumC1187a2) {
                                    obj2 = c0914j;
                                }
                            }
                        }
                        obj2 = c0914j;
                        if (obj2 == enumC1187a) {
                            return enumC1187a;
                        }
                    }
                    c2309j = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = c2308i.f7708c;
                    c2309j = c2308i.f7707b;
                    AbstractC0730a.m1569P(obj3);
                }
                c2309j.f7712b.f5536b = AbstractC2168v.m4514q(c2309j.f7713c, null, EnumC2166u.f7089e, new C2307h(c2309j.f7714d, c2309j.f7715e, obj, null), 1);
                return c0914j;
            }
        }
        c2308i = new C2308i(this, interfaceC1170d);
        Object obj32 = c2308i.f7709d;
        EnumC1187a enumC1187a3 = EnumC1187a.f4024b;
        i = c2308i.f7711f;
        C0914j c0914j2 = C0914j.f3069a;
        if (i != 0) {
        }
        c2309j.f7712b.f5536b = AbstractC2168v.m4514q(c2309j.f7713c, null, EnumC2166u.f7089e, new C2307h(c2309j.f7714d, c2309j.f7715e, obj, null), 1);
        return c0914j2;
    }
}
