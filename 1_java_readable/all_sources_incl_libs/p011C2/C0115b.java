package p011C2;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC1547i;
import p015D2.AbstractC0170c;
import p062Q2.C0686h;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;

/* renamed from: C2.b */
/* loaded from: classes.dex */
public final class C0115b {

    /* renamed from: a */
    public static final C0115b f397a = new C0115b();

    /* renamed from: b */
    public static final C0115b f398b = new C0115b();

    /* renamed from: c */
    public static final C0115b f399c = new C0115b();

    /* renamed from: a */
    public static final C0120g m257a(C0115b c0115b, String str) {
        C0120g c0120g = new C0120g(str);
        C0120g.f423d.put(str, c0120g);
        return c0120g;
    }

    /* renamed from: b */
    public static String m258b(String str, int i, int i3, String str2, boolean z2, boolean z3, boolean z4, boolean z5, int i4) {
        int i5 = (i4 & 1) != 0 ? 0 : i;
        int length = (i4 & 2) != 0 ? str.length() : i3;
        boolean z6 = (i4 & 8) != 0 ? false : z2;
        boolean z7 = (i4 & 16) != 0 ? false : z3;
        boolean z8 = (i4 & 32) != 0 ? false : z4;
        boolean z9 = (i4 & 64) == 0 ? z5 : false;
        AbstractC1547i.m3505e("<this>", str);
        int i6 = i5;
        while (i6 < length) {
            int codePointAt = str.codePointAt(i6);
            int i7 = 32;
            int i8 = 128;
            if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && !z9) || AbstractC2049j.m4277H0(str2, (char) codePointAt) || ((codePointAt == 37 && (!z6 || (z7 && !m259d(str, i6, length)))) || (codePointAt == 43 && z8)))) {
                C0686h c0686h = new C0686h();
                c0686h.m1462E(str, i5, i6);
                C0686h c0686h2 = null;
                while (i6 < length) {
                    int codePointAt2 = str.codePointAt(i6);
                    if (!z6 || (codePointAt2 != 9 && codePointAt2 != 10 && codePointAt2 != 12 && codePointAt2 != 13)) {
                        if (codePointAt2 == 43 && z8) {
                            c0686h.m1461D(z6 ? "+" : "%2B");
                        } else if (codePointAt2 < i7 || codePointAt2 == 127 || ((codePointAt2 >= i8 && !z9) || AbstractC2049j.m4277H0(str2, (char) codePointAt2) || (codePointAt2 == 37 && (!z6 || (z7 && !m259d(str, i6, length)))))) {
                            if (c0686h2 == null) {
                                c0686h2 = new C0686h();
                            }
                            c0686h2.m1463F(codePointAt2);
                            while (!c0686h2.m1464a()) {
                                byte m1471k = c0686h2.m1471k();
                                c0686h.m1486z(37);
                                char[] cArr = C0129p.f480j;
                                c0686h.m1486z(cArr[((m1471k & 255) >> 4) & 15]);
                                c0686h.m1486z(cArr[m1471k & 15]);
                            }
                        } else {
                            c0686h.m1463F(codePointAt2);
                        }
                    }
                    i6 += Character.charCount(codePointAt2);
                    i7 = 32;
                    i8 = 128;
                }
                return c0686h.m1478r();
            }
            i6 += Character.charCount(codePointAt);
        }
        String substring = str.substring(i5, length);
        AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring);
        return substring;
    }

    /* renamed from: d */
    public static boolean m259d(String str, int i, int i3) {
        int i4 = i + 2;
        return i4 < i3 && str.charAt(i) == '%' && AbstractC0170c.m381r(str.charAt(i + 1)) != -1 && AbstractC0170c.m381r(str.charAt(i4)) != -1;
    }

    /* renamed from: e */
    public static String m260e(String str, int i, int i3, boolean z2, int i4) {
        int i5;
        if ((i4 & 1) != 0) {
            i = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = str.length();
        }
        if ((i4 & 4) != 0) {
            z2 = false;
        }
        AbstractC1547i.m3505e("<this>", str);
        int i6 = i;
        while (i6 < i3) {
            char charAt = str.charAt(i6);
            if (charAt == '%' || (charAt == '+' && z2)) {
                C0686h c0686h = new C0686h();
                c0686h.m1462E(str, i, i6);
                while (i6 < i3) {
                    int codePointAt = str.codePointAt(i6);
                    if (codePointAt != 37 || (i5 = i6 + 2) >= i3) {
                        if (codePointAt == 43 && z2) {
                            c0686h.m1486z(32);
                            i6++;
                        }
                        c0686h.m1463F(codePointAt);
                        i6 += Character.charCount(codePointAt);
                    } else {
                        int m381r = AbstractC0170c.m381r(str.charAt(i6 + 1));
                        int m381r2 = AbstractC0170c.m381r(str.charAt(i5));
                        if (m381r != -1 && m381r2 != -1) {
                            c0686h.m1486z((m381r << 4) + m381r2);
                            i6 = Character.charCount(codePointAt) + i5;
                        }
                        c0686h.m1463F(codePointAt);
                        i6 += Character.charCount(codePointAt);
                    }
                }
                return c0686h.m1478r();
            }
            i6++;
        }
        String substring = str.substring(i, i3);
        AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring);
        return substring;
    }

    /* renamed from: f */
    public static ArrayList m261f(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int m4283N0 = AbstractC2049j.m4283N0(str, '&', i, false, 4);
            if (m4283N0 == -1) {
                m4283N0 = str.length();
            }
            int m4283N02 = AbstractC2049j.m4283N0(str, '=', i, false, 4);
            if (m4283N02 == -1 || m4283N02 > m4283N0) {
                String substring = str.substring(i, m4283N0);
                AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring);
                arrayList.add(substring);
                arrayList.add(null);
            } else {
                String substring2 = str.substring(i, m4283N02);
                AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring2);
                arrayList.add(substring2);
                String substring3 = str.substring(m4283N02 + 1, m4283N0);
                AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring3);
                arrayList.add(substring3);
            }
            i = m4283N0 + 1;
        }
        return arrayList;
    }

    /* renamed from: c */
    public synchronized C0120g m262c(String str) {
        C0120g c0120g;
        String str2;
        try {
            AbstractC1547i.m3505e("javaName", str);
            LinkedHashMap linkedHashMap = C0120g.f423d;
            c0120g = (C0120g) linkedHashMap.get(str);
            if (c0120g == null) {
                if (AbstractC2057r.m4312D0(str, "TLS_", false)) {
                    String substring = str.substring(4);
                    AbstractC1547i.m3504d("this as java.lang.String).substring(startIndex)", substring);
                    str2 = "SSL_".concat(substring);
                } else if (AbstractC2057r.m4312D0(str, "SSL_", false)) {
                    String substring2 = str.substring(4);
                    AbstractC1547i.m3504d("this as java.lang.String).substring(startIndex)", substring2);
                    str2 = "TLS_".concat(substring2);
                } else {
                    str2 = str;
                }
                c0120g = (C0120g) linkedHashMap.get(str2);
                if (c0120g == null) {
                    c0120g = new C0120g(str);
                }
                linkedHashMap.put(str, c0120g);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c0120g;
    }
}
