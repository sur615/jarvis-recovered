package p179x;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p176w.AbstractC2245i;
import p176w.C2239c;
import p176w.C2240d;
import p176w.C2241e;
import p176w.C2244h;
import p187z.C2382f;

/* renamed from: x.h */
/* loaded from: classes.dex */
public abstract class AbstractC2278h {

    /* renamed from: a */
    public static final C2272b f7622a = new C2272b();

    /* renamed from: a */
    public static boolean m4770a(C2240d c2240d) {
        int[] iArr = c2240d.f7417p0;
        int i = iArr[0];
        int i3 = iArr[1];
        C2240d c2240d2 = c2240d.f7379T;
        C2241e c2241e = c2240d2 != null ? (C2241e) c2240d2 : null;
        if (c2241e != null) {
            int i4 = c2241e.f7417p0[0];
        }
        if (c2241e != null) {
            int i5 = c2241e.f7417p0[1];
        }
        boolean z2 = i == 1 || c2240d.mo4649A() || i == 2 || (i == 3 && c2240d.f7419r == 0 && c2240d.f7382W == 0.0f && c2240d.m4699t(0)) || (i == 3 && c2240d.f7419r == 1 && c2240d.m4700u(0, c2240d.m4696q()));
        boolean z3 = i3 == 1 || c2240d.mo4650B() || i3 == 2 || (i3 == 3 && c2240d.f7420s == 0 && c2240d.f7382W == 0.0f && c2240d.m4699t(1)) || (i3 == 3 && c2240d.f7420s == 1 && c2240d.m4700u(1, c2240d.m4692k()));
        if (c2240d.f7382W <= 0.0f || !(z2 || z3)) {
            return z2 && z3;
        }
        return true;
    }

