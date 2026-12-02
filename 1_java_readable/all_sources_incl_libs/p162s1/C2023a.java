package p162s1;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;
import p151p1.AbstractC1947p;
import p151p1.C1935d;
import p151p1.InterfaceC1948q;
import p159r1.AbstractC1978d;
import p174v1.C2210a;
import p177w1.C2247a;

/* renamed from: s1.a */
/* loaded from: classes.dex */
public final class C2023a implements InterfaceC1948q {

    /* renamed from: b */
    public final /* synthetic */ int f6774b;

    public /* synthetic */ C2023a(int i) {
        this.f6774b = i;
    }

    @Override // p151p1.InterfaceC1948q
    /* renamed from: a */
    public final AbstractC1947p mo4193a(C1935d c1935d, C2247a c2247a) {
        switch (this.f6774b) {
            case 0:
                Type type = c2247a.f7514b;
                boolean z2 = type instanceof GenericArrayType;
                if (!z2 && (!(type instanceof Class) || !((Class) type).isArray())) {
                    return null;
                }
                Type genericComponentType = z2 ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
                return new C2024b(c1935d, c1935d.m4187c(new C2247a(genericComponentType)), AbstractC1978d.m4212g(genericComponentType));
            case 1:
                if (c2247a.f7513a == Date.class) {
                    return new C2026d();
                }
                return null;
            case 2:
                if (c2247a.f7513a == Object.class) {
                    return new C2030h(c1935d);
                }
                return null;
            case 3:
                Class cls = c2247a.f7513a;
                if (!Enum.class.isAssignableFrom(cls) || cls == Enum.class) {
                    return null;
                }
                if (!cls.isEnum()) {
                    cls = cls.getSuperclass();
                }
                return new C2036n(cls);
            case 4:
                if (c2247a.f7513a == java.sql.Date.class) {
                    return new C2210a(0);
                }
                return null;
            case 5:
                if (c2247a.f7513a == Time.class) {
                    return new C2210a(1);
                }
                return null;
            default:
                if (c2247a.f7513a != Timestamp.class) {
                    return null;
                }
                c1935d.getClass();
                return new C2210a(c1935d.m4187c(new C2247a(Date.class)));
        }
    }
}
