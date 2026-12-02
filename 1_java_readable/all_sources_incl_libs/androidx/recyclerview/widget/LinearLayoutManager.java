package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.google.crypto.tink.shaded.protobuf.C1275m;
import java.util.List;
import p010C1.AbstractC0087a;
import p089Z.AbstractC0949g;
import p135l0.AbstractC1595V;
import p135l0.AbstractC1604c;
import p135l0.AbstractC1623l0;
import p135l0.C1576B;
import p135l0.C1577C;
import p135l0.C1578D;
import p135l0.C1579E;
import p135l0.C1580F;
import p135l0.C1594U;
import p135l0.C1596W;
import p135l0.C1603b0;
import p135l0.C1615h0;
import p135l0.InterfaceC1613g0;

/* loaded from: classes.dex */
public class LinearLayoutManager extends AbstractC1595V implements InterfaceC1613g0 {

    /* renamed from: A */
    public final C1576B f3692A;

    /* renamed from: B */
    public final C1577C f3693B;

    /* renamed from: C */
    public final int f3694C;

    /* renamed from: D */
    public final int[] f3695D;

    /* renamed from: p */
    public int f3696p;

    /* renamed from: q */
    public C1578D f3697q;

    /* renamed from: r */
    public AbstractC0949g f3698r;

    /* renamed from: s */
    public boolean f3699s;

    /* renamed from: t */
    public final boolean f3700t;

    /* renamed from: u */
    public boolean f3701u;

    /* renamed from: v */
    public boolean f3702v;

    /* renamed from: w */
    public final boolean f3703w;

    /* renamed from: x */
    public int f3704x;

    /* renamed from: y */
    public int f3705y;

    /* renamed from: z */
    public C1579E f3706z;

    public LinearLayoutManager(int i) {
        this.f3696p = 1;
        this.f3700t = false;
        this.f3701u = false;
        this.f3702v = false;
        this.f3703w = true;
        this.f3704x = -1;
        this.f3705y = Integer.MIN_VALUE;
        this.f3706z = null;
        this.f3692A = new C1576B();
        this.f3693B = new C1577C();
        this.f3694C = 2;
        this.f3695D = new int[2];
        m2314b1(i);
        mo2315c(null);
        if (this.f3700t) {
            this.f3700t = false;
            m3589n0();
        }
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: B0 */
    public boolean mo2251B0() {
        return this.f3706z == null && this.f3699s == this.f3702v;
    }

    /* renamed from: C0 */
    public void mo2289C0(C1615h0 c1615h0, int[] iArr) {
        int i;
        int mo1958n = c1615h0.f5758a != -1 ? this.f3698r.mo1958n() : 0;
        if (this.f3697q.f5627f == -1) {
            i = 0;
        } else {
            i = mo1958n;
            mo1958n = 0;
        }
        iArr[0] = mo1958n;
        iArr[1] = i;
    }

    /* renamed from: D0 */
    public void mo2252D0(C1615h0 c1615h0, C1578D c1578d, C1275m c1275m) {
        int i = c1578d.f5625d;
        if (i < 0 || i >= c1615h0.m3667b()) {
            return;
        }
        c1275m.m2874a(i, Math.max(0, c1578d.f5628g));
    }

    /* renamed from: E0 */
    public final int m2290E0(C1615h0 c1615h0) {
        if (m3595v() == 0) {
            return 0;
        }
        m2294I0();
        AbstractC0949g abstractC0949g = this.f3698r;
        boolean z2 = !this.f3703w;
        return AbstractC1604c.m3634c(c1615h0, abstractC0949g, m2298L0(z2), m2296K0(z2), this, this.f3703w);
    }

    /* renamed from: F0 */
    public final int m2291F0(C1615h0 c1615h0) {
        if (m3595v() == 0) {
            return 0;
        }
        m2294I0();
        AbstractC0949g abstractC0949g = this.f3698r;
        boolean z2 = !this.f3703w;
        return AbstractC1604c.m3635d(c1615h0, abstractC0949g, m2298L0(z2), m2296K0(z2), this, this.f3703w, this.f3701u);
    }

    /* renamed from: G0 */
    public final int m2292G0(C1615h0 c1615h0) {
        if (m3595v() == 0) {
            return 0;
        }
        m2294I0();
        AbstractC0949g abstractC0949g = this.f3698r;
        boolean z2 = !this.f3703w;
        return AbstractC1604c.m3636e(c1615h0, abstractC0949g, m2298L0(z2), m2296K0(z2), this, this.f3703w);
    }

    /* renamed from: H0 */
    public final int m2293H0(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.f3696p == 1) ? 1 : Integer.MIN_VALUE : this.f3696p == 0 ? 1 : Integer.MIN_VALUE : this.f3696p == 1 ? -1 : Integer.MIN_VALUE : this.f3696p == 0 ? -1 : Integer.MIN_VALUE : (this.f3696p != 1 && m2308U0()) ? -1 : 1 : (this.f3696p != 1 && m2308U0()) ? 1 : -1;
    }

    /* renamed from: I0 */
    public final void m2294I0() {
        if (this.f3697q == null) {
            C1578D c1578d = new C1578D();
            c1578d.f5622a = true;
            c1578d.f5629h = 0;
            c1578d.f5630i = 0;
            c1578d.f5632k = null;
            this.f3697q = c1578d;
        }
    }

