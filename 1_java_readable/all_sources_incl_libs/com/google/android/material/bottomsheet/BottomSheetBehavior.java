package com.google.android.material.bottomsheet;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.PathInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.jarvis.assistant.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import p001A0.AbstractC0001a;
import p002A1.RunnableC0013j;
import p004B.AbstractC0032b;
import p004B.C0035e;
import p009C0.C0079a;
import p010C1.AbstractC0087a;
import p017E0.AbstractC0179f;
import p017E0.C0175b;
import p017E0.C0176c;
import p017E0.C0177d;
import p017E0.C0178e;
import p017E0.C0180g;
import p017E0.C0182i;
import p019E2.C0197c;
import p040K2.AbstractC0407d;
import p052O0.C0498m;
import p052O0.ViewOnAttachStateChangeListenerC0497l;
import p055P.AbstractC0508C;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p055P.C0531a;
import p055P.C0533b;
import p055P.C0537d;
import p055P.C0540e0;
import p055P.C0542f0;
import p055P.ViewOnApplyWindowInsetsListenerC0538d0;
import p056P0.C0589h;
import p056P0.InterfaceC0583b;
import p059Q.C0614d;
import p075U0.C0754g;
import p075U0.C0757j;
import p086Y.C0919e;
import p096b.C1107b;
import p113f0.C1393a;
import p188z0.AbstractC2397a;

