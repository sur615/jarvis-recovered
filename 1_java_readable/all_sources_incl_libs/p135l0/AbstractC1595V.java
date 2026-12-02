package p135l0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import com.google.crypto.tink.shaded.protobuf.C1275m;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p010C1.AbstractC0087a;
import p019E2.C0197c;
import p035I2.C0352a;
import p055P.AbstractC0521P;
import p059Q.C0619i;
import p131k0.AbstractC1514a;
import p161s.C2021k;

/* renamed from: l0.V */
/* loaded from: classes.dex */
public abstract class AbstractC1595V {

    /* renamed from: a */
    public C1614h f5678a;

    /* renamed from: b */
    public RecyclerView f5679b;

    /* renamed from: c */
    public final C0197c f5680c;

    /* renamed from: d */
    public final C0197c f5681d;

    /* renamed from: e */
    public C1580F f5682e;

    /* renamed from: f */
    public boolean f5683f;

    /* renamed from: g */
    public boolean f5684g;

    /* renamed from: h */
    public final boolean f5685h;

    /* renamed from: i */
    public final boolean f5686i;

    /* renamed from: j */
    public int f5687j;

    /* renamed from: k */
    public boolean f5688k;

    /* renamed from: l */
    public int f5689l;

    /* renamed from: m */
    public int f5690m;

    /* renamed from: n */
    public int f5691n;

    /* renamed from: o */
    public int f5692o;

    public AbstractC1595V() {
        C1593T c1593t = new C1593T(this, 0);
        C1593T c1593t2 = new C1593T(this, 1);
        this.f5680c = new C0197c(c1593t);
        this.f5681d = new C0197c(c1593t2);
        this.f5683f = false;
        this.f5684g = false;
        this.f5685h = true;
        this.f5686i = true;
    }

    /* renamed from: A */
    public static int m3567A(View view) {
        Rect rect = ((C1596W) view.getLayoutParams()).f5694b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    /* renamed from: H */
    public static int m3568H(View view) {
        return ((C1596W) view.getLayoutParams()).f5693a.m3672b();
    }

    /* renamed from: I */
    public static C1594U m3569I(Context context, AttributeSet attributeSet, int i, int i3) {
        C1594U c1594u = new C1594U();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1514a.f5519a, i, i3);
        c1594u.f5674a = obtainStyledAttributes.getInt(0, 1);
        c1594u.f5675b = obtainStyledAttributes.getInt(10, 1);
        c1594u.f5676c = obtainStyledAttributes.getBoolean(9, false);
        c1594u.f5677d = obtainStyledAttributes.getBoolean(11, false);
        obtainStyledAttributes.recycle();
        return c1594u;
    }

