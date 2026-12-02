package p019E2;

import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC1547i;
import p011C2.C0116c;
import p011C2.C0127n;
import p011C2.C0135v;
import p011C2.C0136w;
import p011C2.C0137x;
import p011C2.EnumC0134u;
import p011C2.InterfaceC0130q;
import p015D2.AbstractC0170c;
import p027G2.C0258j;
import p031H2.C0326g;
import p034I1.C0338g;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;

/* renamed from: E2.b */
/* loaded from: classes.dex */
public final class C0196b implements InterfaceC0130q {
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02eb, code lost:
    
        if (p163s2.AbstractC2057r.m4312D0(r8, "1", false) != false) goto L126;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0142 A[SYNTHETIC] */
    @Override // p011C2.InterfaceC0130q
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0136w mo291a(C0326g c0326g) {
        C0197c c0197c;
        C0197c c0197c2;
        String str;
        int i;
        C0197c c0197c3;
        C0127n c0127n;
        int i3;
        int i4;
        String str2;
        int i5;
        System.currentTimeMillis();
        C0338g c0338g = c0326g.f1127e;
        C0197c c0197c4 = new C0197c(c0338g, 0, (Object) null);
        C0116c c0116c = (C0116c) c0338g.f1175g;
        if (c0116c == null) {
            int i6 = C0116c.f400n;
            C0127n c0127n2 = (C0127n) c0338g.f1173e;
            int size = c0127n2.size();
            String str3 = null;
            int i7 = 0;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = false;
            boolean z10 = true;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            while (i7 < size) {
                String m278g = c0127n2.m278g(i7);
                String m280i = c0127n2.m280i(i7);
                if (AbstractC2057r.m4316z0(m278g, "Cache-Control")) {
                    if (str3 == null) {
                        str3 = m280i;
                        i = 0;
                        while (i < m280i.length()) {
                            int length = m280i.length();
                            int i12 = i;
                            while (true) {
                                if (i12 >= length) {
                                    c0197c3 = c0197c4;
                                    i12 = m280i.length();
                                    break;
                                }
                                int i13 = length;
                                c0197c3 = c0197c4;
                                if (AbstractC2049j.m4277H0("=,;", m280i.charAt(i12))) {
                                    break;
                                }
                                i12++;
                                length = i13;
                                c0197c4 = c0197c3;
                            }
                            String substring = m280i.substring(i, i12);
                            AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring);
                            String obj = AbstractC2049j.m4303h1(substring).toString();
                            if (i12 != m280i.length()) {
                                c0127n = c0127n2;
                                if (m280i.charAt(i12) != ',' && m280i.charAt(i12) != ';') {
                                    int i14 = i12 + 1;
                                    byte[] bArr = AbstractC0170c.f640a;
                                    int length2 = m280i.length();
                                    while (true) {
                                        if (i14 >= length2) {
                                            i5 = 1;
                                            i14 = m280i.length();
                                            break;
                                        }
                                        char charAt = m280i.charAt(i14);
                                        int i15 = length2;
                                        if (charAt != ' ' && charAt != '\t') {
                                            i5 = 1;
                                            break;
                                        }
                                        i14++;
                                        length2 = i15;
                                    }
                                    if (i14 < m280i.length()) {
                                        i3 = size;
                                        if (m280i.charAt(i14) == '\"') {
                                            int i16 = i14 + i5;
                                            int m4283N0 = AbstractC2049j.m4283N0(m280i, '\"', i16, false, 4);
                                            String substring2 = m280i.substring(i16, m4283N0);
                                            AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring2);
                                            i4 = m4283N0 + 1;
                                            str2 = substring2;
                                            if ("no-cache".equalsIgnoreCase(obj)) {
                                                i = i4;
                                                c0127n2 = c0127n;
                                                c0197c4 = c0197c3;
                                                size = i3;
                                                z2 = true;
                                            } else if ("no-store".equalsIgnoreCase(obj)) {
                                                i = i4;
                                                c0127n2 = c0127n;
                                                c0197c4 = c0197c3;
                                                size = i3;
                                                z3 = true;
                                            } else {
                                                if ("max-age".equalsIgnoreCase(obj)) {
                                                    i8 = AbstractC0170c.m388y(-1, str2);
                                                } else if ("s-maxage".equalsIgnoreCase(obj)) {
                                                    i9 = AbstractC0170c.m388y(-1, str2);
                                                } else if ("private".equalsIgnoreCase(obj)) {
                                                    i = i4;
                                                    c0127n2 = c0127n;
                                                    c0197c4 = c0197c3;
                                                    size = i3;
                                                    z4 = true;
                                                } else if ("public".equalsIgnoreCase(obj)) {
                                                    i = i4;
                                                    c0127n2 = c0127n;
                                                    c0197c4 = c0197c3;
                                                    size = i3;
                                                    z5 = true;
                                                } else if ("must-revalidate".equalsIgnoreCase(obj)) {
                                                    i = i4;
                                                    c0127n2 = c0127n;
                                                    c0197c4 = c0197c3;
                                                    size = i3;
                                                    z6 = true;
                                                } else if ("max-stale".equalsIgnoreCase(obj)) {
                                                    i10 = AbstractC0170c.m388y(Integer.MAX_VALUE, str2);
                                                } else if ("min-fresh".equalsIgnoreCase(obj)) {
                                                    i11 = AbstractC0170c.m388y(-1, str2);
                                                } else if ("only-if-cached".equalsIgnoreCase(obj)) {
                                                    i = i4;
                                                    c0127n2 = c0127n;
                                                    c0197c4 = c0197c3;
                                                    size = i3;
                                                    z7 = true;
                                                } else if ("no-transform".equalsIgnoreCase(obj)) {
                                                    i = i4;
                                                    c0127n2 = c0127n;
                                                    c0197c4 = c0197c3;
                                                    size = i3;
                                                    z8 = true;
                                                } else if ("immutable".equalsIgnoreCase(obj)) {
                                                    i = i4;
                                                    c0127n2 = c0127n;
                                                    c0197c4 = c0197c3;
                                                    size = i3;
                                                    z9 = true;
                                                }
                                                i = i4;
                                                c0127n2 = c0127n;
                                                c0197c4 = c0197c3;
                                                size = i3;
                                            }
                                        }
                                    } else {
                                        i3 = size;
                                    }
                                    int length3 = m280i.length();
                                    i4 = i14;
                                    while (true) {
                                        if (i4 >= length3) {
                                            i4 = m280i.length();
                                            break;
                                        }
                                        int i17 = length3;
                                        if (AbstractC2049j.m4277H0(",;", m280i.charAt(i4))) {
                                            break;
                                        }
                                        i4++;
                                        length3 = i17;
                                    }
                                    String substring3 = m280i.substring(i14, i4);
                                    AbstractC1547i.m3504d("this as java.lang.String…ing(startIndex, endIndex)", substring3);
                                    str2 = AbstractC2049j.m4303h1(substring3).toString();
                                    if ("no-cache".equalsIgnoreCase(obj)) {
                                    }
                                }
                            } else {
                                c0127n = c0127n2;
                            }
                            i3 = size;
                            i4 = i12 + 1;
                            str2 = null;
                            if ("no-cache".equalsIgnoreCase(obj)) {
                            }
                        }
                        i7++;
                        c0127n2 = c0127n2;
                        c0197c4 = c0197c4;
                        size = size;
                    }
                } else if (!AbstractC2057r.m4316z0(m278g, "Pragma")) {
                    i7++;
                    c0127n2 = c0127n2;
                    c0197c4 = c0197c4;
                    size = size;
                }
                z10 = false;
                i = 0;
                while (i < m280i.length()) {
                }
                i7++;
                c0127n2 = c0127n2;
                c0197c4 = c0197c4;
                size = size;
            }
            c0197c = c0197c4;
            c0116c = new C0116c(z2, z3, i8, i9, z4, z5, z6, i10, i11, z7, z8, z9, !z10 ? null : str3);
            c0338g.f1175g = c0116c;
        } else {
            c0197c = c0197c4;
        }
        if (c0116c.f410j) {
            Object obj2 = null;
            c0197c2 = new C0197c(obj2, 0, obj2);
        } else {
            c0197c2 = c0197c;
        }
        C0258j c0258j = c0326g.f1123a;
        C0338g c0338g2 = (C0338g) c0197c2.f709c;
        C0136w c0136w = (C0136w) c0197c2.f710d;
        if (c0338g2 == null && c0136w == null) {
            C0136w c0136w2 = new C0136w(c0338g, EnumC0134u.f551d, "Unsatisfiable Request (only-if-cached)", 504, null, new C0127n((String[]) new ArrayList(20).toArray(new String[0])), AbstractC0170c.f642c, null, null, null, -1L, System.currentTimeMillis(), null);
            AbstractC1547i.m3505e("call", c0258j);
            return c0136w2;
        }
        if (c0338g2 == null) {
            AbstractC1547i.m3502b(c0136w);
            C0135v m299f = c0136w.m299f();
            C0136w m452a = C0195a.m452a(c0136w);
            C0135v.m295b(m452a, "cacheResponse");
            m299f.f566i = m452a;
            C0136w m296a = m299f.m296a();
            AbstractC1547i.m3505e("call", c0258j);
            return m296a;
        }
        if (c0136w != null) {
            AbstractC1547i.m3505e("call", c0258j);
        }
        C0136w m713b = c0326g.m713b(c0338g2);
        String str4 = "networkResponse";
        if (c0136w != null) {
            if (m713b.f574e == 304) {
                C0135v m299f2 = c0136w.m299f();
                C0127n c0127n3 = m713b.f576g;
                ArrayList arrayList = new ArrayList(20);
                C0127n c0127n4 = c0136w.f576g;
                int size2 = c0127n4.size();
                int i18 = 0;
                while (i18 < size2) {
                    String m278g2 = c0127n4.m278g(i18);
                    int i19 = size2;
                    String m280i2 = c0127n4.m280i(i18);
                    C0127n c0127n5 = c0127n4;
                    if ("Warning".equalsIgnoreCase(m278g2)) {
                        str = str4;
                    } else {
                        str = str4;
                    }
                    if ("Content-Length".equalsIgnoreCase(m278g2) || "Content-Encoding".equalsIgnoreCase(m278g2) || "Content-Type".equalsIgnoreCase(m278g2) || !C0195a.m453b(m278g2) || c0127n3.m277f(m278g2) == null) {
                        AbstractC1547i.m3505e("name", m278g2);
                        AbstractC1547i.m3505e("value", m280i2);
                        arrayList.add(m278g2);
                        arrayList.add(AbstractC2049j.m4303h1(m280i2).toString());
                    }
                    i18++;
                    size2 = i19;
                    c0127n4 = c0127n5;
                    str4 = str;
                }
                String str5 = str4;
                int size3 = c0127n3.size();
                for (int i20 = 0; i20 < size3; i20++) {
                    String m278g3 = c0127n3.m278g(i20);
                    if (!"Content-Length".equalsIgnoreCase(m278g3) && !"Content-Encoding".equalsIgnoreCase(m278g3) && !"Content-Type".equalsIgnoreCase(m278g3) && C0195a.m453b(m278g3)) {
                        String m280i3 = c0127n3.m280i(i20);
                        AbstractC1547i.m3505e("name", m278g3);
                        AbstractC1547i.m3505e("value", m280i3);
                        arrayList.add(m278g3);
                        arrayList.add(AbstractC2049j.m4303h1(m280i3).toString());
                    }
                }
                m299f2.f563f = new C0127n((String[]) arrayList.toArray(new String[0])).m279h();
                m299f2.f568k = m713b.f581l;
                m299f2.f569l = m713b.f582m;
                C0136w m452a2 = C0195a.m452a(c0136w);
                C0135v.m295b(m452a2, "cacheResponse");
                m299f2.f566i = m452a2;
                C0136w m452a3 = C0195a.m452a(m713b);
                C0135v.m295b(m452a3, str5);
                m299f2.f565h = m452a3;
                m299f2.m296a();
                C0137x c0137x = m713b.f577h;
                AbstractC1547i.m3502b(c0137x);
                c0137x.close();
                AbstractC1547i.m3502b(null);
                throw null;
            }
            C0137x c0137x2 = c0136w.f577h;
            if (c0137x2 != null) {
                AbstractC0170c.m366c(c0137x2);
            }
        }
        C0135v m299f3 = m713b.m299f();
        C0136w m452a4 = C0195a.m452a(c0136w);
        C0135v.m295b(m452a4, "cacheResponse");
        m299f3.f566i = m452a4;
        C0136w m452a5 = C0195a.m452a(m713b);
        C0135v.m295b(m452a5, "networkResponse");
        m299f3.f565h = m452a5;
        return m299f3.m296a();
    }
}
