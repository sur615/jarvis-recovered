package com.google.crypto.tink.shaded.protobuf;

import p102c1.AbstractC1184d;

/* renamed from: com.google.crypto.tink.shaded.protobuf.j0 */
/* loaded from: classes.dex */
public final class C1270j0 {
    /* renamed from: a */
    public static C1268i0 m2851a(Object obj) {
        AbstractC1297z abstractC1297z = (AbstractC1297z) obj;
        C1268i0 c1268i0 = abstractC1297z.unknownFields;
        if (c1268i0 != C1268i0.f4518f) {
            return c1268i0;
        }
        C1268i0 m2843c = C1268i0.m2843c();
        abstractC1297z.unknownFields = m2843c;
        return m2843c;
    }

    /* renamed from: b */
    public static void m2852b(Object obj) {
        ((AbstractC1297z) obj).unknownFields.f4523e = false;
    }

    /* renamed from: c */
    public static boolean m2853c(Object obj, C1275m c1275m) {
        int i = c1275m.f4544a;
        int i3 = i >>> 3;
        int i4 = i & 7;
        AbstractC1184d abstractC1184d = (AbstractC1184d) c1275m.f4547d;
        if (i4 == 0) {
            c1275m.m2897x(0);
            ((C1268i0) obj).m2846d(i3 << 3, Long.valueOf(abstractC1184d.mo2536u()));
            return true;
        }
        if (i4 == 1) {
            c1275m.m2897x(1);
            ((C1268i0) obj).m2846d((i3 << 3) | 1, Long.valueOf(abstractC1184d.mo2533r()));
            return true;
        }
        if (i4 == 2) {
            ((C1268i0) obj).m2846d((i3 << 3) | 2, c1275m.m2880g());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw C1231F.m2678c();
            }
            c1275m.m2897x(5);
            ((C1268i0) obj).m2846d((i3 << 3) | 5, Integer.valueOf(abstractC1184d.mo2532q()));
            return true;
        }
        C1268i0 m2843c = C1268i0.m2843c();
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        while (c1275m.m2876c() != Integer.MAX_VALUE && m2853c(m2843c, c1275m)) {
        }
        if (i6 != c1275m.f4544a) {
            throw new C1231F("Protocol message end-group tag did not match expected tag.");
        }
        m2843c.f4523e = false;
        ((C1268i0) obj).m2846d(i5 | 3, m2843c);
        return true;
    }
}
