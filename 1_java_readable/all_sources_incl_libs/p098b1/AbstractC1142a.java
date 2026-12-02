package p098b1;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import p010C1.AbstractC0087a;
import p094a1.AbstractC0995n;
import p094a1.InterfaceC0982a;
import p110e1.AbstractC1389a;
import p122h1.C1459i;
import p122h1.C1461k;
import p125i1.AbstractC1485m;
import p140m1.C1689B;
import p140m1.C1697J;
import p140m1.C1727h;
import p140m1.C1738m0;
import p140m1.C1744p0;
import p140m1.C1747r;
import p140m1.C1750s0;
import p140m1.C1754u0;
import p140m1.C1758x;

/* renamed from: b1.a */
/* loaded from: classes.dex */
public abstract class AbstractC1142a {
    static {
        C1147f[] c1147fArr = {new C1147f(InterfaceC0982a.class, 0)};
        HashMap hashMap = new HashMap();
        for (int i = 0; i < 1; i++) {
            C1147f c1147f = c1147fArr[i];
            boolean containsKey = hashMap.containsKey(c1147f.f3945a);
            Class cls = c1147f.f3945a;
            if (containsKey) {
                throw new IllegalArgumentException(AbstractC0087a.m240m(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
            }
            hashMap.put(cls, c1147f);
        }
        Class cls2 = c1147fArr[0].f3945a;
        Collections.unmodifiableMap(hashMap);
        C1147f[] c1147fArr2 = {new C1147f(InterfaceC0982a.class, 3)};
        HashMap hashMap2 = new HashMap();
        C1147f c1147f2 = c1147fArr2[0];
        boolean containsKey2 = hashMap2.containsKey(c1147f2.f3945a);
        Class cls3 = c1147f2.f3945a;
        if (containsKey2) {
            throw new IllegalArgumentException(AbstractC0087a.m240m(cls3, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        hashMap2.put(cls3, c1147f2);
        Class cls4 = c1147fArr2[0].f3945a;
        Collections.unmodifiableMap(hashMap2);
        C1147f[] c1147fArr3 = {new C1147f(InterfaceC0982a.class, 4)};
        HashMap hashMap3 = new HashMap();
        C1147f c1147f3 = c1147fArr3[0];
        boolean containsKey3 = hashMap3.containsKey(c1147f3.f3945a);
        Class cls5 = c1147f3.f3945a;
        if (containsKey3) {
            throw new IllegalArgumentException(AbstractC0087a.m240m(cls5, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        hashMap3.put(cls5, c1147f3);
        Class cls6 = c1147fArr3[0].f3945a;
        Collections.unmodifiableMap(hashMap3);
        C1147f[] c1147fArr4 = {new C1147f(InterfaceC0982a.class, 2)};
        HashMap hashMap4 = new HashMap();
        C1147f c1147f4 = c1147fArr4[0];
        boolean containsKey4 = hashMap4.containsKey(c1147f4.f3945a);
        Class cls7 = c1147f4.f3945a;
        if (containsKey4) {
            throw new IllegalArgumentException(AbstractC0087a.m240m(cls7, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        hashMap4.put(cls7, c1147f4);
        Class cls8 = c1147fArr4[0].f3945a;
        Collections.unmodifiableMap(hashMap4);
        C1147f[] c1147fArr5 = {new C1147f(InterfaceC0982a.class, 6)};
        HashMap hashMap5 = new HashMap();
        C1147f c1147f5 = c1147fArr5[0];
        boolean containsKey5 = hashMap5.containsKey(c1147f5.f3945a);
        Class cls9 = c1147f5.f3945a;
        if (containsKey5) {
            throw new IllegalArgumentException(AbstractC0087a.m240m(cls9, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        hashMap5.put(cls9, c1147f5);
        Class cls10 = c1147fArr5[0].f3945a;
        Collections.unmodifiableMap(hashMap5);
        C1147f[] c1147fArr6 = {new C1147f(InterfaceC0982a.class, 7)};
        HashMap hashMap6 = new HashMap();
        C1147f c1147f6 = c1147fArr6[0];
        boolean containsKey6 = hashMap6.containsKey(c1147f6.f3945a);
        Class cls11 = c1147f6.f3945a;
        if (containsKey6) {
            throw new IllegalArgumentException(AbstractC0087a.m240m(cls11, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        hashMap6.put(cls11, c1147f6);
        Class cls12 = c1147fArr6[0].f3945a;
        Collections.unmodifiableMap(hashMap6);
        C1147f[] c1147fArr7 = {new C1147f(InterfaceC0982a.class, 5)};
        HashMap hashMap7 = new HashMap();
        C1147f c1147f7 = c1147fArr7[0];
        boolean containsKey7 = hashMap7.containsKey(c1147f7.f3945a);
        Class cls13 = c1147f7.f3945a;
        if (containsKey7) {
            throw new IllegalArgumentException(AbstractC0087a.m240m(cls13, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        hashMap7.put(cls13, c1147f7);
        Class cls14 = c1147fArr7[0].f3945a;
        Collections.unmodifiableMap(hashMap7);
        C1147f[] c1147fArr8 = {new C1147f(InterfaceC0982a.class, 8)};
        HashMap hashMap8 = new HashMap();
        C1147f c1147f8 = c1147fArr8[0];
        boolean containsKey8 = hashMap8.containsKey(c1147f8.f3945a);
        Class cls15 = c1147f8.f3945a;
        if (containsKey8) {
            throw new IllegalArgumentException(AbstractC0087a.m240m(cls15, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        hashMap8.put(cls15, c1147f8);
        Class cls16 = c1147fArr8[0].f3945a;
        Collections.unmodifiableMap(hashMap8);
        int i3 = C1750s0.CONFIG_NAME_FIELD_NUMBER;
        try {
            m2489a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    /* renamed from: a */
    public static void m2489a() {
        int i = 7;
        int i3 = 6;
        int i4 = 5;
        int i5 = 4;
        int i6 = 3;
        int i7 = 1;
        AbstractC0995n.m2090g(C1146e.f3944b);
        AbstractC1485m.m3460a();
        Class<C1727h> cls = C1727h.class;
        AbstractC0995n.m2088e(new C1149h(cls, new C1147f[]{new C1147f(InterfaceC0982a.class, 0)}, 0), true);
        Class<C1758x> cls2 = C1758x.class;
        AbstractC0995n.m2088e(new C1149h(cls2, new C1147f[]{new C1147f(InterfaceC0982a.class, 3)}, 2), true);
        C1461k c1461k = AbstractC1156o.f3979a;
        C1459i c1459i = C1459i.f5383b;
        c1459i.m3430e(AbstractC1156o.f3979a);
        c1459i.m3429d(AbstractC1156o.f3980b);
        c1459i.m3428c(AbstractC1156o.f3981c);
        c1459i.m3427b(AbstractC1156o.f3982d);
        if (AbstractC1389a.f5088b.get()) {
            return;
        }
        AbstractC0995n.m2088e(new C1149h(C1747r.class, new C1147f[]{new C1147f(InterfaceC0982a.class, 2)}, i7), true);
        c1459i.m3430e(AbstractC1153l.f3971a);
        c1459i.m3429d(AbstractC1153l.f3972b);
        c1459i.m3428c(AbstractC1153l.f3973c);
        c1459i.m3427b(AbstractC1153l.f3974d);
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            AbstractC0995n.m2088e(new C1149h(C1689B.class, new C1147f[]{new C1147f(InterfaceC0982a.class, 4)}, i6), true);
            c1459i.m3430e(AbstractC1159r.f3985a);
            c1459i.m3429d(AbstractC1159r.f3986b);
            c1459i.m3428c(AbstractC1159r.f3987c);
            c1459i.m3427b(AbstractC1159r.f3988d);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
        }
        AbstractC0995n.m2088e(new C1149h(C1697J.class, new C1147f[]{new C1147f(InterfaceC0982a.class, 5)}, i5), true);
        C1461k c1461k2 = AbstractC1162u.f3989a;
        C1459i c1459i2 = C1459i.f5383b;
        c1459i2.m3430e(AbstractC1162u.f3989a);
        c1459i2.m3429d(AbstractC1162u.f3990b);
        c1459i2.m3428c(AbstractC1162u.f3991c);
        c1459i2.m3427b(AbstractC1162u.f3992d);
        AbstractC0995n.m2088e(new C1149h(C1738m0.class, new C1147f[]{new C1147f(InterfaceC0982a.class, 6)}, i4), true);
        AbstractC0995n.m2088e(new C1149h(C1744p0.class, new C1147f[]{new C1147f(InterfaceC0982a.class, 7)}, i3), true);
        AbstractC0995n.m2088e(new C1149h(C1754u0.class, new C1147f[]{new C1147f(InterfaceC0982a.class, 8)}, i), true);
        c1459i2.m3430e(AbstractC1166y.f3996a);
        c1459i2.m3429d(AbstractC1166y.f3997b);
        c1459i2.m3428c(AbstractC1166y.f3998c);
        c1459i2.m3427b(AbstractC1166y.f3999d);
    }
}
