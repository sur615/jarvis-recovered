package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.jarvis.assistant.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.WeakHashMap;
import p000A.AbstractC0000a;
import p004B.AbstractC0032b;
import p004B.AbstractC0041k;
import p004B.C0031a;
import p004B.C0035e;
import p004B.C0038h;
import p004B.C0039i;
import p004B.C0040j;
import p004B.InterfaceC0033c;
import p004B.ViewGroupOnHierarchyChangeListenerC0034d;
import p004B.ViewTreeObserverOnPreDrawListenerC0036f;
import p016E.AbstractC0171a;
import p028H.AbstractC0266b;
import p051O.C0483c;
import p051O.C0484d;
import p055P.AbstractC0508C;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p055P.C0559o;
import p055P.C0574v0;
import p055P.InterfaceC0555m;
import p055P.InterfaceC0557n;
import p161s.C2021k;

/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC0555m, InterfaceC0557n {

    /* renamed from: u */
    public static final String f3492u;

    /* renamed from: v */
    public static final Class[] f3493v;

    /* renamed from: w */
    public static final ThreadLocal f3494w;

    /* renamed from: x */
    public static final C0039i f3495x;

    /* renamed from: y */
    public static final C0484d f3496y;

    /* renamed from: b */
    public final ArrayList f3497b;

    /* renamed from: c */
    public final C0040j f3498c;

    /* renamed from: d */
    public final ArrayList f3499d;

    /* renamed from: e */
    public final ArrayList f3500e;

    /* renamed from: f */
    public final int[] f3501f;

    /* renamed from: g */
    public final int[] f3502g;

    /* renamed from: h */
    public boolean f3503h;

    /* renamed from: i */
    public boolean f3504i;

    /* renamed from: j */
    public final int[] f3505j;

    /* renamed from: k */
    public View f3506k;

    /* renamed from: l */
    public View f3507l;

    /* renamed from: m */
    public ViewTreeObserverOnPreDrawListenerC0036f f3508m;

    /* renamed from: n */
    public boolean f3509n;

    /* renamed from: o */
    public C0574v0 f3510o;

    /* renamed from: p */
    public boolean f3511p;

    /* renamed from: q */
    public Drawable f3512q;

    /* renamed from: r */
    public ViewGroup.OnHierarchyChangeListener f3513r;

    /* renamed from: s */
    public C0031a f3514s;

    /* renamed from: t */
    public final C0559o f3515t;

    static {
        Package r02 = CoordinatorLayout.class.getPackage();
        f3492u = r02 != null ? r02.getName() : null;
        f3495x = new C0039i(0);
        f3493v = new Class[]{Context.class, AttributeSet.class};
        f3494w = new ThreadLocal();
        f3496y = new C0484d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        this.f3497b = new ArrayList();
        this.f3498c = new C0040j(0);
        this.f3499d = new ArrayList();
        this.f3500e = new ArrayList();
        this.f3501f = new int[2];
        this.f3502g = new int[2];
        this.f3515t = new C0559o();
        int[] iArr = AbstractC0000a.f0a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, R.attr.coordinatorLayoutStyle, 0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.f3505j = intArray;
            float f3 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i = 0; i < length; i++) {
                this.f3505j[i] = (int) (r3[i] * f3);
            }
        }
        this.f3512q = obtainStyledAttributes.getDrawable(1);
        obtainStyledAttributes.recycle();
        m2170w();
        super.setOnHierarchyChangeListener(new ViewGroupOnHierarchyChangeListenerC0034d(this));
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* renamed from: g */
    public static Rect m2154g() {
        Rect rect = (Rect) f3496y.mo1089a();
        return rect == null ? new Rect() : rect;
    }

    /* renamed from: l */
    public static void m2155l(int i, Rect rect, Rect rect2, C0035e c0035e, int i3, int i4) {
        int i5 = c0035e.f99c;
        if (i5 == 0) {
            i5 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i5, i);
        int i6 = c0035e.f100d;
        if ((i6 & 7) == 0) {
            i6 |= 8388611;
        }
        if ((i6 & 112) == 0) {
            i6 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i6, i);
        int i7 = absoluteGravity & 7;
        int i8 = absoluteGravity & 112;
        int i9 = absoluteGravity2 & 7;
        int i10 = absoluteGravity2 & 112;
        int width = i9 != 1 ? i9 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int height = i10 != 16 ? i10 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i7 == 1) {
            width -= i3 / 2;
        } else if (i7 != 5) {
            width -= i3;
        }
        if (i8 == 16) {
            height -= i4 / 2;
        } else if (i8 != 80) {
            height -= i4;
        }
        rect2.set(width, height, i3 + width, i4 + height);
    }

    /* renamed from: n */
    public static C0035e m2156n(View view) {
        C0035e c0035e = (C0035e) view.getLayoutParams();
        if (!c0035e.f98b) {
            InterfaceC0033c interfaceC0033c = null;
            for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                interfaceC0033c = (InterfaceC0033c) cls.getAnnotation(InterfaceC0033c.class);
                if (interfaceC0033c != null) {
                    break;
                }
            }
            if (interfaceC0033c != null) {
                try {
                    AbstractC0032b abstractC0032b = (AbstractC0032b) interfaceC0033c.value().getDeclaredConstructor(null).newInstance(null);
                    AbstractC0032b abstractC0032b2 = c0035e.f97a;
                    if (abstractC0032b2 != abstractC0032b) {
                        if (abstractC0032b2 != null) {
                            abstractC0032b2.mo112i();
                        }
                        c0035e.f97a = abstractC0032b;
                        c0035e.f98b = true;
                        if (abstractC0032b != null) {
                            abstractC0032b.mo110g(c0035e);
                        }
                    }
                } catch (Exception e) {
                    Log.e("CoordinatorLayout", "Default behavior class " + interfaceC0033c.value().getName() + " could not be instantiated. Did you forget a default constructor?", e);
                }
            }
            c0035e.f98b = true;
        }
        return c0035e;
    }

    /* renamed from: u */
    public static void m2157u(View view, int i) {
        C0035e c0035e = (C0035e) view.getLayoutParams();
        int i3 = c0035e.f105i;
        if (i3 != i) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            view.offsetLeftAndRight(i - i3);
            c0035e.f105i = i;
        }
    }

    /* renamed from: v */
    public static void m2158v(View view, int i) {
        C0035e c0035e = (C0035e) view.getLayoutParams();
        int i3 = c0035e.f106j;
        if (i3 != i) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            view.offsetTopAndBottom(i - i3);
            c0035e.f106j = i;
        }
    }

    @Override // p055P.InterfaceC0555m
    /* renamed from: a */
    public final void mo1299a(View view, View view2, int i, int i3) {
        C0559o c0559o = this.f3515t;
        if (i3 == 1) {
            c0559o.f1993b = i;
        } else {
            c0559o.f1992a = i;
        }
        this.f3507l = view2;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            ((C0035e) getChildAt(i4).getLayoutParams()).getClass();
        }
    }

    @Override // p055P.InterfaceC0555m
    /* renamed from: b */
    public final void mo1300b(View view, int i) {
        C0559o c0559o = this.f3515t;
        if (i == 1) {
            c0559o.f1993b = 0;
        } else {
            c0559o.f1992a = 0;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            C0035e c0035e = (C0035e) childAt.getLayoutParams();
            if (c0035e.m125a(i)) {
                AbstractC0032b abstractC0032b = c0035e.f97a;
                if (abstractC0032b != null) {
                    abstractC0032b.mo123t(childAt, view, i);
                }
                if (i == 0) {
                    c0035e.f109m = false;
                } else if (i == 1) {
                    c0035e.f110n = false;
                }
            }
        }
        this.f3507l = null;
    }

    @Override // p055P.InterfaceC0555m
    /* renamed from: c */
    public final void mo1301c(View view, int i, int i3, int[] iArr, int i4) {
        AbstractC0032b abstractC0032b;
        int childCount = getChildCount();
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                C0035e c0035e = (C0035e) childAt.getLayoutParams();
                if (c0035e.m125a(i4) && (abstractC0032b = c0035e.f97a) != null) {
                    int[] iArr2 = this.f3501f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC0032b.mo117n(this, childAt, view, i, i3, iArr2, i4);
                    i5 = i > 0 ? Math.max(i5, iArr2[0]) : Math.min(i5, iArr2[0]);
                    i6 = i3 > 0 ? Math.max(i6, iArr2[1]) : Math.min(i6, iArr2[1]);
                    z2 = true;
                }
            }
        }
        iArr[0] = i5;
        iArr[1] = i6;
        if (z2) {
            m2165p(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0035e) && super.checkLayoutParams(layoutParams);
    }

    @Override // p055P.InterfaceC0557n
    /* renamed from: d */
    public final void mo1305d(View view, int i, int i3, int i4, int i5, int i6, int[] iArr) {
        AbstractC0032b abstractC0032b;
        int childCount = getChildCount();
        boolean z2 = false;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                C0035e c0035e = (C0035e) childAt.getLayoutParams();
                if (c0035e.m125a(i6) && (abstractC0032b = c0035e.f97a) != null) {
                    int[] iArr2 = this.f3501f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC0032b.mo118o(this, childAt, i3, i4, i5, iArr2);
                    i7 = i4 > 0 ? Math.max(i7, iArr2[0]) : Math.min(i7, iArr2[0]);
                    i8 = i5 > 0 ? Math.max(i8, iArr2[1]) : Math.min(i8, iArr2[1]);
                    z2 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i7;
        iArr[1] = iArr[1] + i8;
        if (z2) {
            m2165p(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        AbstractC0032b abstractC0032b = ((C0035e) view.getLayoutParams()).f97a;
        if (abstractC0032b != null) {
            abstractC0032b.getClass();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f3512q;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // p055P.InterfaceC0555m
    /* renamed from: e */
    public final void mo1302e(View view, int i, int i3, int i4, int i5, int i6) {
        mo1305d(view, i, i3, i4, i5, 0, this.f3502g);
    }

    @Override // p055P.InterfaceC0555m
    /* renamed from: f */
    public final boolean mo1303f(View view, View view2, int i, int i3) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                C0035e c0035e = (C0035e) childAt.getLayoutParams();
                AbstractC0032b abstractC0032b = c0035e.f97a;
                if (abstractC0032b != null) {
                    boolean mo122s = abstractC0032b.mo122s(childAt, i, i3);
                    z2 |= mo122s;
                    if (i3 == 0) {
                        c0035e.f109m = mo122s;
                    } else if (i3 == 1) {
                        c0035e.f110n = mo122s;
                    }
                } else if (i3 == 0) {
                    c0035e.f109m = false;
                } else if (i3 == 1) {
                    c0035e.f110n = false;
                }
            }
        }
        return z2;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0035e();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0035e(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        m2168s();
        return Collections.unmodifiableList(this.f3497b);
    }

    public final C0574v0 getLastWindowInsets() {
        return this.f3510o;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0559o c0559o = this.f3515t;
        return c0559o.f1993b | c0559o.f1992a;
    }

    public Drawable getStatusBarBackground() {
        return this.f3512q;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    /* renamed from: h */
    public final void m2159h(C0035e c0035e, Rect rect, int i, int i3) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0035e).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - ((ViewGroup.MarginLayoutParams) c0035e).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0035e).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i3) - ((ViewGroup.MarginLayoutParams) c0035e).bottomMargin));
        rect.set(max, max2, i + max, i3 + max2);
    }

    /* renamed from: i */
    public final void m2160i(View view, Rect rect, boolean z2) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z2) {
            m2162k(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: j */
    public final ArrayList m2161j(View view) {
        C2021k c2021k = (C2021k) this.f3498c.f118c;
        int i = c2021k.f6769d;
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < i; i3++) {
            ArrayList arrayList2 = (ArrayList) c2021k.m4258j(i3);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c2021k.m4256h(i3));
            }
        }
        ArrayList arrayList3 = this.f3500e;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    /* renamed from: k */
    public final void m2162k(View view, Rect rect) {
        ThreadLocal threadLocal = AbstractC0041k.f121a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = AbstractC0041k.f121a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        AbstractC0041k.m161a(this, view, matrix);
        ThreadLocal threadLocal3 = AbstractC0041k.f122b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    /* renamed from: m */
    public final int m2163m(int i) {
        int[] iArr = this.f3505j;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i);
            return 0;
        }
        if (i >= 0 && i < iArr.length) {
            return iArr[i];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i + " out of range for " + this);
        return 0;
    }

    /* renamed from: o */
    public final boolean m2164o(View view, int i, int i3) {
        C0484d c0484d = f3496y;
        Rect m2154g = m2154g();
        m2162k(view, m2154g);
        try {
            return m2154g.contains(i, i3);
        } finally {
            m2154g.setEmpty();
            c0484d.mo1091c(m2154g);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2169t(false);
        if (this.f3509n) {
            if (this.f3508m == null) {
                this.f3508m = new ViewTreeObserverOnPreDrawListenerC0036f(this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.f3508m);
        }
        if (this.f3510o == null) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            if (getFitsSystemWindows()) {
                AbstractC0508C.m1141c(this);
            }
        }
        this.f3504i = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2169t(false);
        if (this.f3509n && this.f3508m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f3508m);
        }
        View view = this.f3507l;
        if (view != null) {
            mo1300b(view, 0);
        }
        this.f3504i = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f3511p || this.f3512q == null) {
            return;
        }
        C0574v0 c0574v0 = this.f3510o;
        int m1342d = c0574v0 != null ? c0574v0.m1342d() : 0;
        if (m1342d > 0) {
            this.f3512q.setBounds(0, 0, getWidth(), m1342d);
            this.f3512q.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m2169t(true);
        }
        boolean m2167r = m2167r(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            m2169t(true);
        }
        return m2167r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        AbstractC0032b abstractC0032b;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.f3497b;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) arrayList.get(i6);
            if (view.getVisibility() != 8 && ((abstractC0032b = ((C0035e) view.getLayoutParams()).f97a) == null || !abstractC0032b.mo114k(this, view, layoutDirection))) {
                m2166q(view, layoutDirection);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0186, code lost:
    
        if (r0.mo115l(r32, r20, r25, r8, r26) == false) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0189  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i3) {
        boolean z2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        AbstractC0032b abstractC0032b;
        int i10;
        ArrayList arrayList;
        int i11;
        boolean z3;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z4;
        int max;
        m2168s();
        int childCount = getChildCount();
        int i18 = 0;
        loop0: while (true) {
            if (i18 >= childCount) {
                z2 = false;
                break;
            }
            View childAt = getChildAt(i18);
            C2021k c2021k = (C2021k) this.f3498c.f118c;
            int i19 = c2021k.f6769d;
            for (int i20 = 0; i20 < i19; i20++) {
                ArrayList arrayList2 = (ArrayList) c2021k.m4258j(i20);
                if (arrayList2 != null && arrayList2.contains(childAt)) {
                    z2 = true;
                    break loop0;
                }
            }
            i18++;
        }
        if (z2 != this.f3509n) {
            if (z2) {
                if (this.f3504i) {
                    if (this.f3508m == null) {
                        this.f3508m = new ViewTreeObserverOnPreDrawListenerC0036f(this);
                    }
                    getViewTreeObserver().addOnPreDrawListener(this.f3508m);
                }
                this.f3509n = true;
            } else {
                if (this.f3504i && this.f3508m != null) {
                    getViewTreeObserver().removeOnPreDrawListener(this.f3508m);
                }
                this.f3509n = false;
            }
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        int layoutDirection = getLayoutDirection();
        boolean z5 = layoutDirection == 1;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int i21 = paddingLeft + paddingRight;
        int i22 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        boolean z6 = this.f3510o != null && getFitsSystemWindows();
        ArrayList arrayList3 = this.f3497b;
        int size3 = arrayList3.size();
        int i23 = suggestedMinimumWidth;
        int i24 = suggestedMinimumHeight;
        int i25 = 0;
        int i26 = 0;
        while (i26 < size3) {
            View view = (View) arrayList3.get(i26);
            if (view.getVisibility() == 8) {
                i15 = i26;
                i10 = size3;
                arrayList = arrayList3;
                i13 = paddingLeft;
                i16 = paddingRight;
                i11 = layoutDirection;
                z4 = true;
                z3 = false;
            } else {
                C0035e c0035e = (C0035e) view.getLayoutParams();
                int i27 = c0035e.f101e;
                if (i27 < 0 || mode == 0) {
                    i4 = i25;
                    i5 = i26;
                } else {
                    int m2163m = m2163m(i27);
                    i4 = i25;
                    int i28 = c0035e.f99c;
                    if (i28 == 0) {
                        i28 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i28, layoutDirection) & 7;
                    i5 = i26;
                    if ((absoluteGravity == 3 && !z5) || (absoluteGravity == 5 && z5)) {
                        max = Math.max(0, (size - paddingRight) - m2163m);
                    } else if ((absoluteGravity == 5 && !z5) || (absoluteGravity == 3 && z5)) {
                        max = Math.max(0, m2163m - paddingLeft);
                    }
                    i6 = max;
                    if (z6 || view.getFitsSystemWindows()) {
                        i7 = i24;
                        i8 = i;
                        i9 = i3;
                    } else {
                        int m1341c = this.f3510o.m1341c() + this.f3510o.m1340b();
                        i7 = i24;
                        int m1339a = this.f3510o.m1339a() + this.f3510o.m1342d();
                        i8 = View.MeasureSpec.makeMeasureSpec(size - m1341c, mode);
                        i9 = View.MeasureSpec.makeMeasureSpec(size2 - m1339a, mode2);
                    }
                    abstractC0032b = c0035e.f97a;
                    if (abstractC0032b == null) {
                        int i29 = i4;
                        i15 = i5;
                        z3 = false;
                        i13 = paddingLeft;
                        i14 = i29;
                        int i30 = i7;
                        i16 = paddingRight;
                        i17 = i30;
                        i11 = layoutDirection;
                        i12 = i23;
                        i10 = size3;
                        arrayList = arrayList3;
                    } else {
                        i10 = size3;
                        arrayList = arrayList3;
                        i11 = layoutDirection;
                        z3 = false;
                        i12 = i23;
                        int i31 = i5;
                        i13 = paddingLeft;
                        i14 = i4;
                        i15 = i31;
                        int i32 = i7;
                        i16 = paddingRight;
                        i17 = i32;
                    }
                    measureChildWithMargins(view, i8, i6, i9, 0);
                    int max2 = Math.max(i12, view.getMeasuredWidth() + i21 + ((ViewGroup.MarginLayoutParams) c0035e).leftMargin + ((ViewGroup.MarginLayoutParams) c0035e).rightMargin);
                    int max3 = Math.max(i17, view.getMeasuredHeight() + i22 + ((ViewGroup.MarginLayoutParams) c0035e).topMargin + ((ViewGroup.MarginLayoutParams) c0035e).bottomMargin);
                    i23 = max2;
                    i25 = View.combineMeasuredStates(i14, view.getMeasuredState());
                    i24 = max3;
                    z4 = true;
                }
                i6 = 0;
                if (z6) {
                }
                i7 = i24;
                i8 = i;
                i9 = i3;
                abstractC0032b = c0035e.f97a;
                if (abstractC0032b == null) {
                }
                measureChildWithMargins(view, i8, i6, i9, 0);
                int max22 = Math.max(i12, view.getMeasuredWidth() + i21 + ((ViewGroup.MarginLayoutParams) c0035e).leftMargin + ((ViewGroup.MarginLayoutParams) c0035e).rightMargin);
                int max32 = Math.max(i17, view.getMeasuredHeight() + i22 + ((ViewGroup.MarginLayoutParams) c0035e).topMargin + ((ViewGroup.MarginLayoutParams) c0035e).bottomMargin);
                i23 = max22;
                i25 = View.combineMeasuredStates(i14, view.getMeasuredState());
                i24 = max32;
                z4 = true;
            }
            i26 = i15 + 1;
            paddingLeft = i13;
            paddingRight = i16;
            layoutDirection = i11;
            size3 = i10;
            arrayList3 = arrayList;
        }
        int i33 = i25;
        setMeasuredDimension(View.resolveSizeAndState(i23, i, (-16777216) & i33), View.resolveSizeAndState(i24, i3, i33 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f3, float f4, boolean z2) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0035e c0035e = (C0035e) childAt.getLayoutParams();
                if (c0035e.m125a(0)) {
                    AbstractC0032b abstractC0032b = c0035e.f97a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f3, float f4) {
        AbstractC0032b abstractC0032b;
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C0035e c0035e = (C0035e) childAt.getLayoutParams();
                if (c0035e.m125a(0) && (abstractC0032b = c0035e.f97a) != null) {
                    z2 |= abstractC0032b.mo116m(view);
                }
            }
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i3, int[] iArr) {
        mo1301c(view, i, i3, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i3, int i4, int i5) {
        mo1302e(view, i, i3, i4, i5, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        mo1299a(view, view2, i, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C0038h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0038h c0038h = (C0038h) parcelable;
        super.onRestoreInstanceState(c0038h.f2924b);
        SparseArray sparseArray = c0038h.f114d;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            AbstractC0032b abstractC0032b = m2156n(childAt).f97a;
            if (id != -1 && abstractC0032b != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                abstractC0032b.mo120q(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable mo121r;
        C0038h c0038h = new C0038h(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            AbstractC0032b abstractC0032b = ((C0035e) childAt.getLayoutParams()).f97a;
            if (id != -1 && abstractC0032b != null && (mo121r = abstractC0032b.mo121r(childAt)) != null) {
                sparseArray.append(id, mo121r);
            }
        }
        c0038h.f114d = sparseArray;
        return c0038h;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return mo1303f(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        mo1300b(view, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (r3 != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        boolean mo124u;
        MotionEvent motionEvent2;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f3506k == null) {
            z2 = m2167r(motionEvent, 1);
        } else {
            z2 = false;
        }
        AbstractC0032b abstractC0032b = ((C0035e) this.f3506k.getLayoutParams()).f97a;
        if (abstractC0032b != null) {
            mo124u = abstractC0032b.mo124u(this.f3506k, motionEvent);
            motionEvent2 = null;
            if (this.f3506k != null) {
                mo124u |= super.onTouchEvent(motionEvent);
            } else if (z2) {
                long uptimeMillis = SystemClock.uptimeMillis();
                motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEvent2);
            }
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                m2169t(false);
            }
            return mo124u;
        }
        mo124u = false;
        motionEvent2 = null;
        if (this.f3506k != null) {
        }
        if (motionEvent2 != null) {
        }
        if (actionMasked != 1) {
        }
        m2169t(false);
        return mo124u;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x004b A[EDGE_INSN: B:114:0x004b->B:9:0x004b BREAK  A[LOOP:2: B:106:0x02db->B:112:0x02f2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02d4  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2165p(int i) {
        int i3;
        Rect rect;
        int i4;
        Rect rect2;
        int i5;
        Rect rect3;
        int i6;
        int i7;
        ArrayList arrayList;
        boolean z2;
        int i8;
        int i9;
        int width;
        int i10;
        int i11;
        int i12;
        int height;
        int i13;
        int i14;
        int i15;
        C0035e c0035e;
        int i16;
        C0484d c0484d;
        int i17;
        Rect rect4;
        Rect rect5;
        Rect rect6;
        ArrayList arrayList2;
        int i18;
        AbstractC0032b abstractC0032b;
        int i19 = i;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList3 = this.f3497b;
        int size = arrayList3.size();
        Rect m2154g = m2154g();
        Rect m2154g2 = m2154g();
        Rect m2154g3 = m2154g();
        int i20 = 0;
        while (true) {
            C0484d c0484d2 = f3496y;
            if (i20 >= size) {
                Rect rect7 = m2154g3;
                Rect rect8 = m2154g2;
                Rect rect9 = m2154g;
                rect9.setEmpty();
                c0484d2.mo1091c(rect9);
                rect8.setEmpty();
                c0484d2.mo1091c(rect8);
                rect7.setEmpty();
                c0484d2.mo1091c(rect7);
                return;
            }
            View view = (View) arrayList3.get(i20);
            C0035e c0035e2 = (C0035e) view.getLayoutParams();
            if (i19 == 0 && view.getVisibility() == 8) {
                i5 = i19;
                i4 = layoutDirection;
                i3 = i20;
                rect3 = m2154g3;
                rect = m2154g2;
                rect2 = m2154g;
                arrayList = arrayList3;
                i7 = size;
            } else {
                int i21 = 0;
                while (i21 < i20) {
                    if (c0035e2.f108l == ((View) arrayList3.get(i21))) {
                        C0035e c0035e3 = (C0035e) view.getLayoutParams();
                        if (c0035e3.f107k != null) {
                            Rect m2154g4 = m2154g();
                            Rect m2154g5 = m2154g();
                            arrayList2 = arrayList3;
                            Rect m2154g6 = m2154g();
                            m2162k(c0035e3.f107k, m2154g4);
                            m2160i(view, m2154g5, false);
                            i18 = size;
                            int measuredWidth = view.getMeasuredWidth();
                            int measuredHeight = view.getMeasuredHeight();
                            c0035e = c0035e2;
                            c0484d = c0484d2;
                            i17 = i20;
                            i16 = layoutDirection;
                            rect4 = m2154g3;
                            rect5 = m2154g2;
                            rect6 = m2154g;
                            m2155l(layoutDirection, m2154g4, m2154g6, c0035e3, measuredWidth, measuredHeight);
                            boolean z3 = (m2154g6.left == m2154g5.left && m2154g6.top == m2154g5.top) ? false : true;
                            m2159h(c0035e3, m2154g6, measuredWidth, measuredHeight);
                            int i22 = m2154g6.left - m2154g5.left;
                            int i23 = m2154g6.top - m2154g5.top;
                            if (i22 != 0) {
                                WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
                                view.offsetLeftAndRight(i22);
                            }
                            if (i23 != 0) {
                                WeakHashMap weakHashMap3 = AbstractC0521P.f1916a;
                                view.offsetTopAndBottom(i23);
                            }
                            if (z3 && (abstractC0032b = c0035e3.f97a) != null) {
                                abstractC0032b.mo111h(this, view, c0035e3.f107k);
                            }
                            m2154g4.setEmpty();
                            c0484d.mo1091c(m2154g4);
                            m2154g5.setEmpty();
                            c0484d.mo1091c(m2154g5);
                            m2154g6.setEmpty();
                            c0484d.mo1091c(m2154g6);
                            i21++;
                            c0484d2 = c0484d;
                            size = i18;
                            arrayList3 = arrayList2;
                            layoutDirection = i16;
                            c0035e2 = c0035e;
                            i20 = i17;
                            m2154g3 = rect4;
                            m2154g2 = rect5;
                            m2154g = rect6;
                        }
                    }
                    c0035e = c0035e2;
                    i16 = layoutDirection;
                    c0484d = c0484d2;
                    i17 = i20;
                    rect4 = m2154g3;
                    rect5 = m2154g2;
                    rect6 = m2154g;
                    arrayList2 = arrayList3;
                    i18 = size;
                    i21++;
                    c0484d2 = c0484d;
                    size = i18;
                    arrayList3 = arrayList2;
                    layoutDirection = i16;
                    c0035e2 = c0035e;
                    i20 = i17;
                    m2154g3 = rect4;
                    m2154g2 = rect5;
                    m2154g = rect6;
                }
                C0035e c0035e4 = c0035e2;
                int i24 = layoutDirection;
                C0483c c0483c = c0484d2;
                i3 = i20;
                Rect rect10 = m2154g3;
                rect = m2154g2;
                Rect rect11 = m2154g;
                ArrayList arrayList4 = arrayList3;
                int i25 = size;
                m2160i(view, rect, true);
                if (c0035e4.f103g == 0 || rect.isEmpty()) {
                    i4 = i24;
                    rect2 = rect11;
                } else {
                    i4 = i24;
                    int absoluteGravity = Gravity.getAbsoluteGravity(c0035e4.f103g, i4);
                    int i26 = absoluteGravity & 112;
                    if (i26 == 48) {
                        rect2 = rect11;
                        rect2.top = Math.max(rect2.top, rect.bottom);
                    } else if (i26 != 80) {
                        rect2 = rect11;
                    } else {
                        rect2 = rect11;
                        rect2.bottom = Math.max(rect2.bottom, getHeight() - rect.top);
                    }
                    int i27 = absoluteGravity & 7;
                    if (i27 == 3) {
                        rect2.left = Math.max(rect2.left, rect.right);
                    } else if (i27 == 5) {
                        rect2.right = Math.max(rect2.right, getWidth() - rect.left);
                    }
                }
                if (c0035e4.f104h != 0 && view.getVisibility() == 0) {
                    WeakHashMap weakHashMap4 = AbstractC0521P.f1916a;
                    if (view.isLaidOut() && view.getWidth() > 0 && view.getHeight() > 0) {
                        C0035e c0035e5 = (C0035e) view.getLayoutParams();
                        AbstractC0032b abstractC0032b2 = c0035e5.f97a;
                        Rect m2154g7 = m2154g();
                        Rect m2154g8 = m2154g();
                        m2154g8.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                        if (abstractC0032b2 == null || !abstractC0032b2.mo108e(view)) {
                            m2154g7.set(m2154g8);
                        } else if (!m2154g8.contains(m2154g7)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + m2154g7.toShortString() + " | Bounds:" + m2154g8.toShortString());
                        }
                        m2154g8.setEmpty();
                        c0483c.mo1091c(m2154g8);
                        if (!m2154g7.isEmpty()) {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(c0035e5.f104h, i4);
                            if ((absoluteGravity2 & 48) != 48 || (i14 = (m2154g7.top - ((ViewGroup.MarginLayoutParams) c0035e5).topMargin) - c0035e5.f106j) >= (i15 = rect2.top)) {
                                z2 = false;
                            } else {
                                m2158v(view, i15 - i14);
                                z2 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - m2154g7.bottom) - ((ViewGroup.MarginLayoutParams) c0035e5).bottomMargin) + c0035e5.f106j) < (i13 = rect2.bottom)) {
                                m2158v(view, height - i13);
                                z2 = true;
                            }
                            if (z2) {
                                i8 = 0;
                            } else {
                                i8 = 0;
                                m2158v(view, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i11 = (m2154g7.left - ((ViewGroup.MarginLayoutParams) c0035e5).leftMargin) - c0035e5.f105i) >= (i12 = rect2.left)) {
                                i9 = i8;
                            } else {
                                m2157u(view, i12 - i11);
                                i9 = 1;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - m2154g7.right) - ((ViewGroup.MarginLayoutParams) c0035e5).rightMargin) + c0035e5.f105i) < (i10 = rect2.right)) {
                                m2157u(view, width - i10);
                                i9 = 1;
                            }
                            if (i9 == 0) {
                                m2157u(view, i8);
                            }
                            m2154g7.setEmpty();
                            c0483c.mo1091c(m2154g7);
                            i5 = i;
                            if (i5 == 2) {
                                rect3 = rect10;
                                rect3.set(((C0035e) view.getLayoutParams()).f111o);
                                if (rect3.equals(rect)) {
                                    i7 = i25;
                                    arrayList = arrayList4;
                                } else {
                                    ((C0035e) view.getLayoutParams()).f111o.set(rect);
                                }
                            } else {
                                rect3 = rect10;
                            }
                            i6 = i3 + 1;
                            i7 = i25;
                            while (true) {
                                arrayList = arrayList4;
                                if (i6 < i7) {
                                    break;
                                }
                                View view2 = (View) arrayList.get(i6);
                                AbstractC0032b abstractC0032b3 = ((C0035e) view2.getLayoutParams()).f97a;
                                if (abstractC0032b3 != null) {
                                    abstractC0032b3.mo109f(view2);
                                }
                                i6++;
                                arrayList4 = arrayList;
                            }
                        } else {
                            m2154g7.setEmpty();
                            c0483c.mo1091c(m2154g7);
                        }
                    }
                }
                i5 = i;
                if (i5 == 2) {
                }
                i6 = i3 + 1;
                i7 = i25;
                while (true) {
                    arrayList = arrayList4;
                    if (i6 < i7) {
                    }
                    i6++;
                    arrayList4 = arrayList;
                }
            }
            size = i7;
            i20 = i3 + 1;
            m2154g2 = rect;
            i19 = i5;
            m2154g3 = rect3;
            arrayList3 = arrayList;
            m2154g = rect2;
            layoutDirection = i4;
        }
    }

    /* renamed from: q */
    public final void m2166q(View view, int i) {
        Rect m2154g;
        Rect m2154g2;
        C0035e c0035e = (C0035e) view.getLayoutParams();
        View view2 = c0035e.f107k;
        if (view2 == null && c0035e.f102f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        C0484d c0484d = f3496y;
        if (view2 != null) {
            m2154g = m2154g();
            m2154g2 = m2154g();
            try {
                m2162k(view2, m2154g);
                C0035e c0035e2 = (C0035e) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                m2155l(i, m2154g, m2154g2, c0035e2, measuredWidth, measuredHeight);
                m2159h(c0035e2, m2154g2, measuredWidth, measuredHeight);
                view.layout(m2154g2.left, m2154g2.top, m2154g2.right, m2154g2.bottom);
                return;
            } finally {
                m2154g.setEmpty();
                c0484d.mo1091c(m2154g);
                m2154g2.setEmpty();
                c0484d.mo1091c(m2154g2);
            }
        }
        int i3 = c0035e.f101e;
        if (i3 < 0) {
            C0035e c0035e3 = (C0035e) view.getLayoutParams();
            m2154g = m2154g();
            m2154g.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0035e3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0035e3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0035e3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c0035e3).bottomMargin);
            if (this.f3510o != null) {
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    m2154g.left = this.f3510o.m1340b() + m2154g.left;
                    m2154g.top = this.f3510o.m1342d() + m2154g.top;
                    m2154g.right -= this.f3510o.m1341c();
                    m2154g.bottom -= this.f3510o.m1339a();
                }
            }
            m2154g2 = m2154g();
            int i4 = c0035e3.f99c;
            if ((i4 & 7) == 0) {
                i4 |= 8388611;
            }
            if ((i4 & 112) == 0) {
                i4 |= 48;
            }
            Gravity.apply(i4, view.getMeasuredWidth(), view.getMeasuredHeight(), m2154g, m2154g2, i);
            view.layout(m2154g2.left, m2154g2.top, m2154g2.right, m2154g2.bottom);
            return;
        }
        C0035e c0035e4 = (C0035e) view.getLayoutParams();
        int i5 = c0035e4.f99c;
        if (i5 == 0) {
            i5 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i5, i);
        int i6 = absoluteGravity & 7;
        int i7 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i == 1) {
            i3 = width - i3;
        }
        int m2163m = m2163m(i3) - measuredWidth2;
        if (i6 == 1) {
            m2163m += measuredWidth2 / 2;
        } else if (i6 == 5) {
            m2163m += measuredWidth2;
        }
        int i8 = i7 != 16 ? i7 != 80 ? 0 : measuredHeight2 : measuredHeight2 / 2;
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0035e4).leftMargin, Math.min(m2163m, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) c0035e4).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0035e4).topMargin, Math.min(i8, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) c0035e4).bottomMargin));
        view.layout(max, max2, measuredWidth2 + max, measuredHeight2 + max2);
    }

    /* renamed from: r */
    public final boolean m2167r(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f3499d;
        arrayList.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            arrayList.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i3) : i3));
        }
        C0039i c0039i = f3495x;
        if (c0039i != null) {
            Collections.sort(arrayList, c0039i);
        }
        int size = arrayList.size();
        MotionEvent motionEvent2 = null;
        boolean z2 = false;
        for (int i4 = 0; i4 < size; i4++) {
            View view = (View) arrayList.get(i4);
            AbstractC0032b abstractC0032b = ((C0035e) view.getLayoutParams()).f97a;
            if (z2 && actionMasked != 0) {
                if (abstractC0032b != null) {
                    if (motionEvent2 == null) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    if (i == 0) {
                        abstractC0032b.mo113j(this, view, motionEvent2);
                    } else if (i == 1) {
                        abstractC0032b.mo124u(view, motionEvent2);
                    }
                }
            } else if (!z2 && abstractC0032b != null) {
                if (i == 0) {
                    z2 = abstractC0032b.mo113j(this, view, motionEvent);
                } else if (i == 1) {
                    z2 = abstractC0032b.mo124u(view, motionEvent);
                }
                if (z2) {
                    this.f3506k = view;
                }
            }
        }
        arrayList.clear();
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        AbstractC0032b abstractC0032b = ((C0035e) view.getLayoutParams()).f97a;
        if (abstractC0032b != null) {
            abstractC0032b.mo119p(this, view);
        }
        return super.requestChildRectangleOnScreen(view, rect, z2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z2) {
        super.requestDisallowInterceptTouchEvent(z2);
        if (!z2 || this.f3503h) {
            return;
        }
        m2169t(false);
        this.f3503h = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0144, code lost:
    
        throw new java.lang.IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
     */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2168s() {
        C0483c c0483c;
        ArrayList arrayList = this.f3497b;
        arrayList.clear();
        C0040j c0040j = this.f3498c;
        C2021k c2021k = (C2021k) c0040j.f118c;
        int i = c2021k.f6769d;
        int i3 = 0;
        while (true) {
            c0483c = (C0483c) c0040j.f117b;
            if (i3 >= i) {
                break;
            }
            ArrayList arrayList2 = (ArrayList) c2021k.m4258j(i3);
            if (arrayList2 != null) {
                arrayList2.clear();
                c0483c.mo1091c(arrayList2);
            }
            i3++;
        }
        c2021k.clear();
        int childCount = getChildCount();
        int i4 = 0;
        loop1: while (true) {
            C2021k c2021k2 = (C2021k) c0040j.f118c;
            if (i4 >= childCount) {
                ArrayList arrayList3 = (ArrayList) c0040j.f119d;
                arrayList3.clear();
                HashSet hashSet = (HashSet) c0040j.f120e;
                hashSet.clear();
                int i5 = c2021k2.f6769d;
                for (int i6 = 0; i6 < i5; i6++) {
                    c0040j.m144h(c2021k2.m4256h(i6), arrayList3, hashSet);
                }
                arrayList.addAll(arrayList3);
                Collections.reverse(arrayList);
                return;
            }
            View childAt = getChildAt(i4);
            C0035e m2156n = m2156n(childAt);
            int i7 = m2156n.f102f;
            if (i7 == -1) {
                m2156n.f108l = null;
                m2156n.f107k = null;
            } else {
                View view = m2156n.f107k;
                if (view != null && view.getId() == i7) {
                    View view2 = m2156n.f107k;
                    for (ViewParent parent = view2.getParent(); parent != this; parent = parent.getParent()) {
                        if (parent == null || parent == childAt) {
                            m2156n.f108l = null;
                            m2156n.f107k = null;
                        } else {
                            if (parent instanceof View) {
                                view2 = parent;
                            }
                        }
                    }
                    m2156n.f108l = view2;
                }
                View findViewById = findViewById(i7);
                m2156n.f107k = findViewById;
                if (findViewById == null) {
                    if (!isInEditMode()) {
                        throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + getResources().getResourceName(i7) + " to anchor view " + childAt);
                    }
                    m2156n.f108l = null;
                    m2156n.f107k = null;
                } else if (findViewById != this) {
                    for (ViewParent parent2 = findViewById.getParent(); parent2 != this && parent2 != null; parent2 = parent2.getParent()) {
                        if (parent2 != childAt) {
                            if (parent2 instanceof View) {
                                findViewById = parent2;
                            }
                        } else {
                            if (!isInEditMode()) {
                                throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                            }
                            m2156n.f108l = null;
                            m2156n.f107k = null;
                        }
                    }
                    m2156n.f108l = findViewById;
                } else {
                    if (!isInEditMode()) {
                        throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                    }
                    m2156n.f108l = null;
                    m2156n.f107k = null;
                }
            }
            if (!c2021k2.containsKey(childAt)) {
                c2021k2.put(childAt, null);
            }
            for (int i8 = 0; i8 < childCount; i8++) {
                if (i8 != i4) {
                    View childAt2 = getChildAt(i8);
                    if (childAt2 != m2156n.f108l) {
                        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                        int layoutDirection = getLayoutDirection();
                        int absoluteGravity = Gravity.getAbsoluteGravity(((C0035e) childAt2.getLayoutParams()).f103g, layoutDirection);
                        if (absoluteGravity == 0 || (Gravity.getAbsoluteGravity(m2156n.f104h, layoutDirection) & absoluteGravity) != absoluteGravity) {
                            AbstractC0032b abstractC0032b = m2156n.f97a;
                            if (abstractC0032b != null) {
                                abstractC0032b.mo109f(childAt);
                            }
                        }
                    }
                    if (!c2021k2.containsKey(childAt2) && !c2021k2.containsKey(childAt2)) {
                        c2021k2.put(childAt2, null);
                    }
                    if (!c2021k2.containsKey(childAt2) || !c2021k2.containsKey(childAt)) {
                        break loop1;
                    }
                    ArrayList arrayList4 = (ArrayList) c2021k2.getOrDefault(childAt2, null);
                    if (arrayList4 == null) {
                        arrayList4 = (ArrayList) c0483c.mo1089a();
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        c2021k2.put(childAt2, arrayList4);
                    }
                    arrayList4.add(childAt);
                }
            }
            i4++;
        }
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z2) {
        super.setFitsSystemWindows(z2);
        m2170w();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f3513r = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f3512q;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.f3512q = mutate;
            if (mutate != null) {
                if (mutate.isStateful()) {
                    this.f3512q.setState(getDrawableState());
                }
                Drawable drawable3 = this.f3512q;
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                AbstractC0266b.m678b(drawable3, getLayoutDirection());
                this.f3512q.setVisible(getVisibility() == 0, false);
                this.f3512q.setCallback(this);
            }
            WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    public void setStatusBarBackgroundResource(int i) {
        setStatusBarBackground(i != 0 ? AbstractC0171a.m391b(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z2 = i == 0;
        Drawable drawable = this.f3512q;
        if (drawable == null || drawable.isVisible() == z2) {
            return;
        }
        this.f3512q.setVisible(z2, false);
    }

    /* renamed from: t */
    public final void m2169t(boolean z2) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            AbstractC0032b abstractC0032b = ((C0035e) childAt.getLayoutParams()).f97a;
            if (abstractC0032b != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z2) {
                    abstractC0032b.mo113j(this, childAt, obtain);
                } else {
                    abstractC0032b.mo124u(childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            ((C0035e) getChildAt(i3).getLayoutParams()).getClass();
        }
        this.f3506k = null;
        this.f3503h = false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3512q;
    }

    /* renamed from: w */
    public final void m2170w() {
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        if (!getFitsSystemWindows()) {
            AbstractC0510E.m1162u(this, null);
            return;
        }
        if (this.f3514s == null) {
            this.f3514s = new C0031a(0, this);
        }
        AbstractC0510E.m1162u(this, this.f3514s);
        setSystemUiVisibility(1280);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0035e ? new C0035e((C0035e) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0035e((ViewGroup.MarginLayoutParams) layoutParams) : new C0035e(layoutParams);
    }
}
