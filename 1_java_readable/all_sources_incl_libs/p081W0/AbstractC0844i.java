package p081W0;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.jarvis.assistant.R;
import java.util.List;
import java.util.WeakHashMap;
import p001A0.AbstractC0001a;
import p004B.C0035e;
import p004B.C0040j;
import p017E0.C0184k;
import p040K2.AbstractC0407d;
import p052O0.AbstractC0496k;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p070S2.AbstractC0730a;
import p113f0.C1393a;

/* renamed from: W0.i */
/* loaded from: classes.dex */
public abstract class AbstractC0844i {

    /* renamed from: a */
    public final int f2705a;

    /* renamed from: b */
    public final int f2706b;

    /* renamed from: c */
    public final int f2707c;

    /* renamed from: d */
    public final TimeInterpolator f2708d;

    /* renamed from: e */
    public final TimeInterpolator f2709e;

    /* renamed from: f */
    public final TimeInterpolator f2710f;

    /* renamed from: g */
    public final ViewGroup f2711g;

    /* renamed from: h */
    public final Context f2712h;

    /* renamed from: i */
    public final AbstractC0843h f2713i;

    /* renamed from: j */
    public final SnackbarContentLayout f2714j;

    /* renamed from: k */
    public int f2715k;

    /* renamed from: l */
    public ViewOnAttachStateChangeListenerC0842g f2716l;

    /* renamed from: n */
    public int f2718n;

    /* renamed from: o */
    public int f2719o;

    /* renamed from: p */
    public int f2720p;

    /* renamed from: q */
    public int f2721q;

    /* renamed from: r */
    public int f2722r;

    /* renamed from: s */
    public int f2723s;

    /* renamed from: t */
    public boolean f2724t;

    /* renamed from: u */
    public final AccessibilityManager f2725u;

    /* renamed from: w */
    public static final C1393a f2701w = AbstractC0001a.f3b;

    /* renamed from: x */
    public static final LinearInterpolator f2702x = AbstractC0001a.f2a;

    /* renamed from: y */
    public static final C1393a f2703y = AbstractC0001a.f5d;

    /* renamed from: A */
    public static final int[] f2699A = {R.attr.snackbarStyle};

    /* renamed from: B */
    public static final String f2700B = AbstractC0844i.class.getSimpleName();

    /* renamed from: z */
    public static final Handler f2704z = new Handler(Looper.getMainLooper(), new C0838c());

    /* renamed from: m */
    public final RunnableC0839d f2717m = new RunnableC0839d(this, 0);

    /* renamed from: v */
    public final C0841f f2726v = new C0841f(this);