    /* renamed from: J0 */
    public final int m2295J0(C1603b0 c1603b0, C1578D c1578d, C1615h0 c1615h0, boolean z2) {
        int i;
        int i3 = c1578d.f5624c;
        int i4 = c1578d.f5628g;
        if (i4 != Integer.MIN_VALUE) {
            if (i3 < 0) {
                c1578d.f5628g = i4 + i3;
            }
            m2309X0(c1603b0, c1578d);
        }
        int i5 = c1578d.f5624c + c1578d.f5629h;
        while (true) {
            if ((!c1578d.f5633l && i5 <= 0) || (i = c1578d.f5625d) < 0 || i >= c1615h0.m3667b()) {
                break;
            }
            C1577C c1577c = this.f3693B;
            c1577c.f5618a = 0;
            c1577c.f5619b = false;
            c1577c.f5620c = false;
            c1577c.f5621d = false;
            mo2257V0(c1603b0, c1615h0, c1578d, c1577c);
            if (!c1577c.f5619b) {
                int i6 = c1578d.f5623b;
                int i7 = c1577c.f5618a;
                c1578d.f5623b = (c1578d.f5627f * i7) + i6;
                if (!c1577c.f5620c || c1578d.f5632k != null || !c1615h0.f5764g) {
                    c1578d.f5624c -= i7;
                    i5 -= i7;
                }
                int i8 = c1578d.f5628g;
                if (i8 != Integer.MIN_VALUE) {
                    int i9 = i8 + i7;
                    c1578d.f5628g = i9;
                    int i10 = c1578d.f5624c;
                    if (i10 < 0) {
                        c1578d.f5628g = i9 + i10;
                    }
                    m2309X0(c1603b0, c1578d);
                }
                if (z2 && c1577c.f5621d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i3 - c1578d.f5624c;
    }

    /* renamed from: K0 */
    public final View m2296K0(boolean z2) {
        return this.f3701u ? m2301O0(0, m3595v(), z2) : m2301O0(m3595v() - 1, -1, z2);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: L */
    public final boolean mo2297L() {
        return true;
    }

    /* renamed from: L0 */
    public final View m2298L0(boolean z2) {
        return this.f3701u ? m2301O0(m3595v() - 1, -1, z2) : m2301O0(0, m3595v(), z2);
    }

    /* renamed from: M0 */
    public final int m2299M0() {
        View m2301O0 = m2301O0(m3595v() - 1, -1, false);
        if (m2301O0 == null) {
            return -1;
        }
        return AbstractC1595V.m3568H(m2301O0);
    }

    /* renamed from: N0 */
    public final View m2300N0(int i, int i3) {
        int i4;
        int i5;
        m2294I0();
        if (i3 <= i && i3 >= i) {
            return m3593u(i);
        }
        if (this.f3698r.mo1950f(m3593u(i)) < this.f3698r.mo1957m()) {
            i4 = 16644;
            i5 = 16388;
        } else {
            i4 = 4161;
            i5 = 4097;
        }
        return this.f3696p == 0 ? this.f5680c.m490w(i, i3, i4, i5) : this.f5681d.m490w(i, i3, i4, i5);
    }

    /* renamed from: O0 */
    public final View m2301O0(int i, int i3, boolean z2) {
        m2294I0();
        int i4 = z2 ? 24579 : 320;
        return this.f3696p == 0 ? this.f5680c.m490w(i, i3, i4, 320) : this.f5681d.m490w(i, i3, i4, 320);
    }

    /* renamed from: P0 */
    public View mo2254P0(C1603b0 c1603b0, C1615h0 c1615h0, boolean z2, boolean z3) {
        int i;
        int i3;
        int i4;
        m2294I0();
        int m3595v = m3595v();
        if (z3) {
            i3 = m3595v() - 1;
            i = -1;
            i4 = -1;
        } else {
            i = m3595v;
            i3 = 0;
            i4 = 1;
        }
        int m3667b = c1615h0.m3667b();
        int mo1957m = this.f3698r.mo1957m();
        int mo1953i = this.f3698r.mo1953i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i3 != i) {
            View m3593u = m3593u(i3);
            int m3568H = AbstractC1595V.m3568H(m3593u);
            int mo1950f = this.f3698r.mo1950f(m3593u);
            int mo1947c = this.f3698r.mo1947c(m3593u);
            if (m3568H >= 0 && m3568H < m3667b) {
                if (!((C1596W) m3593u.getLayoutParams()).f5693a.m3679i()) {
                    boolean z4 = mo1947c <= mo1957m && mo1950f < mo1957m;
                    boolean z5 = mo1950f >= mo1953i && mo1947c > mo1953i;
                    if (!z4 && !z5) {
                        return m3593u;
                    }
                    if (z2) {
                        if (!z5) {
                            if (view != null) {
                            }
                            view = m3593u;
                        }
                        view2 = m3593u;
                    } else {
                        if (!z4) {
                            if (view != null) {
                            }
                            view = m3593u;
                        }
                        view2 = m3593u;
                    }
                } else if (view3 == null) {
                    view3 = m3593u;
                }
            }
            i3 += i4;
        }
        return view != null ? view : view2 != null ? view2 : view3;
    }

    /* renamed from: Q0 */
    public final int m2302Q0(int i, C1603b0 c1603b0, C1615h0 c1615h0, boolean z2) {
        int mo1953i;
        int mo1953i2 = this.f3698r.mo1953i() - i;
        if (mo1953i2 <= 0) {
            return 0;
        }
        int i3 = -m2313a1(-mo1953i2, c1603b0, c1615h0);
        int i4 = i + i3;
        if (!z2 || (mo1953i = this.f3698r.mo1953i() - i4) <= 0) {
            return i3;
        }
        this.f3698r.mo1962r(mo1953i);
        return mo1953i + i3;
    }

    /* renamed from: R0 */
    public final int m2303R0(int i, C1603b0 c1603b0, C1615h0 c1615h0, boolean z2) {
        int mo1957m;
        int mo1957m2 = i - this.f3698r.mo1957m();
        if (mo1957m2 <= 0) {
            return 0;
        }
        int i3 = -m2313a1(mo1957m2, c1603b0, c1615h0);
        int i4 = i + i3;
        if (!z2 || (mo1957m = i4 - this.f3698r.mo1957m()) <= 0) {
            return i3;
        }
        this.f3698r.mo1962r(-mo1957m);
        return i3 - mo1957m;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: S */
    public final void mo2304S(RecyclerView recyclerView) {
    }

    /* renamed from: S0 */
    public final View m2305S0() {
        return m3593u(this.f3701u ? 0 : m3595v() - 1);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: T */
    public View mo2255T(View view, int i, C1603b0 c1603b0, C1615h0 c1615h0) {
        int m2293H0;
        m2311Z0();
        if (m3595v() == 0 || (m2293H0 = m2293H0(i)) == Integer.MIN_VALUE) {
            return null;
        }
        m2294I0();
        m2317d1(m2293H0, (int) (this.f3698r.mo1958n() * 0.33333334f), false, c1615h0);
        C1578D c1578d = this.f3697q;
        c1578d.f5628g = Integer.MIN_VALUE;
        c1578d.f5622a = false;
        m2295J0(c1603b0, c1578d, c1615h0, true);
        View m2300N0 = m2293H0 == -1 ? this.f3701u ? m2300N0(m3595v() - 1, -1) : m2300N0(0, m3595v()) : this.f3701u ? m2300N0(0, m3595v()) : m2300N0(m3595v() - 1, -1);
        View m2306T0 = m2293H0 == -1 ? m2306T0() : m2305S0();
        if (!m2306T0.hasFocusable()) {
            return m2300N0;
        }
        if (m2300N0 == null) {
            return null;
        }
        return m2306T0;
    }

    /* renamed from: T0 */
    public final View m2306T0() {
        return m3593u(this.f3701u ? m3595v() - 1 : 0);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: U */
    public final void mo2307U(AccessibilityEvent accessibilityEvent) {
        super.mo2307U(accessibilityEvent);
        if (m3595v() > 0) {
            View m2301O0 = m2301O0(0, m3595v(), false);
            accessibilityEvent.setFromIndex(m2301O0 == null ? -1 : AbstractC1595V.m3568H(m2301O0));
            accessibilityEvent.setToIndex(m2299M0());
        }
    }

    /* renamed from: U0 */
    public final boolean m2308U0() {
        return m3577C() == 1;
    }

    /* renamed from: V0 */
    public void mo2257V0(C1603b0 c1603b0, C1615h0 c1615h0, C1578D c1578d, C1577C c1577c) {
        int i;
        int i3;
        int i4;
        int i5;
        View m3534b = c1578d.m3534b(c1603b0);
        if (m3534b == null) {
            c1577c.f5619b = true;
            return;
        }
        C1596W c1596w = (C1596W) m3534b.getLayoutParams();
        if (c1578d.f5632k == null) {
            if (this.f3701u == (c1578d.f5627f == -1)) {
                m3584b(m3534b, -1, false);
            } else {
                m3584b(m3534b, 0, false);
            }
        } else {
            if (this.f3701u == (c1578d.f5627f == -1)) {
                m3584b(m3534b, -1, true);
            } else {
                m3584b(m3534b, 0, true);
            }
        }
        C1596W c1596w2 = (C1596W) m3534b.getLayoutParams();
        Rect m2351M = this.f5679b.m2351M(m3534b);
        int i6 = m2351M.left + m2351M.right;
        int i7 = m2351M.top + m2351M.bottom;
        int m3573w = AbstractC1595V.m3573w(mo2316d(), this.f5691n, this.f5689l, m3580F() + m3579E() + ((ViewGroup.MarginLayoutParams) c1596w2).leftMargin + ((ViewGroup.MarginLayoutParams) c1596w2).rightMargin + i6, ((ViewGroup.MarginLayoutParams) c1596w2).width);
        int m3573w2 = AbstractC1595V.m3573w(mo2318e(), this.f5692o, this.f5690m, m3578D() + m3581G() + ((ViewGroup.MarginLayoutParams) c1596w2).topMargin + ((ViewGroup.MarginLayoutParams) c1596w2).bottomMargin + i7, ((ViewGroup.MarginLayoutParams) c1596w2).height);
        if (m3597w0(m3534b, m3573w, m3573w2, c1596w2)) {
            m3534b.measure(m3573w, m3573w2);
        }
        c1577c.f5618a = this.f3698r.mo1948d(m3534b);
        if (this.f3696p == 1) {
            if (m2308U0()) {
                i5 = this.f5691n - m3580F();
                i = i5 - this.f3698r.mo1949e(m3534b);
            } else {
                i = m3579E();
                i5 = this.f3698r.mo1949e(m3534b) + i;
            }
            if (c1578d.f5627f == -1) {
                i3 = c1578d.f5623b;
                i4 = i3 - c1577c.f5618a;
            } else {
                i4 = c1578d.f5623b;
                i3 = c1577c.f5618a + i4;
            }
        } else {
            int m3581G = m3581G();
            int mo1949e = this.f3698r.mo1949e(m3534b) + m3581G;
            if (c1578d.f5627f == -1) {
                int i8 = c1578d.f5623b;
                int i9 = i8 - c1577c.f5618a;
                i5 = i8;
                i3 = mo1949e;
                i = i9;
                i4 = m3581G;
            } else {
                int i10 = c1578d.f5623b;
                int i11 = c1577c.f5618a + i10;
                i = i10;
                i3 = mo1949e;
                i4 = m3581G;
                i5 = i11;
            }
        }
        AbstractC1595V.m3571N(m3534b, i, i4, i5, i3);
        if (c1596w.f5693a.m3679i() || c1596w.f5693a.m3682l()) {
            c1577c.f5620c = true;
        }
        c1577c.f5621d = m3534b.hasFocusable();
    }

    /* renamed from: W0 */
    public void mo2258W0(C1603b0 c1603b0, C1615h0 c1615h0, C1576B c1576b, int i) {
    }

    /* renamed from: X0 */
    public final void m2309X0(C1603b0 c1603b0, C1578D c1578d) {
        if (!c1578d.f5622a || c1578d.f5633l) {
            return;
        }
        int i = c1578d.f5628g;
        int i3 = c1578d.f5630i;
        if (c1578d.f5627f == -1) {
            int m3595v = m3595v();
            if (i < 0) {
                return;
            }
            int mo1951g = (this.f3698r.mo1951g() - i) + i3;
            if (this.f3701u) {
                for (int i4 = 0; i4 < m3595v; i4++) {
                    View m3593u = m3593u(i4);
                    if (this.f3698r.mo1950f(m3593u) < mo1951g || this.f3698r.mo1961q(m3593u) < mo1951g) {
                        m2310Y0(c1603b0, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = m3595v - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View m3593u2 = m3593u(i6);
                if (this.f3698r.mo1950f(m3593u2) < mo1951g || this.f3698r.mo1961q(m3593u2) < mo1951g) {
                    m2310Y0(c1603b0, i5, i6);
                    return;
                }
            }
            return;
        }
        if (i < 0) {
            return;
        }
        int i7 = i - i3;
        int m3595v2 = m3595v();
        if (!this.f3701u) {
            for (int i8 = 0; i8 < m3595v2; i8++) {
                View m3593u3 = m3593u(i8);
                if (this.f3698r.mo1947c(m3593u3) > i7 || this.f3698r.mo1960p(m3593u3) > i7) {
                    m2310Y0(c1603b0, 0, i8);
                    return;
                }
            }
            return;
        }
        int i9 = m3595v2 - 1;
        for (int i10 = i9; i10 >= 0; i10--) {
            View m3593u4 = m3593u(i10);
            if (this.f3698r.mo1947c(m3593u4) > i7 || this.f3698r.mo1960p(m3593u4) > i7) {
                m2310Y0(c1603b0, i9, i10);
                return;
            }
        }
    }

    /* renamed from: Y0 */
    public final void m2310Y0(C1603b0 c1603b0, int i, int i3) {
        if (i == i3) {
            return;
        }
        if (i3 <= i) {
            while (i > i3) {
                View m3593u = m3593u(i);
                m3588l0(i);
                c1603b0.m3628h(m3593u);
                i--;
            }
            return;
        }
        for (int i4 = i3 - 1; i4 >= i; i4--) {
            View m3593u2 = m3593u(i4);
            m3588l0(i4);
            c1603b0.m3628h(m3593u2);
        }
    }

    /* renamed from: Z0 */
    public final void m2311Z0() {
        if (this.f3696p == 1 || !m2308U0()) {
            this.f3701u = this.f3700t;
        } else {
            this.f3701u = !this.f3700t;
        }
    }

    @Override // p135l0.InterfaceC1613g0
    /* renamed from: a */
    public final PointF mo2312a(int i) {
        if (m3595v() == 0) {
            return null;
        }
        int i3 = (i < AbstractC1595V.m3568H(m3593u(0))) != this.f3701u ? -1 : 1;
        return this.f3696p == 0 ? new PointF(i3, 0.0f) : new PointF(0.0f, i3);
    }

    /* renamed from: a1 */
    public final int m2313a1(int i, C1603b0 c1603b0, C1615h0 c1615h0) {
        if (m3595v() == 0 || i == 0) {
            return 0;
        }
        m2294I0();
        this.f3697q.f5622a = true;
        int i3 = i > 0 ? 1 : -1;
        int abs = Math.abs(i);
        m2317d1(i3, abs, true, c1615h0);
        C1578D c1578d = this.f3697q;
        int m2295J0 = m2295J0(c1603b0, c1578d, c1615h0, false) + c1578d.f5628g;
        if (m2295J0 < 0) {
            return 0;
        }
        if (abs > m2295J0) {
            i = i3 * m2295J0;
        }
        this.f3698r.mo1962r(-i);
        this.f3697q.f5631j = i;
        return i;
    }

    /* renamed from: b1 */
    public final void m2314b1(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(AbstractC0087a.m237j(i, "invalid orientation:"));
        }
        mo2315c(null);
        if (i != this.f3696p || this.f3698r == null) {
            AbstractC0949g m1945b = AbstractC0949g.m1945b(this, i);
            this.f3698r = m1945b;
            this.f3692A.f5613a = m1945b;
            this.f3696p = i;
            m3589n0();
        }
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: c */
    public final void mo2315c(String str) {
        if (this.f3706z == null) {
            super.mo2315c(str);
        }
    }

    /* renamed from: c1 */
    public void mo2265c1(boolean z2) {
        mo2315c(null);
        if (this.f3702v == z2) {
            return;
        }
        this.f3702v = z2;
        m3589n0();
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: d */
    public final boolean mo2316d() {
        return this.f3696p == 0;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: d0 */
    public void mo2266d0(C1603b0 c1603b0, C1615h0 c1615h0) {
        View focusedChild;
        View focusedChild2;
        View mo2254P0;
        int i;
        int i3;
        int i4;
        List list;
        int i5;
        int i6;
        int m2302Q0;
        int i7;
        View mo2328q;
        int mo1950f;
        int i8;
        int i9;
        int i10 = -1;
        if (!(this.f3706z == null && this.f3704x == -1) && c1615h0.m3667b() == 0) {
            m3585i0(c1603b0);
            return;
        }
        C1579E c1579e = this.f3706z;
        if (c1579e != null && (i9 = c1579e.f5634b) >= 0) {
            this.f3704x = i9;
        }
        m2294I0();
        this.f3697q.f5622a = false;
        m2311Z0();
        RecyclerView recyclerView = this.f5679b;
        if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f5678a.f5755c.contains(focusedChild)) {
            focusedChild = null;
        }
        C1576B c1576b = this.f3692A;
        if (!c1576b.f5617e || this.f3704x != -1 || this.f3706z != null) {
            c1576b.m3532d();
            c1576b.f5616d = this.f3701u ^ this.f3702v;
            if (!c1615h0.f5764g && (i = this.f3704x) != -1) {
                if (i < 0 || i >= c1615h0.m3667b()) {
                    this.f3704x = -1;
                    this.f3705y = Integer.MIN_VALUE;
                } else {
                    int i11 = this.f3704x;
                    c1576b.f5614b = i11;
                    C1579E c1579e2 = this.f3706z;
                    if (c1579e2 != null && c1579e2.f5634b >= 0) {
                        boolean z2 = c1579e2.f5636d;
                        c1576b.f5616d = z2;
                        if (z2) {
                            c1576b.f5615c = this.f3698r.mo1953i() - this.f3706z.f5635c;
                        } else {
                            c1576b.f5615c = this.f3698r.mo1957m() + this.f3706z.f5635c;
                        }
                    } else if (this.f3705y == Integer.MIN_VALUE) {
                        View mo2328q2 = mo2328q(i11);
                        if (mo2328q2 == null) {
                            if (m3595v() > 0) {
                                c1576b.f5616d = (this.f3704x < AbstractC1595V.m3568H(m3593u(0))) == this.f3701u;
                            }
                            c1576b.m3529a();
                        } else if (this.f3698r.mo1948d(mo2328q2) > this.f3698r.mo1958n()) {
                            c1576b.m3529a();
                        } else if (this.f3698r.mo1950f(mo2328q2) - this.f3698r.mo1957m() < 0) {
                            c1576b.f5615c = this.f3698r.mo1957m();
                            c1576b.f5616d = false;
                        } else if (this.f3698r.mo1953i() - this.f3698r.mo1947c(mo2328q2) < 0) {
                            c1576b.f5615c = this.f3698r.mo1953i();
                            c1576b.f5616d = true;
                        } else {
                            c1576b.f5615c = c1576b.f5616d ? this.f3698r.m1959o() + this.f3698r.mo1947c(mo2328q2) : this.f3698r.mo1950f(mo2328q2);
                        }
                    } else {
                        boolean z3 = this.f3701u;
                        c1576b.f5616d = z3;
                        if (z3) {
                            c1576b.f5615c = this.f3698r.mo1953i() - this.f3705y;
                        } else {
                            c1576b.f5615c = this.f3698r.mo1957m() + this.f3705y;
                        }
                    }
                    c1576b.f5617e = true;
                }
            }
            if (m3595v() != 0) {
                RecyclerView recyclerView2 = this.f5679b;
                if (recyclerView2 == null || (focusedChild2 = recyclerView2.getFocusedChild()) == null || this.f5678a.f5755c.contains(focusedChild2)) {
                    focusedChild2 = null;
                }
                if (focusedChild2 != null) {
                    C1596W c1596w = (C1596W) focusedChild2.getLayoutParams();
                    if (!c1596w.f5693a.m3679i() && c1596w.f5693a.m3672b() >= 0 && c1596w.f5693a.m3672b() < c1615h0.m3667b()) {
                        c1576b.m3531c(focusedChild2, AbstractC1595V.m3568H(focusedChild2));
                        c1576b.f5617e = true;
                    }
                }
                boolean z4 = this.f3699s;
                boolean z5 = this.f3702v;
                if (z4 == z5 && (mo2254P0 = mo2254P0(c1603b0, c1615h0, c1576b.f5616d, z5)) != null) {
                    c1576b.m3530b(mo2254P0, AbstractC1595V.m3568H(mo2254P0));
                    if (!c1615h0.f5764g && mo2251B0()) {
                        int mo1950f2 = this.f3698r.mo1950f(mo2254P0);
                        int mo1947c = this.f3698r.mo1947c(mo2254P0);
                        int mo1957m = this.f3698r.mo1957m();
                        int mo1953i = this.f3698r.mo1953i();
                        boolean z6 = mo1947c <= mo1957m && mo1950f2 < mo1957m;
                        boolean z7 = mo1950f2 >= mo1953i && mo1947c > mo1953i;
                        if (z6 || z7) {
                            if (c1576b.f5616d) {
                                mo1957m = mo1953i;
                            }
                            c1576b.f5615c = mo1957m;
                        }
                    }
                    c1576b.f5617e = true;
                }
            }
            c1576b.m3529a();
            c1576b.f5614b = this.f3702v ? c1615h0.m3667b() - 1 : 0;
            c1576b.f5617e = true;
        } else if (focusedChild != null && (this.f3698r.mo1950f(focusedChild) >= this.f3698r.mo1953i() || this.f3698r.mo1947c(focusedChild) <= this.f3698r.mo1957m())) {
            c1576b.m3531c(focusedChild, AbstractC1595V.m3568H(focusedChild));
        }
        C1578D c1578d = this.f3697q;
        c1578d.f5627f = c1578d.f5631j >= 0 ? 1 : -1;
        int[] iArr = this.f3695D;
        iArr[0] = 0;
        iArr[1] = 0;
        mo2289C0(c1615h0, iArr);
        int mo1957m2 = this.f3698r.mo1957m() + Math.max(0, iArr[0]);
        int mo1954j = this.f3698r.mo1954j() + Math.max(0, iArr[1]);
        if (c1615h0.f5764g && (i7 = this.f3704x) != -1 && this.f3705y != Integer.MIN_VALUE && (mo2328q = mo2328q(i7)) != null) {
            if (this.f3701u) {
                i8 = this.f3698r.mo1953i() - this.f3698r.mo1947c(mo2328q);
                mo1950f = this.f3705y;
            } else {
                mo1950f = this.f3698r.mo1950f(mo2328q) - this.f3698r.mo1957m();
                i8 = this.f3705y;
            }
            int i12 = i8 - mo1950f;
            if (i12 > 0) {
                mo1957m2 += i12;
            } else {
                mo1954j -= i12;
            }
        }
        if (!c1576b.f5616d ? !this.f3701u : this.f3701u) {
            i10 = 1;
        }
        mo2258W0(c1603b0, c1615h0, c1576b, i10);
        m3590p(c1603b0);
        this.f3697q.f5633l = this.f3698r.mo1955k() == 0 && this.f3698r.mo1951g() == 0;
        this.f3697q.getClass();
        this.f3697q.f5630i = 0;
        if (c1576b.f5616d) {
            m2321f1(c1576b.f5614b, c1576b.f5615c);
            C1578D c1578d2 = this.f3697q;
            c1578d2.f5629h = mo1957m2;
            m2295J0(c1603b0, c1578d2, c1615h0, false);
            C1578D c1578d3 = this.f3697q;
            i4 = c1578d3.f5623b;
            int i13 = c1578d3.f5625d;
            int i14 = c1578d3.f5624c;
            if (i14 > 0) {
                mo1954j += i14;
            }
            m2319e1(c1576b.f5614b, c1576b.f5615c);
            C1578D c1578d4 = this.f3697q;
            c1578d4.f5629h = mo1954j;
            c1578d4.f5625d += c1578d4.f5626e;
            m2295J0(c1603b0, c1578d4, c1615h0, false);
            C1578D c1578d5 = this.f3697q;
            i3 = c1578d5.f5623b;
            int i15 = c1578d5.f5624c;
            if (i15 > 0) {
                m2321f1(i13, i4);
                C1578D c1578d6 = this.f3697q;
                c1578d6.f5629h = i15;
                m2295J0(c1603b0, c1578d6, c1615h0, false);
                i4 = this.f3697q.f5623b;
            }
        } else {
            m2319e1(c1576b.f5614b, c1576b.f5615c);
            C1578D c1578d7 = this.f3697q;
            c1578d7.f5629h = mo1954j;
            m2295J0(c1603b0, c1578d7, c1615h0, false);
            C1578D c1578d8 = this.f3697q;
            i3 = c1578d8.f5623b;
            int i16 = c1578d8.f5625d;
            int i17 = c1578d8.f5624c;
            if (i17 > 0) {
                mo1957m2 += i17;
            }
            m2321f1(c1576b.f5614b, c1576b.f5615c);
            C1578D c1578d9 = this.f3697q;
            c1578d9.f5629h = mo1957m2;
            c1578d9.f5625d += c1578d9.f5626e;
            m2295J0(c1603b0, c1578d9, c1615h0, false);
            C1578D c1578d10 = this.f3697q;
            int i18 = c1578d10.f5623b;
            int i19 = c1578d10.f5624c;
            if (i19 > 0) {
                m2319e1(i16, i3);
                C1578D c1578d11 = this.f3697q;
                c1578d11.f5629h = i19;
                m2295J0(c1603b0, c1578d11, c1615h0, false);
                i3 = this.f3697q.f5623b;
            }
            i4 = i18;
        }
        if (m3595v() > 0) {
            if (this.f3701u ^ this.f3702v) {
                int m2302Q02 = m2302Q0(i3, c1603b0, c1615h0, true);
                i5 = i4 + m2302Q02;
                i6 = i3 + m2302Q02;
                m2302Q0 = m2303R0(i5, c1603b0, c1615h0, false);
            } else {
                int m2303R0 = m2303R0(i4, c1603b0, c1615h0, true);
                i5 = i4 + m2303R0;
                i6 = i3 + m2303R0;
                m2302Q0 = m2302Q0(i6, c1603b0, c1615h0, false);
            }
            i4 = i5 + m2302Q0;
            i3 = i6 + m2302Q0;
        }
        if (c1615h0.f5768k && m3595v() != 0 && !c1615h0.f5764g && mo2251B0()) {
            List list2 = c1603b0.f5717d;
            int size = list2.size();
            int m3568H = AbstractC1595V.m3568H(m3593u(0));
            int i20 = 0;
            int i21 = 0;
            for (int i22 = 0; i22 < size; i22++) {
                AbstractC1623l0 abstractC1623l0 = (AbstractC1623l0) list2.get(i22);
                if (!abstractC1623l0.m3679i()) {
                    boolean z8 = abstractC1623l0.m3672b() < m3568H;
                    boolean z9 = this.f3701u;
                    View view = abstractC1623l0.f5799a;
                    if (z8 != z9) {
                        i20 += this.f3698r.mo1948d(view);
                    } else {
                        i21 += this.f3698r.mo1948d(view);
                    }
                }
            }
            this.f3697q.f5632k = list2;
            if (i20 > 0) {
                m2321f1(AbstractC1595V.m3568H(m2306T0()), i4);
                C1578D c1578d12 = this.f3697q;
                c1578d12.f5629h = i20;
                c1578d12.f5624c = 0;
                c1578d12.m3533a(null);
                m2295J0(c1603b0, this.f3697q, c1615h0, false);
            }
            if (i21 > 0) {
                m2319e1(AbstractC1595V.m3568H(m2305S0()), i3);
                C1578D c1578d13 = this.f3697q;
                c1578d13.f5629h = i21;
                c1578d13.f5624c = 0;
                list = null;
                c1578d13.m3533a(null);
                m2295J0(c1603b0, this.f3697q, c1615h0, false);
            } else {
                list = null;
            }
            this.f3697q.f5632k = list;
        }
        if (c1615h0.f5764g) {
            c1576b.m3532d();
        } else {
            AbstractC0949g abstractC0949g = this.f3698r;
            abstractC0949g.f3137c = abstractC0949g.mo1958n();
        }
        this.f3699s = this.f3702v;
    }

    /* renamed from: d1 */
    public final void m2317d1(int i, int i3, boolean z2, C1615h0 c1615h0) {
        int mo1957m;
        this.f3697q.f5633l = this.f3698r.mo1955k() == 0 && this.f3698r.mo1951g() == 0;
        this.f3697q.f5627f = i;
        int[] iArr = this.f3695D;
        iArr[0] = 0;
        iArr[1] = 0;
        mo2289C0(c1615h0, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z3 = i == 1;
        C1578D c1578d = this.f3697q;
        int i4 = z3 ? max2 : max;
        c1578d.f5629h = i4;
        if (!z3) {
            max = max2;
        }
        c1578d.f5630i = max;
        if (z3) {
            c1578d.f5629h = this.f3698r.mo1954j() + i4;
            View m2305S0 = m2305S0();
            C1578D c1578d2 = this.f3697q;
            c1578d2.f5626e = this.f3701u ? -1 : 1;
            int m3568H = AbstractC1595V.m3568H(m2305S0);
            C1578D c1578d3 = this.f3697q;
            c1578d2.f5625d = m3568H + c1578d3.f5626e;
            c1578d3.f5623b = this.f3698r.mo1947c(m2305S0);
            mo1957m = this.f3698r.mo1947c(m2305S0) - this.f3698r.mo1953i();
        } else {
            View m2306T0 = m2306T0();
            C1578D c1578d4 = this.f3697q;
            c1578d4.f5629h = this.f3698r.mo1957m() + c1578d4.f5629h;
            C1578D c1578d5 = this.f3697q;
            c1578d5.f5626e = this.f3701u ? 1 : -1;
            int m3568H2 = AbstractC1595V.m3568H(m2306T0);
            C1578D c1578d6 = this.f3697q;
            c1578d5.f5625d = m3568H2 + c1578d6.f5626e;
            c1578d6.f5623b = this.f3698r.mo1950f(m2306T0);
            mo1957m = (-this.f3698r.mo1950f(m2306T0)) + this.f3698r.mo1957m();
        }
        C1578D c1578d7 = this.f3697q;
        c1578d7.f5624c = i3;
        if (z2) {
            c1578d7.f5624c = i3 - mo1957m;
        }
        c1578d7.f5628g = mo1957m;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: e */
    public final boolean mo2318e() {
        return this.f3696p == 1;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: e0 */
    public void mo2267e0(C1615h0 c1615h0) {
        this.f3706z = null;
        this.f3704x = -1;
        this.f3705y = Integer.MIN_VALUE;
        this.f3692A.m3532d();
    }

    /* renamed from: e1 */
    public final void m2319e1(int i, int i3) {
        this.f3697q.f5624c = this.f3698r.mo1953i() - i3;
        C1578D c1578d = this.f3697q;
        c1578d.f5626e = this.f3701u ? -1 : 1;
        c1578d.f5625d = i;
        c1578d.f5627f = 1;
        c1578d.f5623b = i3;
        c1578d.f5628g = Integer.MIN_VALUE;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: f0 */
    public final void mo2320f0(Parcelable parcelable) {
        if (parcelable instanceof C1579E) {
            C1579E c1579e = (C1579E) parcelable;
            this.f3706z = c1579e;
            if (this.f3704x != -1) {
                c1579e.f5634b = -1;
            }
            m3589n0();
        }
    }

    /* renamed from: f1 */
    public final void m2321f1(int i, int i3) {
        this.f3697q.f5624c = i3 - this.f3698r.mo1957m();
        C1578D c1578d = this.f3697q;
        c1578d.f5625d = i;
        c1578d.f5626e = this.f3701u ? 1 : -1;
        c1578d.f5627f = -1;
        c1578d.f5623b = i3;
        c1578d.f5628g = Integer.MIN_VALUE;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: g0 */
    public final Parcelable mo2322g0() {
        C1579E c1579e = this.f3706z;
        if (c1579e != null) {
            C1579E c1579e2 = new C1579E();
            c1579e2.f5634b = c1579e.f5634b;
            c1579e2.f5635c = c1579e.f5635c;
            c1579e2.f5636d = c1579e.f5636d;
            return c1579e2;
        }
        C1579E c1579e3 = new C1579E();
        if (m3595v() > 0) {
            m2294I0();
            boolean z2 = this.f3699s ^ this.f3701u;
            c1579e3.f5636d = z2;
            if (z2) {
                View m2305S0 = m2305S0();
                c1579e3.f5635c = this.f3698r.mo1953i() - this.f3698r.mo1947c(m2305S0);
                c1579e3.f5634b = AbstractC1595V.m3568H(m2305S0);
            } else {
                View m2306T0 = m2306T0();
                c1579e3.f5634b = AbstractC1595V.m3568H(m2306T0);
                c1579e3.f5635c = this.f3698r.mo1950f(m2306T0) - this.f3698r.mo1957m();
            }
        } else {
            c1579e3.f5634b = -1;
        }
        return c1579e3;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: h */
    public final void mo2323h(int i, int i3, C1615h0 c1615h0, C1275m c1275m) {
        if (this.f3696p != 0) {
            i = i3;
        }
        if (m3595v() == 0 || i == 0) {
            return;
        }
        m2294I0();
        m2317d1(i > 0 ? 1 : -1, Math.abs(i), true, c1615h0);
        mo2252D0(c1615h0, this.f3697q, c1275m);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: i */
    public final void mo2324i(int i, C1275m c1275m) {
        boolean z2;
        int i3;
        C1579E c1579e = this.f3706z;
        if (c1579e == null || (i3 = c1579e.f5634b) < 0) {
            m2311Z0();
            z2 = this.f3701u;
            i3 = this.f3704x;
            if (i3 == -1) {
                i3 = z2 ? i - 1 : 0;
            }
        } else {
            z2 = c1579e.f5636d;
        }
        int i4 = z2 ? -1 : 1;
        for (int i5 = 0; i5 < this.f3694C && i3 >= 0 && i3 < i; i5++) {
            c1275m.m2874a(i3, 0);
            i3 += i4;
        }
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: j */
    public final int mo2325j(C1615h0 c1615h0) {
        return m2290E0(c1615h0);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: k */
    public int mo2273k(C1615h0 c1615h0) {
        return m2291F0(c1615h0);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: l */
    public int mo2275l(C1615h0 c1615h0) {
        return m2292G0(c1615h0);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: m */
    public final int mo2326m(C1615h0 c1615h0) {
        return m2290E0(c1615h0);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: n */
    public int mo2278n(C1615h0 c1615h0) {
        return m2291F0(c1615h0);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: o */
    public int mo2280o(C1615h0 c1615h0) {
        return m2292G0(c1615h0);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: o0 */
    public int mo2281o0(int i, C1603b0 c1603b0, C1615h0 c1615h0) {
        if (this.f3696p == 1) {
            return 0;
        }
        return m2313a1(i, c1603b0, c1615h0);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: p0 */
    public final void mo2327p0(int i) {
        this.f3704x = i;
        this.f3705y = Integer.MIN_VALUE;
        C1579E c1579e = this.f3706z;
        if (c1579e != null) {
            c1579e.f5634b = -1;
        }
        m3589n0();
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: q */
    public final View mo2328q(int i) {
        int m3595v = m3595v();
        if (m3595v == 0) {
            return null;
        }
        int m3568H = i - AbstractC1595V.m3568H(m3593u(0));
        if (m3568H >= 0 && m3568H < m3595v) {
            View m3593u = m3593u(m3568H);
            if (AbstractC1595V.m3568H(m3593u) == i) {
                return m3593u;
            }
        }
        return super.mo2328q(i);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: q0 */
    public int mo2283q0(int i, C1603b0 c1603b0, C1615h0 c1615h0) {
        if (this.f3696p == 0) {
            return 0;
        }
        return m2313a1(i, c1603b0, c1615h0);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: r */
    public C1596W mo2284r() {
        return new C1596W(-2, -2);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: x0 */
    public final boolean mo2329x0() {
        if (this.f5690m == 1073741824 || this.f5689l == 1073741824) {
            return false;
        }
        int m3595v = m3595v();
        for (int i = 0; i < m3595v; i++) {
            ViewGroup.LayoutParams layoutParams = m3593u(i).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                return true;
            }
        }
        return false;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: z0 */
    public void mo2330z0(RecyclerView recyclerView, int i) {
        C1580F c1580f = new C1580F(recyclerView.getContext());
        c1580f.f5637a = i;
        m3575A0(c1580f);
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i3) {
        this.f3696p = 1;
        this.f3700t = false;
        this.f3701u = false;
        this.f3702v = false;
        this.f3703w = true;
        this.f3704x = -1;
        this.f3705y = Integer.MIN_VALUE;
        this.f3706z = null;
        this.f3692A = new C1576B();
        this.f3693B = new C1577C();
        this.f3694C = 2;
        this.f3695D = new int[2];
        C1594U m3569I = AbstractC1595V.m3569I(context, attributeSet, i, i3);
        m2314b1(m3569I.f5674a);
        boolean z2 = m3569I.f5676c;
        mo2315c(null);
        if (z2 != this.f3700t) {
            this.f3700t = z2;
            m3589n0();
        }
        mo2265c1(m3569I.f5677d);
    }
}
