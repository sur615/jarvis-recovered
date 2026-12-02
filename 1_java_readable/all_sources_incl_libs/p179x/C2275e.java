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

/* renamed from: x.e */
/* loaded from: classes.dex */
public final class C2275e {

    /* renamed from: a */
    public C2241e f7601a;

    /* renamed from: b */
    public boolean f7602b;

    /* renamed from: c */
    public boolean f7603c;

    /* renamed from: d */
    public C2241e f7604d;

    /* renamed from: e */
    public ArrayList f7605e;

    /* renamed from: f */
    public C2382f f7606f;

    /* renamed from: g */
    public C2272b f7607g;

    /* renamed from: h */
    public ArrayList f7608h;

    /* renamed from: a */
    public final void m4760a(C2276f c2276f, int i, ArrayList arrayList, C2282l c2282l) {
        AbstractC2285o abstractC2285o = c2276f.f7612d;
        if (abstractC2285o.f7636c == null) {
            C2241e c2241e = this.f7601a;
            if (abstractC2285o == c2241e.f7392d || abstractC2285o == c2241e.f7394e) {
                return;
            }
            if (c2282l == null) {
                c2282l = new C2282l();
                c2282l.f7624a = null;
                c2282l.f7625b = new ArrayList();
                c2282l.f7624a = abstractC2285o;
                arrayList.add(c2282l);
            }
            abstractC2285o.f7636c = c2282l;
            c2282l.f7625b.add(abstractC2285o);
            C2276f c2276f2 = abstractC2285o.f7641h;
            Iterator it = c2276f2.f7619k.iterator();
            while (it.hasNext()) {
                InterfaceC2274d interfaceC2274d = (InterfaceC2274d) it.next();
                if (interfaceC2274d instanceof C2276f) {
                    m4760a((C2276f) interfaceC2274d, i, arrayList, c2282l);
                }
            }
            C2276f c2276f3 = abstractC2285o.f7642i;
            Iterator it2 = c2276f3.f7619k.iterator();
            while (it2.hasNext()) {
                InterfaceC2274d interfaceC2274d2 = (InterfaceC2274d) it2.next();
                if (interfaceC2274d2 instanceof C2276f) {
                    m4760a((C2276f) interfaceC2274d2, i, arrayList, c2282l);
                }
            }
            if (i == 1 && (abstractC2285o instanceof C2283m)) {
                Iterator it3 = ((C2283m) abstractC2285o).f7626k.f7619k.iterator();
                while (it3.hasNext()) {
                    InterfaceC2274d interfaceC2274d3 = (InterfaceC2274d) it3.next();
                    if (interfaceC2274d3 instanceof C2276f) {
                        m4760a((C2276f) interfaceC2274d3, i, arrayList, c2282l);
                    }
                }
            }
            Iterator it4 = c2276f2.f7620l.iterator();
            while (it4.hasNext()) {
                m4760a((C2276f) it4.next(), i, arrayList, c2282l);
            }
            Iterator it5 = c2276f3.f7620l.iterator();
            while (it5.hasNext()) {
                m4760a((C2276f) it5.next(), i, arrayList, c2282l);
            }
            if (i == 1 && (abstractC2285o instanceof C2283m)) {
                Iterator it6 = ((C2283m) abstractC2285o).f7626k.f7620l.iterator();
                while (it6.hasNext()) {
                    m4760a((C2276f) it6.next(), i, arrayList, c2282l);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0260 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0008 A[ADDED_TO_REGION, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m4761b(C2241e c2241e) {
        int i;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Iterator it = c2241e.f7440q0.iterator();
        while (it.hasNext()) {
            C2240d c2240d = (C2240d) it.next();
            int[] iArr = c2240d.f7417p0;
            int i8 = iArr[0];
            int i9 = iArr[1];
            if (c2240d.f7399g0 == 8) {
                c2240d.f7386a = true;
            } else {
                float f3 = c2240d.f7424w;
                if (f3 < 1.0f && i8 == 3) {
                    c2240d.f7419r = 2;
                }
                float f4 = c2240d.f7427z;
                if (f4 < 1.0f && i9 == 3) {
                    c2240d.f7420s = 2;
                }
                if (c2240d.f7382W > 0.0f) {
                    if (i8 == 3 && (i9 == 2 || i9 == 1)) {
                        c2240d.f7419r = 3;
                    } else if (i9 == 3 && (i8 == 2 || i8 == 1)) {
                        c2240d.f7420s = 3;
                    } else if (i8 == 3 && i9 == 3) {
                        if (c2240d.f7419r == 0) {
                            c2240d.f7419r = 3;
                        }
                        if (c2240d.f7420s == 0) {
                            c2240d.f7420s = 3;
                        }
                    }
                }
                C2239c c2239c = c2240d.f7370K;
                C2239c c2239c2 = c2240d.f7368I;
                if (i8 == 3 && c2240d.f7419r == 1 && (c2239c2.f7356f == null || c2239c.f7356f == null)) {
                    i8 = 2;
                }
                C2239c c2239c3 = c2240d.f7371L;
                C2239c c2239c4 = c2240d.f7369J;
                int i10 = (i9 == 3 && c2240d.f7420s == 1 && (c2239c4.f7356f == null || c2239c3.f7356f == null)) ? 2 : i9;
                C2281k c2281k = c2240d.f7392d;
                c2281k.f7637d = i8;
                int i11 = c2240d.f7419r;
                c2281k.f7634a = i11;
                C2283m c2283m = c2240d.f7394e;
                c2283m.f7637d = i10;
                int i12 = c2240d.f7420s;
                c2283m.f7634a = i12;
                if ((i8 == 4 || i8 == 1 || i8 == 2) && (i10 == 4 || i10 == 1 || i10 == 2)) {
                    int m4696q = c2240d.m4696q();
                    if (i8 == 4) {
                        i = (c2241e.m4696q() - c2239c2.f7357g) - c2239c.f7357g;
                        i8 = 1;
                    } else {
                        i = m4696q;
                    }
                    int m4692k = c2240d.m4692k();
                    if (i10 == 4) {
                        i3 = (c2241e.m4692k() - c2239c4.f7357g) - c2239c3.f7357g;
                        i4 = 1;
                    } else {
                        i3 = m4692k;
                        i4 = i10;
                    }
                    m4765f(i8, i, i4, i3, c2240d);
                    c2240d.f7392d.f7638e.mo4769d(c2240d.m4696q());
                    c2240d.f7394e.f7638e.mo4769d(c2240d.m4692k());
                    c2240d.f7386a = true;
                } else {
                    int[] iArr2 = c2241e.f7417p0;
                    C2239c[] c2239cArr = c2240d.f7376Q;
                    if (i8 != 3 || (i10 != 2 && i10 != 1)) {
                        i5 = 3;
                    } else if (i11 == 3) {
                        if (i10 == 2) {
                            m4765f(2, 0, 2, 0, c2240d);
                        }
                        int m4692k2 = c2240d.m4692k();
                        m4765f(1, (int) ((m4692k2 * c2240d.f7382W) + 0.5f), 1, m4692k2, c2240d);
                        c2240d.f7392d.f7638e.mo4769d(c2240d.m4696q());
                        c2240d.f7394e.f7638e.mo4769d(c2240d.m4692k());
                        c2240d.f7386a = true;
                    } else if (i11 == 1) {
                        m4765f(2, 0, i10, 0, c2240d);
                        c2240d.f7392d.f7638e.f7621m = c2240d.m4696q();
                    } else if (i11 == 2) {
                        int i13 = iArr2[0];
                        if (i13 == 1 || i13 == 4) {
                            m4765f(1, (int) ((f3 * c2241e.m4696q()) + 0.5f), i10, c2240d.m4692k(), c2240d);
                            c2240d.f7392d.f7638e.mo4769d(c2240d.m4696q());
                            c2240d.f7394e.f7638e.mo4769d(c2240d.m4692k());
                            c2240d.f7386a = true;
                        } else {
                            i5 = 3;
                        }
                    } else if (c2239cArr[0].f7356f == null || c2239cArr[1].f7356f == null) {
                        m4765f(2, 0, i10, 0, c2240d);
                        c2240d.f7392d.f7638e.mo4769d(c2240d.m4696q());
                        c2240d.f7394e.f7638e.mo4769d(c2240d.m4692k());
                        c2240d.f7386a = true;
                    } else {
                        i5 = 3;
                    }
                    if (i10 == i5) {
                        if (i8 != 2 && i8 != 1) {
                            i7 = i5;
                            i6 = 1;
                            if (i8 != i7) {
                                if (i11 != i6) {
                                }
                                m4765f(2, 0, 2, 0, c2240d);
                                c2240d.f7392d.f7638e.f7621m = c2240d.m4696q();
                                c2240d.f7394e.f7638e.f7621m = c2240d.m4692k();
                            }
                        } else if (i12 == i5) {
                            if (i8 == 2) {
                                m4765f(2, 0, 2, 0, c2240d);
                            }
                            int m4696q2 = c2240d.m4696q();
                            float f5 = c2240d.f7382W;
                            if (c2240d.f7383X == -1) {
                                f5 = 1.0f / f5;
                            }
                            m4765f(1, m4696q2, 1, (int) ((m4696q2 * f5) + 0.5f), c2240d);
                            c2240d.f7392d.f7638e.mo4769d(c2240d.m4696q());
                            c2240d.f7394e.f7638e.mo4769d(c2240d.m4692k());
                            c2240d.f7386a = true;
                        } else if (i12 == 1) {
                            m4765f(i8, 0, 2, 0, c2240d);
                            c2240d.f7394e.f7638e.f7621m = c2240d.m4692k();
                        } else {
                            if (i12 == 2) {
                                int i14 = iArr2[1];
                                if (i14 == 1 || i14 == 4) {
                                    m4765f(i8, c2240d.m4696q(), 1, (int) ((f4 * c2241e.m4692k()) + 0.5f), c2240d);
                                    c2240d.f7392d.f7638e.mo4769d(c2240d.m4696q());
                                    c2240d.f7394e.f7638e.mo4769d(c2240d.m4692k());
                                    c2240d.f7386a = true;
                                }
                            } else if (c2239cArr[2].f7356f == null || c2239cArr[3].f7356f == null) {
                                m4765f(2, 0, i10, 0, c2240d);
                                c2240d.f7392d.f7638e.mo4769d(c2240d.m4696q());
                                c2240d.f7394e.f7638e.mo4769d(c2240d.m4692k());
                                c2240d.f7386a = true;
                            }
                            if (i8 != i7 && i10 == i7) {
                                if (i11 != i6 || i12 == i6) {
                                    m4765f(2, 0, 2, 0, c2240d);
                                    c2240d.f7392d.f7638e.f7621m = c2240d.m4696q();
                                    c2240d.f7394e.f7638e.f7621m = c2240d.m4692k();
                                } else if (i12 == 2 && i11 == 2 && iArr2[0] == 1 && iArr2[i6] == 1) {
                                    m4765f(1, (int) ((f3 * c2241e.m4696q()) + 0.5f), 1, (int) ((f4 * c2241e.m4692k()) + 0.5f), c2240d);
                                    c2240d.f7392d.f7638e.mo4769d(c2240d.m4696q());
                                    c2240d.f7394e.f7638e.mo4769d(c2240d.m4692k());
                                    c2240d.f7386a = true;
                                }
                            }
                        }
                    }
                    i6 = 1;
                    i7 = 3;
                    if (i8 != i7) {
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public final void m4762c() {
        ArrayList arrayList = this.f7605e;
        arrayList.clear();
        C2241e c2241e = this.f7604d;
        c2241e.f7392d.mo4755f();
        c2241e.f7394e.mo4755f();
        arrayList.add(c2241e.f7392d);
        arrayList.add(c2241e.f7394e);
        Iterator it = c2241e.f7440q0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            C2240d c2240d = (C2240d) it.next();
            if (c2240d instanceof C2244h) {
                C2279i c2279i = new C2279i(c2240d);
                c2240d.f7392d.mo4755f();
                c2240d.f7394e.mo4755f();
                c2279i.f7639f = ((C2244h) c2240d).f7508u0;
                arrayList.add(c2279i);
            } else {
                if (c2240d.m4703x()) {
                    if (c2240d.f7388b == null) {
                        c2240d.f7388b = new C2273c(c2240d, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c2240d.f7388b);
                } else {
                    arrayList.add(c2240d.f7392d);
                }
                if (c2240d.m4704y()) {
                    if (c2240d.f7390c == null) {
                        c2240d.f7390c = new C2273c(c2240d, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c2240d.f7390c);
                } else {
                    arrayList.add(c2240d.f7394e);
                }
                if (c2240d instanceof AbstractC2245i) {
                    arrayList.add(new C2280j(c2240d));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((AbstractC2285o) it2.next()).mo4755f();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            AbstractC2285o abstractC2285o = (AbstractC2285o) it3.next();
            if (abstractC2285o.f7635b != c2241e) {
                abstractC2285o.mo4753d();
            }
        }
        ArrayList arrayList2 = this.f7608h;
        arrayList2.clear();
        C2241e c2241e2 = this.f7601a;
        m4764e(c2241e2.f7392d, 0, arrayList2);
        m4764e(c2241e2.f7394e, 1, arrayList2);
        this.f7602b = false;
    }

    /* renamed from: d */
    public final int m4763d(C2241e c2241e, int i) {
        ArrayList arrayList;
        int i3;
        int i4;
        long max;
        float f3;
        C2241e c2241e2 = c2241e;
        ArrayList arrayList2 = this.f7608h;
        int size = arrayList2.size();
        int i5 = 0;
        long j = 0;
        while (i5 < size) {
            AbstractC2285o abstractC2285o = ((C2282l) arrayList2.get(i5)).f7624a;
            if (!(abstractC2285o instanceof C2273c) ? !(i != 0 ? (abstractC2285o instanceof C2283m) : (abstractC2285o instanceof C2281k)) : ((C2273c) abstractC2285o).f7639f != i) {
                C2276f c2276f = (i == 0 ? c2241e2.f7392d : c2241e2.f7394e).f7641h;
                C2276f c2276f2 = (i == 0 ? c2241e2.f7392d : c2241e2.f7394e).f7642i;
                boolean contains = abstractC2285o.f7641h.f7620l.contains(c2276f);
                C2276f c2276f3 = abstractC2285o.f7642i;
                boolean contains2 = c2276f3.f7620l.contains(c2276f2);
                long mo4756j = abstractC2285o.mo4756j();
                C2276f c2276f4 = abstractC2285o.f7641h;
                if (contains && contains2) {
                    long m4784b = C2282l.m4784b(c2276f4, 0L);
                    ArrayList arrayList3 = arrayList2;
                    i3 = size;
                    long m4783a = C2282l.m4783a(c2276f3, 0L);
                    long j3 = m4784b - mo4756j;
                    int i6 = c2276f3.f7614f;
                    arrayList = arrayList3;
                    i4 = i5;
                    if (j3 >= (-i6)) {
                        j3 += i6;
                    }
                    long j4 = (-m4783a) - mo4756j;
                    long j5 = c2276f4.f7614f;
                    long j6 = j4 - j5;
                    if (j6 >= j5) {
                        j6 -= j5;
                    }
                    C2240d c2240d = abstractC2285o.f7635b;
                    if (i == 0) {
                        f3 = c2240d.f7393d0;
                    } else if (i == 1) {
                        f3 = c2240d.f7395e0;
                    } else {
                        c2240d.getClass();
                        f3 = -1.0f;
                    }
                    float f4 = f3 > 0.0f ? (long) ((j3 / (1.0f - f3)) + (j6 / f3)) : 0L;
                    max = (c2276f4.f7614f + ((((long) ((f4 * f3) + 0.5f)) + mo4756j) + ((long) (((1.0f - f3) * f4) + 0.5f)))) - c2276f3.f7614f;
                } else {
                    arrayList = arrayList2;
                    i3 = size;
                    i4 = i5;
                    max = contains ? Math.max(C2282l.m4784b(c2276f4, c2276f4.f7614f), c2276f4.f7614f + mo4756j) : contains2 ? Math.max(-C2282l.m4783a(c2276f3, c2276f3.f7614f), (-c2276f3.f7614f) + mo4756j) : (abstractC2285o.mo4756j() + c2276f4.f7614f) - c2276f3.f7614f;
                }
            } else {
                arrayList = arrayList2;
                i3 = size;
                i4 = i5;
                max = 0;
            }
            j = Math.max(j, max);
            i5 = i4 + 1;
            c2241e2 = c2241e;
            size = i3;
            arrayList2 = arrayList;
        }
        return (int) j;
    }

    /* renamed from: e */
    public final void m4764e(AbstractC2285o abstractC2285o, int i, ArrayList arrayList) {
        C2276f c2276f;
        Iterator it = abstractC2285o.f7641h.f7619k.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            c2276f = abstractC2285o.f7642i;
            if (!hasNext) {
                break;
            }
            InterfaceC2274d interfaceC2274d = (InterfaceC2274d) it.next();
            if (interfaceC2274d instanceof C2276f) {
                m4760a((C2276f) interfaceC2274d, i, arrayList, null);
            } else if (interfaceC2274d instanceof AbstractC2285o) {
                m4760a(((AbstractC2285o) interfaceC2274d).f7641h, i, arrayList, null);
            }
        }
        Iterator it2 = c2276f.f7619k.iterator();
        while (it2.hasNext()) {
            InterfaceC2274d interfaceC2274d2 = (InterfaceC2274d) it2.next();
            if (interfaceC2274d2 instanceof C2276f) {
                m4760a((C2276f) interfaceC2274d2, i, arrayList, null);
            } else if (interfaceC2274d2 instanceof AbstractC2285o) {
                m4760a(((AbstractC2285o) interfaceC2274d2).f7642i, i, arrayList, null);
            }
        }
        if (i == 1) {
            Iterator it3 = ((C2283m) abstractC2285o).f7626k.f7619k.iterator();
            while (it3.hasNext()) {
                InterfaceC2274d interfaceC2274d3 = (InterfaceC2274d) it3.next();
                if (interfaceC2274d3 instanceof C2276f) {
                    m4760a((C2276f) interfaceC2274d3, i, arrayList, null);
                }
            }
        }
    }

    /* renamed from: f */
    public final void m4765f(int i, int i3, int i4, int i5, C2240d c2240d) {
        C2272b c2272b = this.f7607g;
        c2272b.f7589a = i;
        c2272b.f7590b = i4;
        c2272b.f7591c = i3;
        c2272b.f7592d = i5;
        this.f7606f.m4947b(c2240d, c2272b);
        c2240d.m4681O(c2272b.f7593e);
        c2240d.m4678L(c2272b.f7594f);
        c2240d.f7364E = c2272b.f7596h;
        c2240d.m4675I(c2272b.f7595g);
    }

    /* renamed from: g */
    public final void m4766g() {
        C2271a c2271a;
        Iterator it = this.f7601a.f7440q0.iterator();
        while (it.hasNext()) {
            C2240d c2240d = (C2240d) it.next();
            if (!c2240d.f7386a) {
                int[] iArr = c2240d.f7417p0;
                boolean z2 = false;
                int i = iArr[0];
                int i3 = iArr[1];
                int i4 = c2240d.f7419r;
                int i5 = c2240d.f7420s;
                boolean z3 = i == 2 || (i == 3 && i4 == 1);
                if (i3 == 2 || (i3 == 3 && i5 == 1)) {
                    z2 = true;
                }
                C2277g c2277g = c2240d.f7392d.f7638e;
                boolean z4 = c2277g.f7618j;
                C2277g c2277g2 = c2240d.f7394e.f7638e;
                boolean z5 = c2277g2.f7618j;
                if (z4 && z5) {
                    m4765f(1, c2277g.f7615g, 1, c2277g2.f7615g, c2240d);
                    c2240d.f7386a = true;
                } else if (z4 && z2) {
                    m4765f(1, c2277g.f7615g, 2, c2277g2.f7615g, c2240d);
                    if (i3 == 3) {
                        c2240d.f7394e.f7638e.f7621m = c2240d.m4692k();
                    } else {
                        c2240d.f7394e.f7638e.mo4769d(c2240d.m4692k());
                        c2240d.f7386a = true;
                    }
                } else if (z5 && z3) {
                    m4765f(2, c2277g.f7615g, 1, c2277g2.f7615g, c2240d);
                    if (i == 3) {
                        c2240d.f7392d.f7638e.f7621m = c2240d.m4696q();
                    } else {
                        c2240d.f7392d.f7638e.mo4769d(c2240d.m4696q());
                        c2240d.f7386a = true;
                    }
                }
                if (c2240d.f7386a && (c2271a = c2240d.f7394e.f7627l) != null) {
                    c2271a.mo4769d(c2240d.f7387a0);
                }
            }
        }
    }
}
