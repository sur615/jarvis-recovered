package p176w;

/* renamed from: w.f */
/* loaded from: classes.dex */
public final class C2242f {

    /* renamed from: a */
    public int f7450a;

    /* renamed from: d */
    public C2239c f7453d;

    /* renamed from: e */
    public C2239c f7454e;

    /* renamed from: f */
    public C2239c f7455f;

    /* renamed from: g */
    public C2239c f7456g;

    /* renamed from: h */
    public int f7457h;

    /* renamed from: i */
    public int f7458i;

    /* renamed from: j */
    public int f7459j;

    /* renamed from: k */
    public int f7460k;

    /* renamed from: q */
    public int f7466q;

    /* renamed from: r */
    public final /* synthetic */ C2243g f7467r;

    /* renamed from: b */
    public C2240d f7451b = null;

    /* renamed from: c */
    public int f7452c = 0;

    /* renamed from: l */
    public int f7461l = 0;

    /* renamed from: m */
    public int f7462m = 0;

    /* renamed from: n */
    public int f7463n = 0;

    /* renamed from: o */
    public int f7464o = 0;

    /* renamed from: p */
    public int f7465p = 0;

    public C2242f(C2243g c2243g, int i, C2239c c2239c, C2239c c2239c2, C2239c c2239c3, C2239c c2239c4, int i3) {
        this.f7467r = c2243g;
        this.f7457h = 0;
        this.f7458i = 0;
        this.f7459j = 0;
        this.f7460k = 0;
        this.f7466q = 0;
        this.f7450a = i;
        this.f7453d = c2239c;
        this.f7454e = c2239c2;
        this.f7455f = c2239c3;
        this.f7456g = c2239c4;
        this.f7457h = c2243g.f7500w0;
        this.f7458i = c2243g.f7496s0;
        this.f7459j = c2243g.f7501x0;
        this.f7460k = c2243g.f7497t0;
        this.f7466q = i3;
    }

    /* renamed from: a */
    public final void m4712a(C2240d c2240d) {
        int i = this.f7450a;
        C2243g c2243g = this.f7467r;
        if (i == 0) {
            int m4720U = c2243g.m4720U(c2240d, this.f7466q);
            if (c2240d.f7417p0[0] == 3) {
                this.f7465p++;
                m4720U = 0;
            }
            this.f7461l = m4720U + (c2240d.f7399g0 != 8 ? c2243g.f7483P0 : 0) + this.f7461l;
            int m4719T = c2243g.m4719T(c2240d, this.f7466q);
            if (this.f7451b == null || this.f7452c < m4719T) {
                this.f7451b = c2240d;
                this.f7452c = m4719T;
                this.f7462m = m4719T;
            }
        } else {
            int m4720U2 = c2243g.m4720U(c2240d, this.f7466q);
            int m4719T2 = c2243g.m4719T(c2240d, this.f7466q);
            if (c2240d.f7417p0[1] == 3) {
                this.f7465p++;
                m4719T2 = 0;
            }
            this.f7462m = m4719T2 + (c2240d.f7399g0 != 8 ? c2243g.f7484Q0 : 0) + this.f7462m;
            if (this.f7451b == null || this.f7452c < m4720U2) {
                this.f7451b = c2240d;
                this.f7452c = m4720U2;
                this.f7461l = m4720U2;
            }
        }
        this.f7464o++;
    }

