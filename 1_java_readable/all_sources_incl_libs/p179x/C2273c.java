package p179x;

import java.util.ArrayList;
import java.util.Iterator;
import p176w.C2239c;
import p176w.C2240d;
import p176w.C2241e;

/* renamed from: x.c */
/* loaded from: classes.dex */
public final class C2273c extends AbstractC2285o {

    /* renamed from: k */
    public final ArrayList f7599k;

    /* renamed from: l */
    public int f7600l;

    public C2273c(C2240d c2240d, int i) {
        super(c2240d);
        C2240d c2240d2;
        this.f7599k = new ArrayList();
        this.f7639f = i;
        C2240d c2240d3 = this.f7635b;
        C2240d m4694m = c2240d3.m4694m(i);
        while (true) {
            C2240d c2240d4 = m4694m;
            c2240d2 = c2240d3;
            c2240d3 = c2240d4;
            if (c2240d3 == null) {
                break;
            } else {
                m4694m = c2240d3.m4694m(this.f7639f);
            }
        }
        this.f7635b = c2240d2;
        int i3 = this.f7639f;
        AbstractC2285o abstractC2285o = i3 == 0 ? c2240d2.f7392d : i3 == 1 ? c2240d2.f7394e : null;
        ArrayList arrayList = this.f7599k;
        arrayList.add(abstractC2285o);
        C2240d m4693l = c2240d2.m4693l(this.f7639f);
        while (m4693l != null) {
            int i4 = this.f7639f;
            arrayList.add(i4 == 0 ? m4693l.f7392d : i4 == 1 ? m4693l.f7394e : null);
            m4693l = m4693l.m4693l(this.f7639f);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC2285o abstractC2285o2 = (AbstractC2285o) it.next();
            int i5 = this.f7639f;
            if (i5 == 0) {
                abstractC2285o2.f7635b.f7388b = this;
            } else if (i5 == 1) {
                abstractC2285o2.f7635b.f7390c = this;
            }
        }
        if (this.f7639f == 0 && ((C2241e) this.f7635b.f7379T).f7445v0 && arrayList.size() > 1) {
            this.f7635b = ((AbstractC2285o) arrayList.get(arrayList.size() - 1)).f7635b;
        }
        this.f7600l = this.f7639f == 0 ? this.f7635b.f7403i0 : this.f7635b.f7405j0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:291:0x03aa, code lost:
    
        r2 = r2 - r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00da  */
    @Override // p179x.InterfaceC2274d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo4752a(InterfaceC2274d interfaceC2274d) {
        int i;
        int i3;
        ArrayList arrayList;
        int i4;
        int i5;
        int i6;
        int i7;
        float f3;
        int i8;
        boolean z2;
        ArrayList arrayList2;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z3;
        int i13;
        int i14;
        int i15;
        float f4;
        int i16;
        boolean z4;
        int i17;
        C2276f c2276f = this.f7641h;
        if (c2276f.f7618j) {
            C2276f c2276f2 = this.f7642i;
            if (c2276f2.f7618j) {
                C2240d c2240d = this.f7635b.f7379T;
                boolean z5 = c2240d instanceof C2241e ? ((C2241e) c2240d).f7445v0 : false;
                int i18 = c2276f2.f7615g - c2276f.f7615g;
                ArrayList arrayList3 = this.f7599k;
                int size = arrayList3.size();
                int i19 = 0;
                while (true) {
                    i = -1;
                    i3 = 8;
                    if (i19 >= size) {
                        i19 = -1;
                        break;
                    } else if (((AbstractC2285o) arrayList3.get(i19)).f7635b.f7399g0 != 8) {
                        break;
                    } else {
                        i19++;
                    }
                }
                int i20 = size - 1;
                int i21 = i20;
                while (true) {
                    if (i21 < 0) {
                        break;
                    }
                    if (((AbstractC2285o) arrayList3.get(i21)).f7635b.f7399g0 != 8) {
                        i = i21;
                        break;
                    }
                    i21--;
                }
                int i22 = 0;
                while (i22 < 2) {
                    int i23 = 0;
                    i7 = 0;
                    int i24 = 0;
                    int i25 = 0;
                    f3 = 0.0f;
                    while (i23 < size) {
                        AbstractC2285o abstractC2285o = (AbstractC2285o) arrayList3.get(i23);
                        C2240d c2240d2 = abstractC2285o.f7635b;
                        ArrayList arrayList4 = arrayList3;
                        if (c2240d2.f7399g0 == i3) {
                            i16 = i19;
                        } else {
                            i25++;
                            if (i23 > 0 && i23 >= i19) {
                                i7 += abstractC2285o.f7641h.f7614f;
                            }
                            C2277g c2277g = abstractC2285o.f7638e;
                            int i26 = c2277g.f7615g;
                            i16 = i19;
                            boolean z6 = abstractC2285o.f7637d != 3;
                            if (z6) {
                                int i27 = this.f7639f;
                                if (i27 == 0 && !c2240d2.f7392d.f7638e.f7618j) {
                                    return;
                                }
                                if (i27 == 1 && !c2240d2.f7394e.f7638e.f7618j) {
                                    return;
                                } else {
                                    z4 = z6;
                                }
                            } else {
                                z4 = z6;
                                if (abstractC2285o.f7634a == 1 && i22 == 0) {
                                    i17 = c2277g.f7621m;
                                    i24++;
                                } else if (c2277g.f7618j) {
                                    i17 = i26;
                                }
                                z4 = true;
                                if (z4) {
                                    i24++;
                                    float f5 = c2240d2.f7407k0[this.f7639f];
                                    if (f5 >= 0.0f) {
                                        f3 += f5;
                                    }
                                } else {
                                    i7 += i17;
                                }
                                if (i23 < i20 && i23 < i) {
                                    i7 += -abstractC2285o.f7642i.f7614f;
                                }
                            }
                            i17 = i26;
                            if (z4) {
                            }
                            if (i23 < i20) {
                                i7 += -abstractC2285o.f7642i.f7614f;
                            }
                        }
                        i23++;
                        arrayList3 = arrayList4;
                        i19 = i16;
                        i3 = 8;
                    }
                    arrayList = arrayList3;
                    i4 = i19;
                    if (i7 < i18 || i24 == 0) {
                        i5 = i24;
                        i6 = i25;
                        break;
                    } else {
                        i22++;
                        arrayList3 = arrayList;
                        i19 = i4;
                        i3 = 8;
                    }
                }
                arrayList = arrayList3;
                i4 = i19;
                i5 = 0;
                i6 = 0;
                i7 = 0;
                f3 = 0.0f;
                int i28 = c2276f.f7615g;
                if (z5) {
                    i28 = c2276f2.f7615g;
                }
                if (i7 > i18) {
                    i28 = z5 ? i28 + ((int) (((i7 - i18) / 2.0f) + 0.5f)) : i28 - ((int) (((i7 - i18) / 2.0f) + 0.5f));
                }
                if (i5 > 0) {
                    float f6 = i18 - i7;
                    int i29 = (int) ((f6 / i5) + 0.5f);
                    int i30 = 0;
                    int i31 = 0;
                    while (i30 < size) {
                        ArrayList arrayList5 = arrayList;
                        AbstractC2285o abstractC2285o2 = (AbstractC2285o) arrayList5.get(i30);
                        int i32 = i29;
                        C2240d c2240d3 = abstractC2285o2.f7635b;
                        int i33 = i7;
                        int i34 = i28;
                        if (c2240d3.f7399g0 != 8 && abstractC2285o2.f7637d == 3) {
                            C2277g c2277g2 = abstractC2285o2.f7638e;
                            if (!c2277g2.f7618j) {
                                if (f3 > 0.0f) {
                                    z3 = z5;
                                    i13 = (int) (((c2240d3.f7407k0[this.f7639f] * f6) / f3) + 0.5f);
                                } else {
                                    z3 = z5;
                                    i13 = i32;
                                }
                                if (this.f7639f == 0) {
                                    i14 = c2240d3.f7423v;
                                    i15 = c2240d3.f7422u;
                                } else {
                                    i14 = c2240d3.f7426y;
                                    i15 = c2240d3.f7425x;
                                }
                                f4 = f6;
                                int max = Math.max(i15, abstractC2285o2.f7634a == 1 ? Math.min(i13, c2277g2.f7621m) : i13);
                                if (i14 > 0) {
                                    max = Math.min(i14, max);
                                }
                                if (max != i13) {
                                    i31++;
                                    i13 = max;
                                }
                                c2277g2.mo4769d(i13);
                                i30++;
                                i29 = i32;
                                i7 = i33;
                                i28 = i34;
                                z5 = z3;
                                f6 = f4;
                                arrayList = arrayList5;
                            }
                        }
                        z3 = z5;
                        f4 = f6;
                        i30++;
                        i29 = i32;
                        i7 = i33;
                        i28 = i34;
                        z5 = z3;
                        f6 = f4;
                        arrayList = arrayList5;
                    }
                    i8 = i28;
                    z2 = z5;
                    arrayList2 = arrayList;
                    int i35 = i7;
                    if (i31 > 0) {
                        i5 -= i31;
                        int i36 = 0;
                        i7 = 0;
                        while (i36 < size) {
                            AbstractC2285o abstractC2285o3 = (AbstractC2285o) arrayList2.get(i36);
                            if (abstractC2285o3.f7635b.f7399g0 == 8) {
                                i12 = i4;
                            } else {
                                i12 = i4;
                                if (i36 > 0 && i36 >= i12) {
                                    i7 += abstractC2285o3.f7641h.f7614f;
                                }
                                i7 += abstractC2285o3.f7638e.f7615g;
                                if (i36 < i20 && i36 < i) {
                                    i7 += -abstractC2285o3.f7642i.f7614f;
                                }
                            }
                            i36++;
                            i4 = i12;
                        }
                        i9 = i4;
                    } else {
                        i9 = i4;
                        i7 = i35;
                    }
                    i11 = 2;
                    if (this.f7600l == 2 && i31 == 0) {
                        i10 = 0;
                        this.f7600l = 0;
                    } else {
                        i10 = 0;
                    }
                } else {
                    i8 = i28;
                    z2 = z5;
                    arrayList2 = arrayList;
                    i9 = i4;
                    i10 = 0;
                    i11 = 2;
                }
                if (i7 > i18) {
                    this.f7600l = i11;
                }
                if (i6 > 0 && i5 == 0 && i9 == i) {
                    this.f7600l = i11;
                }
                int i37 = this.f7600l;
                if (i37 == 1) {
                    int i38 = i6 > 1 ? (i18 - i7) / (i6 - 1) : i6 == 1 ? (i18 - i7) / 2 : i10;
                    if (i5 > 0) {
                        i38 = i10;
                    }
                    int i39 = i8;
                    for (int i40 = i10; i40 < size; i40++) {
                        AbstractC2285o abstractC2285o4 = (AbstractC2285o) arrayList2.get(z2 ? size - (i40 + 1) : i40);
                        int i41 = abstractC2285o4.f7635b.f7399g0;
                        C2276f c2276f3 = abstractC2285o4.f7642i;
                        C2276f c2276f4 = abstractC2285o4.f7641h;
                        if (i41 == 8) {
                            c2276f4.mo4769d(i39);
                            c2276f3.mo4769d(i39);
                        } else {
                            if (i40 > 0) {
                                i39 = z2 ? i39 - i38 : i39 + i38;
                            }
                            if (i40 > 0 && i40 >= i9) {
                                i39 = z2 ? i39 - c2276f4.f7614f : i39 + c2276f4.f7614f;
                            }
                            if (z2) {
                                c2276f3.mo4769d(i39);
                            } else {
                                c2276f4.mo4769d(i39);
                            }
                            C2277g c2277g3 = abstractC2285o4.f7638e;
                            int i42 = c2277g3.f7615g;
                            if (abstractC2285o4.f7637d == 3 && abstractC2285o4.f7634a == 1) {
                                i42 = c2277g3.f7621m;
                            }
                            i39 = z2 ? i39 - i42 : i39 + i42;
                            if (z2) {
                                c2276f4.mo4769d(i39);
                            } else {
                                c2276f3.mo4769d(i39);
                            }
                            abstractC2285o4.f7640g = true;
                            if (i40 < i20 && i40 < i) {
                                i39 = z2 ? i39 - (-c2276f3.f7614f) : i39 + (-c2276f3.f7614f);
                            }
                        }
                    }
                    return;
                }
                if (i37 == 0) {
                    int i43 = (i18 - i7) / (i6 + 1);
                    if (i5 > 0) {
                        i43 = i10;
                    }
                    int i44 = i8;
                    for (int i45 = i10; i45 < size; i45++) {
                        AbstractC2285o abstractC2285o5 = (AbstractC2285o) arrayList2.get(z2 ? size - (i45 + 1) : i45);
                        int i46 = abstractC2285o5.f7635b.f7399g0;
                        C2276f c2276f5 = abstractC2285o5.f7642i;
                        C2276f c2276f6 = abstractC2285o5.f7641h;
                        if (i46 == 8) {
                            c2276f6.mo4769d(i44);
                            c2276f5.mo4769d(i44);
                        } else {
                            int i47 = z2 ? i44 - i43 : i44 + i43;
                            if (i45 > 0 && i45 >= i9) {
                                i47 = z2 ? i47 - c2276f6.f7614f : i47 + c2276f6.f7614f;
                            }
                            if (z2) {
                                c2276f5.mo4769d(i47);
                            } else {
                                c2276f6.mo4769d(i47);
                            }
                            C2277g c2277g4 = abstractC2285o5.f7638e;
                            int i48 = c2277g4.f7615g;
                            if (abstractC2285o5.f7637d == 3 && abstractC2285o5.f7634a == 1) {
                                i48 = Math.min(i48, c2277g4.f7621m);
                            }
                            i44 = z2 ? i47 - i48 : i47 + i48;
                            if (z2) {
                                c2276f6.mo4769d(i44);
                            } else {
                                c2276f5.mo4769d(i44);
                            }
                            if (i45 < i20 && i45 < i) {
                                i44 = z2 ? i44 - (-c2276f5.f7614f) : i44 + (-c2276f5.f7614f);
                            }
                        }
                    }
                    return;
                }
                if (i37 == 2) {
                    float f7 = this.f7639f == 0 ? this.f7635b.f7393d0 : this.f7635b.f7395e0;
                    if (z2) {
                        f7 = 1.0f - f7;
                    }
                    int i49 = (int) (((i18 - i7) * f7) + 0.5f);
                    if (i49 < 0 || i5 > 0) {
                        i49 = i10;
                    }
                    int i50 = z2 ? i8 - i49 : i8 + i49;
                    for (int i51 = i10; i51 < size; i51++) {
                        AbstractC2285o abstractC2285o6 = (AbstractC2285o) arrayList2.get(z2 ? size - (i51 + 1) : i51);
                        int i52 = abstractC2285o6.f7635b.f7399g0;
                        C2276f c2276f7 = abstractC2285o6.f7642i;
                        C2276f c2276f8 = abstractC2285o6.f7641h;
                        if (i52 == 8) {
                            c2276f8.mo4769d(i50);
                            c2276f7.mo4769d(i50);
                        } else {
                            if (i51 > 0 && i51 >= i9) {
                                i50 = z2 ? i50 - c2276f8.f7614f : i50 + c2276f8.f7614f;
                            }
                            if (z2) {
                                c2276f7.mo4769d(i50);
                            } else {
                                c2276f8.mo4769d(i50);
                            }
                            C2277g c2277g5 = abstractC2285o6.f7638e;
                            int i53 = c2277g5.f7615g;
                            if (abstractC2285o6.f7637d == 3 && abstractC2285o6.f7634a == 1) {
                                i53 = c2277g5.f7621m;
                            }
                            i50 += i53;
                            if (z2) {
                                c2276f8.mo4769d(i50);
                            } else {
                                c2276f7.mo4769d(i50);
                            }
                            if (i51 < i20 && i51 < i) {
                                i50 = z2 ? i50 - (-c2276f7.f7614f) : i50 + (-c2276f7.f7614f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: d */
    public final void mo4753d() {
        ArrayList arrayList = this.f7599k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC2285o) it.next()).mo4753d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        C2240d c2240d = ((AbstractC2285o) arrayList.get(0)).f7635b;
        C2240d c2240d2 = ((AbstractC2285o) arrayList.get(size - 1)).f7635b;
        int i = this.f7639f;
        C2276f c2276f = this.f7642i;
        C2276f c2276f2 = this.f7641h;
        if (i == 0) {
            C2239c c2239c = c2240d.f7368I;
            C2239c c2239c2 = c2240d2.f7370K;
            C2276f m4791i = AbstractC2285o.m4791i(c2239c, 0);
            int m4659e = c2239c.m4659e();
            C2240d m4758m = m4758m();
            if (m4758m != null) {
                m4659e = m4758m.f7368I.m4659e();
            }
            if (m4791i != null) {
                AbstractC2285o.m4789b(c2276f2, m4791i, m4659e);
            }
            C2276f m4791i2 = AbstractC2285o.m4791i(c2239c2, 0);
            int m4659e2 = c2239c2.m4659e();
            C2240d m4759n = m4759n();
            if (m4759n != null) {
                m4659e2 = m4759n.f7370K.m4659e();
            }
            if (m4791i2 != null) {
                AbstractC2285o.m4789b(c2276f, m4791i2, -m4659e2);
            }
        } else {
            C2239c c2239c3 = c2240d.f7369J;
            C2239c c2239c4 = c2240d2.f7371L;
            C2276f m4791i3 = AbstractC2285o.m4791i(c2239c3, 1);
            int m4659e3 = c2239c3.m4659e();
            C2240d m4758m2 = m4758m();
            if (m4758m2 != null) {
                m4659e3 = m4758m2.f7369J.m4659e();
            }
            if (m4791i3 != null) {
                AbstractC2285o.m4789b(c2276f2, m4791i3, m4659e3);
            }
            C2276f m4791i4 = AbstractC2285o.m4791i(c2239c4, 1);
            int m4659e4 = c2239c4.m4659e();
            C2240d m4759n2 = m4759n();
            if (m4759n2 != null) {
                m4659e4 = m4759n2.f7371L.m4659e();
            }
            if (m4791i4 != null) {
                AbstractC2285o.m4789b(c2276f, m4791i4, -m4659e4);
            }
        }
        c2276f2.f7609a = this;
        c2276f.f7609a = this;
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: e */
    public final void mo4754e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f7599k;
            if (i >= arrayList.size()) {
                return;
            }
            ((AbstractC2285o) arrayList.get(i)).mo4754e();
            i++;
        }
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: f */
    public final void mo4755f() {
        this.f7636c = null;
        Iterator it = this.f7599k.iterator();
        while (it.hasNext()) {
            ((AbstractC2285o) it.next()).mo4755f();
        }
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: j */
    public final long mo4756j() {
        ArrayList arrayList = this.f7599k;
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            j = r5.f7642i.f7614f + ((AbstractC2285o) arrayList.get(i)).mo4756j() + j + r5.f7641h.f7614f;
        }
        return j;
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: k */
    public final boolean mo4757k() {
        ArrayList arrayList = this.f7599k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((AbstractC2285o) arrayList.get(i)).mo4757k()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public final C2240d m4758m() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f7599k;
            if (i >= arrayList.size()) {
                return null;
            }
            C2240d c2240d = ((AbstractC2285o) arrayList.get(i)).f7635b;
            if (c2240d.f7399g0 != 8) {
                return c2240d;
            }
            i++;
        }
    }

    /* renamed from: n */
    public final C2240d m4759n() {
        ArrayList arrayList = this.f7599k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C2240d c2240d = ((AbstractC2285o) arrayList.get(size)).f7635b;
            if (c2240d.f7399g0 != 8) {
                return c2240d;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f7639f == 0 ? "horizontal : " : "vertical : ");
        Iterator it = this.f7599k.iterator();
        while (it.hasNext()) {
            AbstractC2285o abstractC2285o = (AbstractC2285o) it.next();
            sb.append("<");
            sb.append(abstractC2285o);
            sb.append("> ");
        }
        return sb.toString();
    }
}
