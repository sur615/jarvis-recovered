package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.google.crypto.tink.shaded.protobuf.C1275m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;
import p017E0.RunnableC0181h;
import p019E2.C0197c;
import p055P.AbstractC0521P;
import p089Z.AbstractC0949g;
import p135l0.AbstractC1595V;
import p135l0.AbstractC1604c;
import p135l0.C1575A;
import p135l0.C1580F;
import p135l0.C1594U;
import p135l0.C1596W;
import p135l0.C1603b0;
import p135l0.C1615h0;
import p135l0.C1631p0;
import p135l0.C1633q0;
import p135l0.C1635r0;
import p135l0.C1637s0;
import p135l0.C1639t0;
import p135l0.InterfaceC1613g0;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends AbstractC1595V implements InterfaceC1613g0 {

    /* renamed from: B */
    public final C0197c f3792B;

    /* renamed from: C */
    public final int f3793C;

    /* renamed from: D */
    public boolean f3794D;

    /* renamed from: E */
    public boolean f3795E;

    /* renamed from: F */
    public C1637s0 f3796F;

    /* renamed from: G */
    public final Rect f3797G;

    /* renamed from: H */
    public final C1631p0 f3798H;

    /* renamed from: I */
    public final boolean f3799I;

    /* renamed from: J */
    public int[] f3800J;

    /* renamed from: K */
    public final RunnableC0181h f3801K;

    /* renamed from: p */
    public final int f3802p;

    /* renamed from: q */
    public final C1639t0[] f3803q;

    /* renamed from: r */
    public final AbstractC0949g f3804r;

    /* renamed from: s */
    public final AbstractC0949g f3805s;

    /* renamed from: t */
    public final int f3806t;

    /* renamed from: u */
    public int f3807u;

    /* renamed from: v */
    public final C1575A f3808v;

    /* renamed from: w */
    public boolean f3809w;

    /* renamed from: y */
    public final BitSet f3811y;

    /* renamed from: x */
    public boolean f3810x = false;

    /* renamed from: z */
    public int f3812z = -1;

    /* renamed from: A */
    public int f3791A = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i3) {
        this.f3802p = -1;
        this.f3809w = false;
        C0197c c0197c = new C0197c(17, false);
        this.f3792B = c0197c;
        this.f3793C = 2;
        this.f3797G = new Rect();
        this.f3798H = new C1631p0(this);
        this.f3799I = true;
        this.f3801K = new RunnableC0181h(9, this);
        C1594U m3569I = AbstractC1595V.m3569I(context, attributeSet, i, i3);
        int i4 = m3569I.f5674a;
        if (i4 != 0 && i4 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        mo2315c(null);
        if (i4 != this.f3806t) {
            this.f3806t = i4;
            AbstractC0949g abstractC0949g = this.f3804r;
            this.f3804r = this.f3805s;
            this.f3805s = abstractC0949g;
            m3589n0();
        }
        int i5 = m3569I.f5675b;
        mo2315c(null);
        if (i5 != this.f3802p) {
            c0197c.m474e();
            m3589n0();
            this.f3802p = i5;
            this.f3811y = new BitSet(this.f3802p);
            this.f3803q = new C1639t0[this.f3802p];
            for (int i6 = 0; i6 < this.f3802p; i6++) {
                this.f3803q[i6] = new C1639t0(this, i6);
            }
            m3589n0();
        }
        boolean z2 = m3569I.f5676c;
        mo2315c(null);
        C1637s0 c1637s0 = this.f3796F;
        if (c1637s0 != null && c1637s0.f5884i != z2) {
            c1637s0.f5884i = z2;
        }
        this.f3809w = z2;
        m3589n0();
        C1575A c1575a = new C1575A();
        c1575a.f5604a = true;
        c1575a.f5609f = 0;
        c1575a.f5610g = 0;
        this.f3808v = c1575a;
        this.f3804r = AbstractC0949g.m1945b(this, this.f3806t);
        this.f3805s = AbstractC0949g.m1945b(this, 1 - this.f3806t);
    }

    /* renamed from: f1 */
    public static int m2392f1(int i, int i3, int i4) {
        if (i3 == 0 && i4 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i3) - i4), mode) : i;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: B0 */
    public final boolean mo2251B0() {
        return this.f3796F == null;
    }

    /* renamed from: C0 */
    public final int m2393C0(int i) {
        if (m3595v() == 0) {
            return this.f3810x ? 1 : -1;
        }
        return (i < m2403M0()) != this.f3810x ? -1 : 1;
    }

    /* renamed from: D0 */
    public final boolean m2394D0() {
        int m2403M0;
        if (m3595v() != 0 && this.f3793C != 0 && this.f5684g) {
            if (this.f3810x) {
                m2403M0 = m2404N0();
                m2403M0();
            } else {
                m2403M0 = m2403M0();
                m2404N0();
            }
            C0197c c0197c = this.f3792B;
            if (m2403M0 == 0 && m2411R0() != null) {
                c0197c.m474e();
                this.f5683f = true;
                m3589n0();
                return true;
            }
        }
        return false;
    }

    /* renamed from: E0 */
    public final int m2395E0(C1615h0 c1615h0) {
        if (m3595v() == 0) {
            return 0;
        }
        AbstractC0949g abstractC0949g = this.f3804r;
        boolean z2 = !this.f3799I;
        return AbstractC1604c.m3634c(c1615h0, abstractC0949g, m2400J0(z2), m2399I0(z2), this, this.f3799I);
    }

    /* renamed from: F0 */
    public final int m2396F0(C1615h0 c1615h0) {
        if (m3595v() == 0) {
            return 0;
        }
        AbstractC0949g abstractC0949g = this.f3804r;
        boolean z2 = !this.f3799I;
        return AbstractC1604c.m3635d(c1615h0, abstractC0949g, m2400J0(z2), m2399I0(z2), this, this.f3799I, this.f3810x);
    }

    /* renamed from: G0 */
    public final int m2397G0(C1615h0 c1615h0) {
        if (m3595v() == 0) {
            return 0;
        }
        AbstractC0949g abstractC0949g = this.f3804r;
        boolean z2 = !this.f3799I;
        return AbstractC1604c.m3636e(c1615h0, abstractC0949g, m2400J0(z2), m2399I0(z2), this, this.f3799I);
    }

    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    /* renamed from: H0 */
    public final int m2398H0(C1603b0 c1603b0, C1575A c1575a, C1615h0 c1615h0) {
        C1639t0 c1639t0;
        ?? r6;
        int i;
        int m3706h;
        int mo1948d;
        int mo1957m;
        int mo1948d2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = 0;
        int i8 = 1;
        this.f3811y.set(0, this.f3802p, true);
        C1575A c1575a2 = this.f3808v;
        int i9 = c1575a2.f5612i ? c1575a.f5608e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : c1575a.f5608e == 1 ? c1575a.f5610g + c1575a.f5605b : c1575a.f5609f - c1575a.f5605b;
        int i10 = c1575a.f5608e;
        for (int i11 = 0; i11 < this.f3802p; i11++) {
            if (!this.f3803q[i11].f5892a.isEmpty()) {
                m2424e1(this.f3803q[i11], i10, i9);
            }
        }
        int mo1953i = this.f3810x ? this.f3804r.mo1953i() : this.f3804r.mo1957m();
        boolean z2 = false;
        while (true) {
            int i12 = c1575a.f5606c;
            if (((i12 < 0 || i12 >= c1615h0.m3667b()) ? i7 : i8) == 0 || (!c1575a2.f5612i && this.f3811y.isEmpty())) {
                break;
            }
            View view = c1603b0.m3631k(c1575a.f5606c, Long.MAX_VALUE).f5799a;
            c1575a.f5606c += c1575a.f5607d;
            C1633q0 c1633q0 = (C1633q0) view.getLayoutParams();
            int m3672b = c1633q0.f5693a.m3672b();
            C0197c c0197c = this.f3792B;
            int[] iArr = (int[]) c0197c.f709c;
            int i13 = (iArr == null || m3672b >= iArr.length) ? -1 : iArr[m3672b];
            if (i13 == -1) {
                if (m2415V0(c1575a.f5608e)) {
                    i6 = this.f3802p - i8;
                    i5 = -1;
                    i4 = -1;
                } else {
                    i4 = i8;
                    i5 = this.f3802p;
                    i6 = i7;
                }
                C1639t0 c1639t02 = null;
                if (c1575a.f5608e == i8) {
                    int mo1957m2 = this.f3804r.mo1957m();
                    int i14 = Integer.MAX_VALUE;
                    while (i6 != i5) {
                        C1639t0 c1639t03 = this.f3803q[i6];
                        int m3704f = c1639t03.m3704f(mo1957m2);
                        if (m3704f < i14) {
                            i14 = m3704f;
                            c1639t02 = c1639t03;
                        }
                        i6 += i4;
                    }
                } else {
                    int mo1953i2 = this.f3804r.mo1953i();
                    int i15 = Integer.MIN_VALUE;
                    while (i6 != i5) {
                        C1639t0 c1639t04 = this.f3803q[i6];
                        int m3706h2 = c1639t04.m3706h(mo1953i2);
                        if (m3706h2 > i15) {
                            c1639t02 = c1639t04;
                            i15 = m3706h2;
                        }
                        i6 += i4;
                    }
                }
                c1639t0 = c1639t02;
                c0197c.m489v(m3672b);
                ((int[]) c0197c.f709c)[m3672b] = c1639t0.f5896e;
            } else {
                c1639t0 = this.f3803q[i13];
            }
            c1633q0.f5865e = c1639t0;
            if (c1575a.f5608e == 1) {
                r6 = 0;
                m3584b(view, -1, false);
            } else {
                r6 = 0;
                m3584b(view, 0, false);
            }
            if (this.f3806t == 1) {
                i = 1;
                m2413T0(view, AbstractC1595V.m3573w(r6, this.f3807u, this.f5689l, r6, ((ViewGroup.MarginLayoutParams) c1633q0).width), AbstractC1595V.m3573w(true, this.f5692o, this.f5690m, m3578D() + m3581G(), ((ViewGroup.MarginLayoutParams) c1633q0).height));
            } else {
                i = 1;
                m2413T0(view, AbstractC1595V.m3573w(true, this.f5691n, this.f5689l, m3580F() + m3579E(), ((ViewGroup.MarginLayoutParams) c1633q0).width), AbstractC1595V.m3573w(false, this.f3807u, this.f5690m, 0, ((ViewGroup.MarginLayoutParams) c1633q0).height));
            }
            if (c1575a.f5608e == i) {
                mo1948d = c1639t0.m3704f(mo1953i);
                m3706h = this.f3804r.mo1948d(view) + mo1948d;
            } else {
                m3706h = c1639t0.m3706h(mo1953i);
                mo1948d = m3706h - this.f3804r.mo1948d(view);
            }
            if (c1575a.f5608e == 1) {
                C1639t0 c1639t05 = c1633q0.f5865e;
                c1639t05.getClass();
                C1633q0 c1633q02 = (C1633q0) view.getLayoutParams();
                c1633q02.f5865e = c1639t05;
                ArrayList arrayList = c1639t05.f5892a;
                arrayList.add(view);
                c1639t05.f5894c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    c1639t05.f5893b = Integer.MIN_VALUE;
                }
                if (c1633q02.f5693a.m3679i() || c1633q02.f5693a.m3682l()) {
                    c1639t05.f5895d = c1639t05.f5897f.f3804r.mo1948d(view) + c1639t05.f5895d;
                }
            } else {
                C1639t0 c1639t06 = c1633q0.f5865e;
                c1639t06.getClass();
                C1633q0 c1633q03 = (C1633q0) view.getLayoutParams();
                c1633q03.f5865e = c1639t06;
                ArrayList arrayList2 = c1639t06.f5892a;
                arrayList2.add(0, view);
                c1639t06.f5893b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    c1639t06.f5894c = Integer.MIN_VALUE;
                }
                if (c1633q03.f5693a.m3679i() || c1633q03.f5693a.m3682l()) {
                    c1639t06.f5895d = c1639t06.f5897f.f3804r.mo1948d(view) + c1639t06.f5895d;
                }
            }
            if (m2412S0() && this.f3806t == 1) {
                mo1948d2 = this.f3805s.mo1953i() - (((this.f3802p - 1) - c1639t0.f5896e) * this.f3807u);
                mo1957m = mo1948d2 - this.f3805s.mo1948d(view);
            } else {
                mo1957m = this.f3805s.mo1957m() + (c1639t0.f5896e * this.f3807u);
                mo1948d2 = this.f3805s.mo1948d(view) + mo1957m;
            }
            if (this.f3806t == 1) {
                AbstractC1595V.m3571N(view, mo1957m, mo1948d, mo1948d2, m3706h);
            } else {
                AbstractC1595V.m3571N(view, mo1948d, mo1957m, m3706h, mo1948d2);
            }
            m2424e1(c1639t0, c1575a2.f5608e, i9);
            m2417X0(c1603b0, c1575a2);
            if (c1575a2.f5611h && view.hasFocusable()) {
                i3 = 0;
                this.f3811y.set(c1639t0.f5896e, false);
            } else {
                i3 = 0;
            }
            i7 = i3;
            i8 = 1;
            z2 = true;
        }
        int i16 = i7;
        if (!z2) {
            m2417X0(c1603b0, c1575a2);
        }
        int mo1957m3 = c1575a2.f5608e == -1 ? this.f3804r.mo1957m() - m2408P0(this.f3804r.mo1957m()) : m2406O0(this.f3804r.mo1953i()) - this.f3804r.mo1953i();
        return mo1957m3 > 0 ? Math.min(c1575a.f5605b, mo1957m3) : i16;
    }

    /* renamed from: I0 */
    public final View m2399I0(boolean z2) {
        int mo1957m = this.f3804r.mo1957m();
        int mo1953i = this.f3804r.mo1953i();
        View view = null;
        for (int m3595v = m3595v() - 1; m3595v >= 0; m3595v--) {
            View m3593u = m3593u(m3595v);
            int mo1950f = this.f3804r.mo1950f(m3593u);
            int mo1947c = this.f3804r.mo1947c(m3593u);
            if (mo1947c > mo1957m && mo1950f < mo1953i) {
                if (mo1947c <= mo1953i || !z2) {
                    return m3593u;
                }
                if (view == null) {
                    view = m3593u;
                }
            }
        }
        return view;
    }

    /* renamed from: J0 */
    public final View m2400J0(boolean z2) {
        int mo1957m = this.f3804r.mo1957m();
        int mo1953i = this.f3804r.mo1953i();
        int m3595v = m3595v();
        View view = null;
        for (int i = 0; i < m3595v; i++) {
            View m3593u = m3593u(i);
            int mo1950f = this.f3804r.mo1950f(m3593u);
            if (this.f3804r.mo1947c(m3593u) > mo1957m && mo1950f < mo1953i) {
                if (mo1950f >= mo1957m || !z2) {
                    return m3593u;
                }
                if (view == null) {
                    view = m3593u;
                }
            }
        }
        return view;
    }

    /* renamed from: K0 */
    public final void m2401K0(C1603b0 c1603b0, C1615h0 c1615h0, boolean z2) {
        int mo1953i;
        int m2406O0 = m2406O0(Integer.MIN_VALUE);
        if (m2406O0 != Integer.MIN_VALUE && (mo1953i = this.f3804r.mo1953i() - m2406O0) > 0) {
            int i = mo1953i - (-m2421b1(-mo1953i, c1603b0, c1615h0));
            if (!z2 || i <= 0) {
                return;
            }
            this.f3804r.mo1962r(i);
        }
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: L */
    public final boolean mo2297L() {
        return this.f3793C != 0;
    }

    /* renamed from: L0 */
    public final void m2402L0(C1603b0 c1603b0, C1615h0 c1615h0, boolean z2) {
        int mo1957m;
        int m2408P0 = m2408P0(Integer.MAX_VALUE);
        if (m2408P0 != Integer.MAX_VALUE && (mo1957m = m2408P0 - this.f3804r.mo1957m()) > 0) {
            int m2421b1 = mo1957m - m2421b1(mo1957m, c1603b0, c1615h0);
            if (!z2 || m2421b1 <= 0) {
                return;
            }
            this.f3804r.mo1962r(-m2421b1);
        }
    }

    /* renamed from: M0 */
    public final int m2403M0() {
        if (m3595v() == 0) {
            return 0;
        }
        return AbstractC1595V.m3568H(m3593u(0));
    }

    /* renamed from: N0 */
    public final int m2404N0() {
        int m3595v = m3595v();
        if (m3595v == 0) {
            return 0;
        }
        return AbstractC1595V.m3568H(m3593u(m3595v - 1));
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: O */
    public final void mo2405O(int i) {
        super.mo2405O(i);
        for (int i3 = 0; i3 < this.f3802p; i3++) {
            C1639t0 c1639t0 = this.f3803q[i3];
            int i4 = c1639t0.f5893b;
            if (i4 != Integer.MIN_VALUE) {
                c1639t0.f5893b = i4 + i;
            }
            int i5 = c1639t0.f5894c;
            if (i5 != Integer.MIN_VALUE) {
                c1639t0.f5894c = i5 + i;
            }
        }
    }

    /* renamed from: O0 */
    public final int m2406O0(int i) {
        int m3704f = this.f3803q[0].m3704f(i);
        for (int i3 = 1; i3 < this.f3802p; i3++) {
            int m3704f2 = this.f3803q[i3].m3704f(i);
            if (m3704f2 > m3704f) {
                m3704f = m3704f2;
            }
        }
        return m3704f;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: P */
    public final void mo2407P(int i) {
        super.mo2407P(i);
        for (int i3 = 0; i3 < this.f3802p; i3++) {
            C1639t0 c1639t0 = this.f3803q[i3];
            int i4 = c1639t0.f5893b;
            if (i4 != Integer.MIN_VALUE) {
                c1639t0.f5893b = i4 + i;
            }
            int i5 = c1639t0.f5894c;
            if (i5 != Integer.MIN_VALUE) {
                c1639t0.f5894c = i5 + i;
            }
        }
    }

    /* renamed from: P0 */
    public final int m2408P0(int i) {
        int m3706h = this.f3803q[0].m3706h(i);
        for (int i3 = 1; i3 < this.f3802p; i3++) {
            int m3706h2 = this.f3803q[i3].m3706h(i);
            if (m3706h2 < m3706h) {
                m3706h = m3706h2;
            }
        }
        return m3706h;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: Q */
    public final void mo2409Q() {
        this.f3792B.m474e();
        for (int i = 0; i < this.f3802p; i++) {
            this.f3803q[i].m3700b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c7  */
    /* renamed from: Q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2410Q0(int i, int i3, int i4) {
        int i5;
        int i6;
        C0197c c0197c;
        int[] iArr;
        ArrayList arrayList;
        int i7;
        int m2404N0 = this.f3810x ? m2404N0() : m2403M0();
        if (i4 != 8) {
            i5 = i + i3;
        } else {
            if (i >= i3) {
                i5 = i + 1;
                i6 = i3;
                c0197c = this.f3792B;
                iArr = (int[]) c0197c.f709c;
                if (iArr != null && i6 < iArr.length) {
                    arrayList = (ArrayList) c0197c.f710d;
                    if (arrayList != null) {
                        C1635r0 c1635r0 = null;
                        if (arrayList != null) {
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size < 0) {
                                    break;
                                }
                                C1635r0 c1635r02 = (C1635r0) ((ArrayList) c0197c.f710d).get(size);
                                if (c1635r02.f5869b == i6) {
                                    c1635r0 = c1635r02;
                                    break;
                                }
                                size--;
                            }
                        }
                        if (c1635r0 != null) {
                            ((ArrayList) c0197c.f710d).remove(c1635r0);
                        }
                        int size2 = ((ArrayList) c0197c.f710d).size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size2) {
                                i8 = -1;
                                break;
                            } else if (((C1635r0) ((ArrayList) c0197c.f710d).get(i8)).f5869b >= i6) {
                                break;
                            } else {
                                i8++;
                            }
                        }
                        if (i8 != -1) {
                            C1635r0 c1635r03 = (C1635r0) ((ArrayList) c0197c.f710d).get(i8);
                            ((ArrayList) c0197c.f710d).remove(i8);
                            i7 = c1635r03.f5869b;
                            if (i7 == -1) {
                                int[] iArr2 = (int[]) c0197c.f709c;
                                Arrays.fill(iArr2, i6, iArr2.length, -1);
                                int length = ((int[]) c0197c.f709c).length;
                            } else {
                                Arrays.fill((int[]) c0197c.f709c, i6, Math.min(i7 + 1, ((int[]) c0197c.f709c).length), -1);
                            }
                        }
                    }
                    i7 = -1;
                    if (i7 == -1) {
                    }
                }
                if (i4 != 1) {
                    c0197c.m458C(i, i3);
                } else if (i4 == 2) {
                    c0197c.m459D(i, i3);
                } else if (i4 == 8) {
                    c0197c.m459D(i, 1);
                    c0197c.m458C(i3, 1);
                }
                if (i5 > m2404N0) {
                    return;
                }
                if (i6 <= (this.f3810x ? m2403M0() : m2404N0())) {
                    m3589n0();
                    return;
                }
                return;
            }
            i5 = i3 + 1;
        }
        i6 = i;
        c0197c = this.f3792B;
        iArr = (int[]) c0197c.f709c;
        if (iArr != null) {
            arrayList = (ArrayList) c0197c.f710d;
            if (arrayList != null) {
            }
            i7 = -1;
            if (i7 == -1) {
            }
        }
        if (i4 != 1) {
        }
        if (i5 > m2404N0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x002c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f7  */
    /* renamed from: R0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View m2411R0() {
        int m3595v = m3595v();
        int i = m3595v - 1;
        BitSet bitSet = new BitSet(this.f3802p);
        bitSet.set(0, this.f3802p, true);
        char c3 = (this.f3806t == 1 && m2412S0()) ? (char) 1 : (char) 65535;
        if (this.f3810x) {
            m3595v = -1;
        } else {
            i = 0;
        }
        int i3 = i < m3595v ? 1 : -1;
        while (i != m3595v) {
            View m3593u = m3593u(i);
            C1633q0 c1633q0 = (C1633q0) m3593u.getLayoutParams();
            if (bitSet.get(c1633q0.f5865e.f5896e)) {
                C1639t0 c1639t0 = c1633q0.f5865e;
                if (this.f3810x) {
                    int i4 = c1639t0.f5894c;
                    if (i4 == Integer.MIN_VALUE) {
                        c1639t0.m3699a();
                        i4 = c1639t0.f5894c;
                    }
                    if (i4 < this.f3804r.mo1953i()) {
                        ArrayList arrayList = c1639t0.f5892a;
                        ((C1633q0) ((View) arrayList.get(arrayList.size() - 1)).getLayoutParams()).getClass();
                        return m3593u;
                    }
                    bitSet.clear(c1633q0.f5865e.f5896e);
                } else {
                    int i5 = c1639t0.f5893b;
                    if (i5 == Integer.MIN_VALUE) {
                        View view = (View) c1639t0.f5892a.get(0);
                        C1633q0 c1633q02 = (C1633q0) view.getLayoutParams();
                        c1639t0.f5893b = c1639t0.f5897f.f3804r.mo1950f(view);
                        c1633q02.getClass();
                        i5 = c1639t0.f5893b;
                    }
                    if (i5 > this.f3804r.mo1957m()) {
                        ((C1633q0) ((View) c1639t0.f5892a.get(0)).getLayoutParams()).getClass();
                        return m3593u;
                    }
                    bitSet.clear(c1633q0.f5865e.f5896e);
                }
            }
            i += i3;
            if (i != m3595v) {
                View m3593u2 = m3593u(i);
                if (this.f3810x) {
                    int mo1947c = this.f3804r.mo1947c(m3593u);
                    int mo1947c2 = this.f3804r.mo1947c(m3593u2);
                    if (mo1947c < mo1947c2) {
                        return m3593u;
                    }
                    if (mo1947c == mo1947c2) {
                        if ((c1633q0.f5865e.f5896e - ((C1633q0) m3593u2.getLayoutParams()).f5865e.f5896e >= 0) == (c3 >= 0)) {
                            return m3593u;
                        }
                    } else {
                        continue;
                    }
                } else {
                    int mo1950f = this.f3804r.mo1950f(m3593u);
                    int mo1950f2 = this.f3804r.mo1950f(m3593u2);
                    if (mo1950f > mo1950f2) {
                        return m3593u;
                    }
                    if (mo1950f == mo1950f2) {
                        if ((c1633q0.f5865e.f5896e - ((C1633q0) m3593u2.getLayoutParams()).f5865e.f5896e >= 0) == (c3 >= 0)) {
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: S */
    public final void mo2304S(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f5679b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.f3801K);
        }
        for (int i = 0; i < this.f3802p; i++) {
            this.f3803q[i].m3700b();
        }
        recyclerView.requestLayout();
    }

    /* renamed from: S0 */
    public final boolean m2412S0() {
        return m3577C() == 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x004d, code lost:
    
        if (r8.f3806t == 1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0052, code lost:
    
        if (r8.f3806t == 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x005f, code lost:
    
        if (m2412S0() == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x006c, code lost:
    
        if (m2412S0() == false) goto L46;
     */
    @Override // p135l0.AbstractC1595V
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View mo2255T(View view, int i, C1603b0 c1603b0, C1615h0 c1615h0) {
        View m2344D;
        int i3;
        if (m3595v() == 0) {
            return null;
        }
        RecyclerView recyclerView = this.f5679b;
        if (recyclerView == null || (m2344D = recyclerView.m2344D(view)) == null || this.f5678a.f5755c.contains(m2344D)) {
            m2344D = null;
        }
        if (m2344D == null) {
            return null;
        }
        m2420a1();
        if (i == 1) {
            if (this.f3806t != 1) {
            }
            i3 = -1;
        } else if (i == 2) {
            if (this.f3806t != 1) {
            }
            i3 = 1;
        } else if (i != 17) {
            if (i != 33) {
                if (i == 66) {
                }
            }
            i3 = Integer.MIN_VALUE;
        }
        if (i3 == Integer.MIN_VALUE) {
            return null;
        }
        C1633q0 c1633q0 = (C1633q0) m2344D.getLayoutParams();
        c1633q0.getClass();
        C1639t0 c1639t0 = c1633q0.f5865e;
        int m2404N0 = i3 == 1 ? m2404N0() : m2403M0();
        m2423d1(m2404N0, c1615h0);
        m2422c1(i3);
        C1575A c1575a = this.f3808v;
        c1575a.f5606c = c1575a.f5607d + m2404N0;
        c1575a.f5605b = (int) (this.f3804r.mo1958n() * 0.33333334f);
        c1575a.f5611h = true;
        c1575a.f5604a = false;
        m2398H0(c1603b0, c1575a, c1615h0);
        this.f3794D = this.f3810x;
        View m3705g = c1639t0.m3705g(m2404N0, i3);
        if (m3705g != null && m3705g != m2344D) {
            return m3705g;
        }
        if (m2415V0(i3)) {
            for (int i4 = this.f3802p - 1; i4 >= 0; i4--) {
                View m3705g2 = this.f3803q[i4].m3705g(m2404N0, i3);
                if (m3705g2 != null && m3705g2 != m2344D) {
                    return m3705g2;
                }
            }
        } else {
            for (int i5 = 0; i5 < this.f3802p; i5++) {
                View m3705g3 = this.f3803q[i5].m3705g(m2404N0, i3);
                if (m3705g3 != null && m3705g3 != m2344D) {
                    return m3705g3;
                }
            }
        }
        boolean z2 = (this.f3809w ^ true) == (i3 == -1);
        View mo2328q = mo2328q(z2 ? c1639t0.m3701c() : c1639t0.m3702d());
        if (mo2328q != null && mo2328q != m2344D) {
            return mo2328q;
        }
        if (m2415V0(i3)) {
            for (int i6 = this.f3802p - 1; i6 >= 0; i6--) {
                if (i6 != c1639t0.f5896e) {
                    View mo2328q2 = mo2328q(z2 ? this.f3803q[i6].m3701c() : this.f3803q[i6].m3702d());
                    if (mo2328q2 != null && mo2328q2 != m2344D) {
                        return mo2328q2;
                    }
                }
            }
        } else {
            for (int i7 = 0; i7 < this.f3802p; i7++) {
                View mo2328q3 = mo2328q(z2 ? this.f3803q[i7].m3701c() : this.f3803q[i7].m3702d());
                if (mo2328q3 != null && mo2328q3 != m2344D) {
                    return mo2328q3;
                }
            }
        }
        return null;
    }

    /* renamed from: T0 */
    public final void m2413T0(View view, int i, int i3) {
        RecyclerView recyclerView = this.f5679b;
        Rect rect = this.f3797G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.m2351M(view));
        }
        C1633q0 c1633q0 = (C1633q0) view.getLayoutParams();
        int m2392f1 = m2392f1(i, ((ViewGroup.MarginLayoutParams) c1633q0).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) c1633q0).rightMargin + rect.right);
        int m2392f12 = m2392f1(i3, ((ViewGroup.MarginLayoutParams) c1633q0).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) c1633q0).bottomMargin + rect.bottom);
        if (m3597w0(view, m2392f1, m2392f12, c1633q0)) {
            view.measure(m2392f1, m2392f12);
        }
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: U */
    public final void mo2307U(AccessibilityEvent accessibilityEvent) {
        super.mo2307U(accessibilityEvent);
        if (m3595v() > 0) {
            View m2400J0 = m2400J0(false);
            View m2399I0 = m2399I0(false);
            if (m2400J0 == null || m2399I0 == null) {
                return;
            }
            int m3568H = AbstractC1595V.m3568H(m2400J0);
            int m3568H2 = AbstractC1595V.m3568H(m2399I0);
            if (m3568H < m3568H2) {
                accessibilityEvent.setFromIndex(m3568H);
                accessibilityEvent.setToIndex(m3568H2);
            } else {
                accessibilityEvent.setFromIndex(m3568H2);
                accessibilityEvent.setToIndex(m3568H);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:254:0x0402, code lost:
    
        if (m2394D0() != false) goto L247;
     */
    /* renamed from: U0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2414U0(C1603b0 c1603b0, C1615h0 c1615h0, boolean z2) {
        C1637s0 c1637s0;
        int i;
        int i3;
        C1637s0 c1637s02 = this.f3796F;
        C1631p0 c1631p0 = this.f3798H;
        if (!(c1637s02 == null && this.f3812z == -1) && c1615h0.m3667b() == 0) {
            m3585i0(c1603b0);
            c1631p0.m3694a();
            return;
        }
        boolean z3 = true;
        boolean z4 = (c1631p0.f5855e && this.f3812z == -1 && this.f3796F == null) ? false : true;
        C0197c c0197c = this.f3792B;
        StaggeredGridLayoutManager staggeredGridLayoutManager = c1631p0.f5857g;
        if (z4) {
            c1631p0.m3694a();
            C1637s0 c1637s03 = this.f3796F;
            if (c1637s03 != null) {
                int i4 = c1637s03.f5879d;
                if (i4 > 0) {
                    if (i4 == this.f3802p) {
                        for (int i5 = 0; i5 < this.f3802p; i5++) {
                            this.f3803q[i5].m3700b();
                            C1637s0 c1637s04 = this.f3796F;
                            int i6 = c1637s04.f5880e[i5];
                            if (i6 != Integer.MIN_VALUE) {
                                i6 += c1637s04.f5885j ? this.f3804r.mo1953i() : this.f3804r.mo1957m();
                            }
                            C1639t0 c1639t0 = this.f3803q[i5];
                            c1639t0.f5893b = i6;
                            c1639t0.f5894c = i6;
                        }
                    } else {
                        c1637s03.f5880e = null;
                        c1637s03.f5879d = 0;
                        c1637s03.f5881f = 0;
                        c1637s03.f5882g = null;
                        c1637s03.f5883h = null;
                        c1637s03.f5877b = c1637s03.f5878c;
                    }
                }
                C1637s0 c1637s05 = this.f3796F;
                this.f3795E = c1637s05.f5886k;
                boolean z5 = c1637s05.f5884i;
                mo2315c(null);
                C1637s0 c1637s06 = this.f3796F;
                if (c1637s06 != null && c1637s06.f5884i != z5) {
                    c1637s06.f5884i = z5;
                }
                this.f3809w = z5;
                m3589n0();
                m2420a1();
                C1637s0 c1637s07 = this.f3796F;
                int i7 = c1637s07.f5877b;
                if (i7 != -1) {
                    this.f3812z = i7;
                    c1631p0.f5853c = c1637s07.f5885j;
                } else {
                    c1631p0.f5853c = this.f3810x;
                }
                if (c1637s07.f5881f > 1) {
                    c0197c.f709c = c1637s07.f5882g;
                    c0197c.f710d = c1637s07.f5883h;
                }
            } else {
                m2420a1();
                c1631p0.f5853c = this.f3810x;
            }
            if (!c1615h0.f5764g && (i3 = this.f3812z) != -1) {
                if (i3 < 0 || i3 >= c1615h0.m3667b()) {
                    this.f3812z = -1;
                    this.f3791A = Integer.MIN_VALUE;
                } else {
                    C1637s0 c1637s08 = this.f3796F;
                    if (c1637s08 == null || c1637s08.f5877b == -1 || c1637s08.f5879d < 1) {
                        View mo2328q = mo2328q(this.f3812z);
                        if (mo2328q != null) {
                            c1631p0.f5851a = this.f3810x ? m2404N0() : m2403M0();
                            if (this.f3791A != Integer.MIN_VALUE) {
                                if (c1631p0.f5853c) {
                                    c1631p0.f5852b = (this.f3804r.mo1953i() - this.f3791A) - this.f3804r.mo1947c(mo2328q);
                                } else {
                                    c1631p0.f5852b = (this.f3804r.mo1957m() + this.f3791A) - this.f3804r.mo1950f(mo2328q);
                                }
                            } else if (this.f3804r.mo1948d(mo2328q) > this.f3804r.mo1958n()) {
                                c1631p0.f5852b = c1631p0.f5853c ? this.f3804r.mo1953i() : this.f3804r.mo1957m();
                            } else {
                                int mo1950f = this.f3804r.mo1950f(mo2328q) - this.f3804r.mo1957m();
                                if (mo1950f < 0) {
                                    c1631p0.f5852b = -mo1950f;
                                } else {
                                    int mo1953i = this.f3804r.mo1953i() - this.f3804r.mo1947c(mo2328q);
                                    if (mo1953i < 0) {
                                        c1631p0.f5852b = mo1953i;
                                    } else {
                                        c1631p0.f5852b = Integer.MIN_VALUE;
                                    }
                                }
                            }
                        } else {
                            int i8 = this.f3812z;
                            c1631p0.f5851a = i8;
                            int i9 = this.f3791A;
                            if (i9 == Integer.MIN_VALUE) {
                                boolean z6 = m2393C0(i8) == 1;
                                c1631p0.f5853c = z6;
                                c1631p0.f5852b = z6 ? staggeredGridLayoutManager.f3804r.mo1953i() : staggeredGridLayoutManager.f3804r.mo1957m();
                            } else if (c1631p0.f5853c) {
                                c1631p0.f5852b = staggeredGridLayoutManager.f3804r.mo1953i() - i9;
                            } else {
                                c1631p0.f5852b = staggeredGridLayoutManager.f3804r.mo1957m() + i9;
                            }
                            c1631p0.f5854d = true;
                        }
                    } else {
                        c1631p0.f5852b = Integer.MIN_VALUE;
                        c1631p0.f5851a = this.f3812z;
                    }
                    c1631p0.f5855e = true;
                }
            }
            if (this.f3794D) {
                int m3667b = c1615h0.m3667b();
                for (int m3595v = m3595v() - 1; m3595v >= 0; m3595v--) {
                    i = AbstractC1595V.m3568H(m3593u(m3595v));
                    if (i >= 0 && i < m3667b) {
                        break;
                    }
                }
                i = 0;
                c1631p0.f5851a = i;
                c1631p0.f5852b = Integer.MIN_VALUE;
                c1631p0.f5855e = true;
            } else {
                int m3667b2 = c1615h0.m3667b();
                int m3595v2 = m3595v();
                for (int i10 = 0; i10 < m3595v2; i10++) {
                    int m3568H = AbstractC1595V.m3568H(m3593u(i10));
                    if (m3568H >= 0 && m3568H < m3667b2) {
                        i = m3568H;
                        break;
                    }
                }
                i = 0;
                c1631p0.f5851a = i;
                c1631p0.f5852b = Integer.MIN_VALUE;
                c1631p0.f5855e = true;
            }
        }
        if (this.f3796F == null && this.f3812z == -1 && (c1631p0.f5853c != this.f3794D || m2412S0() != this.f3795E)) {
            c0197c.m474e();
            c1631p0.f5854d = true;
        }
        if (m3595v() > 0 && ((c1637s0 = this.f3796F) == null || c1637s0.f5879d < 1)) {
            if (c1631p0.f5854d) {
                for (int i11 = 0; i11 < this.f3802p; i11++) {
                    this.f3803q[i11].m3700b();
                    int i12 = c1631p0.f5852b;
                    if (i12 != Integer.MIN_VALUE) {
                        C1639t0 c1639t02 = this.f3803q[i11];
                        c1639t02.f5893b = i12;
                        c1639t02.f5894c = i12;
                    }
                }
            } else if (z4 || c1631p0.f5856f == null) {
                for (int i13 = 0; i13 < this.f3802p; i13++) {
                    C1639t0 c1639t03 = this.f3803q[i13];
                    boolean z7 = this.f3810x;
                    int i14 = c1631p0.f5852b;
                    int m3704f = z7 ? c1639t03.m3704f(Integer.MIN_VALUE) : c1639t03.m3706h(Integer.MIN_VALUE);
                    c1639t03.m3700b();
                    if (m3704f != Integer.MIN_VALUE) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = c1639t03.f5897f;
                        if ((!z7 || m3704f >= staggeredGridLayoutManager2.f3804r.mo1953i()) && (z7 || m3704f <= staggeredGridLayoutManager2.f3804r.mo1957m())) {
                            if (i14 != Integer.MIN_VALUE) {
                                m3704f += i14;
                            }
                            c1639t03.f5894c = m3704f;
                            c1639t03.f5893b = m3704f;
                        }
                    }
                }
                C1639t0[] c1639t0Arr = this.f3803q;
                int length = c1639t0Arr.length;
                int[] iArr = c1631p0.f5856f;
                if (iArr == null || iArr.length < length) {
                    c1631p0.f5856f = new int[staggeredGridLayoutManager.f3803q.length];
                }
                for (int i15 = 0; i15 < length; i15++) {
                    c1631p0.f5856f[i15] = c1639t0Arr[i15].m3706h(Integer.MIN_VALUE);
                }
            } else {
                for (int i16 = 0; i16 < this.f3802p; i16++) {
                    C1639t0 c1639t04 = this.f3803q[i16];
                    c1639t04.m3700b();
                    int i17 = c1631p0.f5856f[i16];
                    c1639t04.f5893b = i17;
                    c1639t04.f5894c = i17;
                }
            }
        }
        m3590p(c1603b0);
        C1575A c1575a = this.f3808v;
        c1575a.f5604a = false;
        int mo1958n = this.f3805s.mo1958n();
        this.f3807u = mo1958n / this.f3802p;
        View.MeasureSpec.makeMeasureSpec(mo1958n, this.f3805s.mo1955k());
        m2423d1(c1631p0.f5851a, c1615h0);
        if (c1631p0.f5853c) {
            m2422c1(-1);
            m2398H0(c1603b0, c1575a, c1615h0);
            m2422c1(1);
            c1575a.f5606c = c1631p0.f5851a + c1575a.f5607d;
            m2398H0(c1603b0, c1575a, c1615h0);
        } else {
            m2422c1(1);
            m2398H0(c1603b0, c1575a, c1615h0);
            m2422c1(-1);
            c1575a.f5606c = c1631p0.f5851a + c1575a.f5607d;
            m2398H0(c1603b0, c1575a, c1615h0);
        }
        if (this.f3805s.mo1955k() != 1073741824) {
            int m3595v3 = m3595v();
            float f3 = 0.0f;
            for (int i18 = 0; i18 < m3595v3; i18++) {
                View m3593u = m3593u(i18);
                float mo1948d = this.f3805s.mo1948d(m3593u);
                if (mo1948d >= f3) {
                    ((C1633q0) m3593u.getLayoutParams()).getClass();
                    f3 = Math.max(f3, mo1948d);
                }
            }
            int i19 = this.f3807u;
            int round = Math.round(f3 * this.f3802p);
            if (this.f3805s.mo1955k() == Integer.MIN_VALUE) {
                round = Math.min(round, this.f3805s.mo1958n());
            }
            this.f3807u = round / this.f3802p;
            View.MeasureSpec.makeMeasureSpec(round, this.f3805s.mo1955k());
            if (this.f3807u != i19) {
                for (int i20 = 0; i20 < m3595v3; i20++) {
                    View m3593u2 = m3593u(i20);
                    C1633q0 c1633q0 = (C1633q0) m3593u2.getLayoutParams();
                    c1633q0.getClass();
                    if (m2412S0() && this.f3806t == 1) {
                        int i21 = -((this.f3802p - 1) - c1633q0.f5865e.f5896e);
                        m3593u2.offsetLeftAndRight((this.f3807u * i21) - (i21 * i19));
                    } else {
                        int i22 = c1633q0.f5865e.f5896e;
                        int i23 = this.f3807u * i22;
                        int i24 = i22 * i19;
                        if (this.f3806t == 1) {
                            m3593u2.offsetLeftAndRight(i23 - i24);
                        } else {
                            m3593u2.offsetTopAndBottom(i23 - i24);
                        }
                    }
                }
            }
        }
        if (m3595v() > 0) {
            if (this.f3810x) {
                m2401K0(c1603b0, c1615h0, true);
                m2402L0(c1603b0, c1615h0, false);
            } else {
                m2402L0(c1603b0, c1615h0, true);
                m2401K0(c1603b0, c1615h0, false);
            }
        }
        if (z2 && !c1615h0.f5764g && this.f3793C != 0 && m3595v() > 0 && m2411R0() != null) {
            RecyclerView recyclerView = this.f5679b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.f3801K);
            }
        }
        z3 = false;
        if (c1615h0.f5764g) {
            c1631p0.m3694a();
        }
        this.f3794D = c1631p0.f5853c;
        this.f3795E = m2412S0();
        if (z3) {
            c1631p0.m3694a();
            m2414U0(c1603b0, c1615h0, false);
        }
    }

    /* renamed from: V0 */
    public final boolean m2415V0(int i) {
        if (this.f3806t == 0) {
            return (i == -1) != this.f3810x;
        }
        return ((i == -1) == this.f3810x) == m2412S0();
    }

    /* renamed from: W0 */
    public final void m2416W0(int i, C1615h0 c1615h0) {
        int m2403M0;
        int i3;
        if (i > 0) {
            m2403M0 = m2404N0();
            i3 = 1;
        } else {
            m2403M0 = m2403M0();
            i3 = -1;
        }
        C1575A c1575a = this.f3808v;
        c1575a.f5604a = true;
        m2423d1(m2403M0, c1615h0);
        m2422c1(i3);
        c1575a.f5606c = m2403M0 + c1575a.f5607d;
        c1575a.f5605b = Math.abs(i);
    }

    /* renamed from: X0 */
    public final void m2417X0(C1603b0 c1603b0, C1575A c1575a) {
        if (!c1575a.f5604a || c1575a.f5612i) {
            return;
        }
        if (c1575a.f5605b == 0) {
            if (c1575a.f5608e == -1) {
                m2418Y0(c1603b0, c1575a.f5610g);
                return;
            } else {
                m2419Z0(c1603b0, c1575a.f5609f);
                return;
            }
        }
        int i = 1;
        if (c1575a.f5608e == -1) {
            int i3 = c1575a.f5609f;
            int m3706h = this.f3803q[0].m3706h(i3);
            while (i < this.f3802p) {
                int m3706h2 = this.f3803q[i].m3706h(i3);
                if (m3706h2 > m3706h) {
                    m3706h = m3706h2;
                }
                i++;
            }
            int i4 = i3 - m3706h;
            m2418Y0(c1603b0, i4 < 0 ? c1575a.f5610g : c1575a.f5610g - Math.min(i4, c1575a.f5605b));
            return;
        }
        int i5 = c1575a.f5610g;
        int m3704f = this.f3803q[0].m3704f(i5);
        while (i < this.f3802p) {
            int m3704f2 = this.f3803q[i].m3704f(i5);
            if (m3704f2 < m3704f) {
                m3704f = m3704f2;
            }
            i++;
        }
        int i6 = m3704f - c1575a.f5610g;
        m2419Z0(c1603b0, i6 < 0 ? c1575a.f5609f : Math.min(i6, c1575a.f5605b) + c1575a.f5609f);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: Y */
    public final void mo2260Y(int i, int i3) {
        m2410Q0(i, i3, 1);
    }

    /* renamed from: Y0 */
    public final void m2418Y0(C1603b0 c1603b0, int i) {
        for (int m3595v = m3595v() - 1; m3595v >= 0; m3595v--) {
            View m3593u = m3593u(m3595v);
            if (this.f3804r.mo1950f(m3593u) < i || this.f3804r.mo1961q(m3593u) < i) {
                return;
            }
            C1633q0 c1633q0 = (C1633q0) m3593u.getLayoutParams();
            c1633q0.getClass();
            if (c1633q0.f5865e.f5892a.size() == 1) {
                return;
            }
            C1639t0 c1639t0 = c1633q0.f5865e;
            ArrayList arrayList = c1639t0.f5892a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            C1633q0 c1633q02 = (C1633q0) view.getLayoutParams();
            c1633q02.f5865e = null;
            if (c1633q02.f5693a.m3679i() || c1633q02.f5693a.m3682l()) {
                c1639t0.f5895d -= c1639t0.f5897f.f3804r.mo1948d(view);
            }
            if (size == 1) {
                c1639t0.f5893b = Integer.MIN_VALUE;
            }
            c1639t0.f5894c = Integer.MIN_VALUE;
            m3587k0(m3593u, c1603b0);
        }
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: Z */
    public final void mo2261Z() {
        this.f3792B.m474e();
        m3589n0();
    }

    /* renamed from: Z0 */
    public final void m2419Z0(C1603b0 c1603b0, int i) {
        while (m3595v() > 0) {
            View m3593u = m3593u(0);
            if (this.f3804r.mo1947c(m3593u) > i || this.f3804r.mo1960p(m3593u) > i) {
                return;
            }
            C1633q0 c1633q0 = (C1633q0) m3593u.getLayoutParams();
            c1633q0.getClass();
            if (c1633q0.f5865e.f5892a.size() == 1) {
                return;
            }
            C1639t0 c1639t0 = c1633q0.f5865e;
            ArrayList arrayList = c1639t0.f5892a;
            View view = (View) arrayList.remove(0);
            C1633q0 c1633q02 = (C1633q0) view.getLayoutParams();
            c1633q02.f5865e = null;
            if (arrayList.size() == 0) {
                c1639t0.f5894c = Integer.MIN_VALUE;
            }
            if (c1633q02.f5693a.m3679i() || c1633q02.f5693a.m3682l()) {
                c1639t0.f5895d -= c1639t0.f5897f.f3804r.mo1948d(view);
            }
            c1639t0.f5893b = Integer.MIN_VALUE;
            m3587k0(m3593u, c1603b0);
        }
    }

    @Override // p135l0.InterfaceC1613g0
    /* renamed from: a */
    public final PointF mo2312a(int i) {
        int m2393C0 = m2393C0(i);
        PointF pointF = new PointF();
        if (m2393C0 == 0) {
            return null;
        }
        if (this.f3806t == 0) {
            pointF.x = m2393C0;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = m2393C0;
        }
        return pointF;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: a0 */
    public final void mo2262a0(int i, int i3) {
        m2410Q0(i, i3, 8);
    }

    /* renamed from: a1 */
    public final void m2420a1() {
        if (this.f3806t == 1 || !m2412S0()) {
            this.f3810x = this.f3809w;
        } else {
            this.f3810x = !this.f3809w;
        }
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: b0 */
    public final void mo2263b0(int i, int i3) {
        m2410Q0(i, i3, 2);
    }

    /* renamed from: b1 */
    public final int m2421b1(int i, C1603b0 c1603b0, C1615h0 c1615h0) {
        if (m3595v() == 0 || i == 0) {
            return 0;
        }
        m2416W0(i, c1615h0);
        C1575A c1575a = this.f3808v;
        int m2398H0 = m2398H0(c1603b0, c1575a, c1615h0);
        if (c1575a.f5605b >= m2398H0) {
            i = i < 0 ? -m2398H0 : m2398H0;
        }
        this.f3804r.mo1962r(-i);
        this.f3794D = this.f3810x;
        c1575a.f5605b = 0;
        m2417X0(c1603b0, c1575a);
        return i;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: c */
    public final void mo2315c(String str) {
        if (this.f3796F == null) {
            super.mo2315c(str);
        }
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: c0 */
    public final void mo2264c0(int i, int i3) {
        m2410Q0(i, i3, 4);
    }

    /* renamed from: c1 */
    public final void m2422c1(int i) {
        C1575A c1575a = this.f3808v;
        c1575a.f5608e = i;
        c1575a.f5607d = this.f3810x != (i == -1) ? -1 : 1;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: d */
    public final boolean mo2316d() {
        return this.f3806t == 0;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: d0 */
    public final void mo2266d0(C1603b0 c1603b0, C1615h0 c1615h0) {
        m2414U0(c1603b0, c1615h0, true);
    }

    /* renamed from: d1 */
    public final void m2423d1(int i, C1615h0 c1615h0) {
        int i3;
        int i4;
        int i5;
        C1575A c1575a = this.f3808v;
        boolean z2 = false;
        c1575a.f5605b = 0;
        c1575a.f5606c = i;
        C1580F c1580f = this.f5682e;
        if (!(c1580f != null && c1580f.f5641e) || (i5 = c1615h0.f5758a) == -1) {
            i3 = 0;
            i4 = 0;
        } else {
            if (this.f3810x == (i5 < i)) {
                i3 = this.f3804r.mo1958n();
                i4 = 0;
            } else {
                i4 = this.f3804r.mo1958n();
                i3 = 0;
            }
        }
        RecyclerView recyclerView = this.f5679b;
        if (recyclerView == null || !recyclerView.f3755i) {
            c1575a.f5610g = this.f3804r.mo1951g() + i3;
            c1575a.f5609f = -i4;
        } else {
            c1575a.f5609f = this.f3804r.mo1957m() - i4;
            c1575a.f5610g = this.f3804r.mo1953i() + i3;
        }
        c1575a.f5611h = false;
        c1575a.f5604a = true;
        if (this.f3804r.mo1955k() == 0 && this.f3804r.mo1951g() == 0) {
            z2 = true;
        }
        c1575a.f5612i = z2;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: e */
    public final boolean mo2318e() {
        return this.f3806t == 1;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: e0 */
    public final void mo2267e0(C1615h0 c1615h0) {
        this.f3812z = -1;
        this.f3791A = Integer.MIN_VALUE;
        this.f3796F = null;
        this.f3798H.m3694a();
    }

    /* renamed from: e1 */
    public final void m2424e1(C1639t0 c1639t0, int i, int i3) {
        int i4 = c1639t0.f5895d;
        int i5 = c1639t0.f5896e;
        if (i != -1) {
            int i6 = c1639t0.f5894c;
            if (i6 == Integer.MIN_VALUE) {
                c1639t0.m3699a();
                i6 = c1639t0.f5894c;
            }
            if (i6 - i4 >= i3) {
                this.f3811y.set(i5, false);
                return;
            }
            return;
        }
        int i7 = c1639t0.f5893b;
        if (i7 == Integer.MIN_VALUE) {
            View view = (View) c1639t0.f5892a.get(0);
            C1633q0 c1633q0 = (C1633q0) view.getLayoutParams();
            c1639t0.f5893b = c1639t0.f5897f.f3804r.mo1950f(view);
            c1633q0.getClass();
            i7 = c1639t0.f5893b;
        }
        if (i7 + i4 <= i3) {
            this.f3811y.set(i5, false);
        }
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: f */
    public final boolean mo2268f(C1596W c1596w) {
        return c1596w instanceof C1633q0;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: f0 */
    public final void mo2320f0(Parcelable parcelable) {
        if (parcelable instanceof C1637s0) {
            C1637s0 c1637s0 = (C1637s0) parcelable;
            this.f3796F = c1637s0;
            if (this.f3812z != -1) {
                c1637s0.f5880e = null;
                c1637s0.f5879d = 0;
                c1637s0.f5877b = -1;
                c1637s0.f5878c = -1;
                c1637s0.f5880e = null;
                c1637s0.f5879d = 0;
                c1637s0.f5881f = 0;
                c1637s0.f5882g = null;
                c1637s0.f5883h = null;
            }
            m3589n0();
        }
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: g0 */
    public final Parcelable mo2322g0() {
        int m3706h;
        int mo1957m;
        int[] iArr;
        C1637s0 c1637s0 = this.f3796F;
        if (c1637s0 != null) {
            C1637s0 c1637s02 = new C1637s0();
            c1637s02.f5879d = c1637s0.f5879d;
            c1637s02.f5877b = c1637s0.f5877b;
            c1637s02.f5878c = c1637s0.f5878c;
            c1637s02.f5880e = c1637s0.f5880e;
            c1637s02.f5881f = c1637s0.f5881f;
            c1637s02.f5882g = c1637s0.f5882g;
            c1637s02.f5884i = c1637s0.f5884i;
            c1637s02.f5885j = c1637s0.f5885j;
            c1637s02.f5886k = c1637s0.f5886k;
            c1637s02.f5883h = c1637s0.f5883h;
            return c1637s02;
        }
        C1637s0 c1637s03 = new C1637s0();
        c1637s03.f5884i = this.f3809w;
        c1637s03.f5885j = this.f3794D;
        c1637s03.f5886k = this.f3795E;
        C0197c c0197c = this.f3792B;
        if (c0197c == null || (iArr = (int[]) c0197c.f709c) == null) {
            c1637s03.f5881f = 0;
        } else {
            c1637s03.f5882g = iArr;
            c1637s03.f5881f = iArr.length;
            c1637s03.f5883h = (ArrayList) c0197c.f710d;
        }
        if (m3595v() > 0) {
            c1637s03.f5877b = this.f3794D ? m2404N0() : m2403M0();
            View m2399I0 = this.f3810x ? m2399I0(true) : m2400J0(true);
            c1637s03.f5878c = m2399I0 != null ? AbstractC1595V.m3568H(m2399I0) : -1;
            int i = this.f3802p;
            c1637s03.f5879d = i;
            c1637s03.f5880e = new int[i];
            for (int i3 = 0; i3 < this.f3802p; i3++) {
                if (this.f3794D) {
                    m3706h = this.f3803q[i3].m3704f(Integer.MIN_VALUE);
                    if (m3706h != Integer.MIN_VALUE) {
                        mo1957m = this.f3804r.mo1953i();
                        m3706h -= mo1957m;
                        c1637s03.f5880e[i3] = m3706h;
                    } else {
                        c1637s03.f5880e[i3] = m3706h;
                    }
                } else {
                    m3706h = this.f3803q[i3].m3706h(Integer.MIN_VALUE);
                    if (m3706h != Integer.MIN_VALUE) {
                        mo1957m = this.f3804r.mo1957m();
                        m3706h -= mo1957m;
                        c1637s03.f5880e[i3] = m3706h;
                    } else {
                        c1637s03.f5880e[i3] = m3706h;
                    }
                }
            }
        } else {
            c1637s03.f5877b = -1;
            c1637s03.f5878c = -1;
            c1637s03.f5879d = 0;
        }
        return c1637s03;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: h */
    public final void mo2323h(int i, int i3, C1615h0 c1615h0, C1275m c1275m) {
        C1575A c1575a;
        int m3704f;
        int i4;
        if (this.f3806t != 0) {
            i = i3;
        }
        if (m3595v() == 0 || i == 0) {
            return;
        }
        m2416W0(i, c1615h0);
        int[] iArr = this.f3800J;
        if (iArr == null || iArr.length < this.f3802p) {
            this.f3800J = new int[this.f3802p];
        }
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int i7 = this.f3802p;
            c1575a = this.f3808v;
            if (i5 >= i7) {
                break;
            }
            if (c1575a.f5607d == -1) {
                m3704f = c1575a.f5609f;
                i4 = this.f3803q[i5].m3706h(m3704f);
            } else {
                m3704f = this.f3803q[i5].m3704f(c1575a.f5610g);
                i4 = c1575a.f5610g;
            }
            int i8 = m3704f - i4;
            if (i8 >= 0) {
                this.f3800J[i6] = i8;
                i6++;
            }
            i5++;
        }
        Arrays.sort(this.f3800J, 0, i6);
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = c1575a.f5606c;
            if (i10 < 0 || i10 >= c1615h0.m3667b()) {
                return;
            }
            c1275m.m2874a(c1575a.f5606c, this.f3800J[i9]);
            c1575a.f5606c += c1575a.f5607d;
        }
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: h0 */
    public final void mo2425h0(int i) {
        if (i == 0) {
            m2394D0();
        }
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: j */
    public final int mo2325j(C1615h0 c1615h0) {
        return m2395E0(c1615h0);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: k */
    public final int mo2273k(C1615h0 c1615h0) {
        return m2396F0(c1615h0);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: l */
    public final int mo2275l(C1615h0 c1615h0) {
        return m2397G0(c1615h0);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: m */
    public final int mo2326m(C1615h0 c1615h0) {
        return m2395E0(c1615h0);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: n */
    public final int mo2278n(C1615h0 c1615h0) {
        return m2396F0(c1615h0);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: o */
    public final int mo2280o(C1615h0 c1615h0) {
        return m2397G0(c1615h0);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: o0 */
    public final int mo2281o0(int i, C1603b0 c1603b0, C1615h0 c1615h0) {
        return m2421b1(i, c1603b0, c1615h0);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: p0 */
    public final void mo2327p0(int i) {
        C1637s0 c1637s0 = this.f3796F;
        if (c1637s0 != null && c1637s0.f5877b != i) {
            c1637s0.f5880e = null;
            c1637s0.f5879d = 0;
            c1637s0.f5877b = -1;
            c1637s0.f5878c = -1;
        }
        this.f3812z = i;
        this.f3791A = Integer.MIN_VALUE;
        m3589n0();
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: q0 */
    public final int mo2283q0(int i, C1603b0 c1603b0, C1615h0 c1615h0) {
        return m2421b1(i, c1603b0, c1615h0);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: r */
    public final C1596W mo2284r() {
        return this.f3806t == 0 ? new C1633q0(-2, -1) : new C1633q0(-1, -2);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: s */
    public final C1596W mo2285s(Context context, AttributeSet attributeSet) {
        return new C1633q0(context, attributeSet);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: t */
    public final C1596W mo2286t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C1633q0((ViewGroup.MarginLayoutParams) layoutParams) : new C1633q0(layoutParams);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: t0 */
    public final void mo2287t0(Rect rect, int i, int i3) {
        int m3572g;
        int m3572g2;
        int i4 = this.f3802p;
        int m3580F = m3580F() + m3579E();
        int m3578D = m3578D() + m3581G();
        if (this.f3806t == 1) {
            int height = rect.height() + m3578D;
            RecyclerView recyclerView = this.f5679b;
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            m3572g2 = AbstractC1595V.m3572g(i3, height, recyclerView.getMinimumHeight());
            m3572g = AbstractC1595V.m3572g(i, (this.f3807u * i4) + m3580F, this.f5679b.getMinimumWidth());
        } else {
            int width = rect.width() + m3580F;
            RecyclerView recyclerView2 = this.f5679b;
            WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
            m3572g = AbstractC1595V.m3572g(i, width, recyclerView2.getMinimumWidth());
            m3572g2 = AbstractC1595V.m3572g(i3, (this.f3807u * i4) + m3578D, this.f5679b.getMinimumHeight());
        }
        this.f5679b.setMeasuredDimension(m3572g, m3572g2);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: z0 */
    public final void mo2330z0(RecyclerView recyclerView, int i) {
        C1580F c1580f = new C1580F(recyclerView.getContext());
        c1580f.f5637a = i;
        m3575A0(c1580f);
    }
}