    /* renamed from: b */
    public final void m4713b(int i, boolean z2, boolean z3) {
        C2243g c2243g;
        int i3;
        int i4;
        int i5;
        C2240d c2240d;
        int i6;
        char c3;
        int i7;
        float f3;
        float f4;
        int i8;
        float f5;
        int i9;
        int i10 = this.f7464o;
        int i11 = 0;
        while (true) {
            c2243g = this.f7467r;
            if (i11 >= i10 || (i9 = this.f7463n + i11) >= c2243g.f7495b1) {
                break;
            }
            C2240d c2240d2 = c2243g.f7494a1[i9];
            if (c2240d2 != null) {
                c2240d2.m4672D();
            }
            i11++;
        }
        if (i10 == 0 || this.f7451b == null) {
            return;
        }
        boolean z4 = z3 && i == 0;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < i10; i14++) {
            int i15 = this.f7463n + (z2 ? (i10 - 1) - i14 : i14);
            if (i15 >= c2243g.f7495b1) {
                break;
            }
            C2240d c2240d3 = c2243g.f7494a1[i15];
            if (c2240d3 != null && c2240d3.f7399g0 == 0) {
                if (i12 == -1) {
                    i12 = i14;
                }
                i13 = i14;
            }
        }
        if (this.f7450a != 0) {
            C2240d c2240d4 = this.f7451b;
            c2240d4.f7403i0 = c2243g.f7471D0;
            int i16 = this.f7457h;
            if (i > 0) {
                i16 += c2243g.f7483P0;
            }
            C2239c c2239c = c2240d4.f7368I;
            C2239c c2239c2 = c2240d4.f7370K;
            if (z2) {
                c2239c2.m4655a(this.f7455f, i16);
                if (z3) {
                    c2239c.m4655a(this.f7453d, this.f7459j);
                }
                if (i > 0) {
                    this.f7455f.f7354d.f7368I.m4655a(c2239c2, 0);
                }
            } else {
                c2239c.m4655a(this.f7453d, i16);
                if (z3) {
                    c2239c2.m4655a(this.f7455f, this.f7459j);
                }
                if (i > 0) {
                    this.f7453d.f7354d.f7370K.m4655a(c2239c, 0);
                }
            }
            C2240d c2240d5 = null;
            for (int i17 = 0; i17 < i10; i17++) {
                int i18 = this.f7463n + i17;
                if (i18 >= c2243g.f7495b1) {
                    return;
                }
                C2240d c2240d6 = c2243g.f7494a1[i18];
                if (c2240d6 != null) {
                    C2239c c2239c3 = c2240d6.f7369J;
                    if (i17 == 0) {
                        c2240d6.m4687f(c2239c3, this.f7454e, this.f7458i);
                        int i19 = c2243g.f7472E0;
                        float f6 = c2243g.f7478K0;
                        if (this.f7463n == 0) {
                            i5 = c2243g.f7474G0;
                            i3 = i19;
                            i4 = -1;
                            if (i5 != -1) {
                                f6 = c2243g.f7480M0;
                                c2240d6.f7405j0 = i5;
                                c2240d6.f7395e0 = f6;
                            }
                        } else {
                            i3 = i19;
                            i4 = -1;
                        }
                        if (!z3 || (i5 = c2243g.f7476I0) == i4) {
                            i5 = i3;
                        } else {
                            f6 = c2243g.f7482O0;
                        }
                        c2240d6.f7405j0 = i5;
                        c2240d6.f7395e0 = f6;
                    }
                    if (i17 == i10 - 1) {
                        c2240d6.m4687f(c2240d6.f7371L, this.f7456g, this.f7460k);
                    }
                    if (c2240d5 != null) {
                        int i20 = c2243g.f7484Q0;
                        C2239c c2239c4 = c2240d5.f7371L;
                        c2239c3.m4655a(c2239c4, i20);
                        if (i17 == i12) {
                            int i21 = this.f7458i;
                            if (c2239c3.m4662h()) {
                                c2239c3.f7358h = i21;
                            }
                        }
                        c2239c4.m4655a(c2239c3, 0);
                        if (i17 == i13 + 1) {
                            int i22 = this.f7460k;
                            if (c2239c4.m4662h()) {
                                c2239c4.f7358h = i22;
                            }
                        }
                    }
                    if (c2240d6 != c2240d4) {
                        C2239c c2239c5 = c2240d6.f7370K;
                        C2239c c2239c6 = c2240d6.f7368I;
                        if (z2) {
                            int i23 = c2243g.f7485R0;
                            if (i23 == 0) {
                                c2239c5.m4655a(c2239c2, 0);
                            } else if (i23 == 1) {
                                c2239c6.m4655a(c2239c, 0);
                            } else if (i23 == 2) {
                                c2239c6.m4655a(c2239c, 0);
                                c2239c5.m4655a(c2239c2, 0);
                            }
                        } else {
                            int i24 = c2243g.f7485R0;
                            if (i24 == 0) {
                                c2239c6.m4655a(c2239c, 0);
                            } else if (i24 == 1) {
                                c2239c5.m4655a(c2239c2, 0);
                            } else if (i24 == 2) {
                                if (z4) {
                                    c2239c6.m4655a(this.f7453d, this.f7457h);
                                    c2239c5.m4655a(this.f7455f, this.f7459j);
                                } else {
                                    c2239c6.m4655a(c2239c, 0);
                                    c2239c5.m4655a(c2239c2, 0);
                                }
                            }
                            c2240d5 = c2240d6;
                        }
                    }
                    c2240d5 = c2240d6;
                }
            }
            return;
        }
        C2240d c2240d7 = this.f7451b;
        c2240d7.f7405j0 = c2243g.f7472E0;
        int i25 = this.f7458i;
        if (i > 0) {
            i25 += c2243g.f7484Q0;
        }
        C2239c c2239c7 = this.f7454e;
        C2239c c2239c8 = c2240d7.f7369J;
        c2239c8.m4655a(c2239c7, i25);
        C2239c c2239c9 = c2240d7.f7371L;
        if (z3) {
            c2239c9.m4655a(this.f7456g, this.f7460k);
        }
        if (i > 0) {
            this.f7454e.f7354d.f7371L.m4655a(c2239c8, 0);
        }
        if (c2243g.f7486S0 == 3 && !c2240d7.f7364E) {
            for (int i26 = 0; i26 < i10; i26++) {
                int i27 = this.f7463n + (z2 ? (i10 - 1) - i26 : i26);
                if (i27 >= c2243g.f7495b1) {
                    break;
                }
                c2240d = c2243g.f7494a1[i27];
                if (c2240d.f7364E) {
                    break;
                }
            }
        }
        c2240d = c2240d7;
        int i28 = 0;
        C2240d c2240d8 = null;
        while (i28 < i10) {
            int i29 = z2 ? (i10 - 1) - i28 : i28;
            int i30 = this.f7463n + i29;
            if (i30 >= c2243g.f7495b1) {
                return;
            }
            C2240d c2240d9 = c2243g.f7494a1[i30];
            if (c2240d9 == null) {
                i6 = i10;
                c3 = 3;
            } else {
                C2239c c2239c10 = c2240d9.f7368I;
                if (i28 == 0) {
                    c2240d9.m4687f(c2239c10, this.f7453d, this.f7457h);
                }
                if (i29 == 0) {
                    int i31 = c2243g.f7471D0;
                    if (z2) {
                        i7 = i31;
                        f3 = 1.0f - c2243g.f7477J0;
                    } else {
                        i7 = i31;
                        f3 = c2243g.f7477J0;
                    }
                    if (this.f7463n == 0) {
                        int i32 = c2243g.f7473F0;
                        f4 = f3;
                        if (i32 != -1) {
                            f5 = z2 ? 1.0f - c2243g.f7479L0 : c2243g.f7479L0;
                            i8 = i32;
                            c2240d9.f7403i0 = i8;
                            c2240d9.f7393d0 = f5;
                        }
                    } else {
                        f4 = f3;
                    }
                    if (!z3 || (i8 = c2243g.f7475H0) == -1) {
                        i8 = i7;
                        f5 = f4;
                    } else {
                        f5 = z2 ? 1.0f - c2243g.f7481N0 : c2243g.f7481N0;
                    }
                    c2240d9.f7403i0 = i8;
                    c2240d9.f7393d0 = f5;
                }
                if (i28 == i10 - 1) {
                    i6 = i10;
                    c2240d9.m4687f(c2240d9.f7370K, this.f7455f, this.f7459j);
                } else {
                    i6 = i10;
                }
                if (c2240d8 != null) {
                    int i33 = c2243g.f7483P0;
                    C2239c c2239c11 = c2240d8.f7370K;
                    c2239c10.m4655a(c2239c11, i33);
                    if (i28 == i12) {
                        int i34 = this.f7457h;
                        if (c2239c10.m4662h()) {
                            c2239c10.f7358h = i34;
                        }
                    }
                    c2239c11.m4655a(c2239c10, 0);
                    if (i28 == i13 + 1) {
                        int i35 = this.f7459j;
                        if (c2239c11.m4662h()) {
                            c2239c11.f7358h = i35;
                        }
                    }
                }
                if (c2240d9 != c2240d7) {
                    int i36 = c2243g.f7486S0;
                    c3 = 3;
                    if (i36 == 3 && c2240d.f7364E && c2240d9 != c2240d && c2240d9.f7364E) {
                        c2240d9.f7372M.m4655a(c2240d.f7372M, 0);
                    } else {
                        C2239c c2239c12 = c2240d9.f7369J;
                        if (i36 != 0) {
                            C2239c c2239c13 = c2240d9.f7371L;
                            if (i36 == 1) {
                                c2239c13.m4655a(c2239c9, 0);
                            } else if (z4) {
                                c2239c12.m4655a(this.f7454e, this.f7458i);
                                c2239c13.m4655a(this.f7456g, this.f7460k);
                            } else {
                                c2239c12.m4655a(c2239c8, 0);
                                c2239c13.m4655a(c2239c9, 0);
                            }
                        } else {
                            c2239c12.m4655a(c2239c8, 0);
                        }
                    }
                } else {
                    c3 = 3;
                }
                c2240d8 = c2240d9;
            }
            i28++;
            i10 = i6;
        }
    }

    /* renamed from: c */
    public final int m4714c() {
        return this.f7450a == 1 ? this.f7462m - this.f7467r.f7484Q0 : this.f7462m;
    }

    /* renamed from: d */
    public final int m4715d() {
        return this.f7450a == 0 ? this.f7461l - this.f7467r.f7483P0 : this.f7461l;
    }

    /* renamed from: e */
    public final void m4716e(int i) {
        C2243g c2243g;
        int i3;
        int i4 = this.f7465p;
        if (i4 == 0) {
            return;
        }
        int i5 = this.f7464o;
        int i6 = i / i4;
        int i7 = 0;
        while (true) {
            c2243g = this.f7467r;
            if (i7 >= i5 || (i3 = this.f7463n + i7) >= c2243g.f7495b1) {
                break;
            }
            C2240d c2240d = c2243g.f7494a1[i3];
            if (this.f7450a == 0) {
                if (c2240d != null) {
                    int[] iArr = c2240d.f7417p0;
                    if (iArr[0] == 3 && c2240d.f7419r == 0) {
                        c2243g.m4721V(1, i6, iArr[1], c2240d.m4692k(), c2240d);
                    }
                }
            } else if (c2240d != null) {
                int[] iArr2 = c2240d.f7417p0;
                if (iArr2[1] == 3 && c2240d.f7420s == 0) {
                    c2243g.m4721V(iArr2[0], c2240d.m4696q(), 1, i6, c2240d);
                }
            }
            i7++;
        }
        this.f7461l = 0;
        this.f7462m = 0;
        this.f7451b = null;
        this.f7452c = 0;
        int i8 = this.f7464o;
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = this.f7463n + i9;
            if (i10 >= c2243g.f7495b1) {
                return;
            }
            C2240d c2240d2 = c2243g.f7494a1[i10];
            if (this.f7450a == 0) {
                int m4696q = c2240d2.m4696q();
                int i11 = c2243g.f7483P0;
                if (c2240d2.f7399g0 == 8) {
                    i11 = 0;
                }
                this.f7461l = m4696q + i11 + this.f7461l;
                int m4719T = c2243g.m4719T(c2240d2, this.f7466q);
                if (this.f7451b == null || this.f7452c < m4719T) {
                    this.f7451b = c2240d2;
                    this.f7452c = m4719T;
                    this.f7462m = m4719T;
                }
            } else {
                int m4720U = c2243g.m4720U(c2240d2, this.f7466q);
                int m4719T2 = c2243g.m4719T(c2240d2, this.f7466q);
                int i12 = c2243g.f7484Q0;
                if (c2240d2.f7399g0 == 8) {
                    i12 = 0;
                }
                this.f7462m = m4719T2 + i12 + this.f7462m;
                if (this.f7451b == null || this.f7452c < m4720U) {
                    this.f7451b = c2240d2;
                    this.f7452c = m4720U;
                    this.f7461l = m4720U;
                }
            }
        }
    }

    /* renamed from: f */
    public final void m4717f(int i, C2239c c2239c, C2239c c2239c2, C2239c c2239c3, C2239c c2239c4, int i3, int i4, int i5, int i6, int i7) {
        this.f7450a = i;
        this.f7453d = c2239c;
        this.f7454e = c2239c2;
        this.f7455f = c2239c3;
        this.f7456g = c2239c4;
        this.f7457h = i3;
        this.f7458i = i4;
        this.f7459j = i5;
        this.f7460k = i6;
        this.f7466q = i7;
    }
}
