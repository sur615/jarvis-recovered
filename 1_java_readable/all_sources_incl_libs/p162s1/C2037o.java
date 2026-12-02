package p162s1;

import p151p1.AbstractC1947p;
import p151p1.C1935d;
import p151p1.InterfaceC1948q;
import p177w1.C2247a;

/* renamed from: s1.o */
/* loaded from: classes.dex */
public final class C2037o implements InterfaceC1948q {

    /* renamed from: b */
    public final /* synthetic */ int f6820b;

    /* renamed from: c */
    public final /* synthetic */ Class f6821c;

    /* renamed from: d */
    public final /* synthetic */ AbstractC1947p f6822d;

    public /* synthetic */ C2037o(Class cls, AbstractC1947p abstractC1947p, int i) {
        this.f6820b = i;
        this.f6821c = cls;
        this.f6822d = abstractC1947p;
    }

    @Override // p151p1.InterfaceC1948q
    /* renamed from: a */
    public final AbstractC1947p mo4193a(C1935d c1935d, C2247a c2247a) {
        switch (this.f6820b) {
            case 0:
                if (c2247a.f7513a == this.f6821c) {
                    return this.f6822d;
                }
                return null;
            default:
                Class cls = this.f6821c;
                Class<?> cls2 = c2247a.f7513a;
                if (cls.isAssignableFrom(cls2)) {
                    return new C2024b(this, cls2);
                }
                return null;
        }
    }

    public final String toString() {
        switch (this.f6820b) {
            case 0:
                return "Factory[type=" + this.f6821c.getName() + ",adapter=" + this.f6822d + "]";
            default:
                return "Factory[typeHierarchy=" + this.f6821c.getName() + ",adapter=" + this.f6822d + "]";
        }
    }
}
