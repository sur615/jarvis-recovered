package com.google.android.material.sidesheet;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.jarvis.assistant.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p001A0.AbstractC0001a;
import p004B.AbstractC0032b;
import p004B.C0035e;
import p009C0.C0079a;
import p010C1.AbstractC0087a;
import p017E0.C0177d;
import p017E0.C0182i;
import p020F.RunnableC0212o;
import p040K2.AbstractC0407d;
import p043L1.C0431b;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p056P0.C0590i;
import p056P0.C0591j;
import p056P0.InterfaceC0583b;
import p059Q.C0614d;
import p059Q.InterfaceC0628r;
import p075U0.C0748a;
import p075U0.C0754g;
import p075U0.C0757j;
import p078V0.C0795a;
import p078V0.C0798d;
import p086Y.C0919e;
import p096b.C1107b;
import p113f0.C1393a;
import p188z0.AbstractC2397a;

/* loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends AbstractC0032b implements InterfaceC0583b {

    /* renamed from: a */
    public AbstractC0407d f4294a;

    /* renamed from: b */
    public final C0754g f4295b;

    /* renamed from: c */
    public final ColorStateList f4296c;

    /* renamed from: d */
    public final C0757j f4297d;

    /* renamed from: e */
    public final C0182i f4298e;

    /* renamed from: f */
    public final float f4299f;

    /* renamed from: g */
    public final boolean f4300g;

    /* renamed from: h */
    public int f4301h;

    /* renamed from: i */
    public C0919e f4302i;

    /* renamed from: j */
    public boolean f4303j;

    /* renamed from: k */
    public final float f4304k;

    /* renamed from: l */
    public int f4305l;

    /* renamed from: m */
    public int f4306m;

    /* renamed from: n */
    public int f4307n;

    /* renamed from: o */
    public int f4308o;

    /* renamed from: p */
    public WeakReference f4309p;

    /* renamed from: q */
    public WeakReference f4310q;

    /* renamed from: r */
    public final int f4311r;

    /* renamed from: s */
    public VelocityTracker f4312s;

    /* renamed from: t */
    public C0591j f4313t;

    /* renamed from: u */
    public int f4314u;

    /* renamed from: v */
    public final LinkedHashSet f4315v;

    /* renamed from: w */
    public final C0177d f4316w;

    public SideSheetBehavior() {
        this.f4298e = new C0182i(this);
        this.f4300g = true;
        this.f4301h = 5;
        this.f4304k = 0.1f;
        this.f4311r = -1;
        this.f4315v = new LinkedHashSet();
        this.f4316w = new C0177d(this, 1);
    }

    @Override // p056P0.InterfaceC0583b
    /* renamed from: a */
    public final void mo1356a(C1107b c1107b) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C0591j c0591j = this.f4313t;
        if (c0591j == null) {
            return;
        }
        AbstractC0407d abstractC0407d = this.f4294a;
        int i = 5;
        if (abstractC0407d != null && abstractC0407d.mo906O() != 0) {
            i = 3;
        }
        if (c0591j.f2034f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        C1107b c1107b2 = c0591j.f2034f;
        c0591j.f2034f = c1107b;
        if (c1107b2 != null) {
            c0591j.m1374a(c1107b.f3837c, c1107b.f3838d == 0, i);
        }
        WeakReference weakReference = this.f4309p;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.f4309p.get();
        WeakReference weakReference2 = this.f4310q;
        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
        if (view2 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) == null) {
            return;
        }
        this.f4294a.mo918r0(marginLayoutParams, (int) ((view.getScaleX() * this.f4305l) + this.f4308o));
        view2.requestLayout();
    }

    @Override // p056P0.InterfaceC0583b
    /* renamed from: b */
    public final void mo1357b() {
        int i;
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        C0591j c0591j = this.f4313t;
        if (c0591j == null) {
            return;
        }
        C1107b c1107b = c0591j.f2034f;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        c0591j.f2034f = null;
        int i3 = 5;
        if (c1107b == null || Build.VERSION.SDK_INT < 34) {
            m2630v(5);
            return;
        }
        AbstractC0407d abstractC0407d = this.f4294a;
        if (abstractC0407d != null && abstractC0407d.mo906O() != 0) {
            i3 = 3;
        }
        C0079a c0079a = new C0079a(4, this);
        WeakReference weakReference = this.f4310q;
        final View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            final int mo898D = this.f4294a.mo898D(marginLayoutParams);
            animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: V0.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SideSheetBehavior.this.f4294a.mo918r0(marginLayoutParams, AbstractC0001a.m2c(mo898D, 0, valueAnimator.getAnimatedFraction()));
                    view.requestLayout();
                }
            };
        }
        boolean z2 = c1107b.f3838d == 0;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        View view2 = c0591j.f2030b;
        boolean z3 = (Gravity.getAbsoluteGravity(i3, view2.getLayoutDirection()) & 3) == 3;
        float scaleX = view2.getScaleX() * view2.getWidth();
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            i = z3 ? marginLayoutParams2.leftMargin : marginLayoutParams2.rightMargin;
        } else {
            i = 0;
        }
        float f3 = scaleX + i;
        Property property = View.TRANSLATION_X;
        if (z3) {
            f3 = -f3;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, f3);
        if (animatorUpdateListener != null) {
            ofFloat.addUpdateListener(animatorUpdateListener);
        }
        ofFloat.setInterpolator(new C1393a(1));
        ofFloat.setDuration(AbstractC0001a.m2c(c0591j.f2031c, c0591j.f2032d, c1107b.f3837c));
        ofFloat.addListener(new C0590i(c0591j, z2, i3));
        ofFloat.addListener(c0079a);
        ofFloat.start();
    }

    @Override // p056P0.InterfaceC0583b
    /* renamed from: c */
    public final void mo1358c(C1107b c1107b) {
        C0591j c0591j = this.f4313t;
        if (c0591j == null) {
            return;
        }
        c0591j.f2034f = c1107b;
    }

    @Override // p056P0.InterfaceC0583b
    /* renamed from: d */
    public final void mo1359d() {
        C0591j c0591j = this.f4313t;
        if (c0591j == null) {
            return;
        }
        if (c0591j.f2034f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        C1107b c1107b = c0591j.f2034f;
        c0591j.f2034f = null;
        if (c1107b == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        View view = c0591j.f2030b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(c0591j.f2033e);
        animatorSet.start();
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: g */
    public final void mo110g(C0035e c0035e) {
        this.f4309p = null;
        this.f4302i = null;
        this.f4313t = null;
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: i */
    public final void mo112i() {
        this.f4309p = null;
        this.f4302i = null;
        this.f4313t = null;
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: j */
    public final boolean mo113j(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        C0919e c0919e;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && AbstractC0521P.m1216d(view) == null) || !this.f4300g) {
            this.f4303j = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.f4312s) != null) {
            velocityTracker.recycle();
            this.f4312s = null;
        }
        if (this.f4312s == null) {
            this.f4312s = VelocityTracker.obtain();
        }
        this.f4312s.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f4314u = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f4303j) {
            this.f4303j = false;
            return false;
        }
        return (this.f4303j || (c0919e = this.f4302i) == null || !c0919e.m1884p(motionEvent)) ? false : true;
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: k */
    public final boolean mo114k(CoordinatorLayout coordinatorLayout, View view, int i) {
        View view2;
        View view3;
        int i3;
        View findViewById;
        int i4 = 0;
        int i5 = 1;
        C0754g c0754g = this.f4295b;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.f4309p == null) {
            this.f4309p = new WeakReference(view);
            this.f4313t = new C0591j(view);
            if (c0754g != null) {
                view.setBackground(c0754g);
                float f3 = this.f4299f;
                if (f3 == -1.0f) {
                    f3 = AbstractC0510E.m1150i(view);
                }
                c0754g.m1645k(f3);
            } else {
                ColorStateList colorStateList = this.f4296c;
                if (colorStateList != null) {
                    AbstractC0510E.m1158q(view, colorStateList);
                }
            }
            int i6 = this.f4301h == 5 ? 4 : 0;
            if (view.getVisibility() != i6) {
                view.setVisibility(i6);
            }
            m2634z();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            if (AbstractC0521P.m1216d(view) == null) {
                AbstractC0521P.m1225m(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i7 = Gravity.getAbsoluteGravity(((C0035e) view.getLayoutParams()).f99c, i) == 3 ? 1 : 0;
        AbstractC0407d abstractC0407d = this.f4294a;
        if (abstractC0407d == null || abstractC0407d.mo906O() != i7) {
            C0757j c0757j = this.f4297d;
            C0035e c0035e = null;
            if (i7 == 0) {
                this.f4294a = new C0795a(this, i5);
                if (c0757j != null) {
                    WeakReference weakReference = this.f4309p;
                    if (weakReference != null && (view3 = (View) weakReference.get()) != null && (view3.getLayoutParams() instanceof C0035e)) {
                        c0035e = (C0035e) view3.getLayoutParams();
                    }
                    if (c0035e == null || ((ViewGroup.MarginLayoutParams) c0035e).rightMargin <= 0) {
                        C0431b m1656e = c0757j.m1656e();
                        m1656e.f1526f = new C0748a(0.0f);
                        m1656e.f1527g = new C0748a(0.0f);
                        C0757j m1025a = m1656e.m1025a();
                        if (c0754g != null) {
                            c0754g.setShapeAppearanceModel(m1025a);
                        }
                    }
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalArgumentException(AbstractC0087a.m238k(i7, "Invalid sheet edge position value: ", ". Must be 0 or 1."));
                }
                this.f4294a = new C0795a(this, i4);
                if (c0757j != null) {
                    WeakReference weakReference2 = this.f4309p;
                    if (weakReference2 != null && (view2 = (View) weakReference2.get()) != null && (view2.getLayoutParams() instanceof C0035e)) {
                        c0035e = (C0035e) view2.getLayoutParams();
                    }
                    if (c0035e == null || ((ViewGroup.MarginLayoutParams) c0035e).leftMargin <= 0) {
                        C0431b m1656e2 = c0757j.m1656e();
                        m1656e2.f1525e = new C0748a(0.0f);
                        m1656e2.f1528h = new C0748a(0.0f);
                        C0757j m1025a2 = m1656e2.m1025a();
                        if (c0754g != null) {
                            c0754g.setShapeAppearanceModel(m1025a2);
                        }
                    }
                }
            }
        }
        if (this.f4302i == null) {
            this.f4302i = new C0919e(coordinatorLayout.getContext(), coordinatorLayout, this.f4316w);
        }
        int mo904M = this.f4294a.mo904M(view);
        coordinatorLayout.m2166q(view, i);
        this.f4306m = coordinatorLayout.getWidth();
        this.f4307n = this.f4294a.mo905N(coordinatorLayout);
        this.f4305l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f4308o = marginLayoutParams != null ? this.f4294a.mo913f(marginLayoutParams) : 0;
        int i8 = this.f4301h;
        if (i8 == 1 || i8 == 2) {
            i4 = mo904M - this.f4294a.mo904M(view);
        } else if (i8 != 3) {
            if (i8 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.f4301h);
            }
            i4 = this.f4294a.mo901I();
        }
        view.offsetLeftAndRight(i4);
        if (this.f4310q == null && (i3 = this.f4311r) != -1 && (findViewById = coordinatorLayout.findViewById(i3)) != null) {
            this.f4310q = new WeakReference(findViewById);
        }
        Iterator it = this.f4315v.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
        }
        return true;
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: l */
    public final boolean mo115l(CoordinatorLayout coordinatorLayout, View view, int i, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i4, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: q */
    public final void mo120q(View view, Parcelable parcelable) {
        int i = ((C0798d) parcelable).f2613d;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.f4301h = i;
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: r */
    public final Parcelable mo121r(View view) {
        return new C0798d(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: u */
    public final boolean mo124u(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f4301h == 1 && actionMasked == 0) {
            return true;
        }
        if (m2632x()) {
            this.f4302i.m1878j(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.f4312s) != null) {
            velocityTracker.recycle();
            this.f4312s = null;
        }
        if (this.f4312s == null) {
            this.f4312s = VelocityTracker.obtain();
        }
        this.f4312s.addMovement(motionEvent);
        if (m2632x() && actionMasked == 2 && !this.f4303j && m2632x()) {
            float abs = Math.abs(this.f4314u - motionEvent.getX());
            C0919e c0919e = this.f4302i;
            if (abs > c0919e.f3091b) {
                c0919e.m1870b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f4303j;
    }

    /* renamed from: v */
    public final void m2630v(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(AbstractC0087a.m243p(new StringBuilder("STATE_"), i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference weakReference = this.f4309p;
        if (weakReference == null || weakReference.get() == null) {
            m2631w(i);
            return;
        }
        View view = (View) this.f4309p.get();
        RunnableC0212o runnableC0212o = new RunnableC0212o(i, 1, this);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            if (view.isAttachedToWindow()) {
                view.post(runnableC0212o);
                return;
            }
        }
        runnableC0212o.run();
    }

    /* renamed from: w */
    public final void m2631w(int i) {
        View view;
        if (this.f4301h == i) {
            return;
        }
        this.f4301h = i;
        WeakReference weakReference = this.f4309p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i3 = this.f4301h == 5 ? 4 : 0;
        if (view.getVisibility() != i3) {
            view.setVisibility(i3);
        }
        Iterator it = this.f4315v.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        m2634z();
    }

    /* renamed from: x */
    public final boolean m2632x() {
        return this.f4302i != null && (this.f4300g || this.f4301h == 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002d, code lost:
    
        if (r1.m1883o(r0, r3.getTop()) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004d, code lost:
    
        m2631w(2);
        r2.f4298e.m427a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r3 != false) goto L24;
     */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2633y(View view, int i, boolean z2) {
        int mo900H;
        if (i == 3) {
            mo900H = this.f4294a.mo900H();
        } else {
            if (i != 5) {
                throw new IllegalArgumentException(AbstractC0087a.m237j(i, "Invalid state to get outer edge offset: "));
            }
            mo900H = this.f4294a.mo901I();
        }
        C0919e c0919e = this.f4302i;
        if (c0919e != null) {
            if (!z2) {
                int top = view.getTop();
                c0919e.f3107r = view;
                c0919e.f3092c = -1;
                boolean m1876h = c0919e.m1876h(mo900H, top, 0, 0);
                if (!m1876h && c0919e.f3090a == 0 && c0919e.f3107r != null) {
                    c0919e.f3107r = null;
                }
            }
        }
        m2631w(i);
    }

    /* renamed from: z */
    public final void m2634z() {
        View view;
        WeakReference weakReference = this.f4309p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        AbstractC0521P.m1221i(view, 262144);
        AbstractC0521P.m1219g(view, 0);
        AbstractC0521P.m1221i(view, 1048576);
        AbstractC0521P.m1219g(view, 0);
        final int i = 5;
        if (this.f4301h != 5) {
            AbstractC0521P.m1222j(view, C0614d.f2140j, new InterfaceC0628r() { // from class: V0.b
                @Override // p059Q.InterfaceC0628r
                /* renamed from: c */
                public final boolean mo88c(View view2) {
                    SideSheetBehavior.this.m2630v(i);
                    return true;
                }
            });
        }
        final int i3 = 3;
        if (this.f4301h != 3) {
            AbstractC0521P.m1222j(view, C0614d.f2138h, new InterfaceC0628r() { // from class: V0.b
                @Override // p059Q.InterfaceC0628r
                /* renamed from: c */
                public final boolean mo88c(View view2) {
                    SideSheetBehavior.this.m2630v(i3);
                    return true;
                }
            });
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        this.f4298e = new C0182i(this);
        this.f4300g = true;
        this.f4301h = 5;
        this.f4304k = 0.1f;
        this.f4311r = -1;
        this.f4315v = new LinkedHashSet();
        this.f4316w = new C0177d(this, 1);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2397a.f8064A);
        if (obtainStyledAttributes.hasValue(3)) {
            this.f4296c = AbstractC0407d.m859B(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(6)) {
            this.f4297d = C0757j.m1653b(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).m1025a();
        }
        if (obtainStyledAttributes.hasValue(5)) {
            int resourceId = obtainStyledAttributes.getResourceId(5, -1);
            this.f4311r = resourceId;
            WeakReference weakReference = this.f4310q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f4310q = null;
            WeakReference weakReference2 = this.f4309p;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                    if (view.isLaidOut()) {
                        view.requestLayout();
                    }
                }
            }
        }
        C0757j c0757j = this.f4297d;
        if (c0757j != null) {
            C0754g c0754g = new C0754g(c0757j);
            this.f4295b = c0754g;
            c0754g.m1643i(context);
            ColorStateList colorStateList = this.f4296c;
            if (colorStateList != null) {
                this.f4295b.m1646l(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f4295b.setTint(typedValue.data);
            }
        }
        this.f4299f = obtainStyledAttributes.getDimension(2, -1.0f);
        this.f4300g = obtainStyledAttributes.getBoolean(4, true);
        obtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
