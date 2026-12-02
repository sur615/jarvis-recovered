package p062Q2;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import kotlin.jvm.internal.AbstractC1547i;
import p163s2.AbstractC2049j;

/* renamed from: Q2.b */
/* loaded from: classes.dex */
public abstract class AbstractC0680b {

    /* renamed from: a */
    public static final C0685g f2283a = new C0685g();

    /* renamed from: a */
    public static final boolean m1447a(int i, int i3, int i4, byte[] bArr, byte[] bArr2) {
        AbstractC1547i.m3505e("a", bArr);
        AbstractC1547i.m3505e("b", bArr2);
        for (int i5 = 0; i5 < i4; i5++) {
            if (bArr[i5 + i] != bArr2[i5 + i3]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static C0684f m1448b() {
        C0684f c0684f = C0684f.f2294l;
        AbstractC1547i.m3502b(c0684f);
        C0684f c0684f2 = c0684f.f2296f;
        if (c0684f2 == null) {
            long nanoTime = System.nanoTime();
            C0684f.f2291i.await(C0684f.f2292j, TimeUnit.MILLISECONDS);
            C0684f c0684f3 = C0684f.f2294l;
            AbstractC1547i.m3502b(c0684f3);
            if (c0684f3.f2296f != null || System.nanoTime() - nanoTime < C0684f.f2293k) {
                return null;
            }
            return C0684f.f2294l;
        }
        long nanoTime2 = c0684f2.f2297g - System.nanoTime();
        if (nanoTime2 > 0) {
            C0684f.f2291i.await(nanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        C0684f c0684f4 = C0684f.f2294l;
        AbstractC1547i.m3502b(c0684f4);
        c0684f4.f2296f = c0684f2.f2296f;
        c0684f2.f2296f = null;
        return c0684f2;
    }

    /* renamed from: c */
    public static void m1449c(long j, C0686h c0686h, int i, ArrayList arrayList, int i3, int i4, ArrayList arrayList2) {
        int i5;
        int i6;
        int i7;
        int i8;
        C0686h c0686h2;
        int i9 = i;
        if (i3 >= i4) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        for (int i10 = i3; i10 < i4; i10++) {
            if (((C0689k) arrayList.get(i10)).mo1489c() < i9) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        C0689k c0689k = (C0689k) arrayList.get(i3);
        C0689k c0689k2 = (C0689k) arrayList.get(i4 - 1);
        int i11 = -1;
        if (i9 == c0689k.mo1489c()) {
            int intValue = ((Number) arrayList2.get(i3)).intValue();
            int i12 = i3 + 1;
            C0689k c0689k3 = (C0689k) arrayList.get(i12);
            i5 = i12;
            i6 = intValue;
            c0689k = c0689k3;
        } else {
            i5 = i3;
            i6 = -1;
        }
        if (c0689k.mo1492f(i9) == c0689k2.mo1492f(i9)) {
            int min = Math.min(c0689k.mo1489c(), c0689k2.mo1489c());
            int i13 = 0;
            for (int i14 = i9; i14 < min && c0689k.mo1492f(i14) == c0689k2.mo1492f(i14); i14++) {
                i13++;
            }
            long j3 = 4;
            long j4 = (c0686h.f2306c / j3) + j + 2 + i13 + 1;
            c0686h.m1459B(-i13);
            c0686h.m1459B(i6);
            int i15 = i13 + i9;
            while (i9 < i15) {
                c0686h.m1459B(c0689k.mo1492f(i9) & 255);
                i9++;
            }
            if (i5 + 1 == i4) {
                if (i15 != ((C0689k) arrayList.get(i5)).mo1489c()) {
                    throw new IllegalStateException("Check failed.");
                }
                c0686h.m1459B(((Number) arrayList2.get(i5)).intValue());
                return;
            } else {
                C0686h c0686h3 = new C0686h();
                c0686h.m1459B(((int) ((c0686h3.f2306c / j3) + j4)) * (-1));
                m1449c(j4, c0686h3, i15, arrayList, i5, i4, arrayList2);
                c0686h.m1485y(c0686h3);
                return;
            }
        }
        int i16 = 1;
        for (int i17 = i5 + 1; i17 < i4; i17++) {
            if (((C0689k) arrayList.get(i17 - 1)).mo1492f(i9) != ((C0689k) arrayList.get(i17)).mo1492f(i9)) {
                i16++;
            }
        }
        long j5 = 4;
        long j6 = (c0686h.f2306c / j5) + j + 2 + (i16 * 2);
        c0686h.m1459B(i16);
        c0686h.m1459B(i6);
        for (int i18 = i5; i18 < i4; i18++) {
            int mo1492f = ((C0689k) arrayList.get(i18)).mo1492f(i9);
            if (i18 == i5 || mo1492f != ((C0689k) arrayList.get(i18 - 1)).mo1492f(i9)) {
                c0686h.m1459B(mo1492f & 255);
            }
        }
        C0686h c0686h4 = new C0686h();
        int i19 = i5;
        while (i19 < i4) {
            byte mo1492f2 = ((C0689k) arrayList.get(i19)).mo1492f(i9);
            int i20 = i19 + 1;
            int i21 = i20;
            while (true) {
                if (i21 >= i4) {
                    i7 = i4;
                    break;
                } else {
                    if (mo1492f2 != ((C0689k) arrayList.get(i21)).mo1492f(i9)) {
                        i7 = i21;
                        break;
                    }
                    i21++;
                }
            }
            if (i20 == i7 && i9 + 1 == ((C0689k) arrayList.get(i19)).mo1489c()) {
                c0686h.m1459B(((Number) arrayList2.get(i19)).intValue());
                i8 = i7;
                c0686h2 = c0686h4;
            } else {
                c0686h.m1459B(((int) ((c0686h4.f2306c / j5) + j6)) * i11);
                i8 = i7;
                c0686h2 = c0686h4;
                m1449c(j6, c0686h4, i9 + 1, arrayList, i19, i7, arrayList2);
            }
            c0686h4 = c0686h2;
            i19 = i8;
            i11 = -1;
        }
        c0686h.m1485y(c0686h4);
    }

    /* renamed from: d */
    public static final void m1450d(long j, long j3, long j4) {
        if ((j3 | j4) < 0 || j3 > j || j - j3 < j4) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j3 + " byteCount=" + j4);
        }
    }

    /* renamed from: e */
    public static final boolean m1451e(AssertionError assertionError) {
        Logger logger = AbstractC0693o.f2321a;
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        return message != null ? AbstractC2049j.m4276G0(message, "getsockname failed", false) : false;
    }

    /* renamed from: f */
    public static final C0682d m1452f(Socket socket) {
        Logger logger = AbstractC0693o.f2321a;
        C0701w c0701w = new C0701w(socket);
        OutputStream outputStream = socket.getOutputStream();
        AbstractC1547i.m3504d("getOutputStream(...)", outputStream);
        return new C0682d(c0701w, new C0682d(outputStream, c0701w));
    }

    /* renamed from: g */
    public static final C0683e m1453g(Socket socket) {
        Logger logger = AbstractC0693o.f2321a;
        C0701w c0701w = new C0701w(socket);
        InputStream inputStream = socket.getInputStream();
        AbstractC1547i.m3504d("getInputStream(...)", inputStream);
        return new C0683e(c0701w, 0, new C0683e(inputStream, 1, c0701w));
    }
}