    public AbstractC0844i(Context context, ViewGroup viewGroup, SnackbarContentLayout snackbarContentLayout, SnackbarContentLayout snackbarContentLayout2) {
        if (snackbarContentLayout == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (snackbarContentLayout2 == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.f2711g = viewGroup;
        this.f2714j = snackbarContentLayout2;
        this.f2712h = context;
        AbstractC0496k.m1117c(context, AbstractC0496k.f1866a, "Theme.AppCompat");
        LayoutInflater from = LayoutInflater.from(context);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f2699A);
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        AbstractC0843h abstractC0843h = (AbstractC0843h) from.inflate(resourceId != -1 ? R.layout.mtrl_layout_snackbar : R.layout.design_layout_snackbar, viewGroup, false);
        this.f2713i = abstractC0843h;
        abstractC0843h.setBaseTransientBottomBar(this);
        float actionTextColorAlpha = abstractC0843h.getActionTextColorAlpha();
        if (actionTextColorAlpha != 1.0f) {
            snackbarContentLayout.f4319c.setTextColor(AbstractC0730a.m1559F(AbstractC0730a.m1596x(snackbarContentLayout, R.attr.colorSurface), snackbarContentLayout.f4319c.getCurrentTextColor(), actionTextColorAlpha));
        }
        snackbarContentLayout.setMaxInlineActionWidth(abstractC0843h.getMaxInlineActionWidth());
        abstractC0843h.addView(snackbarContentLayout);
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        abstractC0843h.setAccessibilityLiveRegion(1);
        abstractC0843h.setImportantForAccessibility(1);
        abstractC0843h.setFitsSystemWindows(true);
        AbstractC0510E.m1162u(abstractC0843h, new C0840e(this));
        AbstractC0521P.m1224l(abstractC0843h, new C0184k(4, this));
        this.f2725u = (AccessibilityManager) context.getSystemService("accessibility");
        this.f2707c = AbstractC0407d.m876j0(context, R.attr.motionDurationLong2, 250);
        this.f2705a = AbstractC0407d.m876j0(context, R.attr.motionDurationLong2, 150);
        this.f2706b = AbstractC0407d.m876j0(context, R.attr.motionDurationMedium1, 75);
        this.f2708d = AbstractC0407d.m878k0(context, R.attr.motionEasingEmphasizedInterpolator, f2702x);
        this.f2710f = AbstractC0407d.m878k0(context, R.attr.motionEasingEmphasizedInterpolator, f2703y);
        this.f2709e = AbstractC0407d.m878k0(context, R.attr.motionEasingEmphasizedInterpolator, f2701w);
    }

    /* renamed from: a */
    public final void m1730a(int i) {
        C0040j m126r = C0040j.m126r();
        C0841f c0841f = this.f2726v;
        synchronized (m126r.f117b) {
            try {
                if (m126r.m155u(c0841f)) {
                    m126r.m141e((C0847l) m126r.f119d, i);
                } else {
                    C0847l c0847l = (C0847l) m126r.f120e;
                    if (c0847l != null && c0847l.f2730a.get() == c0841f) {
                        m126r.m141e((C0847l) m126r.f120e, i);
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: b */
    public final View m1731b() {
        ViewOnAttachStateChangeListenerC0842g viewOnAttachStateChangeListenerC0842g = this.f2716l;
        if (viewOnAttachStateChangeListenerC0842g == null) {
            return null;
        }
        return (View) viewOnAttachStateChangeListenerC0842g.f2686c.get();
    }

    /* renamed from: c */
    public final void m1732c() {
        C0040j m126r = C0040j.m126r();
        C0841f c0841f = this.f2726v;
        synchronized (m126r.f117b) {
            try {
                if (m126r.m155u(c0841f)) {
                    m126r.f119d = null;
                    if (((C0847l) m126r.f120e) != null) {
                        m126r.m135I();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ViewParent parent = this.f2713i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f2713i);
        }
    }

    /* renamed from: d */
    public final void m1733d() {
        C0040j m126r = C0040j.m126r();
        C0841f c0841f = this.f2726v;
        synchronized (m126r.f117b) {
            try {
                if (m126r.m155u(c0841f)) {
                    m126r.m134H((C0847l) m126r.f119d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: e */
    public final void m1734e() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        boolean z2 = true;
        AccessibilityManager accessibilityManager = this.f2725u;
        if (accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) {
            z2 = false;
        }
        AbstractC0843h abstractC0843h = this.f2713i;
        if (z2) {
            abstractC0843h.post(new RunnableC0839d(this, 2));
            return;
        }
        if (abstractC0843h.getParent() != null) {
            abstractC0843h.setVisibility(0);
        }
        m1733d();
    }

    /* renamed from: f */
    public final void m1735f() {
        AbstractC0843h abstractC0843h = this.f2713i;
        ViewGroup.LayoutParams layoutParams = abstractC0843h.getLayoutParams();
        boolean z2 = layoutParams instanceof ViewGroup.MarginLayoutParams;
        String str = f2700B;
        if (!z2) {
            Log.w(str, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (abstractC0843h.f2697k == null) {
            Log.w(str, "Unable to update margins because original view margins are not set");
            return;
        }
        if (abstractC0843h.getParent() == null) {
            return;
        }
        int i = m1731b() != null ? this.f2721q : this.f2718n;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Rect rect = abstractC0843h.f2697k;
        int i3 = rect.bottom + i;
        int i4 = rect.left + this.f2719o;
        int i5 = rect.right + this.f2720p;
        int i6 = rect.top;
        boolean z3 = (marginLayoutParams.bottomMargin == i3 && marginLayoutParams.leftMargin == i4 && marginLayoutParams.rightMargin == i5 && marginLayoutParams.topMargin == i6) ? false : true;
        if (z3) {
            marginLayoutParams.bottomMargin = i3;
            marginLayoutParams.leftMargin = i4;
            marginLayoutParams.rightMargin = i5;
            marginLayoutParams.topMargin = i6;
            abstractC0843h.requestLayout();
        }
        if ((z3 || this.f2723s != this.f2722r) && Build.VERSION.SDK_INT >= 29 && this.f2722r > 0) {
            ViewGroup.LayoutParams layoutParams2 = abstractC0843h.getLayoutParams();
            if ((layoutParams2 instanceof C0035e) && (((C0035e) layoutParams2).f97a instanceof SwipeDismissBehavior)) {
                RunnableC0839d runnableC0839d = this.f2717m;
                abstractC0843h.removeCallbacks(runnableC0839d);
                abstractC0843h.post(runnableC0839d);
            }
        }
    }
}
