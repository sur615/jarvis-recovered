package p179x;

import java.util.ArrayList;
import p168u.AbstractC2179e;
import p176w.AbstractC2245i;
import p176w.C2239c;
import p176w.C2240d;

/* renamed from: x.k */
/* loaded from: classes.dex */
public final class C2281k extends AbstractC2285o {

    /* renamed from: k */
    public static final int[] f7623k = new int[2];

    /* renamed from: m */
    public static void m4781m(int[] iArr, int i, int i3, int i4, int i5, float f3, int i6) {
        int i7 = i3 - i;
        int i8 = i5 - i4;
        if (i6 != -1) {
            if (i6 == 0) {
                iArr[0] = (int) ((i8 * f3) + 0.5f);
                iArr[1] = i8;
                return;
            } else {
                if (i6 != 1) {
                    return;
                }
                iArr[0] = i7;
                iArr[1] = (int) ((i7 * f3) + 0.5f);
                return;
            }
        }
        int i9 = (int) ((i8 * f3) + 0.5f);
        int i10 = (int) ((i7 / f3) + 0.5f);
        if (i9 <= i7) {
            iArr[0] = i9;
            iArr[1] = i8;
        } else if (i10 <= i8) {
            iArr[0] = i7;
            iArr[1] = i10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0244, code lost:
    
        if (r3 != 1) goto L128;
     */
    @Override // p179x.InterfaceC2274d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo4752a(InterfaceC2274d interfaceC2274d) {
        float f3;
        float f4;
        float f5;
        int i;
        if (AbstractC2179e.m4564a(this.f7643j) == 3) {
            C2240d c2240d = this.f7635b;
            m4794l(c2240d.f7368I, c2240d.f7370K, 0);
            return;
        }
        C2277g c2277g = this.f7638e;
        boolean z2 = c2277g.f7618j;
        C2276f c2276f = this.f7641h;
        C2276f c2276f2 = this.f7642i;
        if (!z2 && this.f7637d == 3) {
            C2240d c2240d2 = this.f7635b;
            int i3 = c2240d2.f7419r;
            if (i3 == 2) {
                C2240d c2240d3 = c2240d2.f7379T;
                if (c2240d3 != null) {
                    if (c2240d3.f7392d.f7638e.f7618j) {
                        c2277g.mo4769d((int) ((r3.f7615g * c2240d2.f7424w) + 0.5f));
                    }
                }
            } else if (i3 == 3) {
                int i4 = c2240d2.f7420s;
                if (i4 == 0 || i4 == 3) {
                    C2283m c2283m = c2240d2.f7394e;
                    C2276f c2276f3 = c2283m.f7641h;
                    C2276f c2276f4 = c2283m.f7642i;
                    boolean z3 = c2240d2.f7368I.f7356f != null;
                    boolean z4 = c2240d2.f7369J.f7356f != null;
                    boolean z5 = c2240d2.f7370K.f7356f != null;
                    boolean z6 = c2240d2.f7371L.f7356f != null;
                    int i5 = c2240d2.f7383X;
                    if (z3 && z4 && z5 && z6) {
                        float f6 = c2240d2.f7382W;
                        boolean z7 = c2276f3.f7618j;
                        int[] iArr = f7623k;
                        if (z7 && c2276f4.f7618j) {
                            if (c2276f.f7611c && c2276f2.f7611c) {
                                m4781m(iArr, ((C2276f) c2276f.f7620l.get(0)).f7615g + c2276f.f7614f, ((C2276f) c2276f2.f7620l.get(0)).f7615g - c2276f2.f7614f, c2276f3.f7615g + c2276f3.f7614f, c2276f4.f7615g - c2276f4.f7614f, f6, i5);
                                c2277g.mo4769d(iArr[0]);
                                this.f7635b.f7394e.f7638e.mo4769d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        boolean z8 = c2276f.f7618j;
                        ArrayList arrayList = c2276f3.f7620l;
                        if (z8 && c2276f2.f7618j) {
                            if (!c2276f3.f7611c || !c2276f4.f7611c) {
                                return;
                            }
                            m4781m(iArr, c2276f.f7615g + c2276f.f7614f, c2276f2.f7615g - c2276f2.f7614f, ((C2276f) arrayList.get(0)).f7615g + c2276f3.f7614f, ((C2276f) c2276f4.f7620l.get(0)).f7615g - c2276f4.f7614f, f6, i5);
                            c2277g.mo4769d(iArr[0]);
                            this.f7635b.f7394e.f7638e.mo4769d(iArr[1]);
                        }
                        if (!c2276f.f7611c || !c2276f2.f7611c || !c2276f3.f7611c || !c2276f4.f7611c) {
                            return;
                        }
                        m4781m(iArr, ((C2276f) c2276f.f7620l.get(0)).f7615g + c2276f.f7614f, ((C2276f) c2276f2.f7620l.get(0)).f7615g - c2276f2.f7614f, ((C2276f) arrayList.get(0)).f7615g + c2276f3.f7614f, ((C2276f) c2276f4.f7620l.get(0)).f7615g - c2276f4.f7614f, f6, i5);
                        c2277g.mo4769d(iArr[0]);
                        this.f7635b.f7394e.f7638e.mo4769d(iArr[1]);
                    } else if (z3 && z5) {
                        if (!c2276f.f7611c || !c2276f2.f7611c) {
                            return;
                        }
                        float f7 = c2240d2.f7382W;
                        int i6 = ((C2276f) c2276f.f7620l.get(0)).f7615g + c2276f.f7614f;
                        int i7 = ((C2276f) c2276f2.f7620l.get(0)).f7615g - c2276f2.f7614f;
                        if (i5 == -1 || i5 == 0) {
                            int m4793g = m4793g(i7 - i6, 0);
                            int i8 = (int) ((m4793g * f7) + 0.5f);
                            int m4793g2 = m4793g(i8, 1);
                            if (i8 != m4793g2) {
                                m4793g = (int) ((m4793g2 / f7) + 0.5f);
                            }
                            c2277g.mo4769d(m4793g);
                            this.f7635b.f7394e.f7638e.mo4769d(m4793g2);
                        } else if (i5 == 1) {
                            int m4793g3 = m4793g(i7 - i6, 0);
                            int i9 = (int) ((m4793g3 / f7) + 0.5f);
                            int m4793g4 = m4793g(i9, 1);
                            if (i9 != m4793g4) {
                                m4793g3 = (int) ((m4793g4 * f7) + 0.5f);
                            }
                            c2277g.mo4769d(m4793g3);
                            this.f7635b.f7394e.f7638e.mo4769d(m4793g4);
                        }
                    } else if (z4 && z6) {
                        if (!c2276f3.f7611c || !c2276f4.f7611c) {
                            return;
                        }
                        float f8 = c2240d2.f7382W;
                        int i10 = ((C2276f) c2276f3.f7620l.get(0)).f7615g + c2276f3.f7614f;
                        int i11 = ((C2276f) c2276f4.f7620l.get(0)).f7615g - c2276f4.f7614f;
                        if (i5 != -1) {
                            if (i5 == 0) {
                                int m4793g5 = m4793g(i11 - i10, 1);
                                int i12 = (int) ((m4793g5 * f8) + 0.5f);
                                int m4793g6 = m4793g(i12, 0);
                                if (i12 != m4793g6) {
                                    m4793g5 = (int) ((m4793g6 / f8) + 0.5f);
                                }
                                c2277g.mo4769d(m4793g6);
                                this.f7635b.f7394e.f7638e.mo4769d(m4793g5);
                            }
                        }
                        int m4793g7 = m4793g(i11 - i10, 1);
                        int i13 = (int) ((m4793g7 / f8) + 0.5f);
                        int m4793g8 = m4793g(i13, 0);
                        if (i13 != m4793g8) {
                            m4793g7 = (int) ((m4793g8 * f8) + 0.5f);
                        }
                        c2277g.mo4769d(m4793g8);
                        this.f7635b.f7394e.f7638e.mo4769d(m4793g7);
                    }
                } else {
                    int i14 = c2240d2.f7383X;
                    if (i14 == -1) {
                        f3 = c2240d2.f7394e.f7638e.f7615g;
                        f4 = c2240d2.f7382W;
                    } else if (i14 == 0) {
                        f5 = c2240d2.f7394e.f7638e.f7615g / c2240d2.f7382W;
                        i = (int) (f5 + 0.5f);
                        c2277g.mo4769d(i);
                    } else if (i14 != 1) {
                        i = 0;
                        c2277g.mo4769d(i);
                    } else {
                        f3 = c2240d2.f7394e.f7638e.f7615g;
                        f4 = c2240d2.f7382W;
                    }
                    f5 = f3 * f4;
                    i = (int) (f5 + 0.5f);
                    c2277g.mo4769d(i);
                }
            }
        }
        if (c2276f.f7611c && c2276f2.f7611c) {
            if (c2276f.f7618j && c2276f2.f7618j && c2277g.f7618j) {
                return;
            }
            if (!c2277g.f7618j && this.f7637d == 3) {
                C2240d c2240d4 = this.f7635b;
                if (c2240d4.f7419r == 0 && !c2240d4.m4703x()) {
                    C2276f c2276f5 = (C2276f) c2276f.f7620l.get(0);
                    C2276f c2276f6 = (C2276f) c2276f2.f7620l.get(0);
                    int i15 = c2276f5.f7615g + c2276f.f7614f;
                    int i16 = c2276f6.f7615g + c2276f2.f7614f;
                    c2276f.mo4769d(i15);
                    c2276f2.mo4769d(i16);
                    c2277g.mo4769d(i16 - i15);
                    return;
                }
            }
            if (!c2277g.f7618j && this.f7637d == 3 && this.f7634a == 1 && c2276f.f7620l.size() > 0 && c2276f2.f7620l.size() > 0) {
                int min = Math.min((((C2276f) c2276f2.f7620l.get(0)).f7615g + c2276f2.f7614f) - (((C2276f) c2276f.f7620l.get(0)).f7615g + c2276f.f7614f), c2277g.f7621m);
                C2240d c2240d5 = this.f7635b;
                int i17 = c2240d5.f7423v;
                int max = Math.max(c2240d5.f7422u, min);
                if (i17 > 0) {
                    max = Math.min(i17, max);
                }
                c2277g.mo4769d(max);
            }
            if (c2277g.f7618j) {
                C2276f c2276f7 = (C2276f) c2276f.f7620l.get(0);
                C2276f c2276f8 = (C2276f) c2276f2.f7620l.get(0);
                int i18 = c2276f7.f7615g;
                int i19 = c2276f.f7614f + i18;
                int i20 = c2276f8.f7615g;
                int i21 = c2276f2.f7614f + i20;
                float f9 = this.f7635b.f7393d0;
                if (c2276f7 == c2276f8) {
                    f9 = 0.5f;
                } else {
                    i18 = i19;
                    i20 = i21;
                }
                c2276f.mo4769d((int) ((((i20 - i18) - c2277g.f7615g) * f9) + i18 + 0.5f));
                c2276f2.mo4769d(c2276f.f7615g + c2277g.f7615g);
            }
        }
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: d */
    public final void mo4753d() {
        C2240d c2240d;
        C2240d c2240d2;
        int i;
        C2240d c2240d3;
        C2240d c2240d4;
        int i3;
        C2240d c2240d5 = this.f7635b;
        boolean z2 = c2240d5.f7386a;
        C2277g c2277g = this.f7638e;
        if (z2) {
            c2277g.mo4769d(c2240d5.m4696q());
        }
        boolean z3 = c2277g.f7618j;
        C2276f c2276f = this.f7642i;
        C2276f c2276f2 = this.f7641h;
        if (!z3) {
            C2240d c2240d6 = this.f7635b;
            int i4 = c2240d6.f7417p0[0];
            this.f7637d = i4;
            if (i4 != 3) {
                if (i4 == 4 && (c2240d4 = c2240d6.f7379T) != null && ((i3 = c2240d4.f7417p0[0]) == 1 || i3 == 4)) {
                    int m4696q = (c2240d4.m4696q() - this.f7635b.f7368I.m4659e()) - this.f7635b.f7370K.m4659e();
                    AbstractC2285o.m4789b(c2276f2, c2240d4.f7392d.f7641h, this.f7635b.f7368I.m4659e());
                    AbstractC2285o.m4789b(c2276f, c2240d4.f7392d.f7642i, -this.f7635b.f7370K.m4659e());
                    c2277g.mo4769d(m4696q);
                    return;
                }
                if (i4 == 1) {
                    c2277g.mo4769d(c2240d6.m4696q());
                }
            }
        } else if (this.f7637d == 4 && (c2240d2 = (c2240d = this.f7635b).f7379T) != null && ((i = c2240d2.f7417p0[0]) == 1 || i == 4)) {
            AbstractC2285o.m4789b(c2276f2, c2240d2.f7392d.f7641h, c2240d.f7368I.m4659e());
            AbstractC2285o.m4789b(c2276f, c2240d2.f7392d.f7642i, -this.f7635b.f7370K.m4659e());
            return;
        }
        if (c2277g.f7618j) {
            C2240d c2240d7 = this.f7635b;
            if (c2240d7.f7386a) {
                C2239c[] c2239cArr = c2240d7.f7376Q;
                C2239c c2239c = c2239cArr[0];
                C2239c c2239c2 = c2239c.f7356f;
                if (c2239c2 != null && c2239cArr[1].f7356f != null) {
                    if (c2240d7.m4703x()) {
                        c2276f2.f7614f = this.f7635b.f7376Q[0].m4659e();
                        c2276f.f7614f = -this.f7635b.f7376Q[1].m4659e();
                        return;
                    }
                    C2276f m4790h = AbstractC2285o.m4790h(this.f7635b.f7376Q[0]);
                    if (m4790h != null) {
                        AbstractC2285o.m4789b(c2276f2, m4790h, this.f7635b.f7376Q[0].m4659e());
                    }
                    C2276f m4790h2 = AbstractC2285o.m4790h(this.f7635b.f7376Q[1]);
                    if (m4790h2 != null) {
                        AbstractC2285o.m4789b(c2276f, m4790h2, -this.f7635b.f7376Q[1].m4659e());
                    }
                    c2276f2.f7610b = true;
                    c2276f.f7610b = true;
                    return;
                }
                if (c2239c2 != null) {
                    C2276f m4790h3 = AbstractC2285o.m4790h(c2239c);
                    if (m4790h3 != null) {
                        AbstractC2285o.m4789b(c2276f2, m4790h3, this.f7635b.f7376Q[0].m4659e());
                        AbstractC2285o.m4789b(c2276f, c2276f2, c2277g.f7615g);
                        return;
                    }
                    return;
                }
                C2239c c2239c3 = c2239cArr[1];
                if (c2239c3.f7356f != null) {
                    C2276f m4790h4 = AbstractC2285o.m4790h(c2239c3);
                    if (m4790h4 != null) {
                        AbstractC2285o.m4789b(c2276f, m4790h4, -this.f7635b.f7376Q[1].m4659e());
                        AbstractC2285o.m4789b(c2276f2, c2276f, -c2277g.f7615g);
                        return;
                    }
                    return;
                }
                if ((c2240d7 instanceof AbstractC2245i) || c2240d7.f7379T == null || c2240d7.mo4690i(7).f7356f != null) {
                    return;
                }
                C2240d c2240d8 = this.f7635b;
                AbstractC2285o.m4789b(c2276f2, c2240d8.f7379T.f7392d.f7641h, c2240d8.m4697r());
                AbstractC2285o.m4789b(c2276f, c2276f2, c2277g.f7615g);
                return;
            }
        }
        if (this.f7637d == 3) {
            C2240d c2240d9 = this.f7635b;
            int i5 = c2240d9.f7419r;
            if (i5 == 2) {
                C2240d c2240d10 = c2240d9.f7379T;
                if (c2240d10 != null) {
                    C2277g c2277g2 = c2240d10.f7394e.f7638e;
                    c2277g.f7620l.add(c2277g2);
                    c2277g2.f7619k.add(c2277g);
                    c2277g.f7610b = true;
                    c2277g.f7619k.add(c2276f2);
                    c2277g.f7619k.add(c2276f);
                }
            } else if (i5 == 3) {
                if (c2240d9.f7420s == 3) {
                    c2276f2.f7609a = this;
                    c2276f.f7609a = this;
                    C2283m c2283m = c2240d9.f7394e;
                    c2283m.f7641h.f7609a = this;
                    c2283m.f7642i.f7609a = this;
                    c2277g.f7609a = this;
                    if (c2240d9.m4704y()) {
                        c2277g.f7620l.add(this.f7635b.f7394e.f7638e);
                        this.f7635b.f7394e.f7638e.f7619k.add(c2277g);
                        C2283m c2283m2 = this.f7635b.f7394e;
                        c2283m2.f7638e.f7609a = this;
                        c2277g.f7620l.add(c2283m2.f7641h);
                        c2277g.f7620l.add(this.f7635b.f7394e.f7642i);
                        this.f7635b.f7394e.f7641h.f7619k.add(c2277g);
                        this.f7635b.f7394e.f7642i.f7619k.add(c2277g);
                    } else if (this.f7635b.m4703x()) {
                        this.f7635b.f7394e.f7638e.f7620l.add(c2277g);
                        c2277g.f7619k.add(this.f7635b.f7394e.f7638e);
                    } else {
                        this.f7635b.f7394e.f7638e.f7620l.add(c2277g);
                    }
                } else {
                    C2277g c2277g3 = c2240d9.f7394e.f7638e;
                    c2277g.f7620l.add(c2277g3);
                    c2277g3.f7619k.add(c2277g);
                    this.f7635b.f7394e.f7641h.f7619k.add(c2277g);
                    this.f7635b.f7394e.f7642i.f7619k.add(c2277g);
                    c2277g.f7610b = true;
                    c2277g.f7619k.add(c2276f2);
                    c2277g.f7619k.add(c2276f);
                    c2276f2.f7620l.add(c2277g);
                    c2276f.f7620l.add(c2277g);
                }
            }
        }
        C2240d c2240d11 = this.f7635b;
        C2239c[] c2239cArr2 = c2240d11.f7376Q;
        C2239c c2239c4 = c2239cArr2[0];
        C2239c c2239c5 = c2239c4.f7356f;
        if (c2239c5 != null && c2239cArr2[1].f7356f != null) {
            if (c2240d11.m4703x()) {
                c2276f2.f7614f = this.f7635b.f7376Q[0].m4659e();
                c2276f.f7614f = -this.f7635b.f7376Q[1].m4659e();
                return;
            }
            C2276f m4790h5 = AbstractC2285o.m4790h(this.f7635b.f7376Q[0]);
            C2276f m4790h6 = AbstractC2285o.m4790h(this.f7635b.f7376Q[1]);
            if (m4790h5 != null) {
                m4790h5.m4767b(this);
            }
            if (m4790h6 != null) {
                m4790h6.m4767b(this);
            }
            this.f7643j = 4;
            return;
        }
        if (c2239c5 != null) {
            C2276f m4790h7 = AbstractC2285o.m4790h(c2239c4);
            if (m4790h7 != null) {
                AbstractC2285o.m4789b(c2276f2, m4790h7, this.f7635b.f7376Q[0].m4659e());
                m4792c(c2276f, c2276f2, 1, c2277g);
                return;
            }
            return;
        }
        C2239c c2239c6 = c2239cArr2[1];
        if (c2239c6.f7356f != null) {
            C2276f m4790h8 = AbstractC2285o.m4790h(c2239c6);
            if (m4790h8 != null) {
                AbstractC2285o.m4789b(c2276f, m4790h8, -this.f7635b.f7376Q[1].m4659e());
                m4792c(c2276f2, c2276f, -1, c2277g);
                return;
            }
            return;
        }
        if ((c2240d11 instanceof AbstractC2245i) || (c2240d3 = c2240d11.f7379T) == null) {
            return;
        }
        AbstractC2285o.m4789b(c2276f2, c2240d3.f7392d.f7641h, c2240d11.m4697r());
        m4792c(c2276f, c2276f2, 1, c2277g);
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: e */
    public final void mo4754e() {
        C2276f c2276f = this.f7641h;
        if (c2276f.f7618j) {
            this.f7635b.f7384Y = c2276f.f7615g;
        }
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: f */
    public final void mo4755f() {
        this.f7636c = null;
        this.f7641h.m4768c();
        this.f7642i.m4768c();
        this.f7638e.m4768c();
        this.f7640g = false;
    }

    @Override // p179x.AbstractC2285o
    /* renamed from: k */
    public final boolean mo4757k() {
        return this.f7637d != 3 || this.f7635b.f7419r == 0;
    }

    /* renamed from: n */
    public final void m4782n() {
        this.f7640g = false;
        C2276f c2276f = this.f7641h;
        c2276f.m4768c();
        c2276f.f7618j = false;
        C2276f c2276f2 = this.f7642i;
        c2276f2.m4768c();
        c2276f2.f7618j = false;
        this.f7638e.f7618j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f7635b.f7401h0;
    }
}
