package p182x2;

import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1561w;
import p040K2.AbstractC0407d;
import p085X1.C0914j;
import p089Z.C0958p;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p103c2.EnumC1187a;
import p108d2.AbstractC1377a;
import p108d2.AbstractC1379c;
import p133k2.InterfaceC1532p;
import p133k2.InterfaceC1533q;
import p175v2.AbstractC2230s;
import p178w2.InterfaceC2251d;
import p178w2.InterfaceC2252e;
import p186y2.AbstractC2351a;

/* renamed from: x2.c */
/* loaded from: classes.dex */
public abstract class AbstractC2302c {

    /* renamed from: a */
    public static final InterfaceC1170d[] f7690a = new InterfaceC1170d[0];

    /* renamed from: b */
    public static final C0958p f7691b = new C0958p("NULL", 4);

    /* renamed from: c */
    public static final C0958p f7692c = new C0958p("UNINITIALIZED", 4);

    /* renamed from: a */
    public static final Object m4843a(InterfaceC2252e interfaceC2252e, InterfaceC2251d[] interfaceC2251dArr, InterfaceC1533q interfaceC1533q, AbstractC1379c abstractC1379c) {
        C2316q c2316q = new C2316q(interfaceC2251dArr, interfaceC1533q, interfaceC2252e, null);
        C2318s c2318s = new C2318s(abstractC1379c, abstractC1379c.getContext());
        Object m4647c = AbstractC2230s.m4647c(c2318s, c2318s, c2316q);
        return m4647c == EnumC1187a.f4024b ? m4647c : C0914j.f3069a;
    }

    /* renamed from: b */
    public static final Object m4844b(InterfaceC1175i interfaceC1175i, Object obj, Object obj2, InterfaceC1532p interfaceC1532p, InterfaceC1170d interfaceC1170d) {
        Object invoke;
        Object m4907m = AbstractC2351a.m4907m(interfaceC1175i, obj2);
        try {
            C2297B c2297b = new C2297B(interfaceC1170d, interfaceC1175i);
            if (interfaceC1532p instanceof AbstractC1377a) {
                AbstractC1561w.m3513a(2, interfaceC1532p);
                invoke = interfaceC1532p.invoke(obj, c2297b);
            } else {
                invoke = AbstractC0407d.m891t0(interfaceC1532p, obj, c2297b);
            }
            AbstractC2351a.m4901g(interfaceC1175i, m4907m);
            if (invoke == EnumC1187a.f4024b) {
                AbstractC1547i.m3505e("frame", interfaceC1170d);
            }
            return invoke;
        } catch (Throwable th) {
            AbstractC2351a.m4901g(interfaceC1175i, m4907m);
            throw th;
        }
    }
}
