package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import com.google.crypto.tink.shaded.protobuf.C1275m;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p010C1.AbstractC0087a;
import p019E2.C0197c;
import p029H0.C0274b;
import p041L.AbstractC0427j;
import p055P.AbstractC0510E;
import p055P.AbstractC0512G;
import p055P.AbstractC0521P;
import p055P.AbstractC0522Q;
import p055P.C0553l;
import p055P.C0559o;
import p070S2.AbstractC0730a;
import p080W.C0835a;
import p086Y.InterpolatorC0918d;
import p088Y1.AbstractC0930j;
import p089Z.AbstractC0949g;
import p131k0.AbstractC1514a;
import p135l0.AbstractC1587M;
import p135l0.AbstractC1590P;
import p135l0.AbstractC1591Q;
import p135l0.AbstractC1592S;
import p135l0.AbstractC1595V;
import p135l0.AbstractC1597X;
import p135l0.AbstractC1598Y;
import p135l0.AbstractC1619j0;
import p135l0.AbstractC1623l0;
import p135l0.C1580F;
import p135l0.C1584J;
import p135l0.C1586L;
import p135l0.C1596W;
import p135l0.C1599Z;
import p135l0.C1600a;
import p135l0.C1601a0;
import p135l0.C1602b;
import p135l0.C1603b0;
import p135l0.C1607d0;
import p135l0.C1609e0;
import p135l0.C1614h;
import p135l0.C1615h0;
import p135l0.C1617i0;
import p135l0.C1627n0;
import p135l0.C1628o;
import p135l0.C1643v0;
import p135l0.C1644w;
import p135l0.InterfaceC1589O;
import p135l0.InterfaceC1605c0;
import p135l0.InterfaceC1613g0;
import p135l0.RunnableC1585K;
import p135l0.RunnableC1621k0;
import p135l0.RunnableC1646y;
import p161s.C2015e;
import p161s.C2021k;
import p168u.AbstractC2179e;

