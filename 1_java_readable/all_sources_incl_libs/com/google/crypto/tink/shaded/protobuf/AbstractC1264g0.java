package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.crypto.tink.shaded.protobuf.g0 */
/* loaded from: classes.dex */
public abstract class AbstractC1264g0 {

    /* renamed from: a */
    public static final Class f4511a;

    /* renamed from: b */
    public static final C1270j0 f4512b;

    /* renamed from: c */
    public static final C1270j0 f4513c;

    /* renamed from: d */
    public static final C1270j0 f4514d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f4511a = cls;
        f4512b = m2792A(false);
        f4513c = m2792A(true);
        f4514d = new C1270j0();
    }

    /* renamed from: A */
    public static C1270j0 m2792A(boolean z2) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (C1270j0) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z2));
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: B */
    public static void m2793B(C1270j0 c1270j0, Object obj, Object obj2) {
        c1270j0.getClass();
        AbstractC1297z abstractC1297z = (AbstractC1297z) obj;
        C1268i0 c1268i0 = abstractC1297z.unknownFields;
        C1268i0 c1268i02 = ((AbstractC1297z) obj2).unknownFields;
        C1268i0 c1268i03 = C1268i0.f4518f;
        if (!c1268i03.equals(c1268i02)) {
            if (c1268i03.equals(c1268i0)) {
                int i = c1268i0.f4519a + c1268i02.f4519a;
                int[] copyOf = Arrays.copyOf(c1268i0.f4520b, i);
                System.arraycopy(c1268i02.f4520b, 0, copyOf, c1268i0.f4519a, c1268i02.f4519a);
                Object[] copyOf2 = Arrays.copyOf(c1268i0.f4521c, i);
                System.arraycopy(c1268i02.f4521c, 0, copyOf2, c1268i0.f4519a, c1268i02.f4519a);
                c1268i0 = new C1268i0(i, copyOf, copyOf2, true);
            } else {
                c1268i0.getClass();
                if (!c1268i02.equals(c1268i03)) {
                    if (!c1268i0.f4523e) {
                        throw new UnsupportedOperationException();
                    }
                    int i3 = c1268i0.f4519a + c1268i02.f4519a;
                    c1268i0.m2844a(i3);
                    System.arraycopy(c1268i02.f4520b, 0, c1268i0.f4520b, c1268i0.f4519a, c1268i02.f4519a);
                    System.arraycopy(c1268i02.f4521c, 0, c1268i0.f4521c, c1268i0.f4519a, c1268i02.f4519a);
                    c1268i0.f4519a = i3;
                }
            }
        }
        abstractC1297z.unknownFields = c1268i0;
    }

    /* renamed from: C */
    public static boolean m2794C(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: D */
    public static void m2795D(int i, List list, C1240O c1240o, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1277n c1277n = (C1277n) c1240o.f4464a;
        if (!z2) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                boolean booleanValue = ((Boolean) list.get(i3)).booleanValue();
                c1277n.m2930y0(i, 0);
                c1277n.m2923r0(booleanValue ? (byte) 1 : (byte) 0);
            }
            return;
        }
        c1277n.m2930y0(i, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Boolean) list.get(i5)).getClass();
            Logger logger = C1277n.f4549e;
            i4++;
        }
        c1277n.m2931z0(i4);
        for (int i6 = 0; i6 < list.size(); i6++) {
            c1277n.m2923r0(((Boolean) list.get(i6)).booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    /* renamed from: E */
    public static void m2796E(int i, List list, C1240O c1240o) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1240o.getClass();
        for (int i3 = 0; i3 < list.size(); i3++) {
            AbstractC1269j abstractC1269j = (AbstractC1269j) list.get(i3);
            C1277n c1277n = (C1277n) c1240o.f4464a;
            c1277n.m2930y0(i, 2);
            c1277n.m2931z0(abstractC1269j.size());
            C1267i c1267i = (C1267i) abstractC1269j;
            c1277n.m2924s0(c1267i.mo2841k(), c1267i.size(), c1267i.f4517e);
        }
    }

    /* renamed from: F */
    public static void m2797F(int i, List list, C1240O c1240o, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1277n c1277n = (C1277n) c1240o.f4464a;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                double doubleValue = ((Double) list.get(i3)).doubleValue();
                c1277n.getClass();
                c1277n.m2927v0(i, Double.doubleToRawLongBits(doubleValue));
                i3++;
            }
            return;
        }
        c1277n.m2930y0(i, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Double) list.get(i5)).getClass();
            Logger logger = C1277n.f4549e;
            i4 += 8;
        }
        c1277n.m2931z0(i4);
        while (i3 < list.size()) {
            c1277n.m2928w0(Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
            i3++;
        }
    }

    /* renamed from: G */
    public static void m2798G(int i, List list, C1240O c1240o, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1277n c1277n = (C1277n) c1240o.f4464a;
        if (!z2) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                int intValue = ((Integer) list.get(i3)).intValue();
                c1277n.m2930y0(i, 0);
                c1277n.m2929x0(intValue);
            }
            return;
        }
        c1277n.m2930y0(i, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            i4 += C1277n.m2908e0(((Integer) list.get(i5)).intValue());
        }
        c1277n.m2931z0(i4);
        for (int i6 = 0; i6 < list.size(); i6++) {
            c1277n.m2929x0(((Integer) list.get(i6)).intValue());
        }
    }

    /* renamed from: H */
    public static void m2799H(int i, List list, C1240O c1240o, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1277n c1277n = (C1277n) c1240o.f4464a;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                c1277n.m2925t0(i, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        c1277n.m2930y0(i, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Integer) list.get(i5)).getClass();
            Logger logger = C1277n.f4549e;
            i4 += 4;
        }
        c1277n.m2931z0(i4);
        while (i3 < list.size()) {
            c1277n.m2926u0(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    /* renamed from: I */
    public static void m2800I(int i, List list, C1240O c1240o, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1277n c1277n = (C1277n) c1240o.f4464a;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                c1277n.m2927v0(i, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        c1277n.m2930y0(i, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Long) list.get(i5)).getClass();
            Logger logger = C1277n.f4549e;
            i4 += 8;
        }
        c1277n.m2931z0(i4);
        while (i3 < list.size()) {
            c1277n.m2928w0(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    /* renamed from: J */
    public static void m2801J(int i, List list, C1240O c1240o, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1277n c1277n = (C1277n) c1240o.f4464a;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                float floatValue = ((Float) list.get(i3)).floatValue();
                c1277n.getClass();
                c1277n.m2925t0(i, Float.floatToRawIntBits(floatValue));
                i3++;
            }
            return;
        }
        c1277n.m2930y0(i, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Float) list.get(i5)).getClass();
            Logger logger = C1277n.f4549e;
            i4 += 4;
        }
        c1277n.m2931z0(i4);
        while (i3 < list.size()) {
            c1277n.m2926u0(Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
            i3++;
        }
    }

    /* renamed from: K */
    public static void m2802K(int i, List list, C1240O c1240o, InterfaceC1262f0 interfaceC1262f0) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1240o.getClass();
        for (int i3 = 0; i3 < list.size(); i3++) {
            c1240o.m2702h(i, list.get(i3), interfaceC1262f0);
        }
    }

    /* renamed from: L */
    public static void m2803L(int i, List list, C1240O c1240o, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1277n c1277n = (C1277n) c1240o.f4464a;
        if (!z2) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                int intValue = ((Integer) list.get(i3)).intValue();
                c1277n.m2930y0(i, 0);
                c1277n.m2929x0(intValue);
            }
            return;
        }
        c1277n.m2930y0(i, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            i4 += C1277n.m2908e0(((Integer) list.get(i5)).intValue());
        }
        c1277n.m2931z0(i4);
        for (int i6 = 0; i6 < list.size(); i6++) {
            c1277n.m2929x0(((Integer) list.get(i6)).intValue());
        }
    }

    /* renamed from: M */
    public static void m2804M(int i, List list, C1240O c1240o, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1277n c1277n = (C1277n) c1240o.f4464a;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                c1277n.m2921A0(i, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        c1277n.m2930y0(i, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            i4 += C1277n.m2920q0(((Long) list.get(i5)).longValue());
        }
        c1277n.m2931z0(i4);
        while (i3 < list.size()) {
            c1277n.m2922B0(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    /* renamed from: N */
    public static void m2805N(int i, List list, C1240O c1240o, InterfaceC1262f0 interfaceC1262f0) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1240o.getClass();
        for (int i3 = 0; i3 < list.size(); i3++) {
            c1240o.m2705k(i, list.get(i3), interfaceC1262f0);
        }
    }

    /* renamed from: O */
    public static void m2806O(int i, List list, C1240O c1240o, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1277n c1277n = (C1277n) c1240o.f4464a;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                c1277n.m2925t0(i, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        c1277n.m2930y0(i, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Integer) list.get(i5)).getClass();
            Logger logger = C1277n.f4549e;
            i4 += 4;
        }
        c1277n.m2931z0(i4);
        while (i3 < list.size()) {
            c1277n.m2926u0(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    /* renamed from: P */
    public static void m2807P(int i, List list, C1240O c1240o, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1277n c1277n = (C1277n) c1240o.f4464a;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                c1277n.m2927v0(i, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        c1277n.m2930y0(i, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Long) list.get(i5)).getClass();
            Logger logger = C1277n.f4549e;
            i4 += 8;
        }
        c1277n.m2931z0(i4);
        while (i3 < list.size()) {
            c1277n.m2928w0(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    /* renamed from: Q */
    public static void m2808Q(int i, List list, C1240O c1240o, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1277n c1277n = (C1277n) c1240o.f4464a;
        if (!z2) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                int intValue = ((Integer) list.get(i3)).intValue();
                c1277n.m2930y0(i, 0);
                c1277n.m2931z0((intValue >> 31) ^ (intValue << 1));
            }
            return;
        }
        c1277n.m2930y0(i, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            int intValue2 = ((Integer) list.get(i5)).intValue();
            i4 += C1277n.m2918o0((intValue2 >> 31) ^ (intValue2 << 1));
        }
        c1277n.m2931z0(i4);
        for (int i6 = 0; i6 < list.size(); i6++) {
            int intValue3 = ((Integer) list.get(i6)).intValue();
            c1277n.m2931z0((intValue3 >> 31) ^ (intValue3 << 1));
        }
    }

    /* renamed from: R */
    public static void m2809R(int i, List list, C1240O c1240o, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1277n c1277n = (C1277n) c1240o.f4464a;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                long longValue = ((Long) list.get(i3)).longValue();
                c1277n.m2921A0(i, (longValue >> 63) ^ (longValue << 1));
                i3++;
            }
            return;
        }
        c1277n.m2930y0(i, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            long longValue2 = ((Long) list.get(i5)).longValue();
            i4 += C1277n.m2920q0((longValue2 >> 63) ^ (longValue2 << 1));
        }
        c1277n.m2931z0(i4);
        while (i3 < list.size()) {
            long longValue3 = ((Long) list.get(i3)).longValue();
            c1277n.m2922B0((longValue3 >> 63) ^ (longValue3 << 1));
            i3++;
        }
    }

    /* renamed from: S */
    public static void m2810S(int i, List list, C1240O c1240o) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1240o.getClass();
        boolean z2 = list instanceof InterfaceC1234I;
        C1277n c1277n = (C1277n) c1240o.f4464a;
        if (!z2) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                String str = (String) list.get(i3);
                c1277n.m2930y0(i, 2);
                int i4 = c1277n.f4554d;
                try {
                    int m2918o0 = C1277n.m2918o0(str.length() * 3);
                    int m2918o02 = C1277n.m2918o0(str.length());
                    byte[] bArr = c1277n.f4552b;
                    int i5 = c1277n.f4553c;
                    if (m2918o02 == m2918o0) {
                        int i6 = i4 + m2918o02;
                        c1277n.f4554d = i6;
                        int mo999X = AbstractC1292u0.f4575a.mo999X(str, bArr, i6, i5 - i6);
                        c1277n.f4554d = i4;
                        c1277n.m2931z0((mo999X - i4) - m2918o02);
                        c1277n.f4554d = mo999X;
                    } else {
                        c1277n.m2931z0(AbstractC1292u0.m2979b(str));
                        int i7 = c1277n.f4554d;
                        c1277n.f4554d = AbstractC1292u0.f4575a.mo999X(str, bArr, i7, i5 - i7);
                    }
                } catch (C1290t0 e) {
                    c1277n.f4554d = i4;
                    C1277n.f4549e.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                    byte[] bytes = str.getBytes(AbstractC1229D.f4444a);
                    try {
                        c1277n.m2931z0(bytes.length);
                        c1277n.m2924s0(0, bytes.length, bytes);
                    } catch (IndexOutOfBoundsException e3) {
                        throw new C1279o(e3);
                    }
                } catch (IndexOutOfBoundsException e4) {
                    throw new C1279o(e4);
                }
            }
            return;
        }
        InterfaceC1234I interfaceC1234I = (InterfaceC1234I) list;
        for (int i8 = 0; i8 < list.size(); i8++) {
            Object mo2684b = interfaceC1234I.mo2684b(i8);
            if (mo2684b instanceof String) {
                String str2 = (String) mo2684b;
                c1277n.m2930y0(i, 2);
                int i9 = c1277n.f4554d;
                try {
                    int m2918o03 = C1277n.m2918o0(str2.length() * 3);
                    int m2918o04 = C1277n.m2918o0(str2.length());
                    byte[] bArr2 = c1277n.f4552b;
                    int i10 = c1277n.f4553c;
                    if (m2918o04 == m2918o03) {
                        int i11 = i9 + m2918o04;
                        c1277n.f4554d = i11;
                        int mo999X2 = AbstractC1292u0.f4575a.mo999X(str2, bArr2, i11, i10 - i11);
                        c1277n.f4554d = i9;
                        c1277n.m2931z0((mo999X2 - i9) - m2918o04);
                        c1277n.f4554d = mo999X2;
                    } else {
                        c1277n.m2931z0(AbstractC1292u0.m2979b(str2));
                        int i12 = c1277n.f4554d;
                        c1277n.f4554d = AbstractC1292u0.f4575a.mo999X(str2, bArr2, i12, i10 - i12);
                    }
                } catch (C1290t0 e5) {
                    c1277n.f4554d = i9;
                    C1277n.f4549e.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e5);
                    byte[] bytes2 = str2.getBytes(AbstractC1229D.f4444a);
                    try {
                        c1277n.m2931z0(bytes2.length);
                        c1277n.m2924s0(0, bytes2.length, bytes2);
                    } catch (IndexOutOfBoundsException e6) {
                        throw new C1279o(e6);
                    }
                } catch (IndexOutOfBoundsException e7) {
                    throw new C1279o(e7);
                }
            } else {
                AbstractC1269j abstractC1269j = (AbstractC1269j) mo2684b;
                c1277n.m2930y0(i, 2);
                c1277n.m2931z0(abstractC1269j.size());
                C1267i c1267i = (C1267i) abstractC1269j;
                c1277n.m2924s0(c1267i.mo2841k(), c1267i.size(), c1267i.f4517e);
            }
        }
    }

    /* renamed from: T */
    public static void m2811T(int i, List list, C1240O c1240o, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1277n c1277n = (C1277n) c1240o.f4464a;
        if (!z2) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                int intValue = ((Integer) list.get(i3)).intValue();
                c1277n.m2930y0(i, 0);
                c1277n.m2931z0(intValue);
            }
            return;
        }
        c1277n.m2930y0(i, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            i4 += C1277n.m2918o0(((Integer) list.get(i5)).intValue());
        }
        c1277n.m2931z0(i4);
        for (int i6 = 0; i6 < list.size(); i6++) {
            c1277n.m2931z0(((Integer) list.get(i6)).intValue());
        }
    }

    /* renamed from: U */
    public static void m2812U(int i, List list, C1240O c1240o, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1277n c1277n = (C1277n) c1240o.f4464a;
        int i3 = 0;
        if (!z2) {
            while (i3 < list.size()) {
                c1277n.m2921A0(i, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        c1277n.m2930y0(i, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            i4 += C1277n.m2920q0(((Long) list.get(i5)).longValue());
        }
        c1277n.m2931z0(i4);
        while (i3 < list.size()) {
            c1277n.m2922B0(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    /* renamed from: a */
    public static int m2813a(List list, int i) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C1277n.m2898U(i) * size;
    }

    /* renamed from: b */
    public static int m2814b(List list) {
        return list.size();
    }

    /* renamed from: c */
    public static int m2815c(List list, int i) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m2916m0 = C1277n.m2916m0(i) * size;
        for (int i3 = 0; i3 < list.size(); i3++) {
            m2916m0 += C1277n.m2900W((AbstractC1269j) list.get(i3));
        }
        return m2916m0;
    }

    /* renamed from: d */
    public static int m2816d(List list, int i) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1277n.m2916m0(i) * size) + m2817e(list);
    }

    /* renamed from: e */
    public static int m2817e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC1226A) {
            AbstractC1226A abstractC1226A = (AbstractC1226A) list;
            if (size <= 0) {
                return 0;
            }
            abstractC1226A.m2672i(0);
            throw null;
        }
        int i = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i += C1277n.m2908e0(((Integer) list.get(i3)).intValue());
        }
        return i;
    }

    /* renamed from: f */
    public static int m2818f(List list, int i) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C1277n.m2903Z(i) * size;
    }

    /* renamed from: g */
    public static int m2819g(List list) {
        return list.size() * 4;
    }

    /* renamed from: h */
    public static int m2820h(List list, int i) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C1277n.m2904a0(i) * size;
    }

    /* renamed from: i */
    public static int m2821i(List list) {
        return list.size() * 8;
    }

    /* renamed from: j */
    public static int m2822j(int i, List list, InterfaceC1262f0 interfaceC1262f0) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            i3 += C1277n.m2906c0(i, (AbstractC1251a) list.get(i4), interfaceC1262f0);
        }
        return i3;
    }

    /* renamed from: k */
    public static int m2823k(List list, int i) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1277n.m2916m0(i) * size) + m2824l(list);
    }

    /* renamed from: l */
    public static int m2824l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC1226A) {
            AbstractC1226A abstractC1226A = (AbstractC1226A) list;
            if (size <= 0) {
                return 0;
            }
            abstractC1226A.m2672i(0);
            throw null;
        }
        int i = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i += C1277n.m2908e0(((Integer) list.get(i3)).intValue());
        }
        return i;
    }

    /* renamed from: m */
    public static int m2825m(List list, int i) {
        if (list.size() == 0) {
            return 0;
        }
        return (C1277n.m2916m0(i) * list.size()) + m2826n(list);
    }

    /* renamed from: n */
    public static int m2826n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC1238M) {
            AbstractC1238M abstractC1238M = (AbstractC1238M) list;
            if (size <= 0) {
                return 0;
            }
            abstractC1238M.m2692i(0);
            throw null;
        }
        int i = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i += C1277n.m2920q0(((Long) list.get(i3)).longValue());
        }
        return i;
    }

    /* renamed from: o */
    public static int m2827o(int i, Object obj, InterfaceC1262f0 interfaceC1262f0) {
        int m2916m0 = C1277n.m2916m0(i);
        int mo2777b = ((AbstractC1251a) obj).mo2777b(interfaceC1262f0);
        return C1277n.m2918o0(mo2777b) + mo2777b + m2916m0;
    }

    /* renamed from: p */
    public static int m2828p(int i, List list, InterfaceC1262f0 interfaceC1262f0) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m2916m0 = C1277n.m2916m0(i) * size;
        for (int i3 = 0; i3 < size; i3++) {
            int mo2777b = ((AbstractC1251a) list.get(i3)).mo2777b(interfaceC1262f0);
            m2916m0 += C1277n.m2918o0(mo2777b) + mo2777b;
        }
        return m2916m0;
    }

    /* renamed from: q */
    public static int m2829q(List list, int i) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1277n.m2916m0(i) * size) + m2830r(list);
    }

    /* renamed from: r */
    public static int m2830r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC1226A) {
            AbstractC1226A abstractC1226A = (AbstractC1226A) list;
            if (size <= 0) {
                return 0;
            }
            abstractC1226A.m2672i(0);
            throw null;
        }
        int i = 0;
        for (int i3 = 0; i3 < size; i3++) {
            int intValue = ((Integer) list.get(i3)).intValue();
            i += C1277n.m2918o0((intValue >> 31) ^ (intValue << 1));
        }
        return i;
    }

    /* renamed from: s */
    public static int m2831s(List list, int i) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1277n.m2916m0(i) * size) + m2832t(list);
    }

    /* renamed from: t */
    public static int m2832t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC1238M) {
            AbstractC1238M abstractC1238M = (AbstractC1238M) list;
            if (size <= 0) {
                return 0;
            }
            abstractC1238M.m2692i(0);
            throw null;
        }
        int i = 0;
        for (int i3 = 0; i3 < size; i3++) {
            long longValue = ((Long) list.get(i3)).longValue();
            i += C1277n.m2920q0((longValue >> 63) ^ (longValue << 1));
        }
        return i;
    }

    /* renamed from: u */
    public static int m2833u(List list, int i) {
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        int m2916m0 = C1277n.m2916m0(i) * size;
        if (list instanceof InterfaceC1234I) {
            InterfaceC1234I interfaceC1234I = (InterfaceC1234I) list;
            while (i3 < size) {
                Object mo2684b = interfaceC1234I.mo2684b(i3);
                m2916m0 = (mo2684b instanceof AbstractC1269j ? C1277n.m2900W((AbstractC1269j) mo2684b) : C1277n.m2915l0((String) mo2684b)) + m2916m0;
                i3++;
            }
        } else {
            while (i3 < size) {
                Object obj = list.get(i3);
                m2916m0 = (obj instanceof AbstractC1269j ? C1277n.m2900W((AbstractC1269j) obj) : C1277n.m2915l0((String) obj)) + m2916m0;
                i3++;
            }
        }
        return m2916m0;
    }

    /* renamed from: v */
    public static int m2834v(List list, int i) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1277n.m2916m0(i) * size) + m2835w(list);
    }

    /* renamed from: w */
    public static int m2835w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC1226A) {
            AbstractC1226A abstractC1226A = (AbstractC1226A) list;
            if (size <= 0) {
                return 0;
            }
            abstractC1226A.m2672i(0);
            throw null;
        }
        int i = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i += C1277n.m2918o0(((Integer) list.get(i3)).intValue());
        }
        return i;
    }

    /* renamed from: x */
    public static int m2836x(List list, int i) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1277n.m2916m0(i) * size) + m2837y(list);
    }

    /* renamed from: y */
    public static int m2837y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC1238M) {
            AbstractC1238M abstractC1238M = (AbstractC1238M) list;
            if (size <= 0) {
                return 0;
            }
            abstractC1238M.m2692i(0);
            throw null;
        }
        int i = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i += C1277n.m2920q0(((Long) list.get(i3)).longValue());
        }
        return i;
    }

    /* renamed from: z */
    public static Object m2838z(Object obj, int i, List list, Object obj2, C1270j0 c1270j0) {
        return obj2;
    }
}