    /* renamed from: b */
    public static C2284n m4771b(C2240d c2240d, int i, ArrayList arrayList, C2284n c2284n) {
        int i3;
        int i4 = i == 0 ? c2240d.f7413n0 : c2240d.f7415o0;
        if (i4 != -1 && (c2284n == null || i4 != c2284n.f7630b)) {
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList.size()) {
                    break;
                }
                C2284n c2284n2 = (C2284n) arrayList.get(i5);
                if (c2284n2.f7630b == i4) {
                    if (c2284n != null) {
                        c2284n.m4788c(i, c2284n2);
                        arrayList.remove(c2284n);
                    }
                    c2284n = c2284n2;
                } else {
                    i5++;
                }
            }
        } else if (i4 != -1) {
            return c2284n;
        }
        if (c2284n == null) {
            if (c2240d instanceof AbstractC2245i) {
                AbstractC2245i abstractC2245i = (AbstractC2245i) c2240d;
                int i6 = 0;
                while (true) {
                    if (i6 >= abstractC2245i.f7511r0) {
                        i3 = -1;
                        break;
                    }
                    C2240d c2240d2 = abstractC2245i.f7510q0[i6];
                    if ((i == 0 && (i3 = c2240d2.f7413n0) != -1) || (i == 1 && (i3 = c2240d2.f7415o0) != -1)) {
                        break;
                    }
                    i6++;
                }
                if (i3 != -1) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= arrayList.size()) {
                            break;
                        }
                        C2284n c2284n3 = (C2284n) arrayList.get(i7);
                        if (c2284n3.f7630b == i3) {
                            c2284n = c2284n3;
                            break;
                        }
                        i7++;
                    }
                }
            }
            if (c2284n == null) {
                c2284n = new C2284n();
                c2284n.f7629a = new ArrayList();
                c2284n.f7632d = null;
                c2284n.f7633e = -1;
                int i8 = C2284n.f7628f;
                C2284n.f7628f = i8 + 1;
                c2284n.f7630b = i8;
                c2284n.f7631c = i;
            }
            arrayList.add(c2284n);
        }
        ArrayList arrayList2 = c2284n.f7629a;
        if (!arrayList2.contains(c2240d)) {
            arrayList2.add(c2240d);
            if (c2240d instanceof C2244h) {
                C2244h c2244h = (C2244h) c2240d;
                c2244h.f7507t0.m4657c(c2244h.f7508u0 == 0 ? 1 : 0, arrayList, c2284n);
            }
            int i9 = c2284n.f7630b;
            if (i == 0) {
                c2240d.f7413n0 = i9;
                c2240d.f7368I.m4657c(i, arrayList, c2284n);
                c2240d.f7370K.m4657c(i, arrayList, c2284n);
            } else {
                c2240d.f7415o0 = i9;
                c2240d.f7369J.m4657c(i, arrayList, c2284n);
                c2240d.f7372M.m4657c(i, arrayList, c2284n);
                c2240d.f7371L.m4657c(i, arrayList, c2284n);
            }
            c2240d.f7375P.m4657c(i, arrayList, c2284n);
        }
        return c2284n;
    }

    /* renamed from: c */
    public static void m4772c(int i, C2240d c2240d, C2382f c2382f, boolean z2) {
        C2239c c2239c;
        C2239c c2239c2;
        C2239c c2239c3;
        C2239c c2239c4;
        if (c2240d.f7410m) {
            return;
        }
        if (!(c2240d instanceof C2241e) && c2240d.m4705z() && m4770a(c2240d)) {
            C2241e.m4706V(c2240d, c2382f, new C2272b());
        }
        C2239c mo4690i = c2240d.mo4690i(2);
        C2239c mo4690i2 = c2240d.mo4690i(4);
        int m4658d = mo4690i.m4658d();
        int m4658d2 = mo4690i2.m4658d();
        HashSet hashSet = mo4690i.f7351a;
        char c3 = 0;
        if (hashSet != null && mo4690i.f7353c) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                C2239c c2239c5 = (C2239c) it.next();
                C2240d c2240d2 = c2239c5.f7354d;
                int i3 = i + 1;
                boolean m4770a = m4770a(c2240d2);
                if (c2240d2.m4705z() && m4770a) {
                    C2241e.m4706V(c2240d2, c2382f, new C2272b());
                }
                C2239c c2239c6 = c2240d2.f7368I;
                C2239c c2239c7 = c2240d2.f7370K;
                char c4 = ((c2239c5 == c2239c6 && (c2239c4 = c2239c7.f7356f) != null && c2239c4.f7353c) || (c2239c5 == c2239c7 && (c2239c3 = c2239c6.f7356f) != null && c2239c3.f7353c)) ? (char) 1 : c3;
                int i4 = c2240d2.f7417p0[c3];
                if (i4 != 3 || m4770a) {
                    if (!c2240d2.m4705z()) {
                        if (c2239c5 == c2239c6 && c2239c7.f7356f == null) {
                            int m4659e = c2239c6.m4659e() + m4658d;
                            c2240d2.m4676J(m4659e, c2240d2.m4696q() + m4659e);
                            m4772c(i3, c2240d2, c2382f, z2);
                        } else if (c2239c5 == c2239c7 && c2239c6.f7356f == null) {
                            int m4659e2 = m4658d - c2239c7.m4659e();
                            c2240d2.m4676J(m4659e2 - c2240d2.m4696q(), m4659e2);
                            m4772c(i3, c2240d2, c2382f, z2);
                        } else if (c4 != 0 && !c2240d2.m4703x()) {
                            m4773d(i3, c2240d2, c2382f, z2);
                        }
                    }
                } else if (i4 == 3 && c2240d2.f7423v >= 0 && c2240d2.f7422u >= 0 && ((c2240d2.f7399g0 == 8 || (c2240d2.f7419r == 0 && c2240d2.f7382W == 0.0f)) && !c2240d2.m4703x() && !c2240d2.f7365F && c4 != 0 && !c2240d2.m4703x())) {
                    m4774e(i3, c2240d, c2382f, c2240d2, z2);
                }
                c3 = 0;
            }
        }
        if (c2240d instanceof C2244h) {
            return;
        }
        HashSet hashSet2 = mo4690i2.f7351a;
        if (hashSet2 != null && mo4690i2.f7353c) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                C2239c c2239c8 = (C2239c) it2.next();
                C2240d c2240d3 = c2239c8.f7354d;
                int i5 = i + 1;
                boolean m4770a2 = m4770a(c2240d3);
                if (c2240d3.m4705z() && m4770a2) {
                    C2241e.m4706V(c2240d3, c2382f, new C2272b());
                }
                C2239c c2239c9 = c2240d3.f7368I;
                C2239c c2239c10 = c2240d3.f7370K;
                boolean z3 = (c2239c8 == c2239c9 && (c2239c2 = c2239c10.f7356f) != null && c2239c2.f7353c) || (c2239c8 == c2239c10 && (c2239c = c2239c9.f7356f) != null && c2239c.f7353c);
                int i6 = c2240d3.f7417p0[0];
                if (i6 != 3 || m4770a2) {
                    if (!c2240d3.m4705z()) {
                        if (c2239c8 == c2239c9 && c2239c10.f7356f == null) {
                            int m4659e3 = c2239c9.m4659e() + m4658d2;
                            c2240d3.m4676J(m4659e3, c2240d3.m4696q() + m4659e3);
                            m4772c(i5, c2240d3, c2382f, z2);
                        } else if (c2239c8 == c2239c10 && c2239c9.f7356f == null) {
                            int m4659e4 = m4658d2 - c2239c10.m4659e();
                            c2240d3.m4676J(m4659e4 - c2240d3.m4696q(), m4659e4);
                            m4772c(i5, c2240d3, c2382f, z2);
                        } else if (z3 && !c2240d3.m4703x()) {
                            m4773d(i5, c2240d3, c2382f, z2);
                        }
                    }
                } else if (i6 == 3 && c2240d3.f7423v >= 0 && c2240d3.f7422u >= 0) {
                    if (c2240d3.f7399g0 != 8) {
                        if (c2240d3.f7419r == 0) {
                            if (c2240d3.f7382W == 0.0f) {
                            }
                        }
                    }
                    if (!c2240d3.m4703x() && !c2240d3.f7365F && z3 && !c2240d3.m4703x()) {
                        m4774e(i5, c2240d, c2382f, c2240d3, z2);
                    }
                }
            }
        }
        c2240d.f7410m = true;
    }

    /* renamed from: d */
    public static void m4773d(int i, C2240d c2240d, C2382f c2382f, boolean z2) {
        float f3 = c2240d.f7393d0;
        C2239c c2239c = c2240d.f7368I;
        int m4658d = c2239c.f7356f.m4658d();
        C2239c c2239c2 = c2240d.f7370K;
        int m4658d2 = c2239c2.f7356f.m4658d();
        int m4659e = c2239c.m4659e() + m4658d;
        int m4659e2 = m4658d2 - c2239c2.m4659e();
        if (m4658d == m4658d2) {
            f3 = 0.5f;
        } else {
            m4658d = m4659e;
            m4658d2 = m4659e2;
        }
        int m4696q = c2240d.m4696q();
        int i3 = (m4658d2 - m4658d) - m4696q;
        if (m4658d > m4658d2) {
            i3 = (m4658d - m4658d2) - m4696q;
        }
        int i4 = ((int) (i3 > 0 ? (f3 * i3) + 0.5f : f3 * i3)) + m4658d;
        int i5 = i4 + m4696q;
        if (m4658d > m4658d2) {
            i5 = i4 - m4696q;
        }
        c2240d.m4676J(i4, i5);
        m4772c(i + 1, c2240d, c2382f, z2);
    }

    /* renamed from: e */
    public static void m4774e(int i, C2240d c2240d, C2382f c2382f, C2240d c2240d2, boolean z2) {
        float f3 = c2240d2.f7393d0;
        C2239c c2239c = c2240d2.f7368I;
        int m4659e = c2239c.m4659e() + c2239c.f7356f.m4658d();
        C2239c c2239c2 = c2240d2.f7370K;
        int m4658d = c2239c2.f7356f.m4658d() - c2239c2.m4659e();
        if (m4658d >= m4659e) {
            int m4696q = c2240d2.m4696q();
            if (c2240d2.f7399g0 != 8) {
                int i3 = c2240d2.f7419r;
                if (i3 == 2) {
                    m4696q = (int) (c2240d2.f7393d0 * 0.5f * (c2240d instanceof C2241e ? c2240d.m4696q() : c2240d.f7379T.m4696q()));
                } else if (i3 == 0) {
                    m4696q = m4658d - m4659e;
                }
                m4696q = Math.max(c2240d2.f7422u, m4696q);
                int i4 = c2240d2.f7423v;
                if (i4 > 0) {
                    m4696q = Math.min(i4, m4696q);
                }
            }
            int i5 = m4659e + ((int) ((f3 * ((m4658d - m4659e) - m4696q)) + 0.5f));
            c2240d2.m4676J(i5, m4696q + i5);
            m4772c(i + 1, c2240d2, c2382f, z2);
        }
    }

    /* renamed from: f */
    public static void m4775f(int i, C2240d c2240d, C2382f c2382f) {
        float f3 = c2240d.f7395e0;
        C2239c c2239c = c2240d.f7369J;
        int m4658d = c2239c.f7356f.m4658d();
        C2239c c2239c2 = c2240d.f7371L;
        int m4658d2 = c2239c2.f7356f.m4658d();
        int m4659e = c2239c.m4659e() + m4658d;
        int m4659e2 = m4658d2 - c2239c2.m4659e();
        if (m4658d == m4658d2) {
            f3 = 0.5f;
        } else {
            m4658d = m4659e;
            m4658d2 = m4659e2;
        }
        int m4692k = c2240d.m4692k();
        int i3 = (m4658d2 - m4658d) - m4692k;
        if (m4658d > m4658d2) {
            i3 = (m4658d - m4658d2) - m4692k;
        }
        int i4 = (int) (i3 > 0 ? (f3 * i3) + 0.5f : f3 * i3);
        int i5 = m4658d + i4;
        int i6 = i5 + m4692k;
        if (m4658d > m4658d2) {
            i5 = m4658d - i4;
            i6 = i5 - m4692k;
        }
        c2240d.m4677K(i5, i6);
        m4778i(i + 1, c2240d, c2382f);
    }

    /* renamed from: g */
    public static void m4776g(int i, C2240d c2240d, C2382f c2382f, C2240d c2240d2) {
        float f3 = c2240d2.f7395e0;
        C2239c c2239c = c2240d2.f7369J;
        int m4659e = c2239c.m4659e() + c2239c.f7356f.m4658d();
        C2239c c2239c2 = c2240d2.f7371L;
        int m4658d = c2239c2.f7356f.m4658d() - c2239c2.m4659e();
        if (m4658d >= m4659e) {
            int m4692k = c2240d2.m4692k();
            if (c2240d2.f7399g0 != 8) {
                int i3 = c2240d2.f7420s;
                if (i3 == 2) {
                    m4692k = (int) (f3 * 0.5f * (c2240d instanceof C2241e ? c2240d.m4692k() : c2240d.f7379T.m4692k()));
                } else if (i3 == 0) {
                    m4692k = m4658d - m4659e;
                }
                m4692k = Math.max(c2240d2.f7425x, m4692k);
                int i4 = c2240d2.f7426y;
                if (i4 > 0) {
                    m4692k = Math.min(i4, m4692k);
                }
            }
            int i5 = m4659e + ((int) ((f3 * ((m4658d - m4659e) - m4692k)) + 0.5f));
            c2240d2.m4677K(i5, m4692k + i5);
            m4778i(i + 1, c2240d2, c2382f);
        }
    }

    /* renamed from: h */
    public static boolean m4777h(int i, int i3, int i4, int i5) {
        return (i4 == 1 || i4 == 2 || (i4 == 4 && i != 2)) || (i5 == 1 || i5 == 2 || (i5 == 4 && i3 != 2));
    }

    /* renamed from: i */
    public static void m4778i(int i, C2240d c2240d, C2382f c2382f) {
        C2239c c2239c;
        C2239c c2239c2;
        C2239c c2239c3;
        C2239c c2239c4;
        C2239c c2239c5;
        if (c2240d.f7412n) {
            return;
        }
        if (!(c2240d instanceof C2241e) && c2240d.m4705z() && m4770a(c2240d)) {
            C2241e.m4706V(c2240d, c2382f, new C2272b());
        }
        C2239c mo4690i = c2240d.mo4690i(3);
        C2239c mo4690i2 = c2240d.mo4690i(5);
        int m4658d = mo4690i.m4658d();
        int m4658d2 = mo4690i2.m4658d();
        HashSet hashSet = mo4690i.f7351a;
        if (hashSet != null && mo4690i.f7353c) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                C2239c c2239c6 = (C2239c) it.next();
                C2240d c2240d2 = c2239c6.f7354d;
                int i3 = i + 1;
                boolean m4770a = m4770a(c2240d2);
                if (c2240d2.m4705z() && m4770a) {
                    C2241e.m4706V(c2240d2, c2382f, new C2272b());
                }
                C2239c c2239c7 = c2240d2.f7369J;
                C2239c c2239c8 = c2240d2.f7371L;
                boolean z2 = (c2239c6 == c2239c7 && (c2239c5 = c2239c8.f7356f) != null && c2239c5.f7353c) || (c2239c6 == c2239c8 && (c2239c4 = c2239c7.f7356f) != null && c2239c4.f7353c);
                int i4 = c2240d2.f7417p0[1];
                if (i4 != 3 || m4770a) {
                    if (!c2240d2.m4705z()) {
                        if (c2239c6 == c2239c7 && c2239c8.f7356f == null) {
                            int m4659e = c2239c7.m4659e() + m4658d;
                            c2240d2.m4677K(m4659e, c2240d2.m4692k() + m4659e);
                            m4778i(i3, c2240d2, c2382f);
                        } else if (c2239c6 == c2239c8 && c2239c7.f7356f == null) {
                            int m4659e2 = m4658d - c2239c8.m4659e();
                            c2240d2.m4677K(m4659e2 - c2240d2.m4692k(), m4659e2);
                            m4778i(i3, c2240d2, c2382f);
                        } else if (z2 && !c2240d2.m4704y()) {
                            m4775f(i3, c2240d2, c2382f);
                        }
                    }
                } else if (i4 == 3 && c2240d2.f7426y >= 0 && c2240d2.f7425x >= 0 && (c2240d2.f7399g0 == 8 || (c2240d2.f7420s == 0 && c2240d2.f7382W == 0.0f))) {
                    if (!c2240d2.m4704y() && !c2240d2.f7365F && z2 && !c2240d2.m4704y()) {
                        m4776g(i3, c2240d, c2382f, c2240d2);
                    }
                }
            }
        }
        if (c2240d instanceof C2244h) {
            return;
        }
        HashSet hashSet2 = mo4690i2.f7351a;
        if (hashSet2 != null && mo4690i2.f7353c) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                C2239c c2239c9 = (C2239c) it2.next();
                C2240d c2240d3 = c2239c9.f7354d;
                int i5 = i + 1;
                boolean m4770a2 = m4770a(c2240d3);
                if (c2240d3.m4705z() && m4770a2) {
                    C2241e.m4706V(c2240d3, c2382f, new C2272b());
                }
                C2239c c2239c10 = c2240d3.f7369J;
                C2239c c2239c11 = c2240d3.f7371L;
                boolean z3 = (c2239c9 == c2239c10 && (c2239c3 = c2239c11.f7356f) != null && c2239c3.f7353c) || (c2239c9 == c2239c11 && (c2239c2 = c2239c10.f7356f) != null && c2239c2.f7353c);
                int i6 = c2240d3.f7417p0[1];
                if (i6 != 3 || m4770a2) {
                    if (!c2240d3.m4705z()) {
                        if (c2239c9 == c2239c10 && c2239c11.f7356f == null) {
                            int m4659e3 = c2239c10.m4659e() + m4658d2;
                            c2240d3.m4677K(m4659e3, c2240d3.m4692k() + m4659e3);
                            m4778i(i5, c2240d3, c2382f);
                        } else if (c2239c9 == c2239c11 && c2239c10.f7356f == null) {
                            int m4659e4 = m4658d2 - c2239c11.m4659e();
                            c2240d3.m4677K(m4659e4 - c2240d3.m4692k(), m4659e4);
                            m4778i(i5, c2240d3, c2382f);
                        } else if (z3 && !c2240d3.m4704y()) {
                            m4775f(i5, c2240d3, c2382f);
                        }
                    }
                } else if (i6 == 3 && c2240d3.f7426y >= 0 && c2240d3.f7425x >= 0) {
                    if (c2240d3.f7399g0 != 8) {
                        if (c2240d3.f7420s == 0) {
                            if (c2240d3.f7382W == 0.0f) {
                            }
                        }
                    }
                    if (!c2240d3.m4704y() && !c2240d3.f7365F && z3 && !c2240d3.m4704y()) {
                        m4776g(i5, c2240d, c2382f, c2240d3);
                    }
                }
            }
        }
        C2239c mo4690i3 = c2240d.mo4690i(6);
        if (mo4690i3.f7351a != null && mo4690i3.f7353c) {
            int m4658d3 = mo4690i3.m4658d();
            Iterator it3 = mo4690i3.f7351a.iterator();
            while (it3.hasNext()) {
                C2239c c2239c12 = (C2239c) it3.next();
                C2240d c2240d4 = c2239c12.f7354d;
                int i7 = i + 1;
                boolean m4770a3 = m4770a(c2240d4);
                if (c2240d4.m4705z() && m4770a3) {
                    C2241e.m4706V(c2240d4, c2382f, new C2272b());
                }
                if (c2240d4.f7417p0[1] != 3 || m4770a3) {
                    if (!c2240d4.m4705z() && c2239c12 == (c2239c = c2240d4.f7372M)) {
                        int m4659e5 = c2239c12.m4659e() + m4658d3;
                        if (c2240d4.f7364E) {
                            int i8 = m4659e5 - c2240d4.f7387a0;
                            int i9 = c2240d4.f7381V + i8;
                            c2240d4.f7385Z = i8;
                            c2240d4.f7369J.m4666l(i8);
                            c2240d4.f7371L.m4666l(i9);
                            c2239c.m4666l(m4659e5);
                            c2240d4.f7408l = true;
                        }
                        m4778i(i7, c2240d4, c2382f);
                    }
                }
            }
        }
        c2240d.f7412n = true;
    }
}