/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup {

    /* renamed from: A0 */
    public static boolean f3707A0;

    /* renamed from: B0 */
    public static boolean f3708B0;

    /* renamed from: C0 */
    public static final int[] f3709C0 = {R.attr.nestedScrollingEnabled};

    /* renamed from: D0 */
    public static final float f3710D0 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* renamed from: E0 */
    public static final boolean f3711E0 = true;

    /* renamed from: F0 */
    public static final boolean f3712F0 = true;

    /* renamed from: G0 */
    public static final boolean f3713G0 = true;

    /* renamed from: H0 */
    public static final Class[] f3714H0;

    /* renamed from: I0 */
    public static final InterpolatorC0918d f3715I0;

    /* renamed from: J0 */
    public static final C1617i0 f3716J0;

    /* renamed from: A */
    public int f3717A;

    /* renamed from: B */
    public boolean f3718B;

    /* renamed from: C */
    public final AccessibilityManager f3719C;

    /* renamed from: D */
    public boolean f3720D;

    /* renamed from: E */
    public boolean f3721E;

    /* renamed from: F */
    public int f3722F;

    /* renamed from: G */
    public int f3723G;

    /* renamed from: H */
    public AbstractC1590P f3724H;

    /* renamed from: I */
    public EdgeEffect f3725I;

    /* renamed from: J */
    public EdgeEffect f3726J;

    /* renamed from: K */
    public EdgeEffect f3727K;

    /* renamed from: L */
    public EdgeEffect f3728L;

    /* renamed from: M */
    public AbstractC1591Q f3729M;

    /* renamed from: N */
    public int f3730N;

    /* renamed from: O */
    public int f3731O;

    /* renamed from: P */
    public VelocityTracker f3732P;

    /* renamed from: Q */
    public int f3733Q;

    /* renamed from: R */
    public int f3734R;

    /* renamed from: S */
    public int f3735S;

    /* renamed from: T */
    public int f3736T;

    /* renamed from: U */
    public int f3737U;

    /* renamed from: V */
    public AbstractC1597X f3738V;

    /* renamed from: W */
    public final int f3739W;

    /* renamed from: a0 */
    public final int f3740a0;

    /* renamed from: b */
    public final float f3741b;

    /* renamed from: b0 */
    public final float f3742b0;

    /* renamed from: c */
    public final C1607d0 f3743c;

    /* renamed from: c0 */
    public final float f3744c0;

    /* renamed from: d */
    public final C1603b0 f3745d;

    /* renamed from: d0 */
    public boolean f3746d0;

    /* renamed from: e */
    public C1609e0 f3747e;

    /* renamed from: e0 */
    public final RunnableC1621k0 f3748e0;

    /* renamed from: f */
    public final C1602b f3749f;

    /* renamed from: f0 */
    public RunnableC1646y f3750f0;

    /* renamed from: g */
    public final C1614h f3751g;

    /* renamed from: g0 */
    public final C1275m f3752g0;

    /* renamed from: h */
    public final C0197c f3753h;

    /* renamed from: h0 */
    public final C1615h0 f3754h0;

    /* renamed from: i */
    public boolean f3755i;

    /* renamed from: i0 */
    public AbstractC1598Y f3756i0;

    /* renamed from: j */
    public final RunnableC1585K f3757j;

    /* renamed from: j0 */
    public ArrayList f3758j0;

    /* renamed from: k */
    public final Rect f3759k;

    /* renamed from: k0 */
    public boolean f3760k0;

    /* renamed from: l */
    public final Rect f3761l;

    /* renamed from: l0 */
    public boolean f3762l0;

    /* renamed from: m */
    public final RectF f3763m;

    /* renamed from: m0 */
    public final C1586L f3764m0;

    /* renamed from: n */
    public AbstractC1587M f3765n;

    /* renamed from: n0 */
    public boolean f3766n0;

    /* renamed from: o */
    public AbstractC1595V f3767o;

    /* renamed from: o0 */
    public C1627n0 f3768o0;

    /* renamed from: p */
    public final ArrayList f3769p;

    /* renamed from: p0 */
    public final int[] f3770p0;

    /* renamed from: q */
    public final ArrayList f3771q;

    /* renamed from: q0 */
    public C0553l f3772q0;

    /* renamed from: r */
    public final ArrayList f3773r;

    /* renamed from: r0 */
    public final int[] f3774r0;

    /* renamed from: s */
    public C1644w f3775s;

    /* renamed from: s0 */
    public final int[] f3776s0;

    /* renamed from: t */
    public boolean f3777t;

    /* renamed from: t0 */
    public final int[] f3778t0;

    /* renamed from: u */
    public boolean f3779u;

    /* renamed from: u0 */
    public final ArrayList f3780u0;

    /* renamed from: v */
    public boolean f3781v;

    /* renamed from: v0 */
    public final RunnableC1585K f3782v0;

    /* renamed from: w */
    public int f3783w;

    /* renamed from: w0 */
    public boolean f3784w0;

    /* renamed from: x */
    public boolean f3785x;

    /* renamed from: x0 */
    public int f3786x0;

    /* renamed from: y */
    public boolean f3787y;

    /* renamed from: y0 */
    public int f3788y0;

    /* renamed from: z */
    public boolean f3789z;

    /* renamed from: z0 */
    public final C1586L f3790z0;

    static {
        Class cls = Integer.TYPE;
        f3714H0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f3715I0 = new InterpolatorC0918d(1);
        f3716J0 = new C1617i0();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.jarvis.assistant.R.attr.recyclerViewStyle);
    }

    /* renamed from: G */
    public static RecyclerView m2331G(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView m2331G = m2331G(viewGroup.getChildAt(i));
            if (m2331G != null) {
                return m2331G;
            }
        }
        return null;
    }

    /* renamed from: L */
    public static AbstractC1623l0 m2332L(View view) {
        if (view == null) {
            return null;
        }
        return ((C1596W) view.getLayoutParams()).f5693a;
    }

    private C0553l getScrollingChildHelper() {
        if (this.f3772q0 == null) {
            this.f3772q0 = new C0553l(this);
        }
        return this.f3772q0;
    }

    /* renamed from: l */
    public static void m2339l(AbstractC1623l0 abstractC1623l0) {
        WeakReference weakReference = abstractC1623l0.f5800b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == abstractC1623l0.f5799a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            abstractC1623l0.f5800b = null;
        }
    }

    /* renamed from: o */
    public static int m2340o(int i, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i3) {
        if (i > 0 && edgeEffect != null && AbstractC0730a.m1597y(edgeEffect) != 0.0f) {
            int round = Math.round(AbstractC0730a.m1564K(edgeEffect, ((-i) * 4.0f) / i3, 0.5f) * ((-i3) / 4.0f));
            if (round != i) {
                edgeEffect.finish();
            }
            return i - round;
        }
        if (i >= 0 || edgeEffect2 == null || AbstractC0730a.m1597y(edgeEffect2) == 0.0f) {
            return i;
        }
        float f3 = i3;
        int round2 = Math.round(AbstractC0730a.m1564K(edgeEffect2, (i * 4.0f) / f3, 0.5f) * (f3 / 4.0f));
        if (round2 != i) {
            edgeEffect2.finish();
        }
        return i - round2;
    }

    public static void setDebugAssertionsEnabled(boolean z2) {
        f3707A0 = z2;
    }

    public static void setVerboseLoggingEnabled(boolean z2) {
        f3708B0 = z2;
    }

    /* renamed from: A */
    public final void m2341A() {
        if (this.f3726J != null) {
            return;
        }
        ((C1617i0) this.f3724H).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f3726J = edgeEffect;
        if (this.f3755i) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* renamed from: B */
    public final String m2342B() {
        return " " + super.toString() + ", adapter:" + this.f3765n + ", layout:" + this.f3767o + ", context:" + getContext();
    }

    /* renamed from: C */
    public final void m2343C(C1615h0 c1615h0) {
        if (getScrollState() != 2) {
            c1615h0.getClass();
            return;
        }
        OverScroller overScroller = this.f3748e0.f5788d;
        overScroller.getFinalX();
        overScroller.getCurrX();
        c1615h0.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
    
        return r3;
     */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View m2344D(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061 A[SYNTHETIC] */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m2345E(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.f3773r;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C1644w c1644w = (C1644w) arrayList.get(i);
            int i3 = c1644w.f5935v;
            if (i3 == 1) {
                boolean m3711d = c1644w.m3711d(motionEvent.getX(), motionEvent.getY());
                boolean m3710c = c1644w.m3710c(motionEvent.getX(), motionEvent.getY());
                if (motionEvent.getAction() == 0 && (m3711d || m3710c)) {
                    if (m3710c) {
                        c1644w.f5936w = 1;
                        c1644w.f5929p = (int) motionEvent.getX();
                    } else if (m3711d) {
                        c1644w.f5936w = 2;
                        c1644w.f5926m = (int) motionEvent.getY();
                    }
                    c1644w.m3712f(2);
                    if (action == 3) {
                        this.f3775s = c1644w;
                        return true;
                    }
                }
            } else {
                if (i3 != 2) {
                    continue;
                }
                if (action == 3) {
                }
            }
        }
        return false;
    }

    /* renamed from: F */
    public final void m2346F(int[] iArr) {
        int m3660e = this.f3751g.m3660e();
        if (m3660e == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i3 = Integer.MIN_VALUE;
        for (int i4 = 0; i4 < m3660e; i4++) {
            AbstractC1623l0 m2332L = m2332L(this.f3751g.m3659d(i4));
            if (!m2332L.m3686p()) {
                int m3672b = m2332L.m3672b();
                if (m3672b < i) {
                    i = m3672b;
                }
                if (m3672b > i3) {
                    i3 = m3672b;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i3;
    }

    /* renamed from: H */
    public final AbstractC1623l0 m2347H(int i) {
        AbstractC1623l0 abstractC1623l0 = null;
        if (this.f3720D) {
            return null;
        }
        int m3663h = this.f3751g.m3663h();
        for (int i3 = 0; i3 < m3663h; i3++) {
            AbstractC1623l0 m2332L = m2332L(this.f3751g.m3662g(i3));
            if (m2332L != null && !m2332L.m3679i() && m2348I(m2332L) == i) {
                if (!this.f3751g.f5755c.contains(m2332L.f5799a)) {
                    return m2332L;
                }
                abstractC1623l0 = m2332L;
            }
        }
        return abstractC1623l0;
    }

    /* renamed from: I */
    public final int m2348I(AbstractC1623l0 abstractC1623l0) {
        if (abstractC1623l0.m3674d(524) || !abstractC1623l0.m3676f()) {
            return -1;
        }
        C1602b c1602b = this.f3749f;
        int i = abstractC1623l0.f5801c;
        ArrayList arrayList = (ArrayList) c1602b.f5710c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C1600a c1600a = (C1600a) arrayList.get(i3);
            int i4 = c1600a.f5701a;
            if (i4 != 1) {
                if (i4 == 2) {
                    int i5 = c1600a.f5702b;
                    if (i5 <= i) {
                        int i6 = c1600a.f5704d;
                        if (i5 + i6 > i) {
                            return -1;
                        }
                        i -= i6;
                    } else {
                        continue;
                    }
                } else if (i4 == 8) {
                    int i7 = c1600a.f5702b;
                    if (i7 == i) {
                        i = c1600a.f5704d;
                    } else {
                        if (i7 < i) {
                            i--;
                        }
                        if (c1600a.f5704d <= i) {
                            i++;
                        }
                    }
                }
            } else if (c1600a.f5702b <= i) {
                i += c1600a.f5704d;
            }
        }
        return i;
    }

    /* renamed from: J */
    public final long m2349J(AbstractC1623l0 abstractC1623l0) {
        return this.f3765n.f5664b ? abstractC1623l0.f5803e : abstractC1623l0.f5801c;
    }

    /* renamed from: K */
    public final AbstractC1623l0 m2350K(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return m2332L(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    /* renamed from: M */
    public final Rect m2351M(View view) {
        C1596W c1596w = (C1596W) view.getLayoutParams();
        boolean z2 = c1596w.f5695c;
        Rect rect = c1596w.f5694b;
        if (!z2) {
            return rect;
        }
        if (this.f3754h0.f5764g && (c1596w.f5693a.m3682l() || c1596w.f5693a.m3677g())) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.f3771q;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Rect rect2 = this.f3759k;
            rect2.set(0, 0, 0, 0);
            ((AbstractC1592S) arrayList.get(i)).getClass();
            ((C1596W) view.getLayoutParams()).f5693a.getClass();
            rect2.set(0, 0, 0, 0);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        c1596w.f5695c = false;
        return rect;
    }

    /* renamed from: N */
    public final boolean m2352N() {
        return !this.f3781v || this.f3720D || this.f3749f.m3609j();
    }

    /* renamed from: O */
    public final boolean m2353O() {
        return this.f3722F > 0;
    }

    /* renamed from: P */
    public final void m2354P(int i) {
        if (this.f3767o == null) {
            return;
        }
        setScrollState(2);
        this.f3767o.mo2327p0(i);
        awakenScrollBars();
    }

    /* renamed from: Q */
    public final void m2355Q() {
        int m3663h = this.f3751g.m3663h();
        for (int i = 0; i < m3663h; i++) {
            ((C1596W) this.f3751g.m3662g(i).getLayoutParams()).f5695c = true;
        }
        ArrayList arrayList = this.f3745d.f5716c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C1596W c1596w = (C1596W) ((AbstractC1623l0) arrayList.get(i3)).f5799a.getLayoutParams();
            if (c1596w != null) {
                c1596w.f5695c = true;
            }
        }
    }

    /* renamed from: R */
    public final void m2356R(int i, int i3, boolean z2) {
        int i4 = i + i3;
        int m3663h = this.f3751g.m3663h();
        for (int i5 = 0; i5 < m3663h; i5++) {
            AbstractC1623l0 m2332L = m2332L(this.f3751g.m3662g(i5));
            if (m2332L != null && !m2332L.m3686p()) {
                int i6 = m2332L.f5801c;
                C1615h0 c1615h0 = this.f3754h0;
                if (i6 >= i4) {
                    if (f3708B0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i5 + " holder " + m2332L + " now at position " + (m2332L.f5801c - i3));
                    }
                    m2332L.m3683m(-i3, z2);
                    c1615h0.f5763f = true;
                } else if (i6 >= i) {
                    if (f3708B0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i5 + " holder " + m2332L + " now REMOVED");
                    }
                    m2332L.m3671a(8);
                    m2332L.m3683m(-i3, z2);
                    m2332L.f5801c = i - 1;
                    c1615h0.f5763f = true;
                }
            }
        }
        C1603b0 c1603b0 = this.f3745d;
        ArrayList arrayList = c1603b0.f5716c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractC1623l0 abstractC1623l0 = (AbstractC1623l0) arrayList.get(size);
            if (abstractC1623l0 != null) {
                int i7 = abstractC1623l0.f5801c;
                if (i7 >= i4) {
                    if (f3708B0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove cached " + size + " holder " + abstractC1623l0 + " now at position " + (abstractC1623l0.f5801c - i3));
                    }
                    abstractC1623l0.m3683m(-i3, z2);
                } else if (i7 >= i) {
                    abstractC1623l0.m3671a(8);
                    c1603b0.m3627g(size);
                }
            }
        }
        requestLayout();
    }

    /* renamed from: S */
    public final void m2357S() {
        this.f3722F++;
    }

    /* renamed from: T */
    public final void m2358T(boolean z2) {
        int i;
        AccessibilityManager accessibilityManager;
        int i3 = this.f3722F - 1;
        this.f3722F = i3;
        if (i3 < 1) {
            if (f3707A0 && i3 < 0) {
                throw new IllegalStateException(AbstractC0087a.m239l(this, new StringBuilder("layout or scroll counter cannot go below zero.Some calls are not matching")));
            }
            this.f3722F = 0;
            if (z2) {
                int i4 = this.f3717A;
                this.f3717A = 0;
                if (i4 != 0 && (accessibilityManager = this.f3719C) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(2048);
                    obtain.setContentChangeTypes(i4);
                    sendAccessibilityEventUnchecked(obtain);
                }
                ArrayList arrayList = this.f3780u0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    AbstractC1623l0 abstractC1623l0 = (AbstractC1623l0) arrayList.get(size);
                    if (abstractC1623l0.f5799a.getParent() == this && !abstractC1623l0.m3686p() && (i = abstractC1623l0.f5815q) != -1) {
                        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                        abstractC1623l0.f5799a.setImportantForAccessibility(i);
                        abstractC1623l0.f5815q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    /* renamed from: U */
    public final void m2359U(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3731O) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f3731O = motionEvent.getPointerId(i);
            int x3 = (int) (motionEvent.getX(i) + 0.5f);
            this.f3735S = x3;
            this.f3733Q = x3;
            int y3 = (int) (motionEvent.getY(i) + 0.5f);
            this.f3736T = y3;
            this.f3734R = y3;
        }
    }

    /* renamed from: V */
    public final void m2360V() {
        if (this.f3766n0 || !this.f3777t) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        postOnAnimation(this.f3782v0);
        this.f3766n0 = true;
    }

    /* renamed from: W */
    public final void m2361W() {
        boolean z2;
        boolean z3 = false;
        if (this.f3720D) {
            C1602b c1602b = this.f3749f;
            c1602b.m3616q((ArrayList) c1602b.f5710c);
            c1602b.m3616q((ArrayList) c1602b.f5711d);
            c1602b.f5708a = 0;
            if (this.f3721E) {
                this.f3767o.mo2261Z();
            }
        }
        if (this.f3729M == null || !this.f3767o.mo2251B0()) {
            this.f3749f.m3603d();
        } else {
            this.f3749f.m3615p();
        }
        boolean z4 = this.f3760k0 || this.f3762l0;
        boolean z5 = this.f3781v && this.f3729M != null && ((z2 = this.f3720D) || z4 || this.f3767o.f5683f) && (!z2 || this.f3765n.f5664b);
        C1615h0 c1615h0 = this.f3754h0;
        c1615h0.f5767j = z5;
        if (z5 && z4 && !this.f3720D && this.f3729M != null && this.f3767o.mo2251B0()) {
            z3 = true;
        }
        c1615h0.f5768k = z3;
    }

    /* renamed from: X */
    public final void m2362X(AbstractC1623l0 abstractC1623l0, C0559o c0559o) {
        abstractC1623l0.f5808j &= -8193;
        boolean z2 = this.f3754h0.f5765h;
        C0197c c0197c = this.f3753h;
        if (z2 && abstractC1623l0.m3682l() && !abstractC1623l0.m3679i() && !abstractC1623l0.m3686p()) {
            ((C2015e) c0197c.f710d).m4244e(m2349J(abstractC1623l0), abstractC1623l0);
        }
        C2021k c2021k = (C2021k) c0197c.f709c;
        C1643v0 c1643v0 = (C1643v0) c2021k.getOrDefault(abstractC1623l0, null);
        if (c1643v0 == null) {
            c1643v0 = C1643v0.m3708a();
            c2021k.put(abstractC1623l0, c1643v0);
        }
        c1643v0.f5908b = c0559o;
        c1643v0.f5907a |= 4;
    }

    /* renamed from: Y */
    public final int m2363Y(int i, float f3) {
        float height = f3 / getHeight();
        float width = i / getWidth();
        EdgeEffect edgeEffect = this.f3725I;
        float f4 = 0.0f;
        if (edgeEffect == null || AbstractC0730a.m1597y(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f3727K;
            if (edgeEffect2 != null && AbstractC0730a.m1597y(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.f3727K.onRelease();
                } else {
                    float m1564K = AbstractC0730a.m1564K(this.f3727K, width, height);
                    if (AbstractC0730a.m1597y(this.f3727K) == 0.0f) {
                        this.f3727K.onRelease();
                    }
                    f4 = m1564K;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.f3725I.onRelease();
            } else {
                float f5 = -AbstractC0730a.m1564K(this.f3725I, -width, 1.0f - height);
                if (AbstractC0730a.m1597y(this.f3725I) == 0.0f) {
                    this.f3725I.onRelease();
                }
                f4 = f5;
            }
            invalidate();
        }
        return Math.round(f4 * getWidth());
    }

    /* renamed from: Z */
    public final int m2364Z(int i, float f3) {
        float width = f3 / getWidth();
        float height = i / getHeight();
        EdgeEffect edgeEffect = this.f3726J;
        float f4 = 0.0f;
        if (edgeEffect == null || AbstractC0730a.m1597y(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f3728L;
            if (edgeEffect2 != null && AbstractC0730a.m1597y(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.f3728L.onRelease();
                } else {
                    float m1564K = AbstractC0730a.m1564K(this.f3728L, height, 1.0f - width);
                    if (AbstractC0730a.m1597y(this.f3728L) == 0.0f) {
                        this.f3728L.onRelease();
                    }
                    f4 = m1564K;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.f3726J.onRelease();
            } else {
                float f5 = -AbstractC0730a.m1564K(this.f3726J, -height, width);
                if (AbstractC0730a.m1597y(this.f3726J) == 0.0f) {
                    this.f3726J.onRelease();
                }
                f4 = f5;
            }
            invalidate();
        }
        return Math.round(f4 * getHeight());
    }

    /* renamed from: a0 */
    public final void m2365a0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f3759k;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C1596W) {
            C1596W c1596w = (C1596W) layoutParams;
            if (!c1596w.f5695c) {
                int i = rect.left;
                Rect rect2 = c1596w.f5694b;
                rect.left = i - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.f3767o.mo2591m0(this, view, this.f3759k, !this.f3781v, view2 == null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i3) {
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V != null) {
            abstractC1595V.getClass();
        }
        super.addFocusables(arrayList, i, i3);
    }

    /* renamed from: b0 */
    public final void m2366b0() {
        VelocityTracker velocityTracker = this.f3732P;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z2 = false;
        m2377j0(0);
        EdgeEffect edgeEffect = this.f3725I;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z2 = this.f3725I.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f3726J;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z2 |= this.f3726J.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f3727K;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z2 |= this.f3727K.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f3728L;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z2 |= this.f3728L.isFinished();
        }
        if (z2) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ec  */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m2367c0(int i, int i3, MotionEvent motionEvent, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z2;
        m2381p();
        AbstractC1587M abstractC1587M = this.f3765n;
        int[] iArr = this.f3778t0;
        if (abstractC1587M != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            m2368d0(i, i3, iArr);
            int i9 = iArr[0];
            int i10 = iArr[1];
            i5 = i9;
            i6 = i10;
            i7 = i - i9;
            i8 = i3 - i10;
        } else {
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
        }
        if (!this.f3771q.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        m2387v(i5, i6, i7, i8, this.f3774r0, i4, iArr);
        int i11 = iArr[0];
        int i12 = i7 - i11;
        int i13 = iArr[1];
        int i14 = i8 - i13;
        boolean z3 = (i11 == 0 && i13 == 0) ? false : true;
        int i15 = this.f3735S;
        int[] iArr2 = this.f3774r0;
        int i16 = iArr2[0];
        this.f3735S = i15 - i16;
        int i17 = this.f3736T;
        int i18 = iArr2[1];
        this.f3736T = i17 - i18;
        int[] iArr3 = this.f3776s0;
        iArr3[0] = iArr3[0] + i16;
        iArr3[1] = iArr3[1] + i18;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && (motionEvent.getSource() & 8194) != 8194) {
                float x3 = motionEvent.getX();
                float f3 = i12;
                float y3 = motionEvent.getY();
                float f4 = i14;
                if (f3 < 0.0f) {
                    m2390y();
                    AbstractC0730a.m1564K(this.f3725I, (-f3) / getWidth(), 1.0f - (y3 / getHeight()));
                } else if (f3 > 0.0f) {
                    m2391z();
                    AbstractC0730a.m1564K(this.f3727K, f3 / getWidth(), y3 / getHeight());
                } else {
                    z2 = false;
                    if (f4 >= 0.0f) {
                        m2341A();
                        AbstractC0730a.m1564K(this.f3726J, (-f4) / getHeight(), x3 / getWidth());
                    } else {
                        if (f4 > 0.0f) {
                            m2389x();
                            AbstractC0730a.m1564K(this.f3728L, f4 / getHeight(), 1.0f - (x3 / getWidth()));
                        }
                        if (!z2 || f3 != 0.0f || f4 != 0.0f) {
                            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                            postInvalidateOnAnimation();
                        }
                    }
                    z2 = true;
                    if (!z2) {
                    }
                    WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
                    postInvalidateOnAnimation();
                }
                z2 = true;
                if (f4 >= 0.0f) {
                }
                z2 = true;
                if (!z2) {
                }
                WeakHashMap weakHashMap22 = AbstractC0521P.f1916a;
                postInvalidateOnAnimation();
            }
            m2380n(i, i3);
        }
        if (i5 != 0 || i6 != 0) {
            m2388w(i5, i6);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z3 && i5 == 0 && i6 == 0) ? false : true;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C1596W) && this.f3767o.mo2268f((C1596W) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V != null && abstractC1595V.mo2316d()) {
            return this.f3767o.mo2325j(this.f3754h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V != null && abstractC1595V.mo2316d()) {
            return this.f3767o.mo2273k(this.f3754h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V != null && abstractC1595V.mo2316d()) {
            return this.f3767o.mo2275l(this.f3754h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V != null && abstractC1595V.mo2318e()) {
            return this.f3767o.mo2326m(this.f3754h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V != null && abstractC1595V.mo2318e()) {
            return this.f3767o.mo2278n(this.f3754h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V != null && abstractC1595V.mo2318e()) {
            return this.f3767o.mo2280o(this.f3754h0);
        }
        return 0;
    }

    /* renamed from: d0 */
    public final void m2368d0(int i, int i3, int[] iArr) {
        AbstractC1623l0 abstractC1623l0;
        C1614h c1614h = this.f3751g;
        m2373h0();
        m2357S();
        int i4 = AbstractC0427j.f1498a;
        Trace.beginSection("RV Scroll");
        C1615h0 c1615h0 = this.f3754h0;
        m2343C(c1615h0);
        C1603b0 c1603b0 = this.f3745d;
        int mo2281o0 = i != 0 ? this.f3767o.mo2281o0(i, c1603b0, c1615h0) : 0;
        int mo2283q0 = i3 != 0 ? this.f3767o.mo2283q0(i3, c1603b0, c1615h0) : 0;
        Trace.endSection();
        int m3660e = c1614h.m3660e();
        for (int i5 = 0; i5 < m3660e; i5++) {
            View m3659d = c1614h.m3659d(i5);
            AbstractC1623l0 m2350K = m2350K(m3659d);
            if (m2350K != null && (abstractC1623l0 = m2350K.f5807i) != null) {
                int left = m3659d.getLeft();
                int top = m3659d.getTop();
                View view = abstractC1623l0.f5799a;
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        m2358T(true);
        m2375i0(false);
        if (iArr != null) {
            iArr[0] = mo2281o0;
            iArr[1] = mo2283q0;
        }
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f3, float f4, boolean z2) {
        return getScrollingChildHelper().m1288a(f3, f4, z2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f3, float f4) {
        return getScrollingChildHelper().m1289b(f3, f4);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m1290c(i, i3, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i3, int i4, int i5, int[] iArr) {
        return getScrollingChildHelper().m1291d(i, i3, i4, i5, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z2;
        super.draw(canvas);
        ArrayList arrayList = this.f3771q;
        int size = arrayList.size();
        boolean z3 = false;
        for (int i = 0; i < size; i++) {
            ((AbstractC1592S) arrayList.get(i)).mo696b(canvas, this);
        }
        EdgeEffect edgeEffect = this.f3725I;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z2 = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.f3755i ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f3725I;
            z2 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.f3726J;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f3755i) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f3726J;
            z2 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.f3727K;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f3755i ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f3727K;
            z2 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.f3728L;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f3755i) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f3728L;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z3 = true;
            }
            z2 |= z3;
            canvas.restoreToCount(save4);
        }
        if ((z2 || this.f3729M == null || arrayList.size() <= 0 || !this.f3729M.mo3562f()) ? z2 : true) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    /* renamed from: e0 */
    public final void m2369e0(int i) {
        C1580F c1580f;
        if (this.f3787y) {
            return;
        }
        setScrollState(0);
        RunnableC1621k0 runnableC1621k0 = this.f3748e0;
        runnableC1621k0.f5792h.removeCallbacks(runnableC1621k0);
        runnableC1621k0.f5788d.abortAnimation();
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V != null && (c1580f = abstractC1595V.f5682e) != null) {
            c1580f.m3537i();
        }
        AbstractC1595V abstractC1595V2 = this.f3767o;
        if (abstractC1595V2 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC1595V2.mo2327p0(i);
            awakenScrollBars();
        }
    }

    /* renamed from: f0 */
    public final boolean m2370f0(EdgeEffect edgeEffect, int i, int i3) {
        if (i > 0) {
            return true;
        }
        float m1597y = AbstractC0730a.m1597y(edgeEffect) * i3;
        float abs = Math.abs(-i) * 0.35f;
        float f3 = this.f3741b * 0.015f;
        double log = Math.log(abs / f3);
        double d3 = f3710D0;
        return ((float) (Math.exp((d3 / (d3 - 1.0d)) * log) * ((double) f3))) < m1597y;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x017d, code lost:
    
        if (r5 < 0) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0185, code lost:
    
        if ((r5 * r6) <= 0) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x018d, code lost:
    
        if ((r5 * r6) >= 0) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0160, code lost:
    
        if (r7 > 0) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0177, code lost:
    
        if (r5 > 0) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x017a, code lost:
    
        if (r7 < 0) goto L137;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View focusSearch(View view, int i) {
        View view2;
        int i3;
        char c3;
        boolean z2;
        this.f3767o.getClass();
        boolean z3 = true;
        boolean z4 = (this.f3765n == null || this.f3767o == null || m2353O() || this.f3787y) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        C1615h0 c1615h0 = this.f3754h0;
        C1603b0 c1603b0 = this.f3745d;
        if (z4 && (i == 2 || i == 1)) {
            if (this.f3767o.mo2318e()) {
                if (focusFinder.findNextFocus(this, view, i == 2 ? 130 : 33) == null) {
                    z2 = true;
                    if (!z2 && this.f3767o.mo2316d()) {
                        z2 = focusFinder.findNextFocus(this, view, !((this.f3767o.m3577C() != 1) ^ (i != 2)) ? 66 : 17) != null;
                    }
                    if (z2) {
                        m2381p();
                        if (m2344D(view) == null) {
                            return null;
                        }
                        m2373h0();
                        this.f3767o.mo2255T(view, i, c1603b0, c1615h0);
                        m2375i0(false);
                    }
                    view2 = focusFinder.findNextFocus(this, view, i);
                }
            }
            z2 = false;
            if (!z2) {
                if (focusFinder.findNextFocus(this, view, !((this.f3767o.m3577C() != 1) ^ (i != 2)) ? 66 : 17) != null) {
                }
            }
            if (z2) {
            }
            view2 = focusFinder.findNextFocus(this, view, i);
        } else {
            View findNextFocus = focusFinder.findNextFocus(this, view, i);
            if (findNextFocus == null && z4) {
                m2381p();
                if (m2344D(view) == null) {
                    return null;
                }
                m2373h0();
                view2 = this.f3767o.mo2255T(view, i, c1603b0, c1615h0);
                m2375i0(false);
            } else {
                view2 = findNextFocus;
            }
        }
        if (view2 != null && !view2.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i);
            }
            m2365a0(view2, null);
            return view;
        }
        if (view2 != null && view2 != this && view2 != view) {
            if (m2344D(view2) == null) {
                z3 = false;
            } else if (view != null && m2344D(view) != null) {
                int width = view.getWidth();
                int height = view.getHeight();
                Rect rect = this.f3759k;
                rect.set(0, 0, width, height);
                int width2 = view2.getWidth();
                int height2 = view2.getHeight();
                Rect rect2 = this.f3761l;
                rect2.set(0, 0, width2, height2);
                offsetDescendantRectToMyCoords(view, rect);
                offsetDescendantRectToMyCoords(view2, rect2);
                int i4 = this.f3767o.m3577C() == 1 ? -1 : 1;
                int i5 = rect.left;
                int i6 = rect2.left;
                if ((i5 < i6 || rect.right <= i6) && rect.right < rect2.right) {
                    i3 = 1;
                } else {
                    int i7 = rect.right;
                    int i8 = rect2.right;
                    i3 = ((i7 > i8 || i5 >= i8) && i5 > i6) ? -1 : 0;
                }
                int i9 = rect.top;
                int i10 = rect2.top;
                if ((i9 < i10 || rect.bottom <= i10) && rect.bottom < rect2.bottom) {
                    c3 = 1;
                } else {
                    int i11 = rect.bottom;
                    int i12 = rect2.bottom;
                    c3 = ((i11 > i12 || i9 >= i12) && i9 > i10) ? (char) 65535 : (char) 0;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 17) {
                            if (i != 33) {
                                if (i != 66) {
                                    if (i != 130) {
                                        StringBuilder sb = new StringBuilder("Invalid direction: ");
                                        sb.append(i);
                                        throw new IllegalArgumentException(AbstractC0087a.m239l(this, sb));
                                    }
                                }
                            }
                        }
                    } else if (c3 <= 0) {
                        if (c3 == 0) {
                        }
                    }
                } else if (c3 >= 0) {
                    if (c3 == 0) {
                    }
                }
            }
            return !z3 ? view2 : super.focusSearch(view, i);
        }
        z3 = false;
        if (!z3) {
        }
    }

    /* renamed from: g0 */
    public final void m2371g0(int i, int i3, boolean z2) {
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f3787y) {
            return;
        }
        if (!abstractC1595V.mo2316d()) {
            i = 0;
        }
        if (!this.f3767o.mo2318e()) {
            i3 = 0;
        }
        if (i == 0 && i3 == 0) {
            return;
        }
        if (z2) {
            int i4 = i != 0 ? 1 : 0;
            if (i3 != 0) {
                i4 |= 2;
            }
            getScrollingChildHelper().m1294g(i4, 1);
        }
        this.f3748e0.m3670c(i, i3, Integer.MIN_VALUE, null);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V != null) {
            return abstractC1595V.mo2284r();
        }
        throw new IllegalStateException(AbstractC0087a.m239l(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V != null) {
            return abstractC1595V.mo2285s(getContext(), attributeSet);
        }
        throw new IllegalStateException(AbstractC0087a.m239l(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public AbstractC1587M getAdapter() {
        return this.f3765n;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V == null) {
            return super.getBaseline();
        }
        abstractC1595V.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i3) {
        return super.getChildDrawingOrder(i, i3);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f3755i;
    }

    public C1627n0 getCompatAccessibilityDelegate() {
        return this.f3768o0;
    }

    public AbstractC1590P getEdgeEffectFactory() {
        return this.f3724H;
    }

    public AbstractC1591Q getItemAnimator() {
        return this.f3729M;
    }

    public int getItemDecorationCount() {
        return this.f3771q.size();
    }

    public AbstractC1595V getLayoutManager() {
        return this.f3767o;
    }

    public int getMaxFlingVelocity() {
        return this.f3740a0;
    }

    public int getMinFlingVelocity() {
        return this.f3739W;
    }

    public long getNanoTime() {
        if (f3713G0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public AbstractC1597X getOnFlingListener() {
        return this.f3738V;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f3746d0;
    }

    public C1601a0 getRecycledViewPool() {
        return this.f3745d.m3623c();
    }

    public int getScrollState() {
        return this.f3730N;
    }

    /* renamed from: h */
    public final void m2372h(AbstractC1623l0 abstractC1623l0) {
        View view = abstractC1623l0.f5799a;
        boolean z2 = view.getParent() == this;
        this.f3745d.m3632l(m2350K(view));
        if (abstractC1623l0.m3681k()) {
            this.f3751g.m3657b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z2) {
            this.f3751g.m3656a(view, -1, true);
            return;
        }
        C1614h c1614h = this.f3751g;
        int indexOfChild = c1614h.f5753a.f5662a.indexOfChild(view);
        if (indexOfChild >= 0) {
            c1614h.f5754b.m729i(indexOfChild);
            c1614h.m3664i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* renamed from: h0 */
    public final void m2373h0() {
        int i = this.f3783w + 1;
        this.f3783w = i;
        if (i != 1 || this.f3787y) {
            return;
        }
        this.f3785x = false;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m1293f(0);
    }

    /* renamed from: i */
    public final void m2374i(AbstractC1592S abstractC1592S) {
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V != null) {
            abstractC1595V.mo2315c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.f3771q;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(abstractC1592S);
        m2355Q();
        requestLayout();
    }

    /* renamed from: i0 */
    public final void m2375i0(boolean z2) {
        if (this.f3783w < 1) {
            if (f3707A0) {
                throw new IllegalStateException(AbstractC0087a.m239l(this, new StringBuilder("stopInterceptRequestLayout was called more times than startInterceptRequestLayout.")));
            }
            this.f3783w = 1;
        }
        if (!z2 && !this.f3787y) {
            this.f3785x = false;
        }
        if (this.f3783w == 1) {
            if (z2 && this.f3785x && !this.f3787y && this.f3767o != null && this.f3765n != null) {
                m2383r();
            }
            if (!this.f3787y) {
                this.f3785x = false;
            }
        }
        this.f3783w--;
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f3777t;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f3787y;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f1987d;
    }

    /* renamed from: j */
    public final void m2376j(AbstractC1598Y abstractC1598Y) {
        if (this.f3758j0 == null) {
            this.f3758j0 = new ArrayList();
        }
        this.f3758j0.add(abstractC1598Y);
    }

    /* renamed from: j0 */
    public final void m2377j0(int i) {
        getScrollingChildHelper().m1295h(i);
    }

    /* renamed from: k */
    public final void m2378k(String str) {
        if (m2353O()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException(AbstractC0087a.m239l(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        }
        if (this.f3723G > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(AbstractC0087a.m239l(this, new StringBuilder(GeminiConstants.RELEASE_API_KEY))));
        }
    }

    /* renamed from: m */
    public final void m2379m() {
        int m3663h = this.f3751g.m3663h();
        for (int i = 0; i < m3663h; i++) {
            AbstractC1623l0 m2332L = m2332L(this.f3751g.m3662g(i));
            if (!m2332L.m3686p()) {
                m2332L.f5802d = -1;
                m2332L.f5805g = -1;
            }
        }
        C1603b0 c1603b0 = this.f3745d;
        ArrayList arrayList = c1603b0.f5716c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC1623l0 abstractC1623l0 = (AbstractC1623l0) arrayList.get(i3);
            abstractC1623l0.f5802d = -1;
            abstractC1623l0.f5805g = -1;
        }
        ArrayList arrayList2 = c1603b0.f5714a;
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            AbstractC1623l0 abstractC1623l02 = (AbstractC1623l0) arrayList2.get(i4);
            abstractC1623l02.f5802d = -1;
            abstractC1623l02.f5805g = -1;
        }
        ArrayList arrayList3 = c1603b0.f5715b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i5 = 0; i5 < size3; i5++) {
                AbstractC1623l0 abstractC1623l03 = (AbstractC1623l0) c1603b0.f5715b.get(i5);
                abstractC1623l03.f5802d = -1;
                abstractC1623l03.f5805g = -1;
            }
        }
    }

    /* renamed from: n */
    public final void m2380n(int i, int i3) {
        boolean z2;
        EdgeEffect edgeEffect = this.f3725I;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            z2 = false;
        } else {
            this.f3725I.onRelease();
            z2 = this.f3725I.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f3727K;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.f3727K.onRelease();
            z2 |= this.f3727K.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f3726J;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i3 > 0) {
            this.f3726J.onRelease();
            z2 |= this.f3726J.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f3728L;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i3 < 0) {
            this.f3728L.onRelease();
            z2 |= this.f3728L.isFinished();
        }
        if (z2) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0063, code lost:
    
        if (r1 >= 30.0f) goto L22;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onAttachedToWindow() {
        float f3;
        super.onAttachedToWindow();
        this.f3722F = 0;
        this.f3777t = true;
        this.f3781v = this.f3781v && !isLayoutRequested();
        this.f3745d.m3624d();
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V != null) {
            abstractC1595V.f5684g = true;
            abstractC1595V.mo2590R(this);
        }
        this.f3766n0 = false;
        if (f3713G0) {
            ThreadLocal threadLocal = RunnableC1646y.f5945f;
            RunnableC1646y runnableC1646y = (RunnableC1646y) threadLocal.get();
            this.f3750f0 = runnableC1646y;
            if (runnableC1646y == null) {
                RunnableC1646y runnableC1646y2 = new RunnableC1646y();
                runnableC1646y2.f5947b = new ArrayList();
                runnableC1646y2.f5950e = new ArrayList();
                this.f3750f0 = runnableC1646y2;
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                Display display = getDisplay();
                if (!isInEditMode() && display != null) {
                    f3 = display.getRefreshRate();
                }
                f3 = 60.0f;
                RunnableC1646y runnableC1646y3 = this.f3750f0;
                runnableC1646y3.f5949d = (long) (1.0E9f / f3);
                threadLocal.set(runnableC1646y3);
            }
            RunnableC1646y runnableC1646y4 = this.f3750f0;
            runnableC1646y4.getClass();
            boolean z2 = f3707A0;
            ArrayList arrayList = runnableC1646y4.f5947b;
            if (z2 && arrayList.contains(this)) {
                throw new IllegalStateException("RecyclerView already present in worker list!");
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C1603b0 c1603b0;
        RunnableC1646y runnableC1646y;
        C1580F c1580f;
        super.onDetachedFromWindow();
        AbstractC1591Q abstractC1591Q = this.f3729M;
        if (abstractC1591Q != null) {
            abstractC1591Q.mo3561e();
        }
        int i = 0;
        setScrollState(0);
        RunnableC1621k0 runnableC1621k0 = this.f3748e0;
        runnableC1621k0.f5792h.removeCallbacks(runnableC1621k0);
        runnableC1621k0.f5788d.abortAnimation();
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V != null && (c1580f = abstractC1595V.f5682e) != null) {
            c1580f.m3537i();
        }
        this.f3777t = false;
        AbstractC1595V abstractC1595V2 = this.f3767o;
        if (abstractC1595V2 != null) {
            abstractC1595V2.f5684g = false;
            abstractC1595V2.mo2304S(this);
        }
        this.f3780u0.clear();
        removeCallbacks(this.f3782v0);
        this.f3753h.getClass();
        while (C1643v0.f5906d.mo1089a() != null) {
        }
        int i3 = 0;
        while (true) {
            c1603b0 = this.f3745d;
            ArrayList arrayList = c1603b0.f5716c;
            if (i3 >= arrayList.size()) {
                break;
            }
            AbstractC0730a.m1578e(((AbstractC1623l0) arrayList.get(i3)).f5799a);
            i3++;
        }
        c1603b0.m3625e(c1603b0.f5721h.f3765n, false);
        while (i < getChildCount()) {
            int i4 = i + 1;
            View childAt = getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            C0835a c0835a = (C0835a) childAt.getTag(com.jarvis.assistant.R.id.pooling_container_listener_holder_tag);
            if (c0835a == null) {
                c0835a = new C0835a();
                childAt.setTag(com.jarvis.assistant.R.id.pooling_container_listener_holder_tag, c0835a);
            }
            ArrayList arrayList2 = c0835a.f2676a;
            int m1930f0 = AbstractC0930j.m1930f0(arrayList2);
            if (-1 < m1930f0) {
                arrayList2.get(m1930f0).getClass();
                throw new ClassCastException();
            }
            i = i4;
        }
        if (!f3713G0 || (runnableC1646y = this.f3750f0) == null) {
            return;
        }
        boolean remove = runnableC1646y.f5947b.remove(this);
        if (f3707A0 && !remove) {
            throw new IllegalStateException("RecyclerView removal failed!");
        }
        this.f3750f0 = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f3771q;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC1592S) arrayList.get(i)).mo2602a(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f3;
        float f4;
        AbstractC1595V abstractC1595V;
        if (this.f3767o != null && !this.f3787y && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f3 = this.f3767o.mo2318e() ? -motionEvent.getAxisValue(9) : 0.0f;
                if (this.f3767o.mo2316d()) {
                    f4 = motionEvent.getAxisValue(10);
                    if (f3 == 0.0f || f4 != 0.0f) {
                        int i = (int) (f4 * this.f3742b0);
                        int i3 = (int) (f3 * this.f3744c0);
                        abstractC1595V = this.f3767o;
                        if (abstractC1595V == null) {
                            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                        } else if (!this.f3787y) {
                            int[] iArr = this.f3778t0;
                            iArr[0] = 0;
                            iArr[1] = 0;
                            boolean mo2316d = abstractC1595V.mo2316d();
                            boolean mo2318e = this.f3767o.mo2318e();
                            int i4 = mo2318e ? (mo2316d ? 1 : 0) | 2 : mo2316d ? 1 : 0;
                            float y3 = motionEvent.getY();
                            float x3 = motionEvent.getX();
                            int m2363Y = i - m2363Y(i, y3);
                            int m2364Z = i3 - m2364Z(i3, x3);
                            getScrollingChildHelper().m1294g(i4, 1);
                            if (m2386u(mo2316d ? m2363Y : 0, mo2318e ? m2364Z : 0, this.f3778t0, this.f3774r0, 1)) {
                                m2363Y -= iArr[0];
                                m2364Z -= iArr[1];
                            }
                            m2367c0(mo2316d ? m2363Y : 0, mo2318e ? m2364Z : 0, motionEvent, 1);
                            RunnableC1646y runnableC1646y = this.f3750f0;
                            if (runnableC1646y != null && (m2363Y != 0 || m2364Z != 0)) {
                                runnableC1646y.m3715a(this, m2363Y, m2364Z);
                            }
                            m2377j0(1);
                        }
                    }
                }
                f4 = 0.0f;
                if (f3 == 0.0f) {
                }
                int i5 = (int) (f4 * this.f3742b0);
                int i32 = (int) (f3 * this.f3744c0);
                abstractC1595V = this.f3767o;
                if (abstractC1595V == null) {
                }
            } else {
                if ((motionEvent.getSource() & 4194304) != 0) {
                    float axisValue = motionEvent.getAxisValue(26);
                    if (this.f3767o.mo2318e()) {
                        f3 = -axisValue;
                        f4 = 0.0f;
                        if (f3 == 0.0f) {
                        }
                        int i52 = (int) (f4 * this.f3742b0);
                        int i322 = (int) (f3 * this.f3744c0);
                        abstractC1595V = this.f3767o;
                        if (abstractC1595V == null) {
                        }
                    } else if (this.f3767o.mo2316d()) {
                        f4 = axisValue;
                        f3 = 0.0f;
                        if (f3 == 0.0f) {
                        }
                        int i522 = (int) (f4 * this.f3742b0);
                        int i3222 = (int) (f3 * this.f3744c0);
                        abstractC1595V = this.f3767o;
                        if (abstractC1595V == null) {
                        }
                    }
                }
                f3 = 0.0f;
                f4 = 0.0f;
                if (f3 == 0.0f) {
                }
                int i5222 = (int) (f4 * this.f3742b0);
                int i32222 = (int) (f3 * this.f3744c0);
                abstractC1595V = this.f3767o;
                if (abstractC1595V == null) {
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        boolean z3;
        if (this.f3787y) {
            return false;
        }
        this.f3775s = null;
        if (m2345E(motionEvent)) {
            m2366b0();
            setScrollState(0);
            return true;
        }
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V == null) {
            return false;
        }
        boolean mo2316d = abstractC1595V.mo2316d();
        boolean mo2318e = this.f3767o.mo2318e();
        if (this.f3732P == null) {
            this.f3732P = VelocityTracker.obtain();
        }
        this.f3732P.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f3789z) {
                this.f3789z = false;
            }
            this.f3731O = motionEvent.getPointerId(0);
            int x3 = (int) (motionEvent.getX() + 0.5f);
            this.f3735S = x3;
            this.f3733Q = x3;
            int y3 = (int) (motionEvent.getY() + 0.5f);
            this.f3736T = y3;
            this.f3734R = y3;
            EdgeEffect edgeEffect = this.f3725I;
            if (edgeEffect == null || AbstractC0730a.m1597y(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
                z2 = false;
            } else {
                AbstractC0730a.m1564K(this.f3725I, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                z2 = true;
            }
            EdgeEffect edgeEffect2 = this.f3727K;
            boolean z4 = z2;
            if (edgeEffect2 != null) {
                z4 = z2;
                if (AbstractC0730a.m1597y(edgeEffect2) != 0.0f) {
                    z4 = z2;
                    if (!canScrollHorizontally(1)) {
                        AbstractC0730a.m1564K(this.f3727K, 0.0f, motionEvent.getY() / getHeight());
                        z4 = true;
                    }
                }
            }
            EdgeEffect edgeEffect3 = this.f3726J;
            boolean z5 = z4;
            if (edgeEffect3 != null) {
                z5 = z4;
                if (AbstractC0730a.m1597y(edgeEffect3) != 0.0f) {
                    z5 = z4;
                    if (!canScrollVertically(-1)) {
                        AbstractC0730a.m1564K(this.f3726J, 0.0f, motionEvent.getX() / getWidth());
                        z5 = true;
                    }
                }
            }
            EdgeEffect edgeEffect4 = this.f3728L;
            boolean z6 = z5;
            if (edgeEffect4 != null) {
                z6 = z5;
                if (AbstractC0730a.m1597y(edgeEffect4) != 0.0f) {
                    z6 = z5;
                    if (!canScrollVertically(1)) {
                        AbstractC0730a.m1564K(this.f3728L, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
                        z6 = true;
                    }
                }
            }
            if (z6 || this.f3730N == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                m2377j0(1);
            }
            int[] iArr = this.f3776s0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i = mo2316d;
            if (mo2318e) {
                i = (mo2316d ? 1 : 0) | 2;
            }
            getScrollingChildHelper().m1294g(i, 0);
        } else if (actionMasked == 1) {
            this.f3732P.clear();
            m2377j0(0);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f3731O);
            if (findPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f3731O + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x4 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y4 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            if (this.f3730N != 1) {
                int i3 = x4 - this.f3733Q;
                int i4 = y4 - this.f3734R;
                if (mo2316d == 0 || Math.abs(i3) <= this.f3737U) {
                    z3 = false;
                } else {
                    this.f3735S = x4;
                    z3 = true;
                }
                if (mo2318e && Math.abs(i4) > this.f3737U) {
                    this.f3736T = y4;
                    z3 = true;
                }
                if (z3) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            m2366b0();
            setScrollState(0);
        } else if (actionMasked == 5) {
            this.f3731O = motionEvent.getPointerId(actionIndex);
            int x5 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f3735S = x5;
            this.f3733Q = x5;
            int y5 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f3736T = y5;
            this.f3734R = y5;
        } else if (actionMasked == 6) {
            m2359U(motionEvent);
        }
        return this.f3730N == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        int i6 = AbstractC0427j.f1498a;
        Trace.beginSection("RV OnLayout");
        m2383r();
        Trace.endSection();
        this.f3781v = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i3) {
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V == null) {
            m2382q(i, i3);
            return;
        }
        boolean mo2297L = abstractC1595V.mo2297L();
        boolean z2 = false;
        C1615h0 c1615h0 = this.f3754h0;
        if (mo2297L) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i3);
            this.f3767o.f5679b.m2382q(i, i3);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z2 = true;
            }
            this.f3784w0 = z2;
            if (z2 || this.f3765n == null) {
                return;
            }
            if (c1615h0.f5761d == 1) {
                m2384s();
            }
            this.f3767o.m3592s0(i, i3);
            c1615h0.f5766i = true;
            m2385t();
            this.f3767o.m3594u0(i, i3);
            if (this.f3767o.mo2329x0()) {
                this.f3767o.m3592s0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                c1615h0.f5766i = true;
                m2385t();
                this.f3767o.m3594u0(i, i3);
            }
            this.f3786x0 = getMeasuredWidth();
            this.f3788y0 = getMeasuredHeight();
            return;
        }
        if (this.f3779u) {
            this.f3767o.f5679b.m2382q(i, i3);
            return;
        }
        if (this.f3718B) {
            m2373h0();
            m2357S();
            m2361W();
            m2358T(true);
            if (c1615h0.f5768k) {
                c1615h0.f5764g = true;
            } else {
                this.f3749f.m3603d();
                c1615h0.f5764g = false;
            }
            this.f3718B = false;
            m2375i0(false);
        } else if (c1615h0.f5768k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        AbstractC1587M abstractC1587M = this.f3765n;
        if (abstractC1587M != null) {
            c1615h0.f5762e = abstractC1587M.mo2621a();
        } else {
            c1615h0.f5762e = 0;
        }
        m2373h0();
        this.f3767o.f5679b.m2382q(i, i3);
        m2375i0(false);
        c1615h0.f5764g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (m2353O()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C1609e0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1609e0 c1609e0 = (C1609e0) parcelable;
        this.f3747e = c1609e0;
        super.onRestoreInstanceState(c1609e0.f2924b);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C1609e0 c1609e0 = new C1609e0(super.onSaveInstanceState());
        C1609e0 c1609e02 = this.f3747e;
        if (c1609e02 != null) {
            c1609e0.f5733d = c1609e02.f5733d;
        } else {
            AbstractC1595V abstractC1595V = this.f3767o;
            if (abstractC1595V != null) {
                c1609e0.f5733d = abstractC1595V.mo2322g0();
            } else {
                c1609e0.f5733d = null;
            }
        }
        return c1609e0;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i3, int i4, int i5) {
        super.onSizeChanged(i, i3, i4, i5);
        if (i == i4 && i3 == i5) {
            return;
        }
        this.f3728L = null;
        this.f3726J = null;
        this.f3727K = null;
        this.f3725I = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:224:0x04d3, code lost:
    
        if (r2 < r4) goto L240;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x039c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0213  */
    /* JADX WARN: Type inference failed for: r5v26, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v28 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        RecyclerView recyclerView;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        int i;
        int i3;
        RunnableC1621k0 runnableC1621k0;
        float f3;
        float f4;
        RunnableC1621k0 runnableC1621k02;
        MotionEvent motionEvent4;
        int minFlingVelocity;
        boolean z3;
        int m3568H;
        PointF mo2312a;
        RunnableC1621k0 runnableC1621k03;
        int i4;
        RecyclerView recyclerView2;
        boolean z4;
        if (this.f3787y || this.f3789z) {
            return false;
        }
        C1644w c1644w = this.f3775s;
        if (c1644w == null) {
            z2 = motionEvent.getAction() == 0 ? false : m2345E(motionEvent);
        } else {
            if (c1644w.f5935v != 0) {
                if (motionEvent.getAction() == 0) {
                    boolean m3711d = c1644w.m3711d(motionEvent.getX(), motionEvent.getY());
                    boolean m3710c = c1644w.m3710c(motionEvent.getX(), motionEvent.getY());
                    if (m3711d || m3710c) {
                        if (m3710c) {
                            c1644w.f5936w = 1;
                            c1644w.f5929p = (int) motionEvent.getX();
                        } else if (m3711d) {
                            c1644w.f5936w = 2;
                            c1644w.f5926m = (int) motionEvent.getY();
                        }
                        c1644w.m3712f(2);
                    }
                } else if (motionEvent.getAction() == 1 && c1644w.f5935v == 2) {
                    c1644w.f5926m = 0.0f;
                    c1644w.f5929p = 0.0f;
                    c1644w.m3712f(1);
                    c1644w.f5936w = 0;
                } else if (motionEvent.getAction() == 2 && c1644w.f5935v == 2) {
                    c1644w.m3713g();
                    int i5 = c1644w.f5936w;
                    int i6 = c1644w.f5915b;
                    if (i5 == 1) {
                        float x3 = motionEvent.getX();
                        int[] iArr = c1644w.f5938y;
                        iArr[0] = i6;
                        int i7 = c1644w.f5930q - i6;
                        iArr[1] = i7;
                        float max = Math.max(i6, Math.min(i7, x3));
                        if (Math.abs(c1644w.f5928o - max) >= 2.0f) {
                            int m3709e = C1644w.m3709e(c1644w.f5929p, max, iArr, c1644w.f5932s.computeHorizontalScrollRange(), c1644w.f5932s.computeHorizontalScrollOffset(), c1644w.f5930q);
                            if (m3709e != 0) {
                                c1644w.f5932s.scrollBy(m3709e, 0);
                            }
                            c1644w.f5929p = max;
                        }
                    }
                    if (c1644w.f5936w == 2) {
                        float y3 = motionEvent.getY();
                        int[] iArr2 = c1644w.f5937x;
                        iArr2[0] = i6;
                        int i8 = c1644w.f5931r - i6;
                        iArr2[1] = i8;
                        float max2 = Math.max(i6, Math.min(i8, y3));
                        if (Math.abs(c1644w.f5925l - max2) >= 2.0f) {
                            int m3709e2 = C1644w.m3709e(c1644w.f5926m, max2, iArr2, c1644w.f5932s.computeVerticalScrollRange(), c1644w.f5932s.computeVerticalScrollOffset(), c1644w.f5931r);
                            if (m3709e2 != 0) {
                                c1644w.f5932s.scrollBy(0, m3709e2);
                            }
                            c1644w.f5926m = max2;
                        }
                    }
                }
            }
            int action = motionEvent.getAction();
            if (action == 3 || action == 1) {
                this.f3775s = null;
            }
            z2 = true;
        }
        if (z2) {
            m2366b0();
            setScrollState(0);
            return true;
        }
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V == null) {
            return false;
        }
        boolean mo2316d = abstractC1595V.mo2316d();
        boolean mo2318e = this.f3767o.mo2318e();
        if (this.f3732P == null) {
            this.f3732P = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        int[] iArr3 = this.f3776s0;
        if (actionMasked == 0) {
            iArr3[1] = 0;
            iArr3[0] = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(iArr3[0], iArr3[1]);
        if (actionMasked == 0) {
            recyclerView = this;
            motionEvent2 = obtain;
            recyclerView.f3731O = motionEvent.getPointerId(0);
            int x4 = (int) (motionEvent.getX() + 0.5f);
            recyclerView.f3735S = x4;
            recyclerView.f3733Q = x4;
            int y4 = (int) (motionEvent.getY() + 0.5f);
            recyclerView.f3736T = y4;
            recyclerView.f3734R = y4;
            int i9 = mo2316d;
            if (mo2318e) {
                i9 = (mo2316d ? 1 : 0) | 2;
            }
            getScrollingChildHelper().m1294g(i9, 0);
        } else {
            if (actionMasked == 1) {
                this.f3732P.addMovement(obtain);
                VelocityTracker velocityTracker = this.f3732P;
                int i10 = this.f3740a0;
                velocityTracker.computeCurrentVelocity(1000, i10);
                float f5 = mo2316d != 0 ? -this.f3732P.getXVelocity(this.f3731O) : 0.0f;
                float f6 = mo2318e ? -this.f3732P.getYVelocity(this.f3731O) : 0.0f;
                if (f5 == 0.0f && f6 == 0.0f) {
                    recyclerView2 = this;
                    i4 = 0;
                    motionEvent4 = obtain;
                } else {
                    int i11 = (int) f5;
                    int i12 = (int) f6;
                    AbstractC1595V abstractC1595V2 = this.f3767o;
                    if (abstractC1595V2 == null) {
                        Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                    } else if (!this.f3787y) {
                        int mo2316d2 = abstractC1595V2.mo2316d();
                        boolean mo2318e2 = this.f3767o.mo2318e();
                        int i13 = this.f3739W;
                        if (mo2316d2 == 0 || Math.abs(i11) < i13) {
                            i11 = 0;
                        }
                        if (!mo2318e2 || Math.abs(i12) < i13) {
                            i12 = 0;
                        }
                        if (i11 != 0 || i12 != 0) {
                            if (i11 != 0) {
                                EdgeEffect edgeEffect = this.f3725I;
                                if (edgeEffect == null || AbstractC0730a.m1597y(edgeEffect) == 0.0f) {
                                    EdgeEffect edgeEffect2 = this.f3727K;
                                    if (edgeEffect2 != null && AbstractC0730a.m1597y(edgeEffect2) != 0.0f) {
                                        if (m2370f0(this.f3727K, i11, getWidth())) {
                                            this.f3727K.onAbsorb(i11);
                                            i11 = 0;
                                        }
                                        i = i11;
                                        i11 = 0;
                                    }
                                } else {
                                    int i14 = -i11;
                                    if (m2370f0(this.f3725I, i14, getWidth())) {
                                        this.f3725I.onAbsorb(i14);
                                        i11 = 0;
                                    }
                                    i = i11;
                                    i11 = 0;
                                }
                                if (i12 != 0) {
                                    EdgeEffect edgeEffect3 = this.f3726J;
                                    if (edgeEffect3 == null || AbstractC0730a.m1597y(edgeEffect3) == 0.0f) {
                                        EdgeEffect edgeEffect4 = this.f3728L;
                                        if (edgeEffect4 != null && AbstractC0730a.m1597y(edgeEffect4) != 0.0f) {
                                            if (m2370f0(this.f3728L, i12, getHeight())) {
                                                this.f3728L.onAbsorb(i12);
                                                i12 = 0;
                                            }
                                            i3 = 0;
                                        }
                                    } else {
                                        int i15 = -i12;
                                        if (m2370f0(this.f3726J, i15, getHeight())) {
                                            this.f3726J.onAbsorb(i15);
                                            i12 = 0;
                                        }
                                        i3 = 0;
                                    }
                                    runnableC1621k0 = this.f3748e0;
                                    if (i == 0 || i12 != 0) {
                                        int i16 = -i10;
                                        i = Math.max(i16, Math.min(i, i10));
                                        i12 = Math.max(i16, Math.min(i12, i10));
                                        runnableC1621k0.m3668a(i, i12);
                                    }
                                    if (i11 == 0 || i3 != 0) {
                                        f3 = i11;
                                        f4 = i3;
                                        if (!dispatchNestedPreFling(f3, f4)) {
                                            boolean z5 = mo2316d2 != 0 || mo2318e2;
                                            dispatchNestedFling(f3, f4, z5);
                                            AbstractC1597X abstractC1597X = this.f3738V;
                                            if (abstractC1597X != null) {
                                                C1584J c1584j = (C1584J) abstractC1597X;
                                                AbstractC1595V layoutManager = c1584j.f5656a.getLayoutManager();
                                                if (layoutManager != 0 && c1584j.f5656a.getAdapter() != null && ((Math.abs(i3) > (minFlingVelocity = c1584j.f5656a.getMinFlingVelocity()) || Math.abs(i11) > minFlingVelocity) && ((z3 = layoutManager instanceof InterfaceC1613g0)))) {
                                                    C0274b c0274b = !z3 ? null : new C0274b(c1584j, c1584j.f5656a.getContext(), 1);
                                                    if (c0274b != null) {
                                                        int m3576B = layoutManager.m3576B();
                                                        if (m3576B != 0) {
                                                            AbstractC0949g m3542e = layoutManager.mo2318e() ? c1584j.m3542e(layoutManager) : layoutManager.mo2316d() ? c1584j.m3541d(layoutManager) : null;
                                                            if (m3542e != null) {
                                                                int m3595v = layoutManager.m3595v();
                                                                motionEvent4 = obtain;
                                                                int i17 = Integer.MIN_VALUE;
                                                                int i18 = Integer.MAX_VALUE;
                                                                int i19 = 0;
                                                                View view = null;
                                                                View view2 = null;
                                                                while (i19 < m3595v) {
                                                                    int i20 = m3595v;
                                                                    View m3593u = layoutManager.m3593u(i19);
                                                                    if (m3593u == null) {
                                                                        runnableC1621k03 = runnableC1621k0;
                                                                    } else {
                                                                        runnableC1621k03 = runnableC1621k0;
                                                                        int m3538b = C1584J.m3538b(m3593u, m3542e);
                                                                        if (m3538b <= 0 && m3538b > i17) {
                                                                            view2 = m3593u;
                                                                            i17 = m3538b;
                                                                        }
                                                                        if (m3538b >= 0 && m3538b < i18) {
                                                                            view = m3593u;
                                                                            i18 = m3538b;
                                                                        }
                                                                    }
                                                                    i19++;
                                                                    m3595v = i20;
                                                                    runnableC1621k0 = runnableC1621k03;
                                                                }
                                                                runnableC1621k02 = runnableC1621k0;
                                                                boolean z6 = !layoutManager.mo2316d() ? i3 <= 0 : i11 <= 0;
                                                                if (z6 && view != null) {
                                                                    m3568H = AbstractC1595V.m3568H(view);
                                                                } else if (z6 || view2 == null) {
                                                                    if (z6) {
                                                                        view = view2;
                                                                    }
                                                                    if (view != null) {
                                                                        m3568H = ((z3 && (mo2312a = ((InterfaceC1613g0) layoutManager).mo2312a(layoutManager.m3576B() - 1)) != null && ((mo2312a.x > 0.0f ? 1 : (mo2312a.x == 0.0f ? 0 : -1)) < 0 || (mo2312a.y > 0.0f ? 1 : (mo2312a.y == 0.0f ? 0 : -1)) < 0)) == z6 ? -1 : 1) + AbstractC1595V.m3568H(view);
                                                                        if (m3568H >= 0) {
                                                                        }
                                                                    }
                                                                    m3568H = -1;
                                                                } else {
                                                                    m3568H = AbstractC1595V.m3568H(view2);
                                                                }
                                                                if (m3568H != -1) {
                                                                    c0274b.f5637a = m3568H;
                                                                    layoutManager.m3575A0(c0274b);
                                                                }
                                                                if (z5) {
                                                                    if (mo2318e2) {
                                                                        mo2316d2 = (mo2316d2 == true ? 1 : 0) | 2;
                                                                    }
                                                                    getScrollingChildHelper().m1294g(mo2316d2, 1);
                                                                    int i21 = -i10;
                                                                    runnableC1621k02.m3668a(Math.max(i21, Math.min(i11, i10)), Math.max(i21, Math.min(i3, i10)));
                                                                }
                                                                i4 = 0;
                                                                recyclerView2 = this;
                                                            }
                                                        }
                                                        runnableC1621k02 = runnableC1621k0;
                                                        motionEvent4 = obtain;
                                                        m3568H = -1;
                                                        if (m3568H != -1) {
                                                        }
                                                        if (z5) {
                                                        }
                                                        i4 = 0;
                                                        recyclerView2 = this;
                                                    }
                                                }
                                            }
                                            runnableC1621k02 = runnableC1621k0;
                                            motionEvent4 = obtain;
                                            if (z5) {
                                            }
                                            i4 = 0;
                                            recyclerView2 = this;
                                        }
                                    } else if (i != 0 || i12 != 0) {
                                        motionEvent4 = obtain;
                                    }
                                    m2366b0();
                                    motionEvent3 = motionEvent4;
                                    motionEvent3.recycle();
                                    return true;
                                }
                                i3 = i12;
                                i12 = 0;
                                runnableC1621k0 = this.f3748e0;
                                if (i == 0) {
                                }
                                int i162 = -i10;
                                i = Math.max(i162, Math.min(i, i10));
                                i12 = Math.max(i162, Math.min(i12, i10));
                                runnableC1621k0.m3668a(i, i12);
                                if (i11 == 0) {
                                }
                                f3 = i11;
                                f4 = i3;
                                if (!dispatchNestedPreFling(f3, f4)) {
                                }
                            }
                            i = 0;
                            if (i12 != 0) {
                            }
                            i3 = i12;
                            i12 = 0;
                            runnableC1621k0 = this.f3748e0;
                            if (i == 0) {
                            }
                            int i1622 = -i10;
                            i = Math.max(i1622, Math.min(i, i10));
                            i12 = Math.max(i1622, Math.min(i12, i10));
                            runnableC1621k0.m3668a(i, i12);
                            if (i11 == 0) {
                            }
                            f3 = i11;
                            f4 = i3;
                            if (!dispatchNestedPreFling(f3, f4)) {
                            }
                        }
                    }
                    motionEvent4 = obtain;
                    i4 = 0;
                    recyclerView2 = this;
                }
                recyclerView2.setScrollState(i4);
                m2366b0();
                motionEvent3 = motionEvent4;
                motionEvent3.recycle();
                return true;
            }
            if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f3731O);
                if (findPointerIndex < 0) {
                    Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f3731O + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x5 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                int y5 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                int i22 = this.f3735S - x5;
                int i23 = this.f3736T - y5;
                if (this.f3730N != 1) {
                    if (mo2316d != 0) {
                        i22 = i22 > 0 ? Math.max(0, i22 - this.f3737U) : Math.min(0, i22 + this.f3737U);
                        if (i22 != 0) {
                            z4 = true;
                            if (mo2318e) {
                                i23 = i23 > 0 ? Math.max(0, i23 - this.f3737U) : Math.min(0, i23 + this.f3737U);
                                if (i23 != 0) {
                                    z4 = true;
                                }
                            }
                            if (z4) {
                                setScrollState(1);
                            }
                        }
                    }
                    z4 = false;
                    if (mo2318e) {
                    }
                    if (z4) {
                    }
                }
                if (this.f3730N == 1) {
                    int[] iArr4 = this.f3778t0;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    int m2363Y = i22 - m2363Y(i22, motionEvent.getY());
                    int m2364Z = i23 - m2364Z(i23, motionEvent.getX());
                    boolean m2386u = m2386u(mo2316d != 0 ? m2363Y : 0, mo2318e ? m2364Z : 0, this.f3778t0, this.f3774r0, 0);
                    int[] iArr5 = this.f3774r0;
                    if (m2386u) {
                        m2363Y -= iArr4[0];
                        m2364Z -= iArr4[1];
                        iArr3[0] = iArr3[0] + iArr5[0];
                        iArr3[1] = iArr3[1] + iArr5[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int i24 = m2363Y;
                    int i25 = m2364Z;
                    this.f3735S = x5 - iArr5[0];
                    this.f3736T = y5 - iArr5[1];
                    if (m2367c0(mo2316d != 0 ? i24 : 0, mo2318e ? i25 : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    RunnableC1646y runnableC1646y = this.f3750f0;
                    if (runnableC1646y != null && (i24 != 0 || i25 != 0)) {
                        runnableC1646y.m3715a(this, i24, i25);
                    }
                }
            } else if (actionMasked == 3) {
                m2366b0();
                setScrollState(0);
            } else if (actionMasked == 5) {
                this.f3731O = motionEvent.getPointerId(actionIndex);
                int x6 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.f3735S = x6;
                this.f3733Q = x6;
                int y6 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.f3736T = y6;
                this.f3734R = y6;
            } else if (actionMasked == 6) {
                m2359U(motionEvent);
            }
            recyclerView = this;
            motionEvent2 = obtain;
        }
        motionEvent3 = motionEvent2;
        recyclerView.f3732P.addMovement(motionEvent3);
        motionEvent3.recycle();
        return true;
    }

    /* renamed from: p */
    public final void m2381p() {
        C1614h c1614h = this.f3751g;
        C1602b c1602b = this.f3749f;
        if (!this.f3781v || this.f3720D) {
            int i = AbstractC0427j.f1498a;
            Trace.beginSection("RV FullInvalidate");
            m2383r();
            Trace.endSection();
            return;
        }
        if (c1602b.m3609j()) {
            int i3 = c1602b.f5708a;
            if ((i3 & 4) == 0 || (i3 & 11) != 0) {
                if (c1602b.m3609j()) {
                    int i4 = AbstractC0427j.f1498a;
                    Trace.beginSection("RV FullInvalidate");
                    m2383r();
                    Trace.endSection();
                    return;
                }
                return;
            }
            int i5 = AbstractC0427j.f1498a;
            Trace.beginSection("RV PartialInvalidate");
            m2373h0();
            m2357S();
            c1602b.m3615p();
            if (!this.f3785x) {
                int m3660e = c1614h.m3660e();
                int i6 = 0;
                while (true) {
                    if (i6 < m3660e) {
                        AbstractC1623l0 m2332L = m2332L(c1614h.m3659d(i6));
                        if (m2332L != null && !m2332L.m3686p() && m2332L.m3682l()) {
                            m2383r();
                            break;
                        }
                        i6++;
                    } else {
                        c1602b.m3602c();
                        break;
                    }
                }
            }
            m2375i0(true);
            m2358T(true);
            Trace.endSection();
        }
    }

    /* renamed from: q */
    public final void m2382q(int i, int i3) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        setMeasuredDimension(AbstractC1595V.m3572g(i, paddingRight, getMinimumWidth()), AbstractC1595V.m3572g(i3, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:156:0x0332, code lost:
    
        if (r19.f3751g.f5755c.contains(getFocusedChild()) == false) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x038d, code lost:
    
        if (r6.hasFocusable() != false) goto L190;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [l0.l0] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2383r() {
        ?? r10;
        View view;
        View findViewById;
        boolean z2;
        C0559o c0559o;
        int i;
        RecyclerView recyclerView;
        boolean m3689g;
        if (this.f3765n == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f3767o == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        C1615h0 c1615h0 = this.f3754h0;
        c1615h0.f5766i = false;
        boolean z3 = this.f3784w0 && !(this.f3786x0 == getWidth() && this.f3788y0 == getHeight());
        this.f3786x0 = 0;
        this.f3788y0 = 0;
        this.f3784w0 = false;
        if (c1615h0.f5761d == 1) {
            m2384s();
            this.f3767o.m3591r0(this);
            m2385t();
        } else {
            C1602b c1602b = this.f3749f;
            if ((((ArrayList) c1602b.f5711d).isEmpty() || ((ArrayList) c1602b.f5710c).isEmpty()) && !z3 && this.f3767o.f5691n == getWidth() && this.f3767o.f5692o == getHeight()) {
                this.f3767o.m3591r0(this);
            } else {
                this.f3767o.m3591r0(this);
                m2385t();
            }
        }
        c1615h0.m3666a(4);
        m2373h0();
        m2357S();
        c1615h0.f5761d = 1;
        boolean z4 = c1615h0.f5767j;
        View view2 = null;
        Long l3 = null;
        C1603b0 c1603b0 = this.f3745d;
        C0197c c0197c = this.f3753h;
        if (z4) {
            int m3660e = this.f3751g.m3660e() - 1;
            while (m3660e >= 0) {
                AbstractC1623l0 m2332L = m2332L(this.f3751g.m3659d(m3660e));
                if (!m2332L.m3686p()) {
                    long m2349J = m2349J(m2332L);
                    this.f3729M.getClass();
                    C0559o c0559o2 = new C0559o();
                    c0559o2.m1307a(m2332L);
                    AbstractC1623l0 abstractC1623l0 = (AbstractC1623l0) ((C2015e) c0197c.f710d).m4242c(m2349J, l3);
                    if (abstractC1623l0 == null || abstractC1623l0.m3686p()) {
                        c0197c.m473c(m2332L, c0559o2);
                    } else {
                        C2021k c2021k = (C2021k) c0197c.f709c;
                        C1643v0 c1643v0 = (C1643v0) c2021k.getOrDefault(abstractC1623l0, l3);
                        boolean z5 = (c1643v0 == null || (c1643v0.f5907a & 1) == 0) ? false : true;
                        C1643v0 c1643v02 = (C1643v0) c2021k.getOrDefault(m2332L, l3);
                        boolean z6 = (c1643v02 == null || (c1643v02.f5907a & 1) == 0) ? false : true;
                        if (z5 && abstractC1623l0 == m2332L) {
                            c0197c.m473c(m2332L, c0559o2);
                        } else {
                            C0559o m465J = c0197c.m465J(abstractC1623l0, 4);
                            c0197c.m473c(m2332L, c0559o2);
                            C0559o m465J2 = c0197c.m465J(m2332L, 8);
                            if (m465J == null) {
                                int m3660e2 = this.f3751g.m3660e();
                                for (int i3 = 0; i3 < m3660e2; i3++) {
                                    AbstractC1623l0 m2332L2 = m2332L(this.f3751g.m3659d(i3));
                                    if (m2332L2 != m2332L && m2349J(m2332L2) == m2349J) {
                                        AbstractC1587M abstractC1587M = this.f3765n;
                                        if (abstractC1587M == null || !abstractC1587M.f5664b) {
                                            StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                            sb.append(m2332L2);
                                            sb.append(" \n View Holder 2:");
                                            sb.append(m2332L);
                                            throw new IllegalStateException(AbstractC0087a.m239l(this, sb));
                                        }
                                        StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                        sb2.append(m2332L2);
                                        sb2.append(" \n View Holder 2:");
                                        sb2.append(m2332L);
                                        throw new IllegalStateException(AbstractC0087a.m239l(this, sb2));
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + abstractC1623l0 + " cannot be found but it is necessary for " + m2332L + m2342B());
                            } else {
                                abstractC1623l0.m3685o(false);
                                if (z5) {
                                    m2372h(abstractC1623l0);
                                }
                                if (abstractC1623l0 != m2332L) {
                                    if (z6) {
                                        m2372h(m2332L);
                                    }
                                    abstractC1623l0.f5806h = m2332L;
                                    m2372h(abstractC1623l0);
                                    c1603b0.m3632l(abstractC1623l0);
                                    m2332L.m3685o(false);
                                    m2332L.f5807i = abstractC1623l0;
                                }
                                if (this.f3729M.mo3558a(abstractC1623l0, m2332L, m465J, m465J2)) {
                                    m2360V();
                                }
                            }
                        }
                    }
                }
                m3660e--;
                l3 = null;
            }
            C2021k c2021k2 = (C2021k) c0197c.f709c;
            for (int i4 = c2021k2.f6769d - 1; i4 >= 0; i4--) {
                AbstractC1623l0 abstractC1623l02 = (AbstractC1623l0) c2021k2.m4256h(i4);
                C1643v0 c1643v03 = (C1643v0) c2021k2.m4257i(i4);
                int i5 = c1643v03.f5907a;
                int i6 = i5 & 3;
                C1586L c1586l = this.f3790z0;
                if (i6 == 3) {
                    RecyclerView recyclerView2 = c1586l.f5662a;
                    recyclerView2.f3767o.m3587k0(abstractC1623l02.f5799a, recyclerView2.f3745d);
                } else if ((i5 & 1) != 0) {
                    C0559o c0559o3 = c1643v03.f5908b;
                    if (c0559o3 == null) {
                        RecyclerView recyclerView3 = c1586l.f5662a;
                        recyclerView3.f3767o.m3587k0(abstractC1623l02.f5799a, recyclerView3.f3745d);
                    } else {
                        c1586l.m3550g(abstractC1623l02, c0559o3, c1643v03.f5909c);
                    }
                } else if ((i5 & 14) == 14) {
                    c1586l.m3549f(abstractC1623l02, c1643v03.f5908b, c1643v03.f5909c);
                } else if ((i5 & 12) == 12) {
                    C0559o c0559o4 = c1643v03.f5908b;
                    C0559o c0559o5 = c1643v03.f5909c;
                    c1586l.getClass();
                    abstractC1623l02.m3685o(false);
                    RecyclerView recyclerView4 = c1586l.f5662a;
                    if (!recyclerView4.f3720D) {
                        C1628o c1628o = (C1628o) recyclerView4.f3729M;
                        c1628o.getClass();
                        int i7 = c0559o4.f1992a;
                        int i8 = c0559o5.f1992a;
                        if (i7 == i8 && c0559o4.f1993b == c0559o5.f1993b) {
                            c1628o.m3559c(abstractC1623l02);
                            recyclerView = recyclerView4;
                            m3689g = false;
                        } else {
                            recyclerView = recyclerView4;
                            m3689g = c1628o.m3689g(abstractC1623l02, i7, c0559o4.f1993b, i8, c0559o5.f1993b);
                        }
                        if (m3689g) {
                            recyclerView.m2360V();
                        }
                    } else if (recyclerView4.f3729M.mo3558a(abstractC1623l02, abstractC1623l02, c0559o4, c0559o5)) {
                        recyclerView4.m2360V();
                    }
                } else {
                    if ((i5 & 4) != 0) {
                        c0559o = null;
                        c1586l.m3550g(abstractC1623l02, c1643v03.f5908b, null);
                    } else {
                        c0559o = null;
                        if ((i5 & 8) != 0) {
                            c1586l.m3549f(abstractC1623l02, c1643v03.f5908b, c1643v03.f5909c);
                        }
                    }
                    i = 0;
                    c1643v03.f5907a = i;
                    c1643v03.f5908b = c0559o;
                    c1643v03.f5909c = c0559o;
                    C1643v0.f5906d.mo1091c(c1643v03);
                }
                i = 0;
                c0559o = null;
                c1643v03.f5907a = i;
                c1643v03.f5908b = c0559o;
                c1643v03.f5909c = c0559o;
                C1643v0.f5906d.mo1091c(c1643v03);
            }
            view2 = null;
        }
        this.f3767o.m3586j0(c1603b0);
        c1615h0.f5759b = c1615h0.f5762e;
        this.f3720D = false;
        this.f3721E = false;
        c1615h0.f5767j = false;
        c1615h0.f5768k = false;
        this.f3767o.f5683f = false;
        ArrayList arrayList = c1603b0.f5715b;
        if (arrayList != null) {
            arrayList.clear();
        }
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V.f5688k) {
            abstractC1595V.f5687j = 0;
            abstractC1595V.f5688k = false;
            c1603b0.m3633m();
        }
        this.f3767o.mo2267e0(c1615h0);
        m2358T(true);
        m2375i0(false);
        ((C2021k) c0197c.f709c).clear();
        ((C2015e) c0197c.f710d).m4240a();
        int[] iArr = this.f3770p0;
        int i9 = iArr[0];
        int i10 = iArr[1];
        m2346F(iArr);
        if ((iArr[0] == i9 && iArr[1] == i10) ? false : true) {
            m2388w(0, 0);
        }
        if (this.f3746d0 && this.f3765n != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (!isFocused()) {
            }
            long j = c1615h0.f5770m;
            if (j != -1 && (z2 = this.f3765n.f5664b) && z2) {
                int m3663h = this.f3751g.m3663h();
                r10 = view2;
                int i11 = 0;
                while (true) {
                    if (i11 >= m3663h) {
                        break;
                    }
                    AbstractC1623l0 m2332L3 = m2332L(this.f3751g.m3662g(i11));
                    if (m2332L3 != null && !m2332L3.m3679i() && m2332L3.f5803e == j) {
                        if (!this.f3751g.f5755c.contains(m2332L3.f5799a)) {
                            r10 = m2332L3;
                            break;
                        }
                        r10 = m2332L3;
                    }
                    i11++;
                    r10 = r10;
                }
            } else {
                r10 = view2;
            }
            if (r10 != null) {
                ArrayList arrayList2 = this.f3751g.f5755c;
                view = r10.f5799a;
                if (!arrayList2.contains(view)) {
                }
            }
            if (this.f3751g.m3660e() > 0) {
                int i12 = c1615h0.f5769l;
                if (i12 == -1) {
                    i12 = 0;
                }
                int m3667b = c1615h0.m3667b();
                for (int i13 = i12; i13 < m3667b; i13++) {
                    AbstractC1623l0 m2347H = m2347H(i13);
                    if (m2347H == null) {
                        break;
                    }
                    View view3 = m2347H.f5799a;
                    if (view3.hasFocusable()) {
                        view2 = view3;
                        break;
                    }
                }
                for (int min = Math.min(m3667b, i12) - 1; min >= 0; min--) {
                    AbstractC1623l0 m2347H2 = m2347H(min);
                    if (m2347H2 == null) {
                        break;
                    }
                    view = m2347H2.f5799a;
                    if (view.hasFocusable()) {
                        view2 = view;
                        break;
                    }
                }
            }
            if (view2 != null) {
                int i14 = c1615h0.f5771n;
                if (i14 != -1 && (findViewById = view2.findViewById(i14)) != null && findViewById.isFocusable()) {
                    view2 = findViewById;
                }
                view2.requestFocus();
            }
        }
        c1615h0.f5770m = -1L;
        c1615h0.f5769l = -1;
        c1615h0.f5771n = -1;
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z2) {
        AbstractC1623l0 m2332L = m2332L(view);
        if (m2332L != null) {
            if (m2332L.m3681k()) {
                m2332L.f5808j &= -257;
            } else if (!m2332L.m3686p()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(m2332L);
                throw new IllegalArgumentException(AbstractC0087a.m239l(this, sb));
            }
        } else if (f3707A0) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            throw new IllegalArgumentException(AbstractC0087a.m239l(this, sb2));
        }
        view.clearAnimation();
        m2332L(view);
        super.removeDetachedView(view, z2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        C1580F c1580f = this.f3767o.f5682e;
        if ((c1580f == null || !c1580f.f5641e) && !m2353O() && view2 != null) {
            m2365a0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        return this.f3767o.mo2591m0(this, view, rect, z2, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z2) {
        ArrayList arrayList = this.f3773r;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((C1644w) arrayList.get(i)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3783w != 0 || this.f3787y) {
            this.f3785x = true;
        } else {
            super.requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x009b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x007f A[SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2384s() {
        View m2344D;
        int m2348I;
        View view;
        C1643v0 c1643v0;
        C1615h0 c1615h0 = this.f3754h0;
        c1615h0.m3666a(1);
        m2343C(c1615h0);
        c1615h0.f5766i = false;
        m2373h0();
        C0197c c0197c = this.f3753h;
        ((C2021k) c0197c.f709c).clear();
        C2015e c2015e = (C2015e) c0197c.f710d;
        c2015e.m4240a();
        m2357S();
        m2361W();
        View focusedChild = (this.f3746d0 && hasFocus() && this.f3765n != null) ? getFocusedChild() : null;
        AbstractC1623l0 m2350K = (focusedChild == null || (m2344D = m2344D(focusedChild)) == null) ? null : m2350K(m2344D);
        if (m2350K == null) {
            c1615h0.f5770m = -1L;
            c1615h0.f5769l = -1;
            c1615h0.f5771n = -1;
        } else {
            c1615h0.f5770m = this.f3765n.f5664b ? m2350K.f5803e : -1L;
            if (!this.f3720D) {
                if (m2350K.m3679i()) {
                    m2348I = m2350K.f5802d;
                } else {
                    RecyclerView recyclerView = m2350K.f5816r;
                    if (recyclerView != null) {
                        m2348I = recyclerView.m2348I(m2350K);
                    }
                }
                c1615h0.f5769l = m2348I;
                view = m2350K.f5799a;
                int id = view.getId();
                while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                    view = ((ViewGroup) view).getFocusedChild();
                    if (view.getId() == -1) {
                        id = view.getId();
                    }
                }
                c1615h0.f5771n = id;
            }
            m2348I = -1;
            c1615h0.f5769l = m2348I;
            view = m2350K.f5799a;
            int id2 = view.getId();
            while (!view.isFocused()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() == -1) {
                }
            }
            c1615h0.f5771n = id2;
        }
        c1615h0.f5765h = c1615h0.f5767j && this.f3762l0;
        this.f3762l0 = false;
        this.f3760k0 = false;
        c1615h0.f5764g = c1615h0.f5768k;
        c1615h0.f5762e = this.f3765n.mo2621a();
        m2346F(this.f3770p0);
        boolean z2 = c1615h0.f5767j;
        C2021k c2021k = (C2021k) c0197c.f709c;
        if (z2) {
            int m3660e = this.f3751g.m3660e();
            for (int i = 0; i < m3660e; i++) {
                AbstractC1623l0 m2332L = m2332L(this.f3751g.m3659d(i));
                if (!m2332L.m3686p() && (!m2332L.m3677g() || this.f3765n.f5664b)) {
                    AbstractC1591Q abstractC1591Q = this.f3729M;
                    AbstractC1591Q.m3557b(m2332L);
                    m2332L.m3673c();
                    abstractC1591Q.getClass();
                    C0559o c0559o = new C0559o();
                    c0559o.m1307a(m2332L);
                    C1643v0 c1643v02 = (C1643v0) c2021k.getOrDefault(m2332L, null);
                    if (c1643v02 == null) {
                        c1643v02 = C1643v0.m3708a();
                        c2021k.put(m2332L, c1643v02);
                    }
                    c1643v02.f5908b = c0559o;
                    c1643v02.f5907a |= 4;
                    if (c1615h0.f5765h && m2332L.m3682l() && !m2332L.m3679i() && !m2332L.m3686p() && !m2332L.m3677g()) {
                        c2015e.m4244e(m2349J(m2332L), m2332L);
                    }
                }
            }
        }
        if (c1615h0.f5768k) {
            int m3663h = this.f3751g.m3663h();
            for (int i3 = 0; i3 < m3663h; i3++) {
                AbstractC1623l0 m2332L2 = m2332L(this.f3751g.m3662g(i3));
                if (f3707A0 && m2332L2.f5801c == -1 && !m2332L2.m3679i()) {
                    throw new IllegalStateException(AbstractC0087a.m239l(this, new StringBuilder("view holder cannot have position -1 unless it is removed")));
                }
                if (!m2332L2.m3686p() && m2332L2.f5802d == -1) {
                    m2332L2.f5802d = m2332L2.f5801c;
                }
            }
            boolean z3 = c1615h0.f5763f;
            c1615h0.f5763f = false;
            this.f3767o.mo2266d0(this.f3745d, c1615h0);
            c1615h0.f5763f = z3;
            for (int i4 = 0; i4 < this.f3751g.m3660e(); i4++) {
                AbstractC1623l0 m2332L3 = m2332L(this.f3751g.m3659d(i4));
                if (!m2332L3.m3686p() && ((c1643v0 = (C1643v0) c2021k.getOrDefault(m2332L3, null)) == null || (c1643v0.f5907a & 4) == 0)) {
                    AbstractC1591Q.m3557b(m2332L3);
                    boolean m3674d = m2332L3.m3674d(8192);
                    AbstractC1591Q abstractC1591Q2 = this.f3729M;
                    m2332L3.m3673c();
                    abstractC1591Q2.getClass();
                    C0559o c0559o2 = new C0559o();
                    c0559o2.m1307a(m2332L3);
                    if (m3674d) {
                        m2362X(m2332L3, c0559o2);
                    } else {
                        C1643v0 c1643v03 = (C1643v0) c2021k.getOrDefault(m2332L3, null);
                        if (c1643v03 == null) {
                            c1643v03 = C1643v0.m3708a();
                            c2021k.put(m2332L3, c1643v03);
                        }
                        c1643v03.f5907a |= 2;
                        c1643v03.f5908b = c0559o2;
                    }
                }
            }
            m2379m();
        } else {
            m2379m();
        }
        m2358T(true);
        m2375i0(false);
        c1615h0.f5761d = 2;
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i3) {
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f3787y) {
            return;
        }
        boolean mo2316d = abstractC1595V.mo2316d();
        boolean mo2318e = this.f3767o.mo2318e();
        if (mo2316d || mo2318e) {
            if (!mo2316d) {
                i = 0;
            }
            if (!mo2318e) {
                i3 = 0;
            }
            m2367c0(i, i3, null, 0);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i3) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!m2353O()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.f3717A |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(C1627n0 c1627n0) {
        this.f3768o0 = c1627n0;
        AbstractC0521P.m1224l(this, c1627n0);
    }

    public void setAdapter(AbstractC1587M abstractC1587M) {
        setLayoutFrozen(false);
        AbstractC1587M abstractC1587M2 = this.f3765n;
        C1607d0 c1607d0 = this.f3743c;
        if (abstractC1587M2 != null) {
            abstractC1587M2.f5663a.unregisterObserver(c1607d0);
            this.f3765n.getClass();
        }
        AbstractC1591Q abstractC1591Q = this.f3729M;
        if (abstractC1591Q != null) {
            abstractC1591Q.mo3561e();
        }
        AbstractC1595V abstractC1595V = this.f3767o;
        C1603b0 c1603b0 = this.f3745d;
        if (abstractC1595V != null) {
            abstractC1595V.m3585i0(c1603b0);
            this.f3767o.m3586j0(c1603b0);
        }
        c1603b0.f5714a.clear();
        c1603b0.m3626f();
        C1602b c1602b = this.f3749f;
        c1602b.m3616q((ArrayList) c1602b.f5710c);
        c1602b.m3616q((ArrayList) c1602b.f5711d);
        c1602b.f5708a = 0;
        AbstractC1587M abstractC1587M3 = this.f3765n;
        this.f3765n = abstractC1587M;
        if (abstractC1587M != null) {
            abstractC1587M.f5663a.registerObserver(c1607d0);
        }
        AbstractC1595V abstractC1595V2 = this.f3767o;
        if (abstractC1595V2 != null) {
            abstractC1595V2.mo2409Q();
        }
        AbstractC1587M abstractC1587M4 = this.f3765n;
        c1603b0.f5714a.clear();
        c1603b0.m3626f();
        c1603b0.m3625e(abstractC1587M3, true);
        C1601a0 m3623c = c1603b0.m3623c();
        if (abstractC1587M3 != null) {
            m3623c.f5706b--;
        }
        if (m3623c.f5706b == 0) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = m3623c.f5705a;
                if (i >= sparseArray.size()) {
                    break;
                }
                C1599Z c1599z = (C1599Z) sparseArray.valueAt(i);
                Iterator it = c1599z.f5697a.iterator();
                while (it.hasNext()) {
                    AbstractC0730a.m1578e(((AbstractC1623l0) it.next()).f5799a);
                }
                c1599z.f5697a.clear();
                i++;
            }
        }
        if (abstractC1587M4 != null) {
            m3623c.f5706b++;
        }
        c1603b0.m3624d();
        this.f3754h0.f5763f = true;
        this.f3721E |= false;
        this.f3720D = true;
        int m3663h = this.f3751g.m3663h();
        for (int i3 = 0; i3 < m3663h; i3++) {
            AbstractC1623l0 m2332L = m2332L(this.f3751g.m3662g(i3));
            if (m2332L != null && !m2332L.m3686p()) {
                m2332L.m3671a(6);
            }
        }
        m2355Q();
        C1603b0 c1603b02 = this.f3745d;
        ArrayList arrayList = c1603b02.f5716c;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            AbstractC1623l0 abstractC1623l0 = (AbstractC1623l0) arrayList.get(i4);
            if (abstractC1623l0 != null) {
                abstractC1623l0.m3671a(6);
                abstractC1623l0.m3671a(1024);
            }
        }
        AbstractC1587M abstractC1587M5 = c1603b02.f5721h.f3765n;
        if (abstractC1587M5 == null || !abstractC1587M5.f5664b) {
            c1603b02.m3626f();
        }
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC1589O interfaceC1589O) {
        if (interfaceC1589O == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z2) {
        if (z2 != this.f3755i) {
            this.f3728L = null;
            this.f3726J = null;
            this.f3727K = null;
            this.f3725I = null;
        }
        this.f3755i = z2;
        super.setClipToPadding(z2);
        if (this.f3781v) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(AbstractC1590P abstractC1590P) {
        abstractC1590P.getClass();
        this.f3724H = abstractC1590P;
        this.f3728L = null;
        this.f3726J = null;
        this.f3727K = null;
        this.f3725I = null;
    }

    public void setHasFixedSize(boolean z2) {
        this.f3779u = z2;
    }

    public void setItemAnimator(AbstractC1591Q abstractC1591Q) {
        AbstractC1591Q abstractC1591Q2 = this.f3729M;
        if (abstractC1591Q2 != null) {
            abstractC1591Q2.mo3561e();
            this.f3729M.f5666a = null;
        }
        this.f3729M = abstractC1591Q;
        if (abstractC1591Q != null) {
            abstractC1591Q.f5666a = this.f3764m0;
        }
    }

    public void setItemViewCacheSize(int i) {
        C1603b0 c1603b0 = this.f3745d;
        c1603b0.f5718e = i;
        c1603b0.m3633m();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z2) {
        suppressLayout(z2);
    }

    public void setLayoutManager(AbstractC1595V abstractC1595V) {
        RecyclerView recyclerView;
        C1580F c1580f;
        if (abstractC1595V == this.f3767o) {
            return;
        }
        setScrollState(0);
        RunnableC1621k0 runnableC1621k0 = this.f3748e0;
        runnableC1621k0.f5792h.removeCallbacks(runnableC1621k0);
        runnableC1621k0.f5788d.abortAnimation();
        AbstractC1595V abstractC1595V2 = this.f3767o;
        if (abstractC1595V2 != null && (c1580f = abstractC1595V2.f5682e) != null) {
            c1580f.m3537i();
        }
        AbstractC1595V abstractC1595V3 = this.f3767o;
        C1603b0 c1603b0 = this.f3745d;
        if (abstractC1595V3 != null) {
            AbstractC1591Q abstractC1591Q = this.f3729M;
            if (abstractC1591Q != null) {
                abstractC1591Q.mo3561e();
            }
            this.f3767o.m3585i0(c1603b0);
            this.f3767o.m3586j0(c1603b0);
            c1603b0.f5714a.clear();
            c1603b0.m3626f();
            if (this.f3777t) {
                AbstractC1595V abstractC1595V4 = this.f3767o;
                abstractC1595V4.f5684g = false;
                abstractC1595V4.mo2304S(this);
            }
            this.f3767o.m3596v0(null);
            this.f3767o = null;
        } else {
            c1603b0.f5714a.clear();
            c1603b0.m3626f();
        }
        C1614h c1614h = this.f3751g;
        c1614h.f5754b.m728h();
        ArrayList arrayList = c1614h.f5755c;
        int size = arrayList.size() - 1;
        while (true) {
            recyclerView = c1614h.f5753a.f5662a;
            if (size < 0) {
                break;
            }
            AbstractC1623l0 m2332L = m2332L((View) arrayList.get(size));
            if (m2332L != null) {
                int i = m2332L.f5814p;
                if (recyclerView.m2353O()) {
                    m2332L.f5815q = i;
                    recyclerView.f3780u0.add(m2332L);
                } else {
                    WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                    m2332L.f5799a.setImportantForAccessibility(i);
                }
                m2332L.f5814p = 0;
            }
            arrayList.remove(size);
            size--;
        }
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            m2332L(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.f3767o = abstractC1595V;
        if (abstractC1595V != null) {
            if (abstractC1595V.f5679b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(abstractC1595V);
                sb.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(AbstractC0087a.m239l(abstractC1595V.f5679b, sb));
            }
            abstractC1595V.m3596v0(this);
            if (this.f3777t) {
                AbstractC1595V abstractC1595V5 = this.f3767o;
                abstractC1595V5.f5684g = true;
                abstractC1595V5.mo2590R(this);
            }
        }
        c1603b0.m3633m();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z2) {
        C0553l scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f1987d) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            AbstractC0510E.m1167z(scrollingChildHelper.f1986c);
        }
        scrollingChildHelper.f1987d = z2;
    }

    public void setOnFlingListener(AbstractC1597X abstractC1597X) {
        this.f3738V = abstractC1597X;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC1598Y abstractC1598Y) {
        this.f3756i0 = abstractC1598Y;
    }

    public void setPreserveFocusAfterLayout(boolean z2) {
        this.f3746d0 = z2;
    }

    public void setRecycledViewPool(C1601a0 c1601a0) {
        C1603b0 c1603b0 = this.f3745d;
        RecyclerView recyclerView = c1603b0.f5721h;
        c1603b0.m3625e(recyclerView.f3765n, false);
        if (c1603b0.f5720g != null) {
            r2.f5706b--;
        }
        c1603b0.f5720g = c1601a0;
        if (c1601a0 != null && recyclerView.getAdapter() != null) {
            c1603b0.f5720g.f5706b++;
        }
        c1603b0.m3624d();
    }

    @Deprecated
    public void setRecyclerListener(InterfaceC1605c0 interfaceC1605c0) {
    }

    public void setScrollState(int i) {
        C1580F c1580f;
        if (i == this.f3730N) {
            return;
        }
        if (f3708B0) {
            StringBuilder m245r = AbstractC0087a.m245r(i, "setting scroll state to ", " from ");
            m245r.append(this.f3730N);
            Log.d("RecyclerView", m245r.toString(), new Exception());
        }
        this.f3730N = i;
        if (i != 2) {
            RunnableC1621k0 runnableC1621k0 = this.f3748e0;
            runnableC1621k0.f5792h.removeCallbacks(runnableC1621k0);
            runnableC1621k0.f5788d.abortAnimation();
            AbstractC1595V abstractC1595V = this.f3767o;
            if (abstractC1595V != null && (c1580f = abstractC1595V.f5682e) != null) {
                c1580f.m3537i();
            }
        }
        AbstractC1595V abstractC1595V2 = this.f3767o;
        if (abstractC1595V2 != null) {
            abstractC1595V2.mo2425h0(i);
        }
        AbstractC1598Y abstractC1598Y = this.f3756i0;
        if (abstractC1598Y != null) {
            abstractC1598Y.mo2603a(this, i);
        }
        ArrayList arrayList = this.f3758j0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((AbstractC1598Y) this.f3758j0.get(size)).mo2603a(this, i);
            }
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.f3737U = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.f3737U = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(AbstractC1619j0 abstractC1619j0) {
        this.f3745d.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return getScrollingChildHelper().m1294g(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().m1295h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z2) {
        C1580F c1580f;
        if (z2 != this.f3787y) {
            m2378k("Do not suppressLayout in layout or scroll");
            if (!z2) {
                this.f3787y = false;
                if (this.f3785x && this.f3767o != null && this.f3765n != null) {
                    requestLayout();
                }
                this.f3785x = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f3787y = true;
            this.f3789z = true;
            setScrollState(0);
            RunnableC1621k0 runnableC1621k0 = this.f3748e0;
            runnableC1621k0.f5792h.removeCallbacks(runnableC1621k0);
            runnableC1621k0.f5788d.abortAnimation();
            AbstractC1595V abstractC1595V = this.f3767o;
            if (abstractC1595V == null || (c1580f = abstractC1595V.f5682e) == null) {
                return;
            }
            c1580f.m3537i();
        }
    }

    /* renamed from: t */
    public final void m2385t() {
        m2373h0();
        m2357S();
        C1615h0 c1615h0 = this.f3754h0;
        c1615h0.m3666a(6);
        this.f3749f.m3603d();
        c1615h0.f5762e = this.f3765n.mo2621a();
        c1615h0.f5760c = 0;
        if (this.f3747e != null) {
            AbstractC1587M abstractC1587M = this.f3765n;
            int m4564a = AbstractC2179e.m4564a(abstractC1587M.f5665c);
            if (m4564a == 1 ? abstractC1587M.mo2621a() > 0 : m4564a != 2) {
                Parcelable parcelable = this.f3747e.f5733d;
                if (parcelable != null) {
                    this.f3767o.mo2320f0(parcelable);
                }
                this.f3747e = null;
            }
        }
        c1615h0.f5764g = false;
        this.f3767o.mo2266d0(this.f3745d, c1615h0);
        c1615h0.f5763f = false;
        c1615h0.f5767j = c1615h0.f5767j && this.f3729M != null;
        c1615h0.f5761d = 4;
        m2358T(true);
        m2375i0(false);
    }

    /* renamed from: u */
    public final boolean m2386u(int i, int i3, int[] iArr, int[] iArr2, int i4) {
        return getScrollingChildHelper().m1290c(i, i3, iArr, iArr2, i4);
    }

    /* renamed from: v */
    public final void m2387v(int i, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        getScrollingChildHelper().m1291d(i, i3, i4, i5, iArr, i6, iArr2);
    }

    /* renamed from: w */
    public final void m2388w(int i, int i3) {
        this.f3723G++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i3);
        AbstractC1598Y abstractC1598Y = this.f3756i0;
        if (abstractC1598Y != null) {
            abstractC1598Y.mo2604b(this, i, i3);
        }
        ArrayList arrayList = this.f3758j0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((AbstractC1598Y) this.f3758j0.get(size)).mo2604b(this, i, i3);
            }
        }
        this.f3723G--;
    }

    /* renamed from: x */
    public final void m2389x() {
        if (this.f3728L != null) {
            return;
        }
        ((C1617i0) this.f3724H).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f3728L = edgeEffect;
        if (this.f3755i) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* renamed from: y */
    public final void m2390y() {
        if (this.f3725I != null) {
            return;
        }
        ((C1617i0) this.f3724H).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f3725I = edgeEffect;
        if (this.f3755i) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* renamed from: z */
    public final void m2391z() {
        if (this.f3727K != null) {
            return;
        }
        ((C1617i0) this.f3724H).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f3727K = edgeEffect;
        if (this.f3755i) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int i3;
        char c3;
        Object[] objArr;
        Constructor constructor;
        int i4 = 1;
        this.f3743c = new C1607d0(this);
        this.f3745d = new C1603b0(this);
        this.f3753h = new C0197c(19);
        this.f3757j = new RunnableC1585K(this, 0);
        this.f3759k = new Rect();
        this.f3761l = new Rect();
        this.f3763m = new RectF();
        this.f3769p = new ArrayList();
        this.f3771q = new ArrayList();
        this.f3773r = new ArrayList();
        this.f3783w = 0;
        this.f3720D = false;
        this.f3721E = false;
        this.f3722F = 0;
        this.f3723G = 0;
        this.f3724H = f3716J0;
        C1628o c1628o = new C1628o();
        c1628o.f5666a = null;
        c1628o.f5667b = new ArrayList();
        c1628o.f5668c = 120L;
        c1628o.f5669d = 120L;
        c1628o.f5670e = 250L;
        c1628o.f5671f = 250L;
        c1628o.f5834g = true;
        c1628o.f5835h = new ArrayList();
        c1628o.f5836i = new ArrayList();
        c1628o.f5837j = new ArrayList();
        c1628o.f5838k = new ArrayList();
        c1628o.f5839l = new ArrayList();
        c1628o.f5840m = new ArrayList();
        c1628o.f5841n = new ArrayList();
        c1628o.f5842o = new ArrayList();
        c1628o.f5843p = new ArrayList();
        c1628o.f5844q = new ArrayList();
        c1628o.f5845r = new ArrayList();
        this.f3729M = c1628o;
        this.f3730N = 0;
        this.f3731O = -1;
        this.f3742b0 = Float.MIN_VALUE;
        this.f3744c0 = Float.MIN_VALUE;
        this.f3746d0 = true;
        this.f3748e0 = new RunnableC1621k0(this);
        this.f3752g0 = f3713G0 ? new C1275m() : null;
        C1615h0 c1615h0 = new C1615h0();
        c1615h0.f5758a = -1;
        c1615h0.f5759b = 0;
        c1615h0.f5760c = 0;
        c1615h0.f5761d = 1;
        c1615h0.f5762e = 0;
        c1615h0.f5763f = false;
        c1615h0.f5764g = false;
        c1615h0.f5765h = false;
        c1615h0.f5766i = false;
        c1615h0.f5767j = false;
        c1615h0.f5768k = false;
        this.f3754h0 = c1615h0;
        this.f3760k0 = false;
        this.f3762l0 = false;
        C1586L c1586l = new C1586L(this);
        this.f3764m0 = c1586l;
        this.f3766n0 = false;
        this.f3770p0 = new int[2];
        this.f3774r0 = new int[2];
        this.f3776s0 = new int[2];
        this.f3778t0 = new int[2];
        this.f3780u0 = new ArrayList();
        this.f3782v0 = new RunnableC1585K(this, i4);
        this.f3786x0 = 0;
        this.f3788y0 = 0;
        this.f3790z0 = new C1586L(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f3737U = viewConfiguration.getScaledTouchSlop();
        this.f3742b0 = AbstractC0522Q.m1226a(viewConfiguration);
        this.f3744c0 = AbstractC0522Q.m1227b(viewConfiguration);
        this.f3739W = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3740a0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f3741b = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.f3729M.f5666a = c1586l;
        this.f3749f = new C1602b(new C1586L(this));
        this.f3751g = new C1614h(new C1586L(this));
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        if (AbstractC0512G.m1174c(this) == 0) {
            AbstractC0512G.m1184m(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f3719C = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new C1627n0(this));
        int[] iArr = AbstractC1514a.f5519a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        AbstractC0521P.m1223k(this, context, iArr, attributeSet, obtainStyledAttributes, i);
        String string = obtainStyledAttributes.getString(8);
        if (obtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f3755i = obtainStyledAttributes.getBoolean(1, true);
        if (obtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) obtainStyledAttributes.getDrawable(6);
            Drawable drawable = obtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) obtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = obtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException(AbstractC0087a.m239l(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
            }
            Resources resources = getContext().getResources();
            i3 = 4;
            c3 = 2;
            new C1644w(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.jarvis.assistant.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.jarvis.assistant.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.jarvis.assistant.R.dimen.fastscroll_margin));
        } else {
            i3 = 4;
            c3 = 2;
        }
        obtainStyledAttributes.recycle();
        if (string != null) {
            String trim = string.trim();
            if (!trim.isEmpty()) {
                if (trim.charAt(0) == '.') {
                    trim = context.getPackageName() + trim;
                } else if (!trim.contains(".")) {
                    trim = RecyclerView.class.getPackage().getName() + '.' + trim;
                }
                try {
                    Class<? extends U> asSubclass = Class.forName(trim, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(AbstractC1595V.class);
                    try {
                        constructor = asSubclass.getConstructor(f3714H0);
                        objArr = new Object[i3];
                        objArr[0] = context;
                        objArr[1] = attributeSet;
                        objArr[c3] = Integer.valueOf(i);
                        objArr[3] = 0;
                    } catch (NoSuchMethodException e) {
                        try {
                            objArr = null;
                            constructor = asSubclass.getConstructor(null);
                        } catch (NoSuchMethodException e3) {
                            e3.initCause(e);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + trim, e3);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((AbstractC1595V) constructor.newInstance(objArr));
                } catch (ClassCastException e4) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + trim, e4);
                } catch (ClassNotFoundException e5) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + trim, e5);
                } catch (IllegalAccessException e6) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + trim, e6);
                } catch (InstantiationException e7) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + trim, e7);
                } catch (InvocationTargetException e8) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + trim, e8);
                }
            }
        }
        int[] iArr2 = f3709C0;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        AbstractC0521P.m1223k(this, context, iArr2, attributeSet, obtainStyledAttributes2, i);
        boolean z2 = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z2);
        setTag(com.jarvis.assistant.R.id.is_pooling_container_tag, Boolean.TRUE);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC1595V abstractC1595V = this.f3767o;
        if (abstractC1595V != null) {
            return abstractC1595V.mo2286t(layoutParams);
        }
        throw new IllegalStateException(AbstractC0087a.m239l(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }
}
