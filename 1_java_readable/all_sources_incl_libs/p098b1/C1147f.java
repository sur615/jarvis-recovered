package p098b1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1251a;
import com.sun.jna.Platform;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import p010C1.AbstractC0087a;
import p026G1.C0247h;
import p030H1.C0306m;
import p094a1.AbstractC0990i;
import p094a1.InterfaceC0991j;
import p107d1.C1376a;
import p140m1.C1689B;
import p140m1.C1693F;
import p140m1.C1697J;
import p140m1.C1704Q;
import p140m1.C1715b;
import p140m1.C1727h;
import p140m1.C1735l;
import p140m1.C1738m0;
import p140m1.C1744p0;
import p140m1.C1747r;
import p140m1.C1754u0;
import p140m1.C1758x;
import p140m1.EnumC1702O;
import p143n1.C1875a;
import p143n1.C1876b;
import p143n1.C1877c;
import p143n1.C1878d;
import p143n1.C1881g;
import p143n1.C1886l;
import p143n1.InterfaceC1884j;

/* renamed from: b1.f */
/* loaded from: classes.dex */
public final class C1147f {

    /* renamed from: a */
    public final Class f3945a;

    /* renamed from: b */
    public final /* synthetic */ int f3946b;

    public C1147f(Class cls, int i) {
        this.f3946b = i;
        this.f3945a = cls;
    }

    /* renamed from: a */
    public final Object m2490a(AbstractC1251a abstractC1251a) {
        switch (this.f3946b) {
            case 0:
                C1727h c1727h = (C1727h) abstractC1251a;
                C1147f[] c1147fArr = {new C1147f(InterfaceC1884j.class, 1)};
                HashMap hashMap = new HashMap();
                for (C1147f c1147f : c1147fArr) {
                    boolean containsKey = hashMap.containsKey(c1147f.f3945a);
                    Class cls = c1147f.f3945a;
                    if (containsKey) {
                        throw new IllegalArgumentException(AbstractC0087a.m240m(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                    }
                    hashMap.put(cls, c1147f);
                }
                if (c1147fArr.length > 0) {
                    Class cls2 = c1147fArr[0].f3945a;
                }
                Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
                C1735l m3904B = c1727h.m3904B();
                C1147f c1147f2 = (C1147f) unmodifiableMap.get(InterfaceC1884j.class);
                if (c1147f2 == null) {
                    throw new IllegalArgumentException("Requested primitive class " + InterfaceC1884j.class.getCanonicalName() + " not supported.");
                }
                InterfaceC1884j interfaceC1884j = (InterfaceC1884j) c1147f2.m2490a(m3904B);
                C1147f[] c1147fArr2 = {new C1147f(InterfaceC0991j.class, 11)};
                HashMap hashMap2 = new HashMap();
                for (C1147f c1147f3 : c1147fArr2) {
                    boolean containsKey2 = hashMap2.containsKey(c1147f3.f3945a);
                    Class cls3 = c1147f3.f3945a;
                    if (containsKey2) {
                        throw new IllegalArgumentException(AbstractC0087a.m240m(cls3, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                    }
                    hashMap2.put(cls3, c1147f3);
                }
                if (c1147fArr2.length > 0) {
                    Class cls4 = c1147fArr2[0].f3945a;
                }
                Map unmodifiableMap2 = Collections.unmodifiableMap(hashMap2);
                C1704Q m3905C = c1727h.m3905C();
                C1147f c1147f4 = (C1147f) unmodifiableMap2.get(InterfaceC0991j.class);
                if (c1147f4 != null) {
                    return new C1881g(interfaceC1884j, (InterfaceC0991j) c1147f4.m2490a(m3905C), c1727h.m3905C().m3830D().m3844C());
                }
                throw new IllegalArgumentException("Requested primitive class " + InterfaceC0991j.class.getCanonicalName() + " not supported.");
            case 1:
                C1735l c1735l = (C1735l) abstractC1251a;
                return new C1875a(c1735l.m3929D().m3949A(), c1735l.m3928C().m2850j());
            case 2:
                C1747r c1747r = (C1747r) abstractC1251a;
                return new C1876b(c1747r.m3967C().m3986A(), c1747r.m3966B().m2850j());
            case 3:
                return new C1877c(0, ((C1758x) abstractC1251a).m3993A().m2850j());
            case 4:
                return new C1376a(((C1689B) abstractC1251a).m3793A().m2850j());
            case 5:
                return new C1877c(1, ((C1697J) abstractC1251a).m3813A().m2850j());
            case 6:
                String m3945z = ((C1738m0) abstractC1251a).m3935A().m3945z();
                return AbstractC0990i.m2078a(m3945z).m3317c(m3945z);
            case Platform.AIX /* 7 */:
                C1744p0 c1744p0 = (C1744p0) abstractC1251a;
                String m3958A = c1744p0.m3954A().m3958A();
                return new C1163v(c1744p0.m3954A().m3960z(), AbstractC0990i.m2078a(m3958A).m3317c(m3958A));
            case Platform.ANDROID /* 8 */:
                return new C1877c(2, ((C1754u0) abstractC1251a).m3981A().m2850j());
            case Platform.GNU /* 9 */:
                return new C1878d(((C1693F) abstractC1251a).m3803A().m2850j());
            case 10:
                C1715b c1715b = (C1715b) abstractC1251a;
                return new C1886l(new C0247h(c1715b.m3859B().m2850j()), c1715b.m3860C().m3879A());
            default:
                C1704Q c1704q = (C1704Q) abstractC1251a;
                EnumC1702O m3843B = c1704q.m3830D().m3843B();
                SecretKeySpec secretKeySpec = new SecretKeySpec(c1704q.m3829C().m2850j(), "HMAC");
                int m3844C = c1704q.m3830D().m3844C();
                int ordinal = m3843B.ordinal();
                if (ordinal == 1) {
                    return new C1886l(new C0306m("HMACSHA1", secretKeySpec), m3844C);
                }
                if (ordinal == 2) {
                    return new C1886l(new C0306m("HMACSHA384", secretKeySpec), m3844C);
                }
                if (ordinal == 3) {
                    return new C1886l(new C0306m("HMACSHA256", secretKeySpec), m3844C);
                }
                if (ordinal == 4) {
                    return new C1886l(new C0306m("HMACSHA512", secretKeySpec), m3844C);
                }
                if (ordinal == 5) {
                    return new C1886l(new C0306m("HMACSHA224", secretKeySpec), m3844C);
                }
                throw new GeneralSecurityException("unknown hash");
        }
    }
}
