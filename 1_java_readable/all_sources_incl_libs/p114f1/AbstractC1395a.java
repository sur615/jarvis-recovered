package p114f1;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import p010C1.AbstractC0087a;
import p094a1.AbstractC0995n;
import p094a1.InterfaceC0984c;
import p098b1.C1147f;
import p098b1.C1149h;
import p110e1.AbstractC1389a;
import p140m1.C1693F;
import p140m1.C1750s0;

/* renamed from: f1.a */
/* loaded from: classes.dex */
public abstract class AbstractC1395a {

    /* renamed from: a */
    public static final /* synthetic */ int f5095a = 0;

    static {
        C1147f[] c1147fArr = {new C1147f(InterfaceC0984c.class, 9)};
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
            AbstractC0995n.m2090g(C1397c.f5100b);
            if (AbstractC1389a.f5088b.get()) {
                return;
            }
            AbstractC0995n.m2088e(new C1149h(C1693F.class, new C1147f[]{new C1147f(InterfaceC0984c.class, 9)}, 8), true);
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
