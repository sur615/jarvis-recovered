package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.GridView;
import com.google.crypto.tink.shaded.protobuf.C1275m;
import java.util.Arrays;
import java.util.WeakHashMap;
import p010C1.AbstractC0087a;
import p019E2.C0197c;
import p055P.AbstractC0521P;
import p059Q.C0619i;
import p135l0.AbstractC1595V;
import p135l0.C1576B;
import p135l0.C1577C;
import p135l0.C1578D;
import p135l0.C1596W;
import p135l0.C1603b0;
import p135l0.C1615h0;
import p135l0.C1647z;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: E */
    public boolean f3684E;

    /* renamed from: F */
    public int f3685F;

    /* renamed from: G */
    public int[] f3686G;

    /* renamed from: H */
    public View[] f3687H;

    /* renamed from: I */
    public final SparseIntArray f3688I;

    /* renamed from: J */
    public final SparseIntArray f3689J;

    /* renamed from: K */
    public final C0197c f3690K;

    /* renamed from: L */
    public final Rect f3691L;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i3) {
        super(context, attributeSet, i, i3);
        this.f3684E = false;
        this.f3685F = -1;
        this.f3688I = new SparseIntArray();
        this.f3689J = new SparseIntArray();
        this.f3690K = new C0197c(16);
        this.f3691L = new Rect();
        m2279n1(AbstractC1595V.m3569I(context, attributeSet, i, i3).f5675b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p135l0.AbstractC1595V
    /* renamed from: B0 */
    public final boolean mo2251B0() {
        return this.f3706z == null && !this.f3684E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: D0 */
    public final void mo2252D0(C1615h0 c1615h0, C1578D c1578d, C1275m c1275m) {
        int i;
        int i3 = this.f3685F;
        for (int i4 = 0; i4 < this.f3685F && (i = c1578d.f5625d) >= 0 && i < c1615h0.m3667b() && i3 > 0; i4++) {
            c1275m.m2874a(c1578d.f5625d, Math.max(0, c1578d.f5628g));
            this.f3690K.getClass();
            i3--;
            c1578d.f5625d += c1578d.f5626e;
        }
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: J */
    public final int mo2253J(C1603b0 c1603b0, C1615h0 c1615h0) {
        if (this.f3696p == 0) {
            return this.f3685F;
        }
        if (c1615h0.m3667b() < 1) {
            return 0;
        }
        return m2272j1(c1615h0.m3667b() - 1, c1603b0, c1615h0) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: P0 */
    public final View mo2254P0(C1603b0 c1603b0, C1615h0 c1615h0, boolean z2, boolean z3) {
        int i;
        int i3;
        int m3595v = m3595v();
        int i4 = 1;
        if (z3) {
            i3 = m3595v() - 1;
            i = -1;
            i4 = -1;
        } else {
            i = m3595v;
            i3 = 0;
        }
        int m3667b = c1615h0.m3667b();
        m2294I0();
        int mo1957m = this.f3698r.mo1957m();
        int mo1953i = this.f3698r.mo1953i();
        View view = null;
        View view2 = null;
        while (i3 != i) {
            View m3593u = m3593u(i3);
            int m3568H = AbstractC1595V.m3568H(m3593u);
            if (m3568H >= 0 && m3568H < m3667b && m2274k1(m3568H, c1603b0, c1615h0) == 0) {
                if (((C1596W) m3593u.getLayoutParams()).f5693a.m3679i()) {
                    if (view2 == null) {
                        view2 = m3593u;
                    }
                } else {
                    if (this.f3698r.mo1950f(m3593u) < mo1953i && this.f3698r.mo1947c(m3593u) >= mo1957m) {
                        return m3593u;
                    }
                    if (view == null) {
                        view = m3593u;
                    }
                }
            }
            i3 += i4;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00df, code lost:
    
        if (r13 == (r2 > r15)) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0101, code lost:
    
        if (r13 == (r2 > r8)) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0020, code lost:
    
        if (r22.f5678a.f5755c.contains(r3) != false) goto L5;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011a  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, p135l0.AbstractC1595V
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View mo2255T(View view, int i, C1603b0 c1603b0, C1615h0 c1615h0) {
        View m2344D;
        int m3595v;
        int i3;
        int i4;
        View view2;
        View view3;
        int i5;
        C1603b0 c1603b02 = c1603b0;
        C1615h0 c1615h02 = c1615h0;
        RecyclerView recyclerView = this.f5679b;
        View view4 = null;
        if (recyclerView != null) {
            m2344D = recyclerView.m2344D(view);
            if (m2344D != null) {
            }
        }
        m2344D = null;
        if (m2344D == null) {
            return null;
        }
        C1647z c1647z = (C1647z) m2344D.getLayoutParams();
        int i6 = c1647z.f5951e;
        int i7 = c1647z.f5952f + i6;
        if (super.mo2255T(view, i, c1603b0, c1615h0) == null) {
            return null;
        }
        if ((m2293H0(i) == 1) != this.f3701u) {
            i4 = m3595v() - 1;
            m3595v = -1;
            i3 = -1;
        } else {
            m3595v = m3595v();
            i3 = 1;
            i4 = 0;
        }
        boolean z2 = this.f3696p == 1 && m2308U0();
        int m2272j1 = m2272j1(i4, c1603b02, c1615h02);
        int i8 = -1;
        int i9 = -1;
        int i10 = i3;
        int i11 = 0;
        int i12 = 0;
        int i13 = i4;
        View view5 = null;
        while (i13 != m3595v) {
            int i14 = m3595v;
            int m2272j12 = m2272j1(i13, c1603b02, c1615h02);
            View m3593u = m3593u(i13);
            if (m3593u == m2344D) {
                break;
            }
            if (!m3593u.hasFocusable() || m2272j12 == m2272j1) {
                C1647z c1647z2 = (C1647z) m3593u.getLayoutParams();
                int i15 = c1647z2.f5951e;
                view2 = m2344D;
                int i16 = c1647z2.f5952f + i15;
                if (m3593u.hasFocusable() && i15 == i6 && i16 == i7) {
                    return m3593u;
                }
                if (!(m3593u.hasFocusable() && view4 == null) && (m3593u.hasFocusable() || view5 != null)) {
                    view3 = view5;
                    int min = Math.min(i16, i7) - Math.max(i15, i6);
                    if (m3593u.hasFocusable()) {
                        if (min <= i11) {
                            if (min == i11) {
                            }
                        }
                    } else if (view4 == null) {
                        i5 = i11;
                        if (!this.f5680c.m457B(m3593u) || !this.f5681d.m457B(m3593u)) {
                            if (min <= i12) {
                                if (min == i12) {
                                }
                            }
                            if (m3593u.hasFocusable()) {
                                int i17 = c1647z2.f5951e;
                                i12 = Math.min(i16, i7) - Math.max(i15, i6);
                                i8 = i17;
                                i11 = i5;
                                view5 = m3593u;
                            } else {
                                int i18 = c1647z2.f5951e;
                                i11 = Math.min(i16, i7) - Math.max(i15, i6);
                                i9 = i18;
                                view5 = view3;
                                view4 = m3593u;
                            }
                            i13 += i10;
                            c1603b02 = c1603b0;
                            c1615h02 = c1615h0;
                            m3595v = i14;
                            m2344D = view2;
                        }
                        i11 = i5;
                        view5 = view3;
                        i13 += i10;
                        c1603b02 = c1603b0;
                        c1615h02 = c1615h0;
                        m3595v = i14;
                        m2344D = view2;
                    }
                } else {
                    view3 = view5;
                }
                i5 = i11;
                if (m3593u.hasFocusable()) {
                }
                i13 += i10;
                c1603b02 = c1603b0;
                c1615h02 = c1615h0;
                m3595v = i14;
                m2344D = view2;
            } else {
                if (view4 != null) {
                    break;
                }
                view2 = m2344D;
                view3 = view5;
            }
            i5 = i11;
            i11 = i5;
            view5 = view3;
            i13 += i10;
            c1603b02 = c1603b0;
            c1615h02 = c1615h0;
            m3595v = i14;
            m2344D = view2;
        }
        return view4 != null ? view4 : view5;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: V */
    public final void mo2256V(C1603b0 c1603b0, C1615h0 c1615h0, C0619i c0619i) {
        super.mo2256V(c1603b0, c1615h0, c0619i);
        c0619i.m1432h(GridView.class.getName());
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x009f, code lost:
    
        r22.f5619b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a1, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v37 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: V0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo2257V0(C1603b0 c1603b0, C1615h0 c1615h0, C1578D c1578d, C1577C c1577c) {
        int i;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int m3573w;
        int i9;
        ?? r8;
        int i10;
        View m3534b;
        int mo1956l = this.f3698r.mo1956l();
        boolean z2 = mo1956l != 1073741824;
        int i11 = m3595v() > 0 ? this.f3686G[this.f3685F] : 0;
        if (z2) {
            m2282o1();
        }
        boolean z3 = c1578d.f5626e == 1;
        int i12 = this.f3685F;
        if (!z3) {
            i12 = m2274k1(c1578d.f5625d, c1603b0, c1615h0) + m2276l1(c1578d.f5625d, c1603b0, c1615h0);
        }
        int i13 = 0;
        while (i13 < this.f3685F && (i10 = c1578d.f5625d) >= 0 && i10 < c1615h0.m3667b() && i12 > 0) {
            int i14 = c1578d.f5625d;
            int m2276l1 = m2276l1(i14, c1603b0, c1615h0);
            if (m2276l1 > this.f3685F) {
                throw new IllegalArgumentException("Item at position " + i14 + " requires " + m2276l1 + " spans but GridLayoutManager has only " + this.f3685F + " spans.");
            }
            i12 -= m2276l1;
            if (i12 < 0 || (m3534b = c1578d.m3534b(c1603b0)) == null) {
                break;
            }
            this.f3687H[i13] = m3534b;
            i13++;
        }
        if (z3) {
            i4 = 1;
            i3 = i13;
            i = 0;
        } else {
            i = i13 - 1;
            i3 = -1;
            i4 = -1;
        }
        int i15 = 0;
        while (i != i3) {
            View view = this.f3687H[i];
            C1647z c1647z = (C1647z) view.getLayoutParams();
            int m2276l12 = m2276l1(AbstractC1595V.m3568H(view), c1603b0, c1615h0);
            c1647z.f5952f = m2276l12;
            c1647z.f5951e = i15;
            i15 += m2276l12;
            i += i4;
        }
        float f3 = 0.0f;
        int i16 = 0;
        for (int i17 = 0; i17 < i13; i17++) {
            View view2 = this.f3687H[i17];
            if (c1578d.f5632k != null) {
                r8 = 0;
                r8 = 0;
                if (z3) {
                    m3584b(view2, -1, true);
                } else {
                    m3584b(view2, 0, true);
                }
            } else if (z3) {
                r8 = 0;
                m3584b(view2, -1, false);
            } else {
                r8 = 0;
                m3584b(view2, 0, false);
            }
            RecyclerView recyclerView = this.f5679b;
            Rect rect = this.f3691L;
            if (recyclerView == null) {
                rect.set(r8, r8, r8, r8);
            } else {
                rect.set(recyclerView.m2351M(view2));
            }
            m2277m1(view2, mo1956l, r8);
            int mo1948d = this.f3698r.mo1948d(view2);
            if (mo1948d > i16) {
                i16 = mo1948d;
            }
            float mo1949e = (this.f3698r.mo1949e(view2) * 1.0f) / ((C1647z) view2.getLayoutParams()).f5952f;
            if (mo1949e > f3) {
                f3 = mo1949e;
            }
        }
        if (z2) {
            m2269g1(Math.max(Math.round(f3 * this.f3685F), i11));
            i16 = 0;
            for (int i18 = 0; i18 < i13; i18++) {
                View view3 = this.f3687H[i18];
                m2277m1(view3, 1073741824, true);
                int mo1948d2 = this.f3698r.mo1948d(view3);
                if (mo1948d2 > i16) {
                    i16 = mo1948d2;
                }
            }
        }
        for (int i19 = 0; i19 < i13; i19++) {
            View view4 = this.f3687H[i19];
            if (this.f3698r.mo1948d(view4) != i16) {
                C1647z c1647z2 = (C1647z) view4.getLayoutParams();
                Rect rect2 = c1647z2.f5694b;
                int i20 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) c1647z2).topMargin + ((ViewGroup.MarginLayoutParams) c1647z2).bottomMargin;
                int i21 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) c1647z2).leftMargin + ((ViewGroup.MarginLayoutParams) c1647z2).rightMargin;
                int m2271i1 = m2271i1(c1647z2.f5951e, c1647z2.f5952f);
                if (this.f3696p == 1) {
                    i9 = AbstractC1595V.m3573w(false, m2271i1, 1073741824, i21, ((ViewGroup.MarginLayoutParams) c1647z2).width);
                    m3573w = View.MeasureSpec.makeMeasureSpec(i16 - i20, 1073741824);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - i21, 1073741824);
                    m3573w = AbstractC1595V.m3573w(false, m2271i1, 1073741824, i20, ((ViewGroup.MarginLayoutParams) c1647z2).height);
                    i9 = makeMeasureSpec;
                }
                if (m3598y0(view4, i9, m3573w, (C1596W) view4.getLayoutParams())) {
                    view4.measure(i9, m3573w);
                }
            }
        }
        c1577c.f5618a = i16;
        if (this.f3696p != 1) {
            if (c1578d.f5627f == -1) {
                int i22 = c1578d.f5623b;
                i6 = i22 - i16;
                i5 = i22;
            } else {
                int i23 = c1578d.f5623b;
                i5 = i23 + i16;
                i6 = i23;
            }
            i7 = 0;
            i8 = 0;
        } else if (c1578d.f5627f == -1) {
            i8 = c1578d.f5623b;
            i7 = i8 - i16;
            i6 = 0;
            i5 = 0;
        } else {
            int i24 = c1578d.f5623b;
            i7 = i24;
            i5 = 0;
            i8 = i24 + i16;
            i6 = 0;
        }
        for (int i25 = 0; i25 < i13; i25++) {
            View view5 = this.f3687H[i25];
            C1647z c1647z3 = (C1647z) view5.getLayoutParams();
            if (this.f3696p != 1) {
                i7 = m3581G() + this.f3686G[c1647z3.f5951e];
                i8 = this.f3698r.mo1949e(view5) + i7;
            } else if (m2308U0()) {
                int m3579E = m3579E() + this.f3686G[this.f3685F - c1647z3.f5951e];
                i5 = m3579E;
                i6 = m3579E - this.f3698r.mo1949e(view5);
            } else {
                i6 = m3579E() + this.f3686G[c1647z3.f5951e];
                i5 = this.f3698r.mo1949e(view5) + i6;
            }
            AbstractC1595V.m3571N(view5, i6, i7, i5, i8);
            if (c1647z3.f5693a.m3679i() || c1647z3.f5693a.m3682l()) {
                c1577c.f5620c = true;
            }
            c1577c.f5621d = view5.hasFocusable() | c1577c.f5621d;
        }
        Arrays.fill(this.f3687H, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: W0 */
    public final void mo2258W0(C1603b0 c1603b0, C1615h0 c1615h0, C1576B c1576b, int i) {
        m2282o1();
        if (c1615h0.m3667b() > 0 && !c1615h0.f5764g) {
            boolean z2 = i == 1;
            int m2274k1 = m2274k1(c1576b.f5614b, c1603b0, c1615h0);
            if (z2) {
                while (m2274k1 > 0) {
                    int i3 = c1576b.f5614b;
                    if (i3 <= 0) {
                        break;
                    }
                    int i4 = i3 - 1;
                    c1576b.f5614b = i4;
                    m2274k1 = m2274k1(i4, c1603b0, c1615h0);
                }
            } else {
                int m3667b = c1615h0.m3667b() - 1;
                int i5 = c1576b.f5614b;
                while (i5 < m3667b) {
                    int i6 = i5 + 1;
                    int m2274k12 = m2274k1(i6, c1603b0, c1615h0);
                    if (m2274k12 <= m2274k1) {
                        break;
                    }
                    i5 = i6;
                    m2274k1 = m2274k12;
                }
                c1576b.f5614b = i5;
            }
        }
        m2270h1();
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: X */
    public final void mo2259X(C1603b0 c1603b0, C1615h0 c1615h0, View view, C0619i c0619i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C1647z)) {
            m3583W(view, c0619i);
            return;
        }
        C1647z c1647z = (C1647z) layoutParams;
        int m2272j1 = m2272j1(c1647z.f5693a.m3672b(), c1603b0, c1615h0);
        int i = this.f3696p;
        AccessibilityNodeInfo accessibilityNodeInfo = c0619i.f2147a;
        if (i == 0) {
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(c1647z.f5951e, c1647z.f5952f, m2272j1, 1, false, false));
        } else {
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(m2272j1, 1, c1647z.f5951e, c1647z.f5952f, false, false));
        }
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: Y */
    public final void mo2260Y(int i, int i3) {
        C0197c c0197c = this.f3690K;
        c0197c.m456A();
        ((SparseIntArray) c0197c.f710d).clear();
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: Z */
    public final void mo2261Z() {
        C0197c c0197c = this.f3690K;
        c0197c.m456A();
        ((SparseIntArray) c0197c.f710d).clear();
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: a0 */
    public final void mo2262a0(int i, int i3) {
        C0197c c0197c = this.f3690K;
        c0197c.m456A();
        ((SparseIntArray) c0197c.f710d).clear();
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: b0 */
    public final void mo2263b0(int i, int i3) {
        C0197c c0197c = this.f3690K;
        c0197c.m456A();
        ((SparseIntArray) c0197c.f710d).clear();
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: c0 */
    public final void mo2264c0(int i, int i3) {
        C0197c c0197c = this.f3690K;
        c0197c.m456A();
        ((SparseIntArray) c0197c.f710d).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: c1 */
    public final void mo2265c1(boolean z2) {
        if (z2) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.mo2265c1(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p135l0.AbstractC1595V
    /* renamed from: d0 */
    public final void mo2266d0(C1603b0 c1603b0, C1615h0 c1615h0) {
        boolean z2 = c1615h0.f5764g;
        SparseIntArray sparseIntArray = this.f3689J;
        SparseIntArray sparseIntArray2 = this.f3688I;
        if (z2) {
            int m3595v = m3595v();
            for (int i = 0; i < m3595v; i++) {
                C1647z c1647z = (C1647z) m3593u(i).getLayoutParams();
                int m3672b = c1647z.f5693a.m3672b();
                sparseIntArray2.put(m3672b, c1647z.f5952f);
                sparseIntArray.put(m3672b, c1647z.f5951e);
            }
        }
        super.mo2266d0(c1603b0, c1615h0);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p135l0.AbstractC1595V
    /* renamed from: e0 */
    public final void mo2267e0(C1615h0 c1615h0) {
        super.mo2267e0(c1615h0);
        this.f3684E = false;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: f */
    public final boolean mo2268f(C1596W c1596w) {
        return c1596w instanceof C1647z;
    }

    /* renamed from: g1 */
    public final void m2269g1(int i) {
        int i3;
        int[] iArr = this.f3686G;
        int i4 = this.f3685F;
        if (iArr == null || iArr.length != i4 + 1 || iArr[iArr.length - 1] != i) {
            iArr = new int[i4 + 1];
        }
        int i5 = 0;
        iArr[0] = 0;
        int i6 = i / i4;
        int i7 = i % i4;
        int i8 = 0;
        for (int i9 = 1; i9 <= i4; i9++) {
            i5 += i7;
            if (i5 <= 0 || i4 - i5 >= i7) {
                i3 = i6;
            } else {
                i3 = i6 + 1;
                i5 -= i4;
            }
            i8 += i3;
            iArr[i9] = i8;
        }
        this.f3686G = iArr;
    }

    /* renamed from: h1 */
    public final void m2270h1() {
        View[] viewArr = this.f3687H;
        if (viewArr == null || viewArr.length != this.f3685F) {
            this.f3687H = new View[this.f3685F];
        }
    }

    /* renamed from: i1 */
    public final int m2271i1(int i, int i3) {
        if (this.f3696p != 1 || !m2308U0()) {
            int[] iArr = this.f3686G;
            return iArr[i3 + i] - iArr[i];
        }
        int[] iArr2 = this.f3686G;
        int i4 = this.f3685F;
        return iArr2[i4 - i] - iArr2[(i4 - i) - i3];
    }

    /* renamed from: j1 */
    public final int m2272j1(int i, C1603b0 c1603b0, C1615h0 c1615h0) {
        boolean z2 = c1615h0.f5764g;
        C0197c c0197c = this.f3690K;
        if (!z2) {
            int i3 = this.f3685F;
            c0197c.getClass();
            return C0197c.m455y(i, i3);
        }
        int m3622b = c1603b0.m3622b(i);
        if (m3622b != -1) {
            int i4 = this.f3685F;
            c0197c.getClass();
            return C0197c.m455y(m3622b, i4);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p135l0.AbstractC1595V
    /* renamed from: k */
    public final int mo2273k(C1615h0 c1615h0) {
        return m2291F0(c1615h0);
    }

    /* renamed from: k1 */
    public final int m2274k1(int i, C1603b0 c1603b0, C1615h0 c1615h0) {
        boolean z2 = c1615h0.f5764g;
        C0197c c0197c = this.f3690K;
        if (!z2) {
            int i3 = this.f3685F;
            c0197c.getClass();
            return i % i3;
        }
        int i4 = this.f3689J.get(i, -1);
        if (i4 != -1) {
            return i4;
        }
        int m3622b = c1603b0.m3622b(i);
        if (m3622b != -1) {
            int i5 = this.f3685F;
            c0197c.getClass();
            return m3622b % i5;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p135l0.AbstractC1595V
    /* renamed from: l */
    public final int mo2275l(C1615h0 c1615h0) {
        return m2292G0(c1615h0);
    }

    /* renamed from: l1 */
    public final int m2276l1(int i, C1603b0 c1603b0, C1615h0 c1615h0) {
        boolean z2 = c1615h0.f5764g;
        C0197c c0197c = this.f3690K;
        if (!z2) {
            c0197c.getClass();
            return 1;
        }
        int i3 = this.f3688I.get(i, -1);
        if (i3 != -1) {
            return i3;
        }
        if (c1603b0.m3622b(i) != -1) {
            c0197c.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    /* renamed from: m1 */
    public final void m2277m1(View view, int i, boolean z2) {
        int i3;
        int i4;
        C1647z c1647z = (C1647z) view.getLayoutParams();
        Rect rect = c1647z.f5694b;
        int i5 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c1647z).topMargin + ((ViewGroup.MarginLayoutParams) c1647z).bottomMargin;
        int i6 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c1647z).leftMargin + ((ViewGroup.MarginLayoutParams) c1647z).rightMargin;
        int m2271i1 = m2271i1(c1647z.f5951e, c1647z.f5952f);
        if (this.f3696p == 1) {
            i4 = AbstractC1595V.m3573w(false, m2271i1, i, i6, ((ViewGroup.MarginLayoutParams) c1647z).width);
            i3 = AbstractC1595V.m3573w(true, this.f3698r.mo1958n(), this.f5690m, i5, ((ViewGroup.MarginLayoutParams) c1647z).height);
        } else {
            int m3573w = AbstractC1595V.m3573w(false, m2271i1, i, i5, ((ViewGroup.MarginLayoutParams) c1647z).height);
            int m3573w2 = AbstractC1595V.m3573w(true, this.f3698r.mo1958n(), this.f5689l, i6, ((ViewGroup.MarginLayoutParams) c1647z).width);
            i3 = m3573w;
            i4 = m3573w2;
        }
        C1596W c1596w = (C1596W) view.getLayoutParams();
        if (z2 ? m3598y0(view, i4, i3, c1596w) : m3597w0(view, i4, i3, c1596w)) {
            view.measure(i4, i3);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p135l0.AbstractC1595V
    /* renamed from: n */
    public final int mo2278n(C1615h0 c1615h0) {
        return m2291F0(c1615h0);
    }

    /* renamed from: n1 */
    public final void m2279n1(int i) {
        if (i == this.f3685F) {
            return;
        }
        this.f3684E = true;
        if (i < 1) {
            throw new IllegalArgumentException(AbstractC0087a.m237j(i, "Span count should be at least 1. Provided "));
        }
        this.f3685F = i;
        this.f3690K.m456A();
        m3589n0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p135l0.AbstractC1595V
    /* renamed from: o */
    public final int mo2280o(C1615h0 c1615h0) {
        return m2292G0(c1615h0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p135l0.AbstractC1595V
    /* renamed from: o0 */
    public final int mo2281o0(int i, C1603b0 c1603b0, C1615h0 c1615h0) {
        m2282o1();
        m2270h1();
        return super.mo2281o0(i, c1603b0, c1615h0);
    }

    /* renamed from: o1 */
    public final void m2282o1() {
        int m3578D;
        int m3581G;
        if (this.f3696p == 1) {
            m3578D = this.f5691n - m3580F();
            m3581G = m3579E();
        } else {
            m3578D = this.f5692o - m3578D();
            m3581G = m3581G();
        }
        m2269g1(m3578D - m3581G);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p135l0.AbstractC1595V
    /* renamed from: q0 */
    public final int mo2283q0(int i, C1603b0 c1603b0, C1615h0 c1615h0) {
        m2282o1();
        m2270h1();
        return super.mo2283q0(i, c1603b0, c1615h0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p135l0.AbstractC1595V
    /* renamed from: r */
    public final C1596W mo2284r() {
        return this.f3696p == 0 ? new C1647z(-2, -1) : new C1647z(-1, -2);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: s */
    public final C1596W mo2285s(Context context, AttributeSet attributeSet) {
        C1647z c1647z = new C1647z(context, attributeSet);
        c1647z.f5951e = -1;
        c1647z.f5952f = 0;
        return c1647z;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: t */
    public final C1596W mo2286t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            C1647z c1647z = new C1647z((ViewGroup.MarginLayoutParams) layoutParams);
            c1647z.f5951e = -1;
            c1647z.f5952f = 0;
            return c1647z;
        }
        C1647z c1647z2 = new C1647z(layoutParams);
        c1647z2.f5951e = -1;
        c1647z2.f5952f = 0;
        return c1647z2;
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: t0 */
    public final void mo2287t0(Rect rect, int i, int i3) {
        int m3572g;
        int m3572g2;
        if (this.f3686G == null) {
            super.mo2287t0(rect, i, i3);
        }
        int m3580F = m3580F() + m3579E();
        int m3578D = m3578D() + m3581G();
        if (this.f3696p == 1) {
            int height = rect.height() + m3578D;
            RecyclerView recyclerView = this.f5679b;
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            m3572g2 = AbstractC1595V.m3572g(i3, height, recyclerView.getMinimumHeight());
            int[] iArr = this.f3686G;
            m3572g = AbstractC1595V.m3572g(i, iArr[iArr.length - 1] + m3580F, this.f5679b.getMinimumWidth());
        } else {
            int width = rect.width() + m3580F;
            RecyclerView recyclerView2 = this.f5679b;
            WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
            m3572g = AbstractC1595V.m3572g(i, width, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.f3686G;
            m3572g2 = AbstractC1595V.m3572g(i3, iArr2[iArr2.length - 1] + m3578D, this.f5679b.getMinimumHeight());
        }
        this.f5679b.setMeasuredDimension(m3572g, m3572g2);
    }

    @Override // p135l0.AbstractC1595V
    /* renamed from: x */
    public final int mo2288x(C1603b0 c1603b0, C1615h0 c1615h0) {
        if (this.f3696p == 1) {
            return this.f3685F;
        }
        if (c1615h0.m3667b() < 1) {
            return 0;
        }
        return m2272j1(c1615h0.m3667b() - 1, c1603b0, c1615h0) + 1;
    }

    public GridLayoutManager(int i) {
        super(1);
        this.f3684E = false;
        this.f3685F = -1;
        this.f3688I = new SparseIntArray();
        this.f3689J = new SparseIntArray();
        this.f3690K = new C0197c(16);
        this.f3691L = new Rect();
        m2279n1(i);
    }
}
