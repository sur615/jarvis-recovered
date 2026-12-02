package p176w;

import java.util.ArrayList;
import p168u.C2177c;
import p179x.C2272b;
import p187z.C2382f;

/* renamed from: w.g */
/* loaded from: classes.dex */
public final class C2243g extends AbstractC2245i {

    /* renamed from: A0 */
    public int f7468A0;

    /* renamed from: B0 */
    public C2272b f7469B0;

    /* renamed from: C0 */
    public C2382f f7470C0;

    /* renamed from: D0 */
    public int f7471D0;

    /* renamed from: E0 */
    public int f7472E0;

    /* renamed from: F0 */
    public int f7473F0;

    /* renamed from: G0 */
    public int f7474G0;

    /* renamed from: H0 */
    public int f7475H0;

    /* renamed from: I0 */
    public int f7476I0;

    /* renamed from: J0 */
    public float f7477J0;

    /* renamed from: K0 */
    public float f7478K0;

    /* renamed from: L0 */
    public float f7479L0;

    /* renamed from: M0 */
    public float f7480M0;

    /* renamed from: N0 */
    public float f7481N0;

    /* renamed from: O0 */
    public float f7482O0;

    /* renamed from: P0 */
    public int f7483P0;

    /* renamed from: Q0 */
    public int f7484Q0;

    /* renamed from: R0 */
    public int f7485R0;

    /* renamed from: S0 */
    public int f7486S0;

    /* renamed from: T0 */
    public int f7487T0;

    /* renamed from: U0 */
    public int f7488U0;

    /* renamed from: V0 */
    public int f7489V0;

    /* renamed from: W0 */
    public ArrayList f7490W0;

    /* renamed from: X0 */
    public C2240d[] f7491X0;

    /* renamed from: Y0 */
    public C2240d[] f7492Y0;

    /* renamed from: Z0 */
    public int[] f7493Z0;

    /* renamed from: a1 */
    public C2240d[] f7494a1;

    /* renamed from: b1 */
    public int f7495b1;

    /* renamed from: s0 */
    public int f7496s0;

    /* renamed from: t0 */
    public int f7497t0;

    /* renamed from: u0 */
    public int f7498u0;

    /* renamed from: v0 */
    public int f7499v0;

    /* renamed from: w0 */
    public int f7500w0;

    /* renamed from: x0 */
    public int f7501x0;

    /* renamed from: y0 */
    public boolean f7502y0;

    /* renamed from: z0 */
    public int f7503z0;

    @Override // p176w.AbstractC2245i
    /* renamed from: S */
    public final void mo4718S() {
        for (int i = 0; i < this.f7511r0; i++) {
            C2240d c2240d = this.f7510q0[i];
            if (c2240d != null) {
                c2240d.f7365F = true;
            }
        }
    }

    /* renamed from: T */
    public final int m4719T(C2240d c2240d, int i) {
        if (c2240d == null) {
            return 0;
        }
        int[] iArr = c2240d.f7417p0;
        if (iArr[1] == 3) {
            int i3 = c2240d.f7420s;
            if (i3 == 0) {
                return 0;
            }
            if (i3 == 2) {
                int i4 = (int) (c2240d.f7427z * i);
                if (i4 != c2240d.m4692k()) {
                    c2240d.f7398g = true;
                    m4721V(iArr[0], c2240d.m4696q(), 1, i4, c2240d);
                }
                return i4;
            }
            if (i3 == 1) {
                return c2240d.m4692k();
            }
            if (i3 == 3) {
                return (int) ((c2240d.m4696q() * c2240d.f7382W) + 0.5f);
            }
        }
        return c2240d.m4692k();
    }

    /* renamed from: U */
    public final int m4720U(C2240d c2240d, int i) {
        if (c2240d == null) {
            return 0;
        }
        int[] iArr = c2240d.f7417p0;
        if (iArr[0] == 3) {
            int i3 = c2240d.f7419r;
            if (i3 == 0) {
                return 0;
            }
            if (i3 == 2) {
                int i4 = (int) (c2240d.f7424w * i);
                if (i4 != c2240d.m4696q()) {
                    c2240d.f7398g = true;
                    m4721V(1, i4, iArr[1], c2240d.m4692k(), c2240d);
                }
                return i4;
            }
            if (i3 == 1) {
                return c2240d.m4696q();
            }
            if (i3 == 3) {
                return (int) ((c2240d.m4692k() * c2240d.f7382W) + 0.5f);
            }
        }
        return c2240d.m4696q();
    }

    /* renamed from: V */
    public final void m4721V(int i, int i3, int i4, int i5, C2240d c2240d) {
        C2382f c2382f;
        C2240d c2240d2;
        while (true) {
            c2382f = this.f7470C0;
            if (c2382f != null || (c2240d2 = this.f7379T) == null) {
                break;
            } else {
                this.f7470C0 = ((C2241e) c2240d2).f7444u0;
            }
        }
        C2272b c2272b = this.f7469B0;
        c2272b.f7589a = i;
        c2272b.f7590b = i4;
        c2272b.f7591c = i3;
        c2272b.f7592d = i5;
        c2382f.m4947b(c2240d, c2272b);
        c2240d.m4681O(c2272b.f7593e);
        c2240d.m4678L(c2272b.f7594f);
        c2240d.f7364E = c2272b.f7596h;
        c2240d.m4675I(c2272b.f7595g);
    }

