package p176w;

import p010C1.AbstractC0087a;
import p164t.AbstractC2059a;
import p168u.C2176b;
import p168u.C2177c;
import p168u.C2180f;

/* renamed from: w.a */
/* loaded from: classes.dex */
public final class C2237a extends AbstractC2245i {

    /* renamed from: s0 */
    public int f7330s0;

    /* renamed from: t0 */
    public boolean f7331t0;

    /* renamed from: u0 */
    public int f7332u0;

    /* renamed from: v0 */
    public boolean f7333v0;

    @Override // p176w.C2240d
    /* renamed from: A */
    public final boolean mo4649A() {
        return this.f7333v0;
    }

    @Override // p176w.C2240d
    /* renamed from: B */
    public final boolean mo4650B() {
        return this.f7333v0;
    }

    /* renamed from: T */
    public final boolean m4651T() {
        int i;
        int i3;
        int i4;
        boolean z2 = true;
        int i5 = 0;
        while (true) {
            i = this.f7511r0;
            if (i5 >= i) {
                break;
            }
            C2240d c2240d = this.f7510q0[i5];
            if ((this.f7331t0 || c2240d.mo4654c()) && ((((i3 = this.f7330s0) == 0 || i3 == 1) && !c2240d.mo4649A()) || (((i4 = this.f7330s0) == 2 || i4 == 3) && !c2240d.mo4650B()))) {
                z2 = false;
            }
            i5++;
        }
        if (!z2 || i <= 0) {
            return false;
        }
        int i6 = 0;
        boolean z3 = false;
        for (int i7 = 0; i7 < this.f7511r0; i7++) {
            C2240d c2240d2 = this.f7510q0[i7];
            if (this.f7331t0 || c2240d2.mo4654c()) {
                if (!z3) {
                    int i8 = this.f7330s0;
                    if (i8 == 0) {
                        i6 = c2240d2.mo4690i(2).m4658d();
                    } else if (i8 == 1) {
                        i6 = c2240d2.mo4690i(4).m4658d();
                    } else if (i8 == 2) {
                        i6 = c2240d2.mo4690i(3).m4658d();
                    } else if (i8 == 3) {
                        i6 = c2240d2.mo4690i(5).m4658d();
                    }
                    z3 = true;
                }
                int i9 = this.f7330s0;
                if (i9 == 0) {
                    i6 = Math.min(i6, c2240d2.mo4690i(2).m4658d());
                } else if (i9 == 1) {
                    i6 = Math.max(i6, c2240d2.mo4690i(4).m4658d());
                } else if (i9 == 2) {
                    i6 = Math.min(i6, c2240d2.mo4690i(3).m4658d());
                } else if (i9 == 3) {
                    i6 = Math.max(i6, c2240d2.mo4690i(5).m4658d());
                }
            }
        }
        int i10 = i6 + this.f7332u0;
        int i11 = this.f7330s0;
        if (i11 == 0 || i11 == 1) {
            m4676J(i10, i10);
        } else {
            m4677K(i10, i10);
        }
        this.f7333v0 = true;
        return true;
    }