/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends AbstractC0032b implements InterfaceC0583b {

    /* renamed from: A */
    public final C0182i f4062A;

    /* renamed from: B */
    public final ValueAnimator f4063B;

    /* renamed from: C */
    public final int f4064C;

    /* renamed from: D */
    public int f4065D;

    /* renamed from: E */
    public int f4066E;

    /* renamed from: F */
    public final float f4067F;

    /* renamed from: G */
    public int f4068G;

    /* renamed from: H */
    public final float f4069H;

    /* renamed from: I */
    public boolean f4070I;

    /* renamed from: J */
    public boolean f4071J;

    /* renamed from: K */
    public final boolean f4072K;

    /* renamed from: L */
    public int f4073L;

    /* renamed from: M */
    public C0919e f4074M;

    /* renamed from: N */
    public boolean f4075N;

    /* renamed from: O */
    public int f4076O;

    /* renamed from: P */
    public boolean f4077P;

    /* renamed from: Q */
    public final float f4078Q;

    /* renamed from: R */
    public int f4079R;

    /* renamed from: S */
    public int f4080S;

    /* renamed from: T */
    public int f4081T;

    /* renamed from: U */
    public WeakReference f4082U;

    /* renamed from: V */
    public WeakReference f4083V;

    /* renamed from: W */
    public final ArrayList f4084W;

    /* renamed from: X */
    public VelocityTracker f4085X;

    /* renamed from: Y */
    public C0589h f4086Y;

    /* renamed from: Z */
    public int f4087Z;

    /* renamed from: a */
    public final int f4088a;

    /* renamed from: a0 */
    public int f4089a0;

    /* renamed from: b */
    public boolean f4090b;

    /* renamed from: b0 */
    public boolean f4091b0;

    /* renamed from: c */
    public final float f4092c;

    /* renamed from: c0 */
    public HashMap f4093c0;

    /* renamed from: d */
    public final int f4094d;

    /* renamed from: d0 */
    public final SparseIntArray f4095d0;

    /* renamed from: e */
    public int f4096e;

    /* renamed from: e0 */
    public final C0177d f4097e0;

    /* renamed from: f */
    public boolean f4098f;

    /* renamed from: g */
    public int f4099g;

    /* renamed from: h */
    public final int f4100h;

    /* renamed from: i */
    public final C0754g f4101i;

    /* renamed from: j */
    public final ColorStateList f4102j;

    /* renamed from: k */
    public final int f4103k;

    /* renamed from: l */
    public final int f4104l;

    /* renamed from: m */
    public int f4105m;

    /* renamed from: n */
    public final boolean f4106n;

    /* renamed from: o */
    public final boolean f4107o;

    /* renamed from: p */
    public final boolean f4108p;

    /* renamed from: q */
    public final boolean f4109q;

    /* renamed from: r */
    public final boolean f4110r;

    /* renamed from: s */
    public final boolean f4111s;

    /* renamed from: t */
    public final boolean f4112t;

    /* renamed from: u */
    public final boolean f4113u;

    /* renamed from: v */
    public int f4114v;

    /* renamed from: w */
    public int f4115w;

    /* renamed from: x */
    public final boolean f4116x;

    /* renamed from: y */
    public final C0757j f4117y;

    /* renamed from: z */
    public boolean f4118z;

    public BottomSheetBehavior() {
        this.f4088a = 0;
        this.f4090b = true;
        this.f4103k = -1;
        this.f4104l = -1;
        this.f4062A = new C0182i(this);
        this.f4067F = 0.5f;
        this.f4069H = -1.0f;
        this.f4072K = true;
        this.f4073L = 4;
        this.f4078Q = 0.1f;
        this.f4084W = new ArrayList();
        this.f4089a0 = -1;
        this.f4095d0 = new SparseIntArray();
        this.f4097e0 = new C0177d(this, 0);
    }

    /* renamed from: A */
    public static BottomSheetBehavior m2556A(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0035e)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        AbstractC0032b abstractC0032b = ((C0035e) layoutParams).f97a;
        if (abstractC0032b instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) abstractC0032b;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    /* renamed from: B */
    public static int m2557B(int i, int i3, int i4, int i5) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i3, i5);
        if (i4 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i4), 1073741824);
        }
        if (size != 0) {
            i4 = Math.min(size, i4);
        }
        return View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE);
    }

    /* renamed from: z */
    public static View m2558z(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        if (AbstractC0510E.m1157p(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View m2558z = m2558z(viewGroup.getChildAt(i));
                if (m2558z != null) {
                    return m2558z;
                }
            }
        }
        return null;
    }

    /* renamed from: C */
    public final int m2559C() {
        if (this.f4090b) {
            return this.f4065D;
        }
        return Math.max(this.f4064C, this.f4110r ? 0 : this.f4115w);
    }

    /* renamed from: D */
    public final int m2560D(int i) {
        if (i == 3) {
            return m2559C();
        }
        if (i == 4) {
            return this.f4068G;
        }
        if (i == 5) {
            return this.f4081T;
        }
        if (i == 6) {
            return this.f4066E;
        }
        throw new IllegalArgumentException(AbstractC0087a.m237j(i, "Invalid state to get top offset: "));
    }

    /* renamed from: E */
    public final boolean m2561E() {
        WeakReference weakReference = this.f4082U;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        int[] iArr = new int[2];
        ((View) this.f4082U.get()).getLocationOnScreen(iArr);
        return iArr[1] == 0;
    }

    /* renamed from: F */
    public final void m2562F(boolean z2) {
        if (this.f4070I != z2) {
            this.f4070I = z2;
            if (!z2 && this.f4073L == 5) {
                m2564H(4);
            }
            m2568L();
        }
    }

    /* renamed from: G */
    public final void m2563G(int i) {
        if (i == -1) {
            if (this.f4098f) {
                return;
            } else {
                this.f4098f = true;
            }
        } else {
            if (!this.f4098f && this.f4096e == i) {
                return;
            }
            this.f4098f = false;
            this.f4096e = Math.max(0, i);
        }
        m2571O();
    }

    /* renamed from: H */
    public final void m2564H(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(AbstractC0087a.m243p(new StringBuilder("STATE_"), i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (!this.f4070I && i == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i);
            return;
        }
        int i3 = (i == 6 && this.f4090b && m2560D(i) <= this.f4065D) ? 3 : i;
        WeakReference weakReference = this.f4082U;
        if (weakReference == null || weakReference.get() == null) {
            m2565I(i);
            return;
        }
        View view = (View) this.f4082U.get();
        RunnableC0013j runnableC0013j = new RunnableC0013j(this, view, i3);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            if (view.isAttachedToWindow()) {
                view.post(runnableC0013j);
                return;
            }
        }
        runnableC0013j.run();
    }

    /* renamed from: I */
    public final void m2565I(int i) {
        View view;
        if (this.f4073L == i) {
            return;
        }
        this.f4073L = i;
        if (i != 4 && i != 3 && i != 6) {
            boolean z2 = this.f4070I;
        }
        WeakReference weakReference = this.f4082U;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i3 = 0;
        if (i == 3) {
            m2570N(true);
        } else if (i == 6 || i == 5 || i == 4) {
            m2570N(false);
        }
        m2569M(i, true);
        while (true) {
            ArrayList arrayList = this.f4084W;
            if (i3 >= arrayList.size()) {
                m2568L();
                return;
            } else {
                ((AbstractC0179f) arrayList.get(i3)).mo426c(view, i);
                i3++;
            }
        }
    }

    /* renamed from: J */
    public final boolean m2566J(View view, float f3) {
        if (this.f4071J) {
            return true;
        }
        if (view.getTop() < this.f4068G) {
            return false;
        }
        return Math.abs(((f3 * this.f4078Q) + ((float) view.getTop())) - ((float) this.f4068G)) / ((float) m2574x()) > 0.5f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        if (r3 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r1.m1883o(r3.getLeft(), r0) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0032, code lost:
    
        m2565I(2);
        m2569M(r4, true);
        r2.f4062A.m427a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:?, code lost:
    
        return;
     */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2567K(View view, int i, boolean z2) {
        int m2560D = m2560D(i);
        C0919e c0919e = this.f4074M;
        if (c0919e != null) {
            if (!z2) {
                int left = view.getLeft();
                c0919e.f3107r = view;
                c0919e.f3092c = -1;
                boolean m1876h = c0919e.m1876h(left, m2560D, 0, 0);
                if (!m1876h && c0919e.f3090a == 0 && c0919e.f3107r != null) {
                    c0919e.f3107r = null;
                }
            }
        }
        m2565I(i);
    }

    /* renamed from: L */
    public final void m2568L() {
        View view;
        int i;
        WeakReference weakReference = this.f4082U;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        AbstractC0521P.m1221i(view, 524288);
        AbstractC0521P.m1219g(view, 0);
        AbstractC0521P.m1221i(view, 262144);
        AbstractC0521P.m1219g(view, 0);
        AbstractC0521P.m1221i(view, 1048576);
        AbstractC0521P.m1219g(view, 0);
        SparseIntArray sparseIntArray = this.f4095d0;
        int i3 = sparseIntArray.get(0, -1);
        if (i3 != -1) {
            AbstractC0521P.m1221i(view, i3);
            AbstractC0521P.m1219g(view, 0);
            sparseIntArray.delete(0);
        }
        if (!this.f4090b && this.f4073L != 6) {
            String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            C0178e c0178e = new C0178e(this, 6);
            ArrayList m1217e = AbstractC0521P.m1217e(view);
            int i4 = 0;
            while (true) {
                if (i4 >= m1217e.size()) {
                    int i5 = -1;
                    for (int i6 = 0; i6 < 32 && i5 == -1; i6++) {
                        int i7 = AbstractC0521P.f1919d[i6];
                        boolean z2 = true;
                        for (int i8 = 0; i8 < m1217e.size(); i8++) {
                            z2 &= ((C0614d) m1217e.get(i8)).m1399a() != i7;
                        }
                        if (z2) {
                            i5 = i7;
                        }
                    }
                    i = i5;
                } else {
                    if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((C0614d) m1217e.get(i4)).f2143a).getLabel())) {
                        i = ((C0614d) m1217e.get(i4)).m1399a();
                        break;
                    }
                    i4++;
                }
            }
            if (i != -1) {
                C0614d c0614d = new C0614d(null, i, string, c0178e, null);
                View.AccessibilityDelegate m1215c = AbstractC0521P.m1215c(view);
                C0533b c0533b = m1215c == null ? null : m1215c instanceof C0531a ? ((C0531a) m1215c).f1931a : new C0533b(m1215c);
                if (c0533b == null) {
                    c0533b = new C0533b();
                }
                AbstractC0521P.m1224l(view, c0533b);
                AbstractC0521P.m1221i(view, c0614d.m1399a());
                AbstractC0521P.m1217e(view).add(c0614d);
                AbstractC0521P.m1219g(view, 0);
            }
            sparseIntArray.put(0, i);
        }
        if (this.f4070I && this.f4073L != 5) {
            AbstractC0521P.m1222j(view, C0614d.f2140j, new C0178e(this, 5));
        }
        int i9 = this.f4073L;
        if (i9 == 3) {
            AbstractC0521P.m1222j(view, C0614d.f2139i, new C0178e(this, this.f4090b ? 4 : 6));
            return;
        }
        if (i9 == 4) {
            AbstractC0521P.m1222j(view, C0614d.f2138h, new C0178e(this, this.f4090b ? 3 : 6));
        } else {
            if (i9 != 6) {
                return;
            }
            AbstractC0521P.m1222j(view, C0614d.f2139i, new C0178e(this, 4));
            AbstractC0521P.m1222j(view, C0614d.f2138h, new C0178e(this, 3));
        }
    }

    /* renamed from: M */
    public final void m2569M(int i, boolean z2) {
        C0754g c0754g = this.f4101i;
        ValueAnimator valueAnimator = this.f4063B;
        if (i == 2) {
            return;
        }
        boolean z3 = this.f4073L == 3 && (this.f4116x || m2561E());
        if (this.f4118z == z3 || c0754g == null) {
            return;
        }
        this.f4118z = z3;
        if (!z2 || valueAnimator == null) {
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            c0754g.m1647m(this.f4118z ? m2573w() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            valueAnimator.reverse();
        } else {
            valueAnimator.setFloatValues(c0754g.f2480b.f2471i, z3 ? m2573w() : 1.0f);
            valueAnimator.start();
        }
    }

    /* renamed from: N */
    public final void m2570N(boolean z2) {
        WeakReference weakReference = this.f4082U;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z2) {
                if (this.f4093c0 != null) {
                    return;
                } else {
                    this.f4093c0 = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.f4082U.get() && z2) {
                    this.f4093c0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z2) {
                return;
            }
            this.f4093c0 = null;
        }
    }

    /* renamed from: O */
    public final void m2571O() {
        View view;
        if (this.f4082U != null) {
            m2572v();
            if (this.f4073L != 4 || (view = (View) this.f4082U.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // p056P0.InterfaceC0583b
    /* renamed from: a */
    public final void mo1356a(C1107b c1107b) {
        C0589h c0589h = this.f4086Y;
        if (c0589h == null) {
            return;
        }
        if (c0589h.f2034f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        C1107b c1107b2 = c0589h.f2034f;
        c0589h.f2034f = c1107b;
        if (c1107b2 == null) {
            return;
        }
        c0589h.m1373b(c1107b.f3837c);
    }

    @Override // p056P0.InterfaceC0583b
    /* renamed from: b */
    public final void mo1357b() {
        int i = 1;
        C0589h c0589h = this.f4086Y;
        if (c0589h == null) {
            return;
        }
        C1107b c1107b = c0589h.f2034f;
        c0589h.f2034f = null;
        if (c1107b == null || Build.VERSION.SDK_INT < 34) {
            m2564H(this.f4070I ? 5 : 4);
            return;
        }
        boolean z2 = this.f4070I;
        int i3 = c0589h.f2032d;
        int i4 = c0589h.f2031c;
        float f3 = c1107b.f3837c;
        if (!z2) {
            AnimatorSet m1372a = c0589h.m1372a();
            m1372a.setDuration(AbstractC0001a.m2c(i4, i3, f3));
            m1372a.start();
            m2564H(4);
            return;
        }
        C0079a c0079a = new C0079a(i, this);
        View view = c0589h.f2030b;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, view.getScaleY() * view.getHeight());
        ofFloat.setInterpolator(new C1393a(1));
        ofFloat.setDuration(AbstractC0001a.m2c(i4, i3, f3));
        ofFloat.addListener(new C0079a(3, c0589h));
        ofFloat.addListener(c0079a);
        ofFloat.start();
    }

    @Override // p056P0.InterfaceC0583b
    /* renamed from: c */
    public final void mo1358c(C1107b c1107b) {
        C0589h c0589h = this.f4086Y;
        if (c0589h == null) {
            return;
        }
        c0589h.f2034f = c1107b;
    }

    @Override // p056P0.InterfaceC0583b
    /* renamed from: d */
    public final void mo1359d() {
        C0589h c0589h = this.f4086Y;
        if (c0589h == null) {
            return;
        }
        if (c0589h.f2034f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        C1107b c1107b = c0589h.f2034f;
        c0589h.f2034f = null;
        if (c1107b == null) {
            return;
        }
        AnimatorSet m1372a = c0589h.m1372a();
        m1372a.setDuration(c0589h.f2033e);
        m1372a.start();
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: g */
    public final void mo110g(C0035e c0035e) {
        this.f4082U = null;
        this.f4074M = null;
        this.f4086Y = null;
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: i */
    public final void mo112i() {
        this.f4082U = null;
        this.f4074M = null;
        this.f4086Y = null;
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: j */
    public final boolean mo113j(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i;
        C0919e c0919e;
        if (!view.isShown() || !this.f4072K) {
            this.f4075N = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f4087Z = -1;
            this.f4089a0 = -1;
            VelocityTracker velocityTracker = this.f4085X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f4085X = null;
            }
        }
        if (this.f4085X == null) {
            this.f4085X = VelocityTracker.obtain();
        }
        this.f4085X.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x3 = (int) motionEvent.getX();
            this.f4089a0 = (int) motionEvent.getY();
            if (this.f4073L != 2) {
                WeakReference weakReference = this.f4083V;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.m2164o(view2, x3, this.f4089a0)) {
                    this.f4087Z = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f4091b0 = true;
                }
            }
            this.f4075N = this.f4087Z == -1 && !coordinatorLayout.m2164o(view, x3, this.f4089a0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f4091b0 = false;
            this.f4087Z = -1;
            if (this.f4075N) {
                this.f4075N = false;
                return false;
            }
        }
        if (!this.f4075N && (c0919e = this.f4074M) != null && c0919e.m1884p(motionEvent)) {
            return true;
        }
        WeakReference weakReference2 = this.f4083V;
        View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
        return (actionMasked != 2 || view3 == null || this.f4075N || this.f4073L == 1 || coordinatorLayout.m2164o(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f4074M == null || (i = this.f4089a0) == -1 || Math.abs(((float) i) - motionEvent.getY()) <= ((float) this.f4074M.f3091b)) ? false : true;
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: k */
    public final boolean mo114k(CoordinatorLayout coordinatorLayout, View view, int i) {
        int i3 = this.f4104l;
        C0754g c0754g = this.f4101i;
        int i4 = 5;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        int i5 = 0;
        if (this.f4082U == null) {
            this.f4099g = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            int i6 = Build.VERSION.SDK_INT;
            boolean z2 = (i6 < 29 || this.f4106n || this.f4098f) ? false : true;
            if (this.f4107o || this.f4108p || this.f4109q || this.f4111s || this.f4112t || this.f4113u || z2) {
                C0176c c0176c = new C0176c(this, z2);
                int paddingStart = view.getPaddingStart();
                view.getPaddingTop();
                int paddingEnd = view.getPaddingEnd();
                int paddingBottom = view.getPaddingBottom();
                C0498m c0498m = new C0498m();
                c0498m.f1870a = paddingStart;
                c0498m.f1871b = paddingEnd;
                c0498m.f1872c = paddingBottom;
                AbstractC0510E.m1162u(view, new C0197c(c0176c, i4, c0498m));
                if (view.isAttachedToWindow()) {
                    AbstractC0508C.m1141c(view);
                } else {
                    view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0497l());
                }
            }
            C0537d c0537d = new C0537d(view);
            if (i6 >= 30) {
                view.setWindowInsetsAnimationCallback(new C0542f0(c0537d));
            } else {
                PathInterpolator pathInterpolator = C0540e0.f1951e;
                Object tag = view.getTag(R.id.tag_on_apply_window_listener);
                View.OnApplyWindowInsetsListener viewOnApplyWindowInsetsListenerC0538d0 = new ViewOnApplyWindowInsetsListenerC0538d0(view, c0537d);
                view.setTag(R.id.tag_window_insets_animation_callback, viewOnApplyWindowInsetsListenerC0538d0);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(viewOnApplyWindowInsetsListenerC0538d0);
                }
            }
            this.f4082U = new WeakReference(view);
            this.f4086Y = new C0589h(view);
            if (c0754g != null) {
                view.setBackground(c0754g);
                float f3 = this.f4069H;
                if (f3 == -1.0f) {
                    f3 = AbstractC0510E.m1150i(view);
                }
                c0754g.m1645k(f3);
            } else {
                ColorStateList colorStateList = this.f4102j;
                if (colorStateList != null) {
                    AbstractC0510E.m1158q(view, colorStateList);
                }
            }
            m2568L();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.f4074M == null) {
            this.f4074M = new C0919e(coordinatorLayout.getContext(), coordinatorLayout, this.f4097e0);
        }
        int top = view.getTop();
        coordinatorLayout.m2166q(view, i);
        this.f4080S = coordinatorLayout.getWidth();
        this.f4081T = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f4079R = height;
        int i7 = this.f4081T;
        int i8 = i7 - height;
        int i9 = this.f4115w;
        if (i8 < i9) {
            if (this.f4110r) {
                if (i3 != -1) {
                    i7 = Math.min(i7, i3);
                }
                this.f4079R = i7;
            } else {
                int i10 = i7 - i9;
                if (i3 != -1) {
                    i10 = Math.min(i10, i3);
                }
                this.f4079R = i10;
            }
        }
        this.f4065D = Math.max(0, this.f4081T - this.f4079R);
        this.f4066E = (int) ((1.0f - this.f4067F) * this.f4081T);
        m2572v();
        int i11 = this.f4073L;
        if (i11 == 3) {
            view.offsetTopAndBottom(m2559C());
        } else if (i11 == 6) {
            view.offsetTopAndBottom(this.f4066E);
        } else if (this.f4070I && i11 == 5) {
            view.offsetTopAndBottom(this.f4081T);
        } else if (i11 == 4) {
            view.offsetTopAndBottom(this.f4068G);
        } else if (i11 == 1 || i11 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        m2569M(this.f4073L, false);
        this.f4083V = new WeakReference(m2558z(view));
        while (true) {
            ArrayList arrayList = this.f4084W;
            if (i5 >= arrayList.size()) {
                return true;
            }
            ((AbstractC0179f) arrayList.get(i5)).mo424a(view);
            i5++;
        }
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: l */
    public final boolean mo115l(CoordinatorLayout coordinatorLayout, View view, int i, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(m2557B(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, this.f4103k, marginLayoutParams.width), m2557B(i4, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.f4104l, marginLayoutParams.height));
        return true;
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: m */
    public final boolean mo116m(View view) {
        WeakReference weakReference = this.f4083V;
        return (weakReference == null || view != weakReference.get() || this.f4073L == 3) ? false : true;
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: n */
    public final void mo117n(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i3, int[] iArr, int i4) {
        boolean z2 = this.f4072K;
        if (i4 == 1) {
            return;
        }
        WeakReference weakReference = this.f4083V;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = view.getTop();
        int i5 = top - i3;
        if (i3 > 0) {
            if (i5 < m2559C()) {
                int m2559C = top - m2559C();
                iArr[1] = m2559C;
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                view.offsetTopAndBottom(-m2559C);
                m2565I(3);
            } else {
                if (!z2) {
                    return;
                }
                iArr[1] = i3;
                WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
                view.offsetTopAndBottom(-i3);
                m2565I(1);
            }
        } else if (i3 < 0 && !view2.canScrollVertically(-1)) {
            int i6 = this.f4068G;
            if (i5 > i6 && !this.f4070I) {
                int i7 = top - i6;
                iArr[1] = i7;
                WeakHashMap weakHashMap3 = AbstractC0521P.f1916a;
                view.offsetTopAndBottom(-i7);
                m2565I(4);
            } else {
                if (!z2) {
                    return;
                }
                iArr[1] = i3;
                WeakHashMap weakHashMap4 = AbstractC0521P.f1916a;
                view.offsetTopAndBottom(-i3);
                m2565I(1);
            }
        }
        m2575y(view.getTop());
        this.f4076O = i3;
        this.f4077P = true;
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: o */
    public final void mo118o(CoordinatorLayout coordinatorLayout, View view, int i, int i3, int i4, int[] iArr) {
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: q */
    public final void mo120q(View view, Parcelable parcelable) {
        C0180g c0180g = (C0180g) parcelable;
        int i = this.f4088a;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.f4096e = c0180g.f656e;
            }
            if (i == -1 || (i & 2) == 2) {
                this.f4090b = c0180g.f657f;
            }
            if (i == -1 || (i & 4) == 4) {
                this.f4070I = c0180g.f658g;
            }
            if (i == -1 || (i & 8) == 8) {
                this.f4071J = c0180g.f659h;
            }
        }
        int i3 = c0180g.f655d;
        if (i3 == 1 || i3 == 2) {
            this.f4073L = 4;
        } else {
            this.f4073L = i3;
        }
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: r */
    public final Parcelable mo121r(View view) {
        return new C0180g(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: s */
    public final boolean mo122s(View view, int i, int i3) {
        this.f4076O = 0;
        this.f4077P = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        if (r4.getTop() <= r3.f4066E) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0071, code lost:
    
        if (java.lang.Math.abs(r5 - r3.f4065D) < java.lang.Math.abs(r5 - r3.f4068G)) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0080, code lost:
    
        if (r5 < java.lang.Math.abs(r5 - r3.f4068G)) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0090, code lost:
    
        if (java.lang.Math.abs(r5 - r2) < java.lang.Math.abs(r5 - r3.f4068G)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ac, code lost:
    
        if (java.lang.Math.abs(r5 - r3.f4066E) < java.lang.Math.abs(r5 - r3.f4068G)) goto L50;
     */
    @Override // p004B.AbstractC0032b
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo123t(View view, View view2, int i) {
        float yVelocity;
        int i3 = 3;
        if (view.getTop() == m2559C()) {
            m2565I(3);
            return;
        }
        WeakReference weakReference = this.f4083V;
        if (weakReference != null && view2 == weakReference.get() && this.f4077P) {
            if (this.f4076O > 0) {
                if (!this.f4090b) {
                }
                m2567K(view, i3, false);
                this.f4077P = false;
            }
            if (this.f4070I) {
                VelocityTracker velocityTracker = this.f4085X;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.f4092c);
                    yVelocity = this.f4085X.getYVelocity(this.f4087Z);
                }
                if (m2566J(view, yVelocity)) {
                    i3 = 5;
                    m2567K(view, i3, false);
                    this.f4077P = false;
                }
            }
            if (this.f4076O == 0) {
                int top = view.getTop();
                if (!this.f4090b) {
                    int i4 = this.f4066E;
                    if (top < i4) {
                    }
                    i3 = 6;
                }
            } else {
                if (!this.f4090b) {
                    int top2 = view.getTop();
                }
                i3 = 4;
            }
            m2567K(view, i3, false);
            this.f4077P = false;
        }
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: u */
    public final boolean mo124u(View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i = this.f4073L;
        if (i == 1 && actionMasked == 0) {
            return true;
        }
        C0919e c0919e = this.f4074M;
        if (c0919e != null && (this.f4072K || i == 1)) {
            c0919e.m1878j(motionEvent);
        }
        if (actionMasked == 0) {
            this.f4087Z = -1;
            this.f4089a0 = -1;
            VelocityTracker velocityTracker = this.f4085X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f4085X = null;
            }
        }
        if (this.f4085X == null) {
            this.f4085X = VelocityTracker.obtain();
        }
        this.f4085X.addMovement(motionEvent);
        if (this.f4074M != null && ((this.f4072K || this.f4073L == 1) && actionMasked == 2 && !this.f4075N)) {
            float abs = Math.abs(this.f4089a0 - motionEvent.getY());
            C0919e c0919e2 = this.f4074M;
            if (abs > c0919e2.f3091b) {
                c0919e2.m1870b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f4075N;
    }

    /* renamed from: v */
    public final void m2572v() {
        int m2574x = m2574x();
        if (this.f4090b) {
            this.f4068G = Math.max(this.f4081T - m2574x, this.f4065D);
        } else {
            this.f4068G = this.f4081T - m2574x;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float m2573w() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        RoundedCorner roundedCorner;
        float f3;
        RoundedCorner roundedCorner2;
        int radius;
        int radius2;
        float f4 = 0.0f;
        if (this.f4101i != null && (weakReference = this.f4082U) != null && weakReference.get() != null && Build.VERSION.SDK_INT >= 31) {
            View view = (View) this.f4082U.get();
            if (m2561E() && (rootWindowInsets = view.getRootWindowInsets()) != null) {
                float m1641g = this.f4101i.m1641g();
                roundedCorner = rootWindowInsets.getRoundedCorner(0);
                if (roundedCorner != null) {
                    radius2 = roundedCorner.getRadius();
                    float f5 = radius2;
                    if (f5 > 0.0f && m1641g > 0.0f) {
                        f3 = f5 / m1641g;
                        C0754g c0754g = this.f4101i;
                        float mo1604a = c0754g.f2480b.f2463a.f2508f.mo1604a(c0754g.m1640f());
                        roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                        if (roundedCorner2 != null) {
                            radius = roundedCorner2.getRadius();
                            float f6 = radius;
                            if (f6 > 0.0f && mo1604a > 0.0f) {
                                f4 = f6 / mo1604a;
                            }
                        }
                        return Math.max(f3, f4);
                    }
                }
                f3 = 0.0f;
                C0754g c0754g2 = this.f4101i;
                float mo1604a2 = c0754g2.f2480b.f2463a.f2508f.mo1604a(c0754g2.m1640f());
                roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                if (roundedCorner2 != null) {
                }
                return Math.max(f3, f4);
            }
        }
        return 0.0f;
    }

    /* renamed from: x */
    public final int m2574x() {
        int i;
        return this.f4098f ? Math.min(Math.max(this.f4099g, this.f4081T - ((this.f4080S * 9) / 16)), this.f4079R) + this.f4114v : (this.f4106n || this.f4107o || (i = this.f4105m) <= 0) ? this.f4096e + this.f4114v : Math.max(this.f4096e, i + this.f4100h);
    }

    /* renamed from: y */
    public final void m2575y(int i) {
        View view = (View) this.f4082U.get();
        if (view != null) {
            ArrayList arrayList = this.f4084W;
            if (arrayList.isEmpty()) {
                return;
            }
            int i3 = this.f4068G;
            if (i <= i3 && i3 != m2559C()) {
                m2559C();
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((AbstractC0179f) arrayList.get(i4)).mo425b(view);
            }
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        int i3 = 0;
        this.f4088a = 0;
        this.f4090b = true;
        this.f4103k = -1;
        this.f4104l = -1;
        this.f4062A = new C0182i(this);
        this.f4067F = 0.5f;
        this.f4069H = -1.0f;
        this.f4072K = true;
        this.f4073L = 4;
        this.f4078Q = 0.1f;
        this.f4084W = new ArrayList();
        this.f4089a0 = -1;
        this.f4095d0 = new SparseIntArray();
        this.f4097e0 = new C0177d(this, i3);
        this.f4100h = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2397a.f8070a);
        if (obtainStyledAttributes.hasValue(3)) {
            this.f4102j = AbstractC0407d.m859B(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(21)) {
            this.f4117y = C0757j.m1653b(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).m1025a();
        }
        C0757j c0757j = this.f4117y;
        if (c0757j != null) {
            C0754g c0754g = new C0754g(c0757j);
            this.f4101i = c0754g;
            c0754g.m1643i(context);
            ColorStateList colorStateList = this.f4102j;
            if (colorStateList != null) {
                this.f4101i.m1646l(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f4101i.setTint(typedValue.data);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(m2573w(), 1.0f);
        this.f4063B = ofFloat;
        ofFloat.setDuration(500L);
        this.f4063B.addUpdateListener(new C0175b(i3, this));
        this.f4069H = obtainStyledAttributes.getDimension(2, -1.0f);
        if (obtainStyledAttributes.hasValue(0)) {
            this.f4103k = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (obtainStyledAttributes.hasValue(1)) {
            this.f4104l = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue peekValue = obtainStyledAttributes.peekValue(9);
        if (peekValue != null && (i = peekValue.data) == -1) {
            m2563G(i);
        } else {
            m2563G(obtainStyledAttributes.getDimensionPixelSize(9, -1));
        }
        m2562F(obtainStyledAttributes.getBoolean(8, false));
        this.f4106n = obtainStyledAttributes.getBoolean(13, false);
        boolean z2 = obtainStyledAttributes.getBoolean(6, true);
        if (this.f4090b != z2) {
            this.f4090b = z2;
            if (this.f4082U != null) {
                m2572v();
            }
            m2565I((this.f4090b && this.f4073L == 6) ? 3 : this.f4073L);
            m2569M(this.f4073L, true);
            m2568L();
        }
        this.f4071J = obtainStyledAttributes.getBoolean(12, false);
        this.f4072K = obtainStyledAttributes.getBoolean(4, true);
        this.f4088a = obtainStyledAttributes.getInt(10, 0);
        float f3 = obtainStyledAttributes.getFloat(7, 0.5f);
        if (f3 > 0.0f && f3 < 1.0f) {
            this.f4067F = f3;
            if (this.f4082U != null) {
                this.f4066E = (int) ((1.0f - f3) * this.f4081T);
            }
            TypedValue peekValue2 = obtainStyledAttributes.peekValue(5);
            if (peekValue2 != null && peekValue2.type == 16) {
                int i4 = peekValue2.data;
                if (i4 >= 0) {
                    this.f4064C = i4;
                    m2569M(this.f4073L, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(5, 0);
                if (dimensionPixelOffset >= 0) {
                    this.f4064C = dimensionPixelOffset;
                    m2569M(this.f4073L, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.f4094d = obtainStyledAttributes.getInt(11, 500);
            this.f4107o = obtainStyledAttributes.getBoolean(17, false);
            this.f4108p = obtainStyledAttributes.getBoolean(18, false);
            this.f4109q = obtainStyledAttributes.getBoolean(19, false);
            this.f4110r = obtainStyledAttributes.getBoolean(20, true);
            this.f4111s = obtainStyledAttributes.getBoolean(14, false);
            this.f4112t = obtainStyledAttributes.getBoolean(15, false);
            this.f4113u = obtainStyledAttributes.getBoolean(16, false);
            this.f4116x = obtainStyledAttributes.getBoolean(23, true);
            obtainStyledAttributes.recycle();
            this.f4092c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }
}