    @Override // p176w.C2240d
    /* renamed from: b */
    public final void mo4653b(C2177c c2177c, boolean z2) {
        C2240d c2240d;
        float f3;
        int i;
        super.mo4653b(c2177c, z2);
        C2240d c2240d2 = this.f7379T;
        boolean z3 = c2240d2 != null && ((C2241e) c2240d2).f7445v0;
        int i3 = this.f7487T0;
        ArrayList arrayList = this.f7490W0;
        if (i3 != 0) {
            if (i3 == 1) {
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    ((C2242f) arrayList.get(i4)).m4713b(i4, z3, i4 == size + (-1));
                    i4++;
                }
            } else if (i3 != 2) {
                if (i3 == 3) {
                    int size2 = arrayList.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        ((C2242f) arrayList.get(i5)).m4713b(i5, z3, i5 == size2 + (-1));
                        i5++;
                    }
                }
            } else if (this.f7493Z0 != null && this.f7492Y0 != null && this.f7491X0 != null) {
                for (int i6 = 0; i6 < this.f7495b1; i6++) {
                    this.f7494a1[i6].m4672D();
                }
                int[] iArr = this.f7493Z0;
                int i7 = iArr[0];
                int i8 = iArr[1];
                float f4 = this.f7477J0;
                C2240d c2240d3 = null;
                int i9 = 0;
                while (i9 < i7) {
                    if (z3) {
                        i = (i7 - i9) - 1;
                        f3 = 1.0f - this.f7477J0;
                    } else {
                        f3 = f4;
                        i = i9;
                    }
                    C2240d c2240d4 = this.f7492Y0[i];
                    if (c2240d4 != null && c2240d4.f7399g0 != 8) {
                        C2239c c2239c = c2240d4.f7368I;
                        if (i9 == 0) {
                            c2240d4.m4687f(c2239c, this.f7368I, this.f7500w0);
                            c2240d4.f7403i0 = this.f7471D0;
                            c2240d4.f7393d0 = f3;
                        }
                        if (i9 == i7 - 1) {
                            c2240d4.m4687f(c2240d4.f7370K, this.f7370K, this.f7501x0);
                        }
                        if (i9 > 0 && c2240d3 != null) {
                            int i10 = this.f7483P0;
                            C2239c c2239c2 = c2240d3.f7370K;
                            c2240d4.m4687f(c2239c, c2239c2, i10);
                            c2240d3.m4687f(c2239c2, c2239c, 0);
                        }
                        c2240d3 = c2240d4;
                    }
                    i9++;
                    f4 = f3;
                }
                for (int i11 = 0; i11 < i8; i11++) {
                    C2240d c2240d5 = this.f7491X0[i11];
                    if (c2240d5 != null && c2240d5.f7399g0 != 8) {
                        C2239c c2239c3 = c2240d5.f7369J;
                        if (i11 == 0) {
                            c2240d5.m4687f(c2239c3, this.f7369J, this.f7496s0);
                            c2240d5.f7405j0 = this.f7472E0;
                            c2240d5.f7395e0 = this.f7478K0;
                        }
                        if (i11 == i8 - 1) {
                            c2240d5.m4687f(c2240d5.f7371L, this.f7371L, this.f7497t0);
                        }
                        if (i11 > 0 && c2240d3 != null) {
                            int i12 = this.f7484Q0;
                            C2239c c2239c4 = c2240d3.f7371L;
                            c2240d5.m4687f(c2239c3, c2239c4, i12);
                            c2240d3.m4687f(c2239c4, c2239c3, 0);
                        }
                        c2240d3 = c2240d5;
                    }
                }
                for (int i13 = 0; i13 < i7; i13++) {
                    for (int i14 = 0; i14 < i8; i14++) {
                        int i15 = (i14 * i7) + i13;
                        if (this.f7489V0 == 1) {
                            i15 = (i13 * i8) + i14;
                        }
                        C2240d[] c2240dArr = this.f7494a1;
                        if (i15 < c2240dArr.length && (c2240d = c2240dArr[i15]) != null && c2240d.f7399g0 != 8) {
                            C2240d c2240d6 = this.f7492Y0[i13];
                            C2240d c2240d7 = this.f7491X0[i14];
                            if (c2240d != c2240d6) {
                                c2240d.m4687f(c2240d.f7368I, c2240d6.f7368I, 0);
                                c2240d.m4687f(c2240d.f7370K, c2240d6.f7370K, 0);
                            }
                            if (c2240d != c2240d7) {
                                c2240d.m4687f(c2240d.f7369J, c2240d7.f7369J, 0);
                                c2240d.m4687f(c2240d.f7371L, c2240d7.f7371L, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((C2242f) arrayList.get(0)).m4713b(0, z3, true);
        }
        this.f7502y0 = false;
    }
}
