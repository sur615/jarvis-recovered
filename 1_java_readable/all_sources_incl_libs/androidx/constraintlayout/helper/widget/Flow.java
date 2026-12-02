package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import p176w.C2239c;
import p176w.C2240d;
import p176w.C2241e;
import p176w.C2242f;
import p176w.C2243g;
import p176w.C2244h;
import p179x.C2272b;
import p187z.AbstractC2394r;
import p187z.AbstractC2396t;
import p187z.C2382f;

/* loaded from: classes.dex */
public class Flow extends AbstractC2396t {

    /* renamed from: k */
    public final C2243g f3473k;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7842b = new int[32];
        this.f7848h = new HashMap();
        this.f7844d = context;
        super.mo4943g(attributeSet);
        C2243g c2243g = new C2243g();
        c2243g.f7496s0 = 0;
        c2243g.f7497t0 = 0;
        c2243g.f7498u0 = 0;
        c2243g.f7499v0 = 0;
        c2243g.f7500w0 = 0;
        c2243g.f7501x0 = 0;
        c2243g.f7502y0 = false;
        c2243g.f7503z0 = 0;
        c2243g.f7468A0 = 0;
        c2243g.f7469B0 = new C2272b();
        c2243g.f7470C0 = null;
        c2243g.f7471D0 = -1;
        c2243g.f7472E0 = -1;
        c2243g.f7473F0 = -1;
        c2243g.f7474G0 = -1;
        c2243g.f7475H0 = -1;
        c2243g.f7476I0 = -1;
        c2243g.f7477J0 = 0.5f;
        c2243g.f7478K0 = 0.5f;
        c2243g.f7479L0 = 0.5f;
        c2243g.f7480M0 = 0.5f;
        c2243g.f7481N0 = 0.5f;
        c2243g.f7482O0 = 0.5f;
        c2243g.f7483P0 = 0;
        c2243g.f7484Q0 = 0;
        c2243g.f7485R0 = 2;
        c2243g.f7486S0 = 2;
        c2243g.f7487T0 = 0;
        c2243g.f7488U0 = -1;
        c2243g.f7489V0 = 0;
        c2243g.f7490W0 = new ArrayList();
        c2243g.f7491X0 = null;
        c2243g.f7492Y0 = null;
        c2243g.f7493Z0 = null;
        c2243g.f7495b1 = 0;
        this.f3473k = c2243g;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC2394r.f8053b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.f3473k.f7489V0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    C2243g c2243g2 = this.f3473k;
                    int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    c2243g2.f7496s0 = dimensionPixelSize;
                    c2243g2.f7497t0 = dimensionPixelSize;
                    c2243g2.f7498u0 = dimensionPixelSize;
                    c2243g2.f7499v0 = dimensionPixelSize;
                } else if (index == 18) {
                    C2243g c2243g3 = this.f3473k;
                    int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    c2243g3.f7498u0 = dimensionPixelSize2;
                    c2243g3.f7500w0 = dimensionPixelSize2;
                    c2243g3.f7501x0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.f3473k.f7499v0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.f3473k.f7500w0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.f3473k.f7496s0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.f3473k.f7501x0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.f3473k.f7497t0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.f3473k.f7487T0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.f3473k.f7471D0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.f3473k.f7472E0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.f3473k.f7473F0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.f3473k.f7475H0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.f3473k.f7474G0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.f3473k.f7476I0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.f3473k.f7477J0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.f3473k.f7479L0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.f3473k.f7481N0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.f3473k.f7480M0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.f3473k.f7482O0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.f3473k.f7478K0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.f3473k.f7485R0 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.f3473k.f7486S0 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.f3473k.f7483P0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.f3473k.f7484Q0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.f3473k.f7488U0 = obtainStyledAttributes.getInt(index, -1);
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f7845e = this.f3473k;
        m4944i();
    }

    @Override // p187z.AbstractC2379c
    /* renamed from: h */
    public final void mo2147h(C2240d c2240d, boolean z2) {
        C2243g c2243g = this.f3473k;
        int i = c2243g.f7498u0;
        if (i > 0 || c2243g.f7499v0 > 0) {
            if (z2) {
                c2243g.f7500w0 = c2243g.f7499v0;
                c2243g.f7501x0 = i;
            } else {
                c2243g.f7500w0 = i;
                c2243g.f7501x0 = c2243g.f7499v0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x07ad  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x07c6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x07c9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x07b2  */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // p187z.AbstractC2396t
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo2148j(C2243g c2243g, int i, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int[] iArr;
        C2242f c2242f;
        char c3;
        ?? r22;
        int i13;
        int i14;
        int i15;
        int[] iArr2;
        int i16;
        int i17;
        C2240d[] c2240dArr;
        int i18;
        int i19;
        ArrayList arrayList;
        int[] iArr3;
        C2240d c2240d;
        int i20;
        int i21;
        int i22;
        int i23;
        Object obj;
        C2240d c2240d2;
        int i24;
        int i25;
        int i26;
        ArrayList arrayList2;
        int i27;
        int i28;
        int i29;
        C2240d c2240d3;
        int i30;
        int i31;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (c2243g == null) {
            setMeasuredDimension(0, 0);
            return;
        }
        if (c2243g.f7511r0 > 0) {
            C2240d c2240d4 = c2243g.f7379T;
            C2382f c2382f = c2240d4 != null ? ((C2241e) c2240d4).f7444u0 : null;
            if (c2382f == null) {
                c2243g.f7503z0 = 0;
                c2243g.f7468A0 = 0;
                c2243g.f7502y0 = false;
                setMeasuredDimension(c2243g.f7503z0, c2243g.f7468A0);
            }
            for (int i32 = 0; i32 < c2243g.f7511r0; i32++) {
                C2240d c2240d5 = c2243g.f7510q0[i32];
                if (c2240d5 != null && !(c2240d5 instanceof C2244h)) {
                    int m4691j = c2240d5.m4691j(0);
                    int m4691j2 = c2240d5.m4691j(1);
                    if (m4691j != 3 || c2240d5.f7419r == 1 || m4691j2 != 3 || c2240d5.f7420s == 1) {
                        if (m4691j == 3) {
                            m4691j = 2;
                        }
                        if (m4691j2 == 3) {
                            m4691j2 = 2;
                        }
                        C2272b c2272b = c2243g.f7469B0;
                        c2272b.f7589a = m4691j;
                        c2272b.f7590b = m4691j2;
                        c2272b.f7591c = c2240d5.m4696q();
                        c2272b.f7592d = c2240d5.m4692k();
                        c2382f.m4947b(c2240d5, c2272b);
                        c2240d5.m4681O(c2272b.f7593e);
                        c2240d5.m4678L(c2272b.f7594f);
                        c2240d5.m4675I(c2272b.f7595g);
                    }
                }
            }
        }
        int i33 = c2243g.f7500w0;
        int i34 = c2243g.f7501x0;
        int i35 = c2243g.f7496s0;
        int i36 = c2243g.f7497t0;
        int[] iArr4 = new int[2];
        int i37 = (size - i33) - i34;
        int i38 = c2243g.f7489V0;
        if (i38 == 1) {
            i37 = (size2 - i35) - i36;
        }
        if (i38 == 0) {
            if (c2243g.f7471D0 == -1) {
                c2243g.f7471D0 = 0;
            }
            if (c2243g.f7472E0 == -1) {
                c2243g.f7472E0 = 0;
            }
        } else {
            if (c2243g.f7471D0 == -1) {
                c2243g.f7471D0 = 0;
            }
            if (c2243g.f7472E0 == -1) {
                c2243g.f7472E0 = 0;
            }
        }
        C2240d[] c2240dArr2 = c2243g.f7510q0;
        int i39 = 0;
        int i40 = 0;
        while (true) {
            i4 = c2243g.f7511r0;
            if (i39 >= i4) {
                break;
            }
            if (c2243g.f7510q0[i39].f7399g0 == 8) {
                i40++;
            }
            i39++;
        }
        if (i40 > 0) {
            c2240dArr2 = new C2240d[i4 - i40];
            int i41 = 0;
            i4 = 0;
            while (i41 < c2243g.f7511r0) {
                C2240d c2240d6 = c2243g.f7510q0[i41];
                int i42 = i37;
                int[] iArr5 = iArr4;
                if (c2240d6.f7399g0 != 8) {
                    c2240dArr2[i4] = c2240d6;
                    i4++;
                }
                i41++;
                i37 = i42;
                iArr4 = iArr5;
            }
        }
        int i43 = i37;
        int[] iArr6 = iArr4;
        int i44 = i4;
        C2240d[] c2240dArr3 = c2240dArr2;
        c2243g.f7494a1 = c2240dArr3;
        c2243g.f7495b1 = i44;
        int i45 = c2243g.f7487T0;
        ArrayList arrayList3 = c2243g.f7490W0;
        if (i45 != 0) {
            C2239c c2239c = c2243g.f7369J;
            C2239c c2239c2 = c2243g.f7368I;
            C2239c c2239c3 = c2243g.f7370K;
            C2239c c2239c4 = c2243g.f7371L;
            int[] iArr7 = c2243g.f7417p0;
            if (i45 == 1) {
                i5 = i36;
                i6 = i35;
                i7 = i34;
                i8 = i33;
                i9 = mode;
                i10 = size;
                i11 = mode2;
                i12 = size2;
                iArr = iArr6;
                ArrayList arrayList4 = arrayList3;
                int i46 = c2243g.f7489V0;
                if (i44 != 0) {
                    arrayList4.clear();
                    C2242f c2242f2 = new C2242f(c2243g, i46, c2243g.f7368I, c2243g.f7369J, c2243g.f7370K, c2243g.f7371L, i43);
                    arrayList4.add(c2242f2);
                    if (i46 == 0) {
                        C2242f c2242f3 = c2242f2;
                        i17 = 0;
                        int i47 = 0;
                        int i48 = 0;
                        while (i48 < i44) {
                            C2240d c2240d7 = c2240dArr3[i48];
                            int m4720U = c2243g.m4720U(c2240d7, i43);
                            if (c2240d7.f7417p0[0] == 3) {
                                i17++;
                            }
                            int i49 = i17;
                            boolean z2 = (i47 == i43 || (c2243g.f7483P0 + i47) + m4720U > i43) && c2242f3.f7451b != null;
                            if (!z2 && i48 > 0 && (i21 = c2243g.f7488U0) > 0 && i48 % i21 == 0) {
                                z2 = true;
                            }
                            if (z2) {
                                iArr3 = iArr7;
                                c2240d = c2240d7;
                                i20 = i46;
                                C2242f c2242f4 = new C2242f(c2243g, i46, c2243g.f7368I, c2243g.f7369J, c2243g.f7370K, c2243g.f7371L, i43);
                                c2242f4.f7463n = i48;
                                arrayList4.add(c2242f4);
                                c2242f3 = c2242f4;
                            } else {
                                iArr3 = iArr7;
                                c2240d = c2240d7;
                                i20 = i46;
                                if (i48 > 0) {
                                    i47 = c2243g.f7483P0 + m4720U + i47;
                                    c2242f3.m4712a(c2240d);
                                    i48++;
                                    i17 = i49;
                                    iArr7 = iArr3;
                                    i46 = i20;
                                }
                            }
                            i47 = m4720U;
                            c2242f3.m4712a(c2240d);
                            i48++;
                            i17 = i49;
                            iArr7 = iArr3;
                            i46 = i20;
                        }
                        iArr2 = iArr7;
                        i16 = i46;
                    } else {
                        iArr2 = iArr7;
                        i16 = i46;
                        C2242f c2242f5 = c2242f2;
                        int i50 = 0;
                        i17 = 0;
                        int i51 = 0;
                        while (i50 < i44) {
                            C2240d c2240d8 = c2240dArr3[i50];
                            int m4719T = c2243g.m4719T(c2240d8, i43);
                            if (c2240d8.f7417p0[1] == 3) {
                                i17++;
                            }
                            int i52 = i17;
                            boolean z3 = (i51 == i43 || (c2243g.f7484Q0 + i51) + m4719T > i43) && c2242f5.f7451b != null;
                            if (!z3 && i50 > 0 && (i18 = c2243g.f7488U0) > 0 && i50 % i18 == 0) {
                                z3 = true;
                            }
                            if (z3) {
                                c2240dArr = c2240dArr3;
                                C2242f c2242f6 = new C2242f(c2243g, i16, c2243g.f7368I, c2243g.f7369J, c2243g.f7370K, c2243g.f7371L, i43);
                                c2242f6.f7463n = i50;
                                arrayList4.add(c2242f6);
                                i51 = m4719T;
                                c2242f5 = c2242f6;
                            } else {
                                c2240dArr = c2240dArr3;
                                i51 = i50 > 0 ? c2243g.f7484Q0 + m4719T + i51 : m4719T;
                            }
                            c2242f5.m4712a(c2240d8);
                            i50++;
                            i17 = i52;
                            c2240dArr3 = c2240dArr;
                        }
                    }
                    int size3 = arrayList4.size();
                    int i53 = c2243g.f7500w0;
                    int i54 = c2243g.f7496s0;
                    int i55 = c2243g.f7501x0;
                    int i56 = c2243g.f7497t0;
                    boolean z4 = iArr2[0] == 2 || iArr2[1] == 2;
                    if (i17 > 0 && z4) {
                        for (int i57 = 0; i57 < size3; i57++) {
                            C2242f c2242f7 = (C2242f) arrayList4.get(i57);
                            if (i16 == 0) {
                                c2242f7.m4716e(i43 - c2242f7.m4715d());
                            } else {
                                c2242f7.m4716e(i43 - c2242f7.m4714c());
                            }
                        }
                    }
                    int i58 = i54;
                    C2239c c2239c5 = c2239c2;
                    C2239c c2239c6 = c2239c3;
                    C2239c c2239c7 = c2239c4;
                    int i59 = 0;
                    int i60 = 0;
                    int i61 = 0;
                    int i62 = i53;
                    C2239c c2239c8 = c2239c;
                    while (i59 < size3) {
                        C2242f c2242f8 = (C2242f) arrayList4.get(i59);
                        if (i16 == 0) {
                            if (i59 < size3 - 1) {
                                c2239c7 = ((C2242f) arrayList4.get(i59 + 1)).f7451b.f7369J;
                                arrayList = arrayList4;
                                i56 = 0;
                            } else {
                                i56 = c2243g.f7497t0;
                                arrayList = arrayList4;
                                c2239c7 = c2239c4;
                            }
                            C2239c c2239c9 = c2242f8.f7451b.f7371L;
                            c2242f8.m4717f(i16, c2239c5, c2239c8, c2239c6, c2239c7, i62, i58, i55, i56, i43);
                            int max = Math.max(i60, c2242f8.m4715d());
                            int m4714c = c2242f8.m4714c() + i61;
                            if (i59 > 0) {
                                m4714c += c2243g.f7484Q0;
                            }
                            i19 = size3;
                            i60 = max;
                            i61 = m4714c;
                            c2239c8 = c2239c9;
                            arrayList4 = arrayList;
                            i58 = 0;
                        } else {
                            ArrayList arrayList5 = arrayList4;
                            if (i59 < size3 - 1) {
                                arrayList4 = arrayList5;
                                i19 = size3;
                                c2239c6 = ((C2242f) arrayList4.get(i59 + 1)).f7451b.f7368I;
                                i55 = 0;
                            } else {
                                arrayList4 = arrayList5;
                                i55 = c2243g.f7501x0;
                                i19 = size3;
                                c2239c6 = c2239c3;
                            }
                            C2239c c2239c10 = c2242f8.f7451b.f7370K;
                            c2242f8.m4717f(i16, c2239c5, c2239c8, c2239c6, c2239c7, i62, i58, i55, i56, i43);
                            int m4715d = c2242f8.m4715d() + i60;
                            int max2 = Math.max(i61, c2242f8.m4714c());
                            if (i59 > 0) {
                                m4715d += c2243g.f7483P0;
                            }
                            i60 = m4715d;
                            i61 = max2;
                            i62 = 0;
                            c2239c5 = c2239c10;
                        }
                        i59++;
                        size3 = i19;
                    }
                    iArr[0] = i60;
                    iArr[1] = i61;
                }
            } else if (i45 != 2) {
                if (i45 == 3) {
                    int i63 = c2243g.f7489V0;
                    if (i44 != 0) {
                        arrayList3.clear();
                        i12 = size2;
                        int i64 = i43;
                        iArr = iArr6;
                        i5 = i36;
                        i6 = i35;
                        i7 = i34;
                        i8 = i33;
                        i11 = mode2;
                        ArrayList arrayList6 = arrayList3;
                        C2242f c2242f9 = new C2242f(c2243g, i63, c2243g.f7368I, c2243g.f7369J, c2243g.f7370K, c2243g.f7371L, i64);
                        arrayList6.add(c2242f9);
                        if (i63 == 0) {
                            int i65 = 0;
                            i24 = 0;
                            int i66 = 0;
                            int i67 = 0;
                            while (i67 < i44) {
                                int i68 = i65 + 1;
                                C2240d c2240d9 = c2240dArr3[i67];
                                int i69 = i64;
                                int m4720U2 = c2243g.m4720U(c2240d9, i69);
                                if (c2240d9.f7417p0[0] == 3) {
                                    i24++;
                                }
                                int i70 = i24;
                                boolean z5 = (i66 == i69 || (c2243g.f7483P0 + i66) + m4720U2 > i69) && c2242f9.f7451b != null;
                                if (!z5 && i67 > 0 && (i31 = c2243g.f7488U0) > 0 && i68 > i31) {
                                    z5 = true;
                                }
                                if (z5) {
                                    i64 = i69;
                                    i29 = size;
                                    c2240d3 = c2240d9;
                                    i28 = mode;
                                    i30 = i67;
                                    c2242f9 = new C2242f(c2243g, i63, c2243g.f7368I, c2243g.f7369J, c2243g.f7370K, c2243g.f7371L, i64);
                                    c2242f9.f7463n = i30;
                                    arrayList6.add(c2242f9);
                                    i66 = m4720U2;
                                    i65 = i68;
                                } else {
                                    i64 = i69;
                                    i28 = mode;
                                    i29 = size;
                                    c2240d3 = c2240d9;
                                    i30 = i67;
                                    i66 = i30 > 0 ? c2243g.f7483P0 + m4720U2 + i66 : m4720U2;
                                    i65 = 0;
                                }
                                c2242f9.m4712a(c2240d3);
                                i67 = i30 + 1;
                                i24 = i70;
                                size = i29;
                                mode = i28;
                            }
                            i9 = mode;
                            i10 = size;
                        } else {
                            i9 = mode;
                            i10 = size;
                            int i71 = 0;
                            int i72 = 0;
                            int i73 = 0;
                            while (i73 < i44) {
                                C2240d c2240d10 = c2240dArr3[i73];
                                int i74 = i64;
                                int m4719T2 = c2243g.m4719T(c2240d10, i74);
                                if (c2240d10.f7417p0[1] == 3) {
                                    i71++;
                                }
                                int i75 = i71;
                                boolean z6 = (i72 == i74 || (c2243g.f7484Q0 + i72) + m4719T2 > i74) && c2242f9.f7451b != null;
                                if (!z6 && i73 > 0 && (i25 = c2243g.f7488U0) > 0 && i25 < 0) {
                                    z6 = true;
                                }
                                if (z6) {
                                    i64 = i74;
                                    c2242f9 = new C2242f(c2243g, i63, c2243g.f7368I, c2243g.f7369J, c2243g.f7370K, c2243g.f7371L, i74);
                                    c2242f9.f7463n = i73;
                                    arrayList6.add(c2242f9);
                                } else {
                                    i64 = i74;
                                    if (i73 > 0) {
                                        i72 = c2243g.f7484Q0 + m4719T2 + i72;
                                        c2242f9.m4712a(c2240d10);
                                        i73++;
                                        i71 = i75;
                                    }
                                }
                                i72 = m4719T2;
                                c2242f9.m4712a(c2240d10);
                                i73++;
                                i71 = i75;
                            }
                            i24 = i71;
                        }
                        int size4 = arrayList6.size();
                        int i76 = c2243g.f7500w0;
                        int i77 = c2243g.f7496s0;
                        int i78 = c2243g.f7501x0;
                        int i79 = c2243g.f7497t0;
                        boolean z7 = iArr7[0] == 2 || iArr7[1] == 2;
                        if (i24 > 0 && z7) {
                            int i80 = 0;
                            while (i80 < size4) {
                                C2242f c2242f10 = (C2242f) arrayList6.get(i80);
                                if (i63 == 0) {
                                    i27 = i64;
                                    c2242f10.m4716e(i27 - c2242f10.m4715d());
                                } else {
                                    i27 = i64;
                                    c2242f10.m4716e(i27 - c2242f10.m4714c());
                                }
                                i80++;
                                i64 = i27;
                            }
                        }
                        int i81 = i64;
                        C2239c c2239c11 = c2239c;
                        C2239c c2239c12 = c2239c2;
                        C2239c c2239c13 = c2239c3;
                        C2239c c2239c14 = c2239c4;
                        int i82 = 0;
                        int i83 = 0;
                        int i84 = 0;
                        while (i82 < size4) {
                            C2242f c2242f11 = (C2242f) arrayList6.get(i82);
                            if (i63 == 0) {
                                if (i82 < size4 - 1) {
                                    c2239c14 = ((C2242f) arrayList6.get(i82 + 1)).f7451b.f7369J;
                                    arrayList2 = arrayList6;
                                    i79 = 0;
                                } else {
                                    i79 = c2243g.f7497t0;
                                    arrayList2 = arrayList6;
                                    c2239c14 = c2239c4;
                                }
                                C2239c c2239c15 = c2242f11.f7451b.f7371L;
                                c2242f11.m4717f(i63, c2239c12, c2239c11, c2239c13, c2239c14, i76, i77, i78, i79, i81);
                                int max3 = Math.max(i83, c2242f11.m4715d());
                                int m4714c2 = c2242f11.m4714c() + i84;
                                if (i82 > 0) {
                                    m4714c2 += c2243g.f7484Q0;
                                }
                                i26 = size4;
                                i83 = max3;
                                i84 = m4714c2;
                                c2239c11 = c2239c15;
                                arrayList6 = arrayList2;
                                i77 = 0;
                            } else {
                                ArrayList arrayList7 = arrayList6;
                                if (i82 < size4 - 1) {
                                    arrayList6 = arrayList7;
                                    i26 = size4;
                                    c2239c13 = ((C2242f) arrayList6.get(i82 + 1)).f7451b.f7368I;
                                    i78 = 0;
                                } else {
                                    arrayList6 = arrayList7;
                                    i78 = c2243g.f7501x0;
                                    i26 = size4;
                                    c2239c13 = c2239c3;
                                }
                                C2239c c2239c16 = c2242f11.f7451b.f7370K;
                                c2242f11.m4717f(i63, c2239c12, c2239c11, c2239c13, c2239c14, i76, i77, i78, i79, i81);
                                int m4715d2 = c2242f11.m4715d() + i83;
                                int max4 = Math.max(i84, c2242f11.m4714c());
                                if (i82 > 0) {
                                    m4715d2 += c2243g.f7483P0;
                                }
                                i83 = m4715d2;
                                c2239c12 = c2239c16;
                                i84 = max4;
                                i76 = 0;
                            }
                            i82++;
                            size4 = i26;
                        }
                        iArr[0] = i83;
                        iArr[1] = i84;
                    }
                }
                i5 = i36;
                i6 = i35;
                i7 = i34;
                i8 = i33;
                i9 = mode;
                i10 = size;
                i11 = mode2;
                i12 = size2;
                iArr = iArr6;
            } else {
                i5 = i36;
                i6 = i35;
                i7 = i34;
                i8 = i33;
                i9 = mode;
                i10 = size;
                i11 = mode2;
                i12 = size2;
                iArr = iArr6;
                int i85 = c2243g.f7489V0;
                if (i85 == 0) {
                    int i86 = c2243g.f7488U0;
                    if (i86 <= 0) {
                        int i87 = 0;
                        i23 = 0;
                        for (int i88 = 0; i88 < i44; i88++) {
                            if (i88 > 0) {
                                i87 += c2243g.f7483P0;
                            }
                            C2240d c2240d11 = c2240dArr3[i88];
                            if (c2240d11 != null) {
                                int m4720U3 = c2243g.m4720U(c2240d11, i43) + i87;
                                if (m4720U3 > i43) {
                                    break;
                                }
                                i23++;
                                i87 = m4720U3;
                            }
                        }
                    } else {
                        i23 = i86;
                    }
                    i22 = 0;
                } else {
                    i22 = c2243g.f7488U0;
                    if (i22 <= 0) {
                        int i89 = 0;
                        int i90 = 0;
                        for (int i91 = 0; i91 < i44; i91++) {
                            if (i91 > 0) {
                                i89 += c2243g.f7484Q0;
                            }
                            C2240d c2240d12 = c2240dArr3[i91];
                            if (c2240d12 != null) {
                                int m4719T3 = c2243g.m4719T(c2240d12, i43) + i89;
                                if (m4719T3 > i43) {
                                    break;
                                }
                                i90++;
                                i89 = m4719T3;
                            }
                        }
                        i22 = i90;
                    }
                    i23 = 0;
                }
                if (c2243g.f7493Z0 == null) {
                    c2243g.f7493Z0 = new int[2];
                }
                boolean z8 = (i22 == 0 && i85 == 1) || (i23 == 0 && i85 == 0);
                while (!z8) {
                    if (i85 == 0) {
                        i22 = (int) Math.ceil(i44 / i23);
                    } else {
                        i23 = (int) Math.ceil(i44 / i22);
                    }
                    C2240d[] c2240dArr4 = c2243g.f7492Y0;
                    if (c2240dArr4 == null || c2240dArr4.length < i23) {
                        obj = null;
                        c2243g.f7492Y0 = new C2240d[i23];
                    } else {
                        obj = null;
                        Arrays.fill(c2240dArr4, (Object) null);
                    }
                    C2240d[] c2240dArr5 = c2243g.f7491X0;
                    if (c2240dArr5 == null || c2240dArr5.length < i22) {
                        c2243g.f7491X0 = new C2240d[i22];
                    } else {
                        Arrays.fill(c2240dArr5, obj);
                    }
                    for (int i92 = 0; i92 < i23; i92++) {
                        for (int i93 = 0; i93 < i22; i93++) {
                            int i94 = (i93 * i23) + i92;
                            if (i85 == 1) {
                                i94 = (i92 * i22) + i93;
                            }
                            if (i94 < c2240dArr3.length && (c2240d2 = c2240dArr3[i94]) != null) {
                                int m4720U4 = c2243g.m4720U(c2240d2, i43);
                                C2240d c2240d13 = c2243g.f7492Y0[i92];
                                if (c2240d13 == null || c2240d13.m4696q() < m4720U4) {
                                    c2243g.f7492Y0[i92] = c2240d2;
                                }
                                int m4719T4 = c2243g.m4719T(c2240d2, i43);
                                C2240d c2240d14 = c2243g.f7491X0[i93];
                                if (c2240d14 == null || c2240d14.m4692k() < m4719T4) {
                                    c2243g.f7491X0[i93] = c2240d2;
                                }
                            }
                        }
                    }
                    int i95 = 0;
                    for (int i96 = 0; i96 < i23; i96++) {
                        C2240d c2240d15 = c2243g.f7492Y0[i96];
                        if (c2240d15 != null) {
                            if (i96 > 0) {
                                i95 += c2243g.f7483P0;
                            }
                            i95 = c2243g.m4720U(c2240d15, i43) + i95;
                        }
                    }
                    int i97 = 0;
                    for (int i98 = 0; i98 < i22; i98++) {
                        C2240d c2240d16 = c2243g.f7491X0[i98];
                        if (c2240d16 != null) {
                            if (i98 > 0) {
                                i97 += c2243g.f7484Q0;
                            }
                            i97 = c2243g.m4719T(c2240d16, i43) + i97;
                        }
                    }
                    iArr[0] = i95;
                    iArr[1] = i97;
                    if (i85 == 0) {
                        if (i95 > i43 && i23 > 1) {
                            i23--;
                        }
                        z8 = true;
                    } else {
                        if (i97 > i43 && i22 > 1) {
                            i22--;
                        }
                        z8 = true;
                    }
                }
                int[] iArr8 = c2243g.f7493Z0;
                iArr8[0] = i23;
                iArr8[1] = i22;
            }
        } else {
            i5 = i36;
            i6 = i35;
            i7 = i34;
            i8 = i33;
            i9 = mode;
            i10 = size;
            i11 = mode2;
            i12 = size2;
            iArr = iArr6;
            int i99 = c2243g.f7489V0;
            if (i44 != 0) {
                if (arrayList3.size() == 0) {
                    c2242f = new C2242f(c2243g, i99, c2243g.f7368I, c2243g.f7369J, c2243g.f7370K, c2243g.f7371L, i43);
                    arrayList3.add(c2242f);
                } else {
                    c2242f = (C2242f) arrayList3.get(0);
                    c2242f.f7452c = 0;
                    c2242f.f7451b = null;
                    c2242f.f7461l = 0;
                    c2242f.f7462m = 0;
                    c2242f.f7463n = 0;
                    c2242f.f7464o = 0;
                    c2242f.f7465p = 0;
                    c2242f.m4717f(i99, c2243g.f7368I, c2243g.f7369J, c2243g.f7370K, c2243g.f7371L, c2243g.f7500w0, c2243g.f7496s0, c2243g.f7501x0, c2243g.f7497t0, i43);
                }
                for (int i100 = 0; i100 < i44; i100++) {
                    c2242f.m4712a(c2240dArr3[i100]);
                }
                c3 = 0;
                iArr[0] = c2242f.m4715d();
                r22 = 1;
                iArr[1] = c2242f.m4714c();
                int i101 = iArr[c3] + i8 + i7;
                int i102 = iArr[r22] + i6 + i5;
                i13 = i9;
                if (i13 != 1073741824) {
                    i14 = i11;
                    i15 = i10;
                } else {
                    if (i13 == Integer.MIN_VALUE) {
                        i15 = Math.min(i101, i10);
                    } else if (i13 == 0) {
                        i15 = i101;
                    } else {
                        i14 = i11;
                        i15 = 0;
                    }
                    i14 = i11;
                }
                int min = i14 != 1073741824 ? i12 : i14 == Integer.MIN_VALUE ? Math.min(i102, i12) : i14 == 0 ? i102 : 0;
                c2243g.f7503z0 = i15;
                c2243g.f7468A0 = min;
                c2243g.m4681O(i15);
                c2243g.m4678L(min);
                c2243g.f7502y0 = c2243g.f7511r0 <= 0 ? r22 : false;
                setMeasuredDimension(c2243g.f7503z0, c2243g.f7468A0);
            }
        }
        c3 = 0;
        r22 = 1;
        int i1012 = iArr[c3] + i8 + i7;
        int i1022 = iArr[r22] + i6 + i5;
        i13 = i9;
        if (i13 != 1073741824) {
        }
        if (i14 != 1073741824) {
        }
        c2243g.f7503z0 = i15;
        c2243g.f7468A0 = min;
        c2243g.m4681O(i15);
        c2243g.m4678L(min);
        c2243g.f7502y0 = c2243g.f7511r0 <= 0 ? r22 : false;
        setMeasuredDimension(c2243g.f7503z0, c2243g.f7468A0);
    }

    @Override // p187z.AbstractC2379c, android.view.View
    public final void onMeasure(int i, int i3) {
        mo2148j(this.f3473k, i, i3);
    }

    public void setFirstHorizontalBias(float f3) {
        this.f3473k.f7479L0 = f3;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.f3473k.f7473F0 = i;
        requestLayout();
    }

    public void setFirstVerticalBias(float f3) {
        this.f3473k.f7480M0 = f3;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.f3473k.f7474G0 = i;
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.f3473k.f7485R0 = i;
        requestLayout();
    }

    public void setHorizontalBias(float f3) {
        this.f3473k.f7477J0 = f3;
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.f3473k.f7483P0 = i;
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.f3473k.f7471D0 = i;
        requestLayout();
    }

    public void setLastHorizontalBias(float f3) {
        this.f3473k.f7481N0 = f3;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i) {
        this.f3473k.f7475H0 = i;
        requestLayout();
    }

    public void setLastVerticalBias(float f3) {
        this.f3473k.f7482O0 = f3;
        requestLayout();
    }

    public void setLastVerticalStyle(int i) {
        this.f3473k.f7476I0 = i;
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.f3473k.f7488U0 = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        this.f3473k.f7489V0 = i;
        requestLayout();
    }

    public void setPadding(int i) {
        C2243g c2243g = this.f3473k;
        c2243g.f7496s0 = i;
        c2243g.f7497t0 = i;
        c2243g.f7498u0 = i;
        c2243g.f7499v0 = i;
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.f3473k.f7497t0 = i;
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.f3473k.f7500w0 = i;
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.f3473k.f7501x0 = i;
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.f3473k.f7496s0 = i;
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.f3473k.f7486S0 = i;
        requestLayout();
    }

    public void setVerticalBias(float f3) {
        this.f3473k.f7478K0 = f3;
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.f3473k.f7484Q0 = i;
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.f3473k.f7472E0 = i;
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.f3473k.f7487T0 = i;
        requestLayout();
    }
}