    /* renamed from: M */
    public static boolean m3570M(int i, int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (i4 > 0 && i != i4) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    /* renamed from: N */
    public static void m3571N(View view, int i, int i3, int i4, int i5) {
        C1596W c1596w = (C1596W) view.getLayoutParams();
        Rect rect = c1596w.f5694b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) c1596w).leftMargin, i3 + rect.top + ((ViewGroup.MarginLayoutParams) c1596w).topMargin, (i4 - rect.right) - ((ViewGroup.MarginLayoutParams) c1596w).rightMargin, (i5 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c1596w).bottomMargin);
    }

    /* renamed from: g */
    public static int m3572g(int i, int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i3, i4) : size : Math.min(size, Math.max(i3, i4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0018, code lost:
    
        if (r6 == 1073741824) goto L14;
     */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m3573w(boolean z2, int i, int i3, int i4, int i5) {
        int max = Math.max(0, i - i4);
        if (z2) {
            if (i5 < 0) {
                if (i5 == -1) {
                    if (i3 != Integer.MIN_VALUE) {
                        if (i3 != 0) {
                        }
                    }
                    i5 = max;
                }
                i3 = 0;
                i5 = 0;
            }
            i3 = 1073741824;
        } else {
            if (i5 < 0) {
                if (i5 != -1) {
                    if (i5 == -2) {
                        if (i3 == Integer.MIN_VALUE || i3 == 1073741824) {
                            i5 = max;
                            i3 = Integer.MIN_VALUE;
                        } else {
                            i5 = max;
                            i3 = 0;
                        }
                    }
                    i3 = 0;
                    i5 = 0;
                }
                i5 = max;
            }
            i3 = 1073741824;
        }
        return View.MeasureSpec.makeMeasureSpec(i5, i3);
    }

    /* renamed from: z */
    public static int m3574z(View view) {
        Rect rect = ((C1596W) view.getLayoutParams()).f5694b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    /* renamed from: A0 */
    public final void m3575A0(C1580F c1580f) {
        C1580F c1580f2 = this.f5682e;
        if (c1580f2 != null && c1580f != c1580f2 && c1580f2.f5641e) {
            c1580f2.m3537i();
        }
        this.f5682e = c1580f;
        RecyclerView recyclerView = this.f5679b;
        RunnableC1621k0 runnableC1621k0 = recyclerView.f3748e0;
        runnableC1621k0.f5792h.removeCallbacks(runnableC1621k0);
        runnableC1621k0.f5788d.abortAnimation();
        if (c1580f.f5644h) {
            Log.w("RecyclerView", "An instance of " + c1580f.getClass().getSimpleName() + " was started more than once. Each instance of" + c1580f.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        c1580f.f5638b = recyclerView;
        c1580f.f5639c = this;
        int i = c1580f.f5637a;
        if (i == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        recyclerView.f3754h0.f5758a = i;
        c1580f.f5641e = true;
        c1580f.f5640d = true;
        c1580f.f5642f = recyclerView.f3767o.mo2328q(i);
        c1580f.f5638b.f3748e0.m3669b();
        c1580f.f5644h = true;
    }

    /* renamed from: B */
    public final int m3576B() {
        RecyclerView recyclerView = this.f5679b;
        AbstractC1587M adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.mo2621a();
        }
        return 0;
    }

    /* renamed from: B0 */
    public boolean mo2251B0() {
        return false;
    }

    /* renamed from: C */
    public final int m3577C() {
        RecyclerView recyclerView = this.f5679b;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        return recyclerView.getLayoutDirection();
    }

    /* renamed from: D */
    public final int m3578D() {
        RecyclerView recyclerView = this.f5679b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    /* renamed from: E */
    public final int m3579E() {
        RecyclerView recyclerView = this.f5679b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    /* renamed from: F */
    public final int m3580F() {
        RecyclerView recyclerView = this.f5679b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    /* renamed from: G */
    public final int m3581G() {
        RecyclerView recyclerView = this.f5679b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    /* renamed from: J */
    public int mo2253J(C1603b0 c1603b0, C1615h0 c1615h0) {
        return -1;
    }

    /* renamed from: K */
    public final void m3582K(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((C1596W) view.getLayoutParams()).f5694b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.f5679b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.f5679b.f3763m;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    /* renamed from: L */
    public abstract boolean mo2297L();

    /* renamed from: O */
    public void mo2405O(int i) {
        RecyclerView recyclerView = this.f5679b;
        if (recyclerView != null) {
            int m3660e = recyclerView.f3751g.m3660e();
            for (int i3 = 0; i3 < m3660e; i3++) {
                recyclerView.f3751g.m3659d(i3).offsetLeftAndRight(i);
            }
        }
    }

    /* renamed from: P */
    public void mo2407P(int i) {
        RecyclerView recyclerView = this.f5679b;
        if (recyclerView != null) {
            int m3660e = recyclerView.f3751g.m3660e();
            for (int i3 = 0; i3 < m3660e; i3++) {
                recyclerView.f3751g.m3659d(i3).offsetTopAndBottom(i);
            }
        }
    }

    /* renamed from: Q */
    public void mo2409Q() {
    }

    /* renamed from: R */
    public void mo2590R(RecyclerView recyclerView) {
    }

    /* renamed from: S */
    public abstract void mo2304S(RecyclerView recyclerView);

    /* renamed from: T */
    public abstract View mo2255T(View view, int i, C1603b0 c1603b0, C1615h0 c1615h0);

    /* renamed from: U */
    public void mo2307U(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f5679b;
        C1603b0 c1603b0 = recyclerView.f3745d;
        C1615h0 c1615h0 = recyclerView.f3754h0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z2 = true;
        if (!recyclerView.canScrollVertically(1) && !this.f5679b.canScrollVertically(-1) && !this.f5679b.canScrollHorizontally(-1) && !this.f5679b.canScrollHorizontally(1)) {
            z2 = false;
        }
        accessibilityEvent.setScrollable(z2);
        AbstractC1587M abstractC1587M = this.f5679b.f3765n;
        if (abstractC1587M != null) {
            accessibilityEvent.setItemCount(abstractC1587M.mo2621a());
        }
    }

    /* renamed from: V */
    public void mo2256V(C1603b0 c1603b0, C1615h0 c1615h0, C0619i c0619i) {
        boolean canScrollVertically = this.f5679b.canScrollVertically(-1);
        AccessibilityNodeInfo accessibilityNodeInfo = c0619i.f2147a;
        if (canScrollVertically || this.f5679b.canScrollHorizontally(-1)) {
            c0619i.m1426a(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (this.f5679b.canScrollVertically(1) || this.f5679b.canScrollHorizontally(1)) {
            c0619i.m1426a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(mo2253J(c1603b0, c1615h0), mo2288x(c1603b0, c1615h0), false, 0));
    }

    /* renamed from: W */
    public final void m3583W(View view, C0619i c0619i) {
        AbstractC1623l0 m2332L = RecyclerView.m2332L(view);
        if (m2332L == null || m2332L.m3679i() || this.f5678a.f5755c.contains(m2332L.f5799a)) {
            return;
        }
        RecyclerView recyclerView = this.f5679b;
        mo2259X(recyclerView.f3745d, recyclerView.f3754h0, view, c0619i);
    }

    /* renamed from: X */
    public void mo2259X(C1603b0 c1603b0, C1615h0 c1615h0, View view, C0619i c0619i) {
    }

    /* renamed from: Y */
    public void mo2260Y(int i, int i3) {
    }

    /* renamed from: Z */
    public void mo2261Z() {
    }

    /* renamed from: a0 */
    public void mo2262a0(int i, int i3) {
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e9  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3584b(View view, int i, boolean z2) {
        int m722b;
        AbstractC1623l0 m2332L = RecyclerView.m2332L(view);
        if (z2 || m2332L.m3679i()) {
            C2021k c2021k = (C2021k) this.f5679b.f3753h.f709c;
            C1643v0 c1643v0 = (C1643v0) c2021k.getOrDefault(m2332L, null);
            if (c1643v0 == null) {
                c1643v0 = C1643v0.m3708a();
                c2021k.put(m2332L, c1643v0);
            }
            c1643v0.f5907a |= 1;
        } else {
            this.f5679b.f3753h.m468M(m2332L);
        }
        C1596W c1596w = (C1596W) view.getLayoutParams();
        if (m2332L.m3687q() || m2332L.m3680j()) {
            if (m2332L.m3680j()) {
                m2332L.f5812n.m3632l(m2332L);
            } else {
                m2332L.f5808j &= -33;
            }
            this.f5678a.m3657b(view, i, view.getLayoutParams(), false);
        } else {
            if (view.getParent() == this.f5679b) {
                C1614h c1614h = this.f5678a;
                int indexOfChild = c1614h.f5753a.f5662a.indexOfChild(view);
                if (indexOfChild != -1) {
                    C0352a c0352a = c1614h.f5754b;
                    if (!c0352a.m724d(indexOfChild)) {
                        m722b = indexOfChild - c0352a.m722b(indexOfChild);
                        if (i == -1) {
                            i = this.f5678a.m3660e();
                        }
                        if (m722b != -1) {
                            StringBuilder sb = new StringBuilder("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                            sb.append(this.f5679b.indexOfChild(view));
                            throw new IllegalStateException(AbstractC0087a.m239l(this.f5679b, sb));
                        }
                        if (m722b != i) {
                            AbstractC1595V abstractC1595V = this.f5679b.f3767o;
                            View m3593u = abstractC1595V.m3593u(m722b);
                            if (m3593u == null) {
                                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + m722b + abstractC1595V.f5679b.toString());
                            }
                            abstractC1595V.m3593u(m722b);
                            abstractC1595V.f5678a.m3658c(m722b);
                            C1596W c1596w2 = (C1596W) m3593u.getLayoutParams();
                            AbstractC1623l0 m2332L2 = RecyclerView.m2332L(m3593u);
                            if (m2332L2.m3679i()) {
                                C2021k c2021k2 = (C2021k) abstractC1595V.f5679b.f3753h.f709c;
                                C1643v0 c1643v02 = (C1643v0) c2021k2.getOrDefault(m2332L2, null);
                                if (c1643v02 == null) {
                                    c1643v02 = C1643v0.m3708a();
                                    c2021k2.put(m2332L2, c1643v02);
                                }
                                c1643v02.f5907a = 1 | c1643v02.f5907a;
                            } else {
                                abstractC1595V.f5679b.f3753h.m468M(m2332L2);
                            }
                            abstractC1595V.f5678a.m3657b(m3593u, i, c1596w2, m2332L2.m3679i());
                        }
                    }
                }
                m722b = -1;
                if (i == -1) {
                }
                if (m722b != -1) {
                }
            } else {
                this.f5678a.m3656a(view, i, false);
                c1596w.f5695c = true;
                C1580F c1580f = this.f5682e;
                if (c1580f != null && c1580f.f5641e) {
                    c1580f.f5638b.getClass();
                    AbstractC1623l0 m2332L3 = RecyclerView.m2332L(view);
                    if ((m2332L3 != null ? m2332L3.m3672b() : -1) == c1580f.f5637a) {
                        c1580f.f5642f = view;
                        if (RecyclerView.f3708B0) {
                            Log.d("RecyclerView", "smooth scroll target view has been attached");
                        }
                    }
                }
            }
        }
        if (c1596w.f5696d) {
            if (RecyclerView.f3708B0) {
                Log.d("RecyclerView", "consuming pending invalidate on child " + c1596w.f5693a);
            }
            m2332L.f5799a.invalidate();
            c1596w.f5696d = false;
        }
    }

    /* renamed from: b0 */
    public void mo2263b0(int i, int i3) {
    }

    /* renamed from: c */
    public void mo2315c(String str) {
        RecyclerView recyclerView = this.f5679b;
        if (recyclerView != null) {
            recyclerView.m2378k(str);
        }
    }

    /* renamed from: c0 */
    public void mo2264c0(int i, int i3) {
    }

    /* renamed from: d */
    public abstract boolean mo2316d();

    /* renamed from: d0 */
    public abstract void mo2266d0(C1603b0 c1603b0, C1615h0 c1615h0);

    /* renamed from: e */
    public abstract boolean mo2318e();

    /* renamed from: e0 */
    public abstract void mo2267e0(C1615h0 c1615h0);

    /* renamed from: f */
    public boolean mo2268f(C1596W c1596w) {
        return c1596w != null;
    }

    /* renamed from: f0 */
    public void mo2320f0(Parcelable parcelable) {
    }

    /* renamed from: g0 */
    public Parcelable mo2322g0() {
        return null;
    }

    /* renamed from: h */
    public void mo2323h(int i, int i3, C1615h0 c1615h0, C1275m c1275m) {
    }

    /* renamed from: h0 */
    public void mo2425h0(int i) {
    }

    /* renamed from: i */
    public void mo2324i(int i, C1275m c1275m) {
    }

    /* renamed from: i0 */
    public final void m3585i0(C1603b0 c1603b0) {
        for (int m3595v = m3595v() - 1; m3595v >= 0; m3595v--) {
            if (!RecyclerView.m2332L(m3593u(m3595v)).m3686p()) {
                View m3593u = m3593u(m3595v);
                m3588l0(m3595v);
                c1603b0.m3628h(m3593u);
            }
        }
    }

    /* renamed from: j */
    public abstract int mo2325j(C1615h0 c1615h0);

    /* renamed from: j0 */
    public final void m3586j0(C1603b0 c1603b0) {
        ArrayList arrayList;
        int size = c1603b0.f5714a.size();
        int i = size - 1;
        while (true) {
            arrayList = c1603b0.f5714a;
            if (i < 0) {
                break;
            }
            View view = ((AbstractC1623l0) arrayList.get(i)).f5799a;
            AbstractC1623l0 m2332L = RecyclerView.m2332L(view);
            if (!m2332L.m3686p()) {
                m2332L.m3685o(false);
                if (m2332L.m3681k()) {
                    this.f5679b.removeDetachedView(view, false);
                }
                AbstractC1591Q abstractC1591Q = this.f5679b.f3729M;
                if (abstractC1591Q != null) {
                    abstractC1591Q.mo3560d(m2332L);
                }
                m2332L.m3685o(true);
                AbstractC1623l0 m2332L2 = RecyclerView.m2332L(view);
                m2332L2.f5812n = null;
                m2332L2.f5813o = false;
                m2332L2.f5808j &= -33;
                c1603b0.m3629i(m2332L2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = c1603b0.f5715b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.f5679b.invalidate();
        }
    }

    /* renamed from: k */
    public abstract int mo2273k(C1615h0 c1615h0);

    /* renamed from: k0 */
    public final void m3587k0(View view, C1603b0 c1603b0) {
        C1614h c1614h = this.f5678a;
        C1586L c1586l = c1614h.f5753a;
        int i = c1614h.f5756d;
        if (i == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            c1614h.f5756d = 1;
            c1614h.f5757e = view;
            int indexOfChild = c1586l.f5662a.indexOfChild(view);
            if (indexOfChild >= 0) {
                if (c1614h.f5754b.m727g(indexOfChild)) {
                    c1614h.m3665j(view);
                }
                c1586l.m3551h(indexOfChild);
            }
            c1614h.f5756d = 0;
            c1614h.f5757e = null;
            c1603b0.m3628h(view);
        } catch (Throwable th) {
            c1614h.f5756d = 0;
            c1614h.f5757e = null;
            throw th;
        }
    }

    /* renamed from: l */
    public abstract int mo2275l(C1615h0 c1615h0);

    /* renamed from: l0 */
    public final void m3588l0(int i) {
        if (m3593u(i) != null) {
            C1614h c1614h = this.f5678a;
            C1586L c1586l = c1614h.f5753a;
            int i3 = c1614h.f5756d;
            if (i3 == 1) {
                throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
            }
            if (i3 == 2) {
                throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
            }
            try {
                int m3661f = c1614h.m3661f(i);
                View childAt = c1586l.f5662a.getChildAt(m3661f);
                if (childAt != null) {
                    c1614h.f5756d = 1;
                    c1614h.f5757e = childAt;
                    if (c1614h.f5754b.m727g(m3661f)) {
                        c1614h.m3665j(childAt);
                    }
                    c1586l.m3551h(m3661f);
                }
            } finally {
                c1614h.f5756d = 0;
                c1614h.f5757e = null;
            }
        }
    }

    /* renamed from: m */
    public abstract int mo2326m(C1615h0 c1615h0);

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ab, code lost:
    
        if ((r5.bottom - r10) > r2) goto L28;
     */
    /* renamed from: m0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo2591m0(RecyclerView recyclerView, View view, Rect rect, boolean z2, boolean z3) {
        int m3579E = m3579E();
        int m3581G = m3581G();
        int m3580F = this.f5691n - m3580F();
        int m3578D = this.f5692o - m3578D();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int width = rect.width() + left;
        int height = rect.height() + top;
        int i = left - m3579E;
        int min = Math.min(0, i);
        int i3 = top - m3581G;
        int min2 = Math.min(0, i3);
        int i4 = width - m3580F;
        int max = Math.max(0, i4);
        int max2 = Math.max(0, height - m3578D);
        if (m3577C() != 1) {
            if (min == 0) {
                min = Math.min(i, max);
            }
            max = min;
        } else if (max == 0) {
            max = Math.max(min, i4);
        }
        if (min2 == 0) {
            min2 = Math.min(i3, max2);
        }
        int[] iArr = {max, min2};
        int i5 = iArr[0];
        int i6 = iArr[1];
        if (z3) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int m3579E2 = m3579E();
                int m3581G2 = m3581G();
                int m3580F2 = this.f5691n - m3580F();
                int m3578D2 = this.f5692o - m3578D();
                Rect rect2 = this.f5679b.f3759k;
                mo2592y(focusedChild, rect2);
                if (rect2.left - i5 < m3580F2) {
                    if (rect2.right - i5 > m3579E2) {
                        if (rect2.top - i6 < m3578D2) {
                        }
                    }
                }
            }
            return false;
        }
        if (i5 != 0 || i6 != 0) {
            if (z2) {
                recyclerView.scrollBy(i5, i6);
            } else {
                recyclerView.m2371g0(i5, i6, false);
            }
            return true;
        }
        return false;
    }

    /* renamed from: n */
    public abstract int mo2278n(C1615h0 c1615h0);

    /* renamed from: n0 */
    public final void m3589n0() {
        RecyclerView recyclerView = this.f5679b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    /* renamed from: o */
    public abstract int mo2280o(C1615h0 c1615h0);

    /* renamed from: o0 */
    public abstract int mo2281o0(int i, C1603b0 c1603b0, C1615h0 c1615h0);

    /* renamed from: p */
    public final void m3590p(C1603b0 c1603b0) {
        for (int m3595v = m3595v() - 1; m3595v >= 0; m3595v--) {
            View m3593u = m3593u(m3595v);
            AbstractC1623l0 m2332L = RecyclerView.m2332L(m3593u);
            if (m2332L.m3686p()) {
                if (RecyclerView.f3708B0) {
                    Log.d("RecyclerView", "ignoring view " + m2332L);
                }
            } else if (!m2332L.m3677g() || m2332L.m3679i() || this.f5679b.f3765n.f5664b) {
                m3593u(m3595v);
                this.f5678a.m3658c(m3595v);
                c1603b0.m3630j(m3593u);
                this.f5679b.f3753h.m468M(m2332L);
            } else {
                m3588l0(m3595v);
                c1603b0.m3629i(m2332L);
            }
        }
    }

    /* renamed from: p0 */
    public abstract void mo2327p0(int i);

    /* renamed from: q */
    public View mo2328q(int i) {
        int m3595v = m3595v();
        for (int i3 = 0; i3 < m3595v; i3++) {
            View m3593u = m3593u(i3);
            AbstractC1623l0 m2332L = RecyclerView.m2332L(m3593u);
            if (m2332L != null && m2332L.m3672b() == i && !m2332L.m3686p() && (this.f5679b.f3754h0.f5764g || !m2332L.m3679i())) {
                return m3593u;
            }
        }
        return null;
    }

    /* renamed from: q0 */
    public abstract int mo2283q0(int i, C1603b0 c1603b0, C1615h0 c1615h0);

    /* renamed from: r */
    public abstract C1596W mo2284r();

    /* renamed from: r0 */
    public final void m3591r0(RecyclerView recyclerView) {
        m3592s0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    /* renamed from: s */
    public C1596W mo2285s(Context context, AttributeSet attributeSet) {
        return new C1596W(context, attributeSet);
    }

    /* renamed from: s0 */
    public final void m3592s0(int i, int i3) {
        this.f5691n = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.f5689l = mode;
        if (mode == 0 && !RecyclerView.f3711E0) {
            this.f5691n = 0;
        }
        this.f5692o = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i3);
        this.f5690m = mode2;
        if (mode2 != 0 || RecyclerView.f3711E0) {
            return;
        }
        this.f5692o = 0;
    }

    /* renamed from: t */
    public C1596W mo2286t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1596W ? new C1596W((C1596W) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C1596W((ViewGroup.MarginLayoutParams) layoutParams) : new C1596W(layoutParams);
    }

    /* renamed from: t0 */
    public void mo2287t0(Rect rect, int i, int i3) {
        int m3580F = m3580F() + m3579E() + rect.width();
        int m3578D = m3578D() + m3581G() + rect.height();
        RecyclerView recyclerView = this.f5679b;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        this.f5679b.setMeasuredDimension(m3572g(i, m3580F, recyclerView.getMinimumWidth()), m3572g(i3, m3578D, this.f5679b.getMinimumHeight()));
    }

    /* renamed from: u */
    public final View m3593u(int i) {
        C1614h c1614h = this.f5678a;
        if (c1614h != null) {
            return c1614h.m3659d(i);
        }
        return null;
    }

    /* renamed from: u0 */
    public final void m3594u0(int i, int i3) {
        int m3595v = m3595v();
        if (m3595v == 0) {
            this.f5679b.m2382q(i, i3);
            return;
        }
        int i4 = Integer.MIN_VALUE;
        int i5 = Integer.MAX_VALUE;
        int i6 = Integer.MIN_VALUE;
        int i7 = Integer.MAX_VALUE;
        for (int i8 = 0; i8 < m3595v; i8++) {
            View m3593u = m3593u(i8);
            Rect rect = this.f5679b.f3759k;
            mo2592y(m3593u, rect);
            int i9 = rect.left;
            if (i9 < i7) {
                i7 = i9;
            }
            int i10 = rect.right;
            if (i10 > i4) {
                i4 = i10;
            }
            int i11 = rect.top;
            if (i11 < i5) {
                i5 = i11;
            }
            int i12 = rect.bottom;
            if (i12 > i6) {
                i6 = i12;
            }
        }
        this.f5679b.f3759k.set(i7, i5, i4, i6);
        mo2287t0(this.f5679b.f3759k, i, i3);
    }

    /* renamed from: v */
    public final int m3595v() {
        C1614h c1614h = this.f5678a;
        if (c1614h != null) {
            return c1614h.m3660e();
        }
        return 0;
    }

    /* renamed from: v0 */
    public final void m3596v0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f5679b = null;
            this.f5678a = null;
            this.f5691n = 0;
            this.f5692o = 0;
        } else {
            this.f5679b = recyclerView;
            this.f5678a = recyclerView.f3751g;
            this.f5691n = recyclerView.getWidth();
            this.f5692o = recyclerView.getHeight();
        }
        this.f5689l = 1073741824;
        this.f5690m = 1073741824;
    }

    /* renamed from: w0 */
    public final boolean m3597w0(View view, int i, int i3, C1596W c1596w) {
        return (!view.isLayoutRequested() && this.f5685h && m3570M(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) c1596w).width) && m3570M(view.getHeight(), i3, ((ViewGroup.MarginLayoutParams) c1596w).height)) ? false : true;
    }

    /* renamed from: x */
    public int mo2288x(C1603b0 c1603b0, C1615h0 c1615h0) {
        return -1;
    }

    /* renamed from: x0 */
    public boolean mo2329x0() {
        return false;
    }

    /* renamed from: y */
    public void mo2592y(View view, Rect rect) {
        boolean z2 = RecyclerView.f3707A0;
        C1596W c1596w = (C1596W) view.getLayoutParams();
        Rect rect2 = c1596w.f5694b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c1596w).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c1596w).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c1596w).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c1596w).bottomMargin);
    }

    /* renamed from: y0 */
    public final boolean m3598y0(View view, int i, int i3, C1596W c1596w) {
        return (this.f5685h && m3570M(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) c1596w).width) && m3570M(view.getMeasuredHeight(), i3, ((ViewGroup.MarginLayoutParams) c1596w).height)) ? false : true;
    }

    /* renamed from: z0 */
    public abstract void mo2330z0(RecyclerView recyclerView, int i);
}