    /* renamed from: U */
    public final int m4652U() {
        int i = this.f7330s0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // p176w.C2240d
    /* renamed from: b */
    public final void mo4653b(C2177c c2177c, boolean z2) {
        boolean z3;
        int i;
        int i3;
        C2239c[] c2239cArr = this.f7376Q;
        C2239c c2239c = this.f7368I;
        c2239cArr[0] = c2239c;
        C2239c c2239c2 = this.f7369J;
        int i4 = 2;
        c2239cArr[2] = c2239c2;
        C2239c c2239c3 = this.f7370K;
        c2239cArr[1] = c2239c3;
        C2239c c2239c4 = this.f7371L;
        c2239cArr[3] = c2239c4;
        for (C2239c c2239c5 : c2239cArr) {
            c2239c5.f7359i = c2177c.m4553k(c2239c5);
        }
        int i5 = this.f7330s0;
        if (i5 < 0 || i5 >= 4) {
            return;
        }
        C2239c c2239c6 = c2239cArr[i5];
        if (!this.f7333v0) {
            m4651T();
        }
        if (this.f7333v0) {
            this.f7333v0 = false;
            int i6 = this.f7330s0;
            if (i6 == 0 || i6 == 1) {
                c2177c.m4546d(c2239c.f7359i, this.f7384Y);
                c2177c.m4546d(c2239c3.f7359i, this.f7384Y);
                return;
            } else {
                if (i6 == 2 || i6 == 3) {
                    c2177c.m4546d(c2239c2.f7359i, this.f7385Z);
                    c2177c.m4546d(c2239c4.f7359i, this.f7385Z);
                    return;
                }
                return;
            }
        }
        for (int i7 = 0; i7 < this.f7511r0; i7++) {
            C2240d c2240d = this.f7510q0[i7];
            if ((this.f7331t0 || c2240d.mo4654c()) && ((((i3 = this.f7330s0) == 0 || i3 == 1) && c2240d.f7417p0[0] == 3 && c2240d.f7368I.f7356f != null && c2240d.f7370K.f7356f != null) || ((i3 == 2 || i3 == 3) && c2240d.f7417p0[1] == 3 && c2240d.f7369J.f7356f != null && c2240d.f7371L.f7356f != null))) {
                z3 = true;
                break;
            }
        }
        z3 = false;
        boolean z4 = c2239c.m4661g() || c2239c3.m4661g();
        boolean z5 = c2239c2.m4661g() || c2239c4.m4661g();
        int i8 = (z3 || !(((i = this.f7330s0) == 0 && z4) || ((i == 2 && z5) || ((i == 1 && z4) || (i == 3 && z5))))) ? 4 : 5;
        int i9 = 0;
        while (i9 < this.f7511r0) {
            C2240d c2240d2 = this.f7510q0[i9];
            if (this.f7331t0 || c2240d2.mo4654c()) {
                C2180f m4553k = c2177c.m4553k(c2240d2.f7376Q[this.f7330s0]);
                int i10 = this.f7330s0;
                C2239c c2239c7 = c2240d2.f7376Q[i10];
                c2239c7.f7359i = m4553k;
                C2239c c2239c8 = c2239c7.f7356f;
                int i11 = (c2239c8 == null || c2239c8.f7354d != this) ? 0 : c2239c7.f7357g;
                if (i10 == 0 || i10 == i4) {
                    C2180f c2180f = c2239c6.f7359i;
                    int i12 = this.f7332u0 - i11;
                    C2176b m4554l = c2177c.m4554l();
                    C2180f m4555m = c2177c.m4555m();
                    m4555m.f7148e = 0;
                    m4554l.m4535c(c2180f, m4553k, m4555m, i12);
                    c2177c.m4545c(m4554l);
                } else {
                    C2180f c2180f2 = c2239c6.f7359i;
                    int i13 = this.f7332u0 + i11;
                    C2176b m4554l2 = c2177c.m4554l();
                    C2180f m4555m2 = c2177c.m4555m();
                    m4555m2.f7148e = 0;
                    m4554l2.m4534b(c2180f2, m4553k, m4555m2, i13);
                    c2177c.m4545c(m4554l2);
                }
                c2177c.m4547e(c2239c6.f7359i, m4553k, this.f7332u0 + i11, i8);
            }
            i9++;
            i4 = 2;
        }
        int i14 = this.f7330s0;
        if (i14 == 0) {
            c2177c.m4547e(c2239c3.f7359i, c2239c.f7359i, 0, 8);
            c2177c.m4547e(c2239c.f7359i, this.f7379T.f7370K.f7359i, 0, 4);
            c2177c.m4547e(c2239c.f7359i, this.f7379T.f7368I.f7359i, 0, 0);
            return;
        }
        if (i14 == 1) {
            c2177c.m4547e(c2239c.f7359i, c2239c3.f7359i, 0, 8);
            c2177c.m4547e(c2239c.f7359i, this.f7379T.f7368I.f7359i, 0, 4);
            c2177c.m4547e(c2239c.f7359i, this.f7379T.f7370K.f7359i, 0, 0);
        } else if (i14 == 2) {
            c2177c.m4547e(c2239c4.f7359i, c2239c2.f7359i, 0, 8);
            c2177c.m4547e(c2239c2.f7359i, this.f7379T.f7371L.f7359i, 0, 4);
            c2177c.m4547e(c2239c2.f7359i, this.f7379T.f7369J.f7359i, 0, 0);
        } else if (i14 == 3) {
            c2177c.m4547e(c2239c2.f7359i, c2239c4.f7359i, 0, 8);
            c2177c.m4547e(c2239c2.f7359i, this.f7379T.f7369J.f7359i, 0, 4);
            c2177c.m4547e(c2239c2.f7359i, this.f7379T.f7371L.f7359i, 0, 0);
        }
    }

    @Override // p176w.C2240d
    /* renamed from: c */
    public final boolean mo4654c() {
        return true;
    }

    @Override // p176w.C2240d
    public final String toString() {
        String m243p = AbstractC0087a.m243p(new StringBuilder("[Barrier] "), this.f7401h0, " {");
        for (int i = 0; i < this.f7511r0; i++) {
            C2240d c2240d = this.f7510q0[i];
            if (i > 0) {
                m243p = AbstractC2059a.m4317a(m243p, ", ");
            }
            m243p = m243p + c2240d.f7401h0;
        }
        return AbstractC2059a.m4317a(m243p, "}");
    }
}
