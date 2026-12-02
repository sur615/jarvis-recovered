package p125i1;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import p010C1.AbstractC0087a;
import p094a1.AbstractC0995n;
import p094a1.InterfaceC0991j;
import p098b1.C1147f;
import p110e1.AbstractC1389a;
import p122h1.C1458h;
import p122h1.C1459i;
import p122h1.C1461k;
import p140m1.C1715b;
import p140m1.C1750s0;

/* renamed from: i1.m */
/* loaded from: classes.dex */
public abstract class AbstractC1485m {
    static {
        C1147f[] c1147fArr = {new C1147f(InterfaceC0991j.class, 11)};
        HashMap hashMap = new HashMap();
        C1147f c1147f = c1147fArr[0];
        boolean containsKey = hashMap.containsKey(c1147f.f3945a);
        Class cls = c1147f.f3945a;
        if (containsKey) {
            throw new IllegalArgumentException(AbstractC0087a.m240m(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        hashMap.put(cls, c1147f);
        Class cls2 = c1147fArr[0].f3945a;
        Collections.unmodifiableMap(hashMap);
        int i = C1750s0.CONFIG_NAME_FIELD_NUMBER;
        try {
            m3460a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    /* renamed from: a */
    public static void m3460a() {
        AbstractC0995n.m2090g(C1488p.f5455c);
        AbstractC0995n.m2090g(C1481i.f5439a);
        AbstractC0995n.m2088e(new C1475c(), true);
        C1461k c1461k = AbstractC1484l.f5446a;
        C1459i c1459i = C1459i.f5383b;
        c1459i.m3430e(AbstractC1484l.f5446a);
        c1459i.m3429d(AbstractC1484l.f5447b);
        c1459i.m3428c(AbstractC1484l.f5448c);
        c1459i.m3427b(AbstractC1484l.f5449d);
        C1458h c1458h = C1458h.f5381b;
        c1458h.m3425b(C1475c.f5415f);
        if (AbstractC1389a.f5088b.get()) {
            return;
        }
        AbstractC0995n.m2088e(new C1475c(C1715b.class, new C1147f[]{new C1147f(InterfaceC0991j.class, 10)}), true);
        c1459i.m3430e(AbstractC1478f.f5435a);
        c1459i.m3429d(AbstractC1478f.f5436b);
        c1459i.m3428c(AbstractC1478f.f5437c);
        c1459i.m3427b(AbstractC1478f.f5438d);
        c1458h.m3425b(C1475c.f5414e);
    }
}
