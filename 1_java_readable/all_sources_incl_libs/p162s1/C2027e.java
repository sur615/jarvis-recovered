package p162s1;

import java.lang.reflect.Type;
import java.util.Map;
import p127j0.C1501d;
import p151p1.AbstractC1947p;
import p151p1.C1935d;
import p151p1.C1938g;
import p159r1.InterfaceC1988n;
import p164t.AbstractC2059a;
import p181x1.C2293a;
import p181x1.C2294b;

/* renamed from: s1.e */
/* loaded from: classes.dex */
public final class C2027e extends AbstractC1947p {

    /* renamed from: a */
    public final C2036n f6783a;

    /* renamed from: b */
    public final C2036n f6784b;

    /* renamed from: c */
    public final InterfaceC1988n f6785c;

    /* renamed from: d */
    public final /* synthetic */ C2025c f6786d;

    public C2027e(C2025c c2025c, C1935d c1935d, Type type, AbstractC1947p abstractC1947p, Type type2, AbstractC1947p abstractC1947p2, InterfaceC1988n interfaceC1988n) {
        this.f6786d = c2025c;
        this.f6783a = new C2036n(c1935d, abstractC1947p, type);
        this.f6784b = new C2036n(c1935d, abstractC1947p2, type2);
        this.f6785c = interfaceC1988n;
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: a */
    public final Object mo4183a(C2293a c2293a) {
        int m4796B = c2293a.m4796B();
        if (m4796B == 9) {
            c2293a.m4821x();
            return null;
        }
        Map map = (Map) this.f6785c.mo1972i();
        C2036n c2036n = this.f6784b;
        C2036n c2036n2 = this.f6783a;
        AbstractC1947p abstractC1947p = (AbstractC1947p) c2036n.f6818c;
        AbstractC1947p abstractC1947p2 = (AbstractC1947p) c2036n2.f6818c;
        if (m4796B == 1) {
            c2293a.m4804a();
            while (c2293a.m4812o()) {
                c2293a.m4804a();
                Object mo4183a = abstractC1947p2.mo4183a(c2293a);
                if (map.put(mo4183a, abstractC1947p.mo4183a(c2293a)) != null) {
                    throw new C1938g("duplicate key: " + mo4183a);
                }
                c2293a.m4808k();
            }
            c2293a.m4808k();
        } else {
            c2293a.m4805b();
            while (c2293a.m4812o()) {
                C1501d.f5495c.getClass();
                int i = c2293a.f7658i;
                if (i == 0) {
                    i = c2293a.m4807g();
                }
                if (i == 13) {
                    c2293a.f7658i = 9;
                } else if (i == 12) {
                    c2293a.f7658i = 8;
                } else {
                    if (i != 14) {
                        throw new IllegalStateException("Expected a name but was " + AbstractC2059a.m4323g(c2293a.m4796B()) + c2293a.m4814q());
                    }
                    c2293a.f7658i = 10;
                }
                Object mo4183a2 = abstractC1947p2.mo4183a(c2293a);
                if (map.put(mo4183a2, abstractC1947p.mo4183a(c2293a)) != null) {
                    throw new C1938g("duplicate key: " + mo4183a2);
                }
            }
            c2293a.m4809l();
        }
        return map;
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: b */
    public final void mo4184b(C2294b c2294b, Object obj) {
        Map map = (Map) obj;
        if (map == null) {
            c2294b.m4832o();
            return;
        }
        this.f6786d.getClass();
        C2036n c2036n = this.f6784b;
        c2294b.m4826f();
        for (Map.Entry entry : map.entrySet()) {
            c2294b.m4830m(String.valueOf(entry.getKey()));
            c2036n.mo4184b(c2294b, entry.getValue());
        }
        c2294b.m4829l();
    }
}
