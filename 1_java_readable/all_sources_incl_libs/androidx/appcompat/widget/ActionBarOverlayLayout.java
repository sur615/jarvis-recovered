package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.jarvis.assistant.R;
import com.sun.jna.Function;
import java.util.WeakHashMap;
import p009C0.C0079a;
import p024G.C0228c;
import p040K2.AbstractC0415l;
import p055P.AbstractC0508C;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p055P.AbstractC0558n0;
import p055P.C0552k0;
import p055P.C0554l0;
import p055P.C0556m0;
import p055P.C0559o;
import p055P.C0570t0;
import p055P.C0574v0;
import p055P.InterfaceC0555m;
import p055P.InterfaceC0557n;
import p120h.C1421N;
import p134l.C1571j;
import p138m.InterfaceC1679x;
import p138m.MenuC1668m;
import p141n.C1807X0;
import p141n.C1820c1;
import p141n.C1824e;
import p141n.C1827f;
import p141n.C1840k;
import p141n.InterfaceC1821d;
import p141n.InterfaceC1834h0;
import p141n.InterfaceC1837i0;
import p141n.RunnableC1818c;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC1834h0, InterfaceC0555m, InterfaceC0557n {

    /* renamed from: D */
    public static final int[] f3324D = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* renamed from: E */
    public static final C0574v0 f3325E;

    /* renamed from: F */
    public static final Rect f3326F;

    /* renamed from: A */
    public final RunnableC1818c f3327A;

    /* renamed from: B */
    public final C0559o f3328B;

    /* renamed from: C */
    public final C1827f f3329C;

    /* renamed from: b */
    public int f3330b;

    /* renamed from: c */
    public int f3331c;

    /* renamed from: d */
    public ContentFrameLayout f3332d;

    /* renamed from: e */
    public ActionBarContainer f3333e;

    /* renamed from: f */
    public InterfaceC1837i0 f3334f;

    /* renamed from: g */
    public Drawable f3335g;

    /* renamed from: h */
    public boolean f3336h;

    /* renamed from: i */
    public boolean f3337i;

    /* renamed from: j */
    public boolean f3338j;

    /* renamed from: k */
    public boolean f3339k;

    /* renamed from: l */
    public int f3340l;

    /* renamed from: m */
    public int f3341m;

    /* renamed from: n */
    public final Rect f3342n;

    /* renamed from: o */
    public final Rect f3343o;

    /* renamed from: p */
    public final Rect f3344p;

    /* renamed from: q */
    public final Rect f3345q;

    /* renamed from: r */
    public C0574v0 f3346r;

    /* renamed from: s */
    public C0574v0 f3347s;

    /* renamed from: t */
    public C0574v0 f3348t;

    /* renamed from: u */
    public C0574v0 f3349u;

    /* renamed from: v */
    public InterfaceC1821d f3350v;

    /* renamed from: w */
    public OverScroller f3351w;

    /* renamed from: x */
    public ViewPropertyAnimator f3352x;

    /* renamed from: y */
    public final C0079a f3353y;

    /* renamed from: z */
    public final RunnableC1818c f3354z;

    static {
        int i = Build.VERSION.SDK_INT;
        AbstractC0558n0 c0556m0 = i >= 30 ? new C0556m0() : i >= 29 ? new C0554l0() : new C0552k0();
        c0556m0.mo1287g(C0228c.m548b(0, 1, 0, 1));
        f3325E = c0556m0.mo1285b();
        f3326F = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3331c = 0;
        this.f3342n = new Rect();
        this.f3343o = new Rect();
        this.f3344p = new Rect();
        this.f3345q = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        C0574v0 c0574v0 = C0574v0.f2017b;
        this.f3346r = c0574v0;
        this.f3347s = c0574v0;
        this.f3348t = c0574v0;
        this.f3349u = c0574v0;
        this.f3353y = new C0079a(6, this);
        this.f3354z = new RunnableC1818c(this, 0);
        this.f3327A = new RunnableC1818c(this, 1);
        m2110i(context);
        this.f3328B = new C0559o();
        C1827f c1827f = new C1827f(context);
        c1827f.setWillNotDraw(true);
        this.f3329C = c1827f;
        addView(c1827f);
    }

    /* renamed from: g */
    public static boolean m2108g(View view, Rect rect, boolean z2) {
        boolean z3;
        C1824e c1824e = (C1824e) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) c1824e).leftMargin;
        int i3 = rect.left;
        if (i != i3) {
            ((ViewGroup.MarginLayoutParams) c1824e).leftMargin = i3;
            z3 = true;
        } else {
            z3 = false;
        }
        int i4 = ((ViewGroup.MarginLayoutParams) c1824e).topMargin;
        int i5 = rect.top;
        if (i4 != i5) {
            ((ViewGroup.MarginLayoutParams) c1824e).topMargin = i5;
            z3 = true;
        }
        int i6 = ((ViewGroup.MarginLayoutParams) c1824e).rightMargin;
        int i7 = rect.right;
        if (i6 != i7) {
            ((ViewGroup.MarginLayoutParams) c1824e).rightMargin = i7;
            z3 = true;
        }
        if (z2) {
            int i8 = ((ViewGroup.MarginLayoutParams) c1824e).bottomMargin;
            int i9 = rect.bottom;
            if (i8 != i9) {
                ((ViewGroup.MarginLayoutParams) c1824e).bottomMargin = i9;
                return true;
            }
        }
        return z3;
    }

    @Override // p055P.InterfaceC0555m
    /* renamed from: a */
    public final void mo1299a(View view, View view2, int i, int i3) {
        if (i3 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // p055P.InterfaceC0555m
    /* renamed from: b */
    public final void mo1300b(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // p055P.InterfaceC0555m
    /* renamed from: c */
    public final void mo1301c(View view, int i, int i3, int[] iArr, int i4) {
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1824e;
    }

    @Override // p055P.InterfaceC0557n
    /* renamed from: d */
    public final void mo1305d(View view, int i, int i3, int i4, int i5, int i6, int[] iArr) {
        mo1302e(view, i, i3, i4, i5, i6);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        if (this.f3335g != null) {
            if (this.f3333e.getVisibility() == 0) {
                i = (int) (this.f3333e.getTranslationY() + this.f3333e.getBottom() + 0.5f);
            } else {
                i = 0;
            }
            this.f3335g.setBounds(0, i, getWidth(), this.f3335g.getIntrinsicHeight() + i);
            this.f3335g.draw(canvas);
        }
    }

    @Override // p055P.InterfaceC0555m
    /* renamed from: e */
    public final void mo1302e(View view, int i, int i3, int i4, int i5, int i6) {
        if (i6 == 0) {
            onNestedScroll(view, i, i3, i4, i5);
        }
    }

    @Override // p055P.InterfaceC0555m
    /* renamed from: f */
    public final boolean mo1303f(View view, View view2, int i, int i3) {
        return i3 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1824e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1824e(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f3333e;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0559o c0559o = this.f3328B;
        return c0559o.f1993b | c0559o.f1992a;
    }

    public CharSequence getTitle() {
        m2112k();
        return ((C1820c1) this.f3334f).f6314a.getTitle();
    }

    /* renamed from: h */
    public final void m2109h() {
        removeCallbacks(this.f3354z);
        removeCallbacks(this.f3327A);
        ViewPropertyAnimator viewPropertyAnimator = this.f3352x;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* renamed from: i */
    public final void m2110i(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f3324D);
        this.f3330b = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f3335g = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        this.f3351w = new OverScroller(context);
    }

    /* renamed from: j */
    public final void m2111j(int i) {
        m2112k();
        if (i == 2) {
            ((C1820c1) this.f3334f).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((C1820c1) this.f3334f).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    /* renamed from: k */
    public final void m2112k() {
        InterfaceC1837i0 wrapper;
        if (this.f3332d == null) {
            this.f3332d = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f3333e = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof InterfaceC1837i0) {
                wrapper = (InterfaceC1837i0) findViewById;
            } else {
                if (!(findViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) findViewById).getWrapper();
            }
            this.f3334f = wrapper;
        }
    }

    /* renamed from: l */
    public final void m2113l(MenuC1668m menuC1668m, InterfaceC1679x interfaceC1679x) {
        m2112k();
        C1820c1 c1820c1 = (C1820c1) this.f3334f;
        C1840k c1840k = c1820c1.f6326m;
        Toolbar toolbar = c1820c1.f6314a;
        if (c1840k == null) {
            c1820c1.f6326m = new C1840k(toolbar.getContext());
        }
        C1840k c1840k2 = c1820c1.f6326m;
        c1840k2.f6365f = interfaceC1679x;
        if (menuC1668m == null && toolbar.f3444b == null) {
            return;
        }
        toolbar.m2134f();
        MenuC1668m menuC1668m2 = toolbar.f3444b.f3356q;
        if (menuC1668m2 == menuC1668m) {
            return;
        }
        if (menuC1668m2 != null) {
            menuC1668m2.m3762r(toolbar.f3437L);
            menuC1668m2.m3762r(toolbar.f3438M);
        }
        if (toolbar.f3438M == null) {
            toolbar.f3438M = new C1807X0(toolbar);
        }
        c1840k2.f6377r = true;
        if (menuC1668m != null) {
            menuC1668m.m3754b(c1840k2, toolbar.f3453k);
            menuC1668m.m3754b(toolbar.f3438M, toolbar.f3453k);
        } else {
            c1840k2.mo3749d(toolbar.f3453k, null);
            toolbar.f3438M.mo3749d(toolbar.f3453k, null);
            c1840k2.mo3723h();
            toolbar.f3438M.mo3723h();
        }
        toolbar.f3444b.setPopupTheme(toolbar.f3454l);
        toolbar.f3444b.setPresenter(c1840k2);
        toolbar.f3437L = c1840k2;
        toolbar.m2145u();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        m2112k();
        C0574v0 m1338g = C0574v0.m1338g(this, windowInsets);
        boolean m2108g = m2108g(this.f3333e, new Rect(m1338g.m1340b(), m1338g.m1342d(), m1338g.m1341c(), m1338g.m1339a()), false);
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        Rect rect = this.f3342n;
        AbstractC0510E.m1143b(this, m1338g, rect);
        int i = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom;
        C0570t0 c0570t0 = m1338g.f2018a;
        C0574v0 mo1315l = c0570t0.mo1315l(i, i3, i4, i5);
        this.f3346r = mo1315l;
        boolean z2 = true;
        if (!this.f3347s.equals(mo1315l)) {
            this.f3347s = this.f3346r;
            m2108g = true;
        }
        Rect rect2 = this.f3343o;
        if (rect2.equals(rect)) {
            z2 = m2108g;
        } else {
            rect2.set(rect);
        }
        if (z2) {
            requestLayout();
        }
        return c0570t0.mo1326a().f2018a.mo1322c().f2018a.mo1321b().m1343f();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m2110i(getContext());
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        AbstractC0508C.m1141c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2109h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C1824e c1824e = (C1824e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i7 = ((ViewGroup.MarginLayoutParams) c1824e).leftMargin + paddingLeft;
                int i8 = ((ViewGroup.MarginLayoutParams) c1824e).topMargin + paddingTop;
                childAt.layout(i7, i8, measuredWidth + i7, measuredHeight + i8);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00fc  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i3) {
        int measuredHeight;
        m2112k();
        measureChildWithMargins(this.f3333e, i, 0, i3, 0);
        C1824e c1824e = (C1824e) this.f3333e.getLayoutParams();
        int max = Math.max(0, this.f3333e.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c1824e).leftMargin + ((ViewGroup.MarginLayoutParams) c1824e).rightMargin);
        int max2 = Math.max(0, this.f3333e.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1824e).topMargin + ((ViewGroup.MarginLayoutParams) c1824e).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f3333e.getMeasuredState());
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        boolean z2 = (getWindowSystemUiVisibility() & Function.MAX_NARGS) != 0;
        if (z2) {
            measuredHeight = this.f3330b;
            if (this.f3337i && this.f3333e.getTabContainer() != null) {
                measuredHeight += this.f3330b;
            }
        } else {
            measuredHeight = this.f3333e.getVisibility() != 8 ? this.f3333e.getMeasuredHeight() : 0;
        }
        Rect rect = this.f3342n;
        Rect rect2 = this.f3344p;
        rect2.set(rect);
        this.f3348t = this.f3346r;
        if (!this.f3336h && !z2) {
            C1827f c1827f = this.f3329C;
            C0574v0 c0574v0 = f3325E;
            Rect rect3 = this.f3345q;
            AbstractC0510E.m1143b(c1827f, c0574v0, rect3);
            if (!rect3.equals(f3326F)) {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.f3348t = this.f3348t.f2018a.mo1315l(0, measuredHeight, 0, 0);
                m2108g(this.f3332d, rect2, true);
                if (!this.f3349u.equals(this.f3348t)) {
                    C0574v0 c0574v02 = this.f3348t;
                    this.f3349u = c0574v02;
                    ContentFrameLayout contentFrameLayout = this.f3332d;
                    WindowInsets m1343f = c0574v02.m1343f();
                    if (m1343f != null) {
                        WindowInsets m1139a = AbstractC0508C.m1139a(contentFrameLayout, m1343f);
                        if (!m1139a.equals(m1343f)) {
                            C0574v0.m1338g(contentFrameLayout, m1139a);
                        }
                    }
                }
                measureChildWithMargins(this.f3332d, i, 0, i3, 0);
                C1824e c1824e2 = (C1824e) this.f3332d.getLayoutParams();
                int max3 = Math.max(max, this.f3332d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c1824e2).leftMargin + ((ViewGroup.MarginLayoutParams) c1824e2).rightMargin);
                int max4 = Math.max(max2, this.f3332d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1824e2).topMargin + ((ViewGroup.MarginLayoutParams) c1824e2).bottomMargin);
                int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f3332d.getMeasuredState());
                setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + max3, getSuggestedMinimumWidth()), i, combineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + max4, getSuggestedMinimumHeight()), i3, combineMeasuredStates2 << 16));
            }
        }
        C0228c m548b = C0228c.m548b(this.f3348t.m1340b(), this.f3348t.m1342d() + measuredHeight, this.f3348t.m1341c(), this.f3348t.m1339a());
        C0574v0 c0574v03 = this.f3348t;
        int i4 = Build.VERSION.SDK_INT;
        AbstractC0558n0 c0556m0 = i4 >= 30 ? new C0556m0(c0574v03) : i4 >= 29 ? new C0554l0(c0574v03) : new C0552k0(c0574v03);
        c0556m0.mo1287g(m548b);
        this.f3348t = c0556m0.mo1285b();
        m2108g(this.f3332d, rect2, true);
        if (!this.f3349u.equals(this.f3348t)) {
        }
        measureChildWithMargins(this.f3332d, i, 0, i3, 0);
        C1824e c1824e22 = (C1824e) this.f3332d.getLayoutParams();
        int max32 = Math.max(max, this.f3332d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c1824e22).leftMargin + ((ViewGroup.MarginLayoutParams) c1824e22).rightMargin);
        int max42 = Math.max(max2, this.f3332d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1824e22).topMargin + ((ViewGroup.MarginLayoutParams) c1824e22).bottomMargin);
        int combineMeasuredStates22 = View.combineMeasuredStates(combineMeasuredStates, this.f3332d.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + max32, getSuggestedMinimumWidth()), i, combineMeasuredStates22), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + max42, getSuggestedMinimumHeight()), i3, combineMeasuredStates22 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f3, float f4, boolean z2) {
        if (!this.f3338j || !z2) {
            return false;
        }
        this.f3351w.fling(0, 0, 0, (int) f4, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f3351w.getFinalY() > this.f3333e.getHeight()) {
            m2109h();
            this.f3327A.run();
        } else {
            m2109h();
            this.f3354z.run();
        }
        this.f3339k = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f3, float f4) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i3, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i3, int i4, int i5) {
        int i6 = this.f3340l + i3;
        this.f3340l = i6;
        setActionBarHideOffset(i6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        C1421N c1421n;
        C1571j c1571j;
        this.f3328B.f1992a = i;
        this.f3340l = getActionBarHideOffset();
        m2109h();
        InterfaceC1821d interfaceC1821d = this.f3350v;
        if (interfaceC1821d == null || (c1571j = (c1421n = (C1421N) interfaceC1821d).f5266y) == null) {
            return;
        }
        c1571j.m3523a();
        c1421n.f5266y = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.f3333e.getVisibility() != 0) {
            return false;
        }
        return this.f3338j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f3338j || this.f3339k) {
            return;
        }
        if (this.f3340l <= this.f3333e.getHeight()) {
            m2109h();
            postDelayed(this.f3354z, 600L);
        } else {
            m2109h();
            postDelayed(this.f3327A, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        m2112k();
        int i3 = this.f3341m ^ i;
        this.f3341m = i;
        boolean z2 = (i & 4) == 0;
        boolean z3 = (i & Function.MAX_NARGS) != 0;
        InterfaceC1821d interfaceC1821d = this.f3350v;
        if (interfaceC1821d != null) {
            C1421N c1421n = (C1421N) interfaceC1821d;
            c1421n.f5262u = !z3;
            if (z2 || !z3) {
                if (c1421n.f5263v) {
                    c1421n.f5263v = false;
                    c1421n.m3376j0(true);
                }
            } else if (!c1421n.f5263v) {
                c1421n.f5263v = true;
                c1421n.m3376j0(true);
            }
        }
        if ((i3 & Function.MAX_NARGS) == 0 || this.f3350v == null) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        AbstractC0508C.m1141c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.f3331c = i;
        InterfaceC1821d interfaceC1821d = this.f3350v;
        if (interfaceC1821d != null) {
            ((C1421N) interfaceC1821d).f5261t = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        m2109h();
        this.f3333e.setTranslationY(-Math.max(0, Math.min(i, this.f3333e.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC1821d interfaceC1821d) {
        this.f3350v = interfaceC1821d;
        if (getWindowToken() != null) {
            ((C1421N) this.f3350v).f5261t = this.f3331c;
            int i = this.f3341m;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                AbstractC0508C.m1141c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z2) {
        this.f3337i = z2;
    }

    public void setHideOnContentScrollEnabled(boolean z2) {
        if (z2 != this.f3338j) {
            this.f3338j = z2;
            if (z2) {
                return;
            }
            m2109h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        m2112k();
        C1820c1 c1820c1 = (C1820c1) this.f3334f;
        c1820c1.f6317d = i != 0 ? AbstractC0415l.m962d0(c1820c1.f6314a.getContext(), i) : null;
        c1820c1.m4082c();
    }

    public void setLogo(int i) {
        m2112k();
        C1820c1 c1820c1 = (C1820c1) this.f3334f;
        c1820c1.f6318e = i != 0 ? AbstractC0415l.m962d0(c1820c1.f6314a.getContext(), i) : null;
        c1820c1.m4082c();
    }

    public void setOverlayMode(boolean z2) {
        this.f3336h = z2;
    }

    public void setShowingForActionMode(boolean z2) {
    }

    public void setUiOptions(int i) {
    }

    @Override // p141n.InterfaceC1834h0
    public void setWindowCallback(Window.Callback callback) {
        m2112k();
        ((C1820c1) this.f3334f).f6324k = callback;
    }

    @Override // p141n.InterfaceC1834h0
    public void setWindowTitle(CharSequence charSequence) {
        m2112k();
        C1820c1 c1820c1 = (C1820c1) this.f3334f;
        if (c1820c1.f6320g) {
            return;
        }
        c1820c1.f6321h = charSequence;
        if ((c1820c1.f6315b & 8) != 0) {
            Toolbar toolbar = c1820c1.f6314a;
            toolbar.setTitle(charSequence);
            if (c1820c1.f6320g) {
                AbstractC0521P.m1225m(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C1824e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        m2112k();
        C1820c1 c1820c1 = (C1820c1) this.f3334f;
        c1820c1.f6317d = drawable;
        c1820c1.m4082c();
    }
}
