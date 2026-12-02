package p120h;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p004B.C0031a;
import p019E2.C0197c;
import p025G0.C0237b;
import p055P.AbstractC0508C;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p055P.C0529Y;
import p092a.AbstractC0979a;
import p116g.AbstractC1399a;
import p134l.C1570i;
import p134l.C1571j;
import p141n.C1820c1;
import p141n.InterfaceC1821d;
import p141n.InterfaceC1837i0;

/* renamed from: h.N */
/* loaded from: classes.dex */
public final class C1421N extends AbstractC0979a implements InterfaceC1821d {

    /* renamed from: E */
    public static final AccelerateInterpolator f5242E = new AccelerateInterpolator();

    /* renamed from: F */
    public static final DecelerateInterpolator f5243F = new DecelerateInterpolator();

    /* renamed from: A */
    public boolean f5244A;

    /* renamed from: B */
    public final C1419L f5245B;

    /* renamed from: C */
    public final C1419L f5246C;

    /* renamed from: D */
    public final C0031a f5247D;

    /* renamed from: g */
    public Context f5248g;

    /* renamed from: h */
    public Context f5249h;

    /* renamed from: i */
    public ActionBarOverlayLayout f5250i;

    /* renamed from: j */
    public ActionBarContainer f5251j;

    /* renamed from: k */
    public InterfaceC1837i0 f5252k;

    /* renamed from: l */
    public ActionBarContextView f5253l;

    /* renamed from: m */
    public final View f5254m;

    /* renamed from: n */
    public boolean f5255n;

    /* renamed from: o */
    public C1420M f5256o;

    /* renamed from: p */
    public C1420M f5257p;

    /* renamed from: q */
    public C0197c f5258q;

    /* renamed from: r */
    public boolean f5259r;

    /* renamed from: s */
    public final ArrayList f5260s;

    /* renamed from: t */
    public int f5261t;

    /* renamed from: u */
    public boolean f5262u;

    /* renamed from: v */
    public boolean f5263v;

    /* renamed from: w */
    public boolean f5264w;

    /* renamed from: x */
    public boolean f5265x;

    /* renamed from: y */
    public C1571j f5266y;

    /* renamed from: z */
    public boolean f5267z;

    public C1421N(Activity activity, boolean z2) {
        new ArrayList();
        this.f5260s = new ArrayList();
        this.f5261t = 0;
        this.f5262u = true;
        this.f5265x = true;
        this.f5245B = new C1419L(this, 0);
        this.f5246C = new C1419L(this, 1);
        this.f5247D = new C0031a(27, this);
        View decorView = activity.getWindow().getDecorView();
        m3373g0(decorView);
        if (z2) {
            return;
        }
        this.f5254m = decorView.findViewById(R.id.content);
    }

    /* renamed from: e0 */
    public final void m3371e0(boolean z2) {
        C0529Y m2107i;
        C0529Y c0529y;
        if (z2) {
            if (!this.f5264w) {
                this.f5264w = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f5250i;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                m3376j0(false);
            }
        } else if (this.f5264w) {
            this.f5264w = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f5250i;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            m3376j0(false);
        }
        if (!this.f5251j.isLaidOut()) {
            if (z2) {
                ((C1820c1) this.f5252k).f6314a.setVisibility(4);
                this.f5253l.setVisibility(0);
                return;
            } else {
                ((C1820c1) this.f5252k).f6314a.setVisibility(0);
                this.f5253l.setVisibility(8);
                return;
            }
        }
        if (z2) {
            C1820c1 c1820c1 = (C1820c1) this.f5252k;
            m2107i = AbstractC0521P.m1213a(c1820c1.f6314a);
            m2107i.m1239a(0.0f);
            m2107i.m1241c(100L);
            m2107i.m1242d(new C1570i(c1820c1, 4));
            c0529y = this.f5253l.m2107i(0, 200L);
        } else {
            C1820c1 c1820c12 = (C1820c1) this.f5252k;
            C0529Y m1213a = AbstractC0521P.m1213a(c1820c12.f6314a);
            m1213a.m1239a(1.0f);
            m1213a.m1241c(200L);
            m1213a.m1242d(new C1570i(c1820c12, 0));
            m2107i = this.f5253l.m2107i(8, 100L);
            c0529y = m1213a;
        }
        C1571j c1571j = new C1571j();
        ArrayList arrayList = c1571j.f5598a;
        arrayList.add(m2107i);
        View view = (View) m2107i.f1930a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) c0529y.f1930a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(c0529y);
        c1571j.m3524b();
    }

    /* renamed from: f0 */
    public final Context m3372f0() {
        if (this.f5249h == null) {
            TypedValue typedValue = new TypedValue();
            this.f5248g.getTheme().resolveAttribute(com.jarvis.assistant.R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f5249h = new ContextThemeWrapper(this.f5248g, i);
            } else {
                this.f5249h = this.f5248g;
            }
        }
        return this.f5249h;
    }

    /* renamed from: g0 */
    public final void m3373g0(View view) {
        InterfaceC1837i0 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.jarvis.assistant.R.id.decor_content_parent);
        this.f5250i = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(com.jarvis.assistant.R.id.action_bar);
        if (findViewById instanceof InterfaceC1837i0) {
            wrapper = (InterfaceC1837i0) findViewById;
        } else {
            if (!(findViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById != null ? findViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) findViewById).getWrapper();
        }
        this.f5252k = wrapper;
        this.f5253l = (ActionBarContextView) view.findViewById(com.jarvis.assistant.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.jarvis.assistant.R.id.action_bar_container);
        this.f5251j = actionBarContainer;
        InterfaceC1837i0 interfaceC1837i0 = this.f5252k;
        if (interfaceC1837i0 == null || this.f5253l == null || actionBarContainer == null) {
            throw new IllegalStateException(C1421N.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((C1820c1) interfaceC1837i0).f6314a.getContext();
        this.f5248g = context;
        if ((((C1820c1) this.f5252k).f6315b & 4) != 0) {
            this.f5255n = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.f5252k.getClass();
        m3375i0(context.getResources().getBoolean(com.jarvis.assistant.R.bool.abc_action_bar_embed_tabs));
        TypedArray obtainStyledAttributes = this.f5248g.obtainStyledAttributes(null, AbstractC1399a.f5103a, com.jarvis.assistant.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f5250i;
            if (!actionBarOverlayLayout2.f3336h) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f5244A = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f5251j;
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            AbstractC0510E.m1160s(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: h0 */
    public final void m3374h0(boolean z2) {
        if (this.f5255n) {
            return;
        }
        int i = z2 ? 4 : 0;
        C1820c1 c1820c1 = (C1820c1) this.f5252k;
        int i3 = c1820c1.f6315b;
        this.f5255n = true;
        c1820c1.m4080a((i & 4) | (i3 & (-5)));
    }

    /* renamed from: i0 */
    public final void m3375i0(boolean z2) {
        if (z2) {
            this.f5251j.setTabContainer(null);
            ((C1820c1) this.f5252k).getClass();
        } else {
            ((C1820c1) this.f5252k).getClass();
            this.f5251j.setTabContainer(null);
        }
        this.f5252k.getClass();
        ((C1820c1) this.f5252k).f6314a.setCollapsible(false);
        this.f5250i.setHasNonEmbeddedTabs(false);
    }

    /* renamed from: j0 */
    public final void m3376j0(boolean z2) {
        boolean z3 = this.f5264w || !this.f5263v;
        View view = this.f5254m;
        C0031a c0031a = this.f5247D;
        if (!z3) {
            if (this.f5265x) {
                this.f5265x = false;
                C1571j c1571j = this.f5266y;
                if (c1571j != null) {
                    c1571j.m3523a();
                }
                int i = this.f5261t;
                C1419L c1419l = this.f5245B;
                if (i != 0 || (!this.f5267z && !z2)) {
                    c1419l.mo1244a();
                    return;
                }
                this.f5251j.setAlpha(1.0f);
                this.f5251j.setTransitioning(true);
                C1571j c1571j2 = new C1571j();
                float f3 = -this.f5251j.getHeight();
                if (z2) {
                    this.f5251j.getLocationInWindow(new int[]{0, 0});
                    f3 -= r12[1];
                }
                C0529Y m1213a = AbstractC0521P.m1213a(this.f5251j);
                m1213a.m1243e(f3);
                View view2 = (View) m1213a.f1930a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(c0031a != null ? new C0237b(c0031a, view2) : null);
                }
                boolean z4 = c1571j2.f5602e;
                ArrayList arrayList = c1571j2.f5598a;
                if (!z4) {
                    arrayList.add(m1213a);
                }
                if (this.f5262u && view != null) {
                    C0529Y m1213a2 = AbstractC0521P.m1213a(view);
                    m1213a2.m1243e(f3);
                    if (!c1571j2.f5602e) {
                        arrayList.add(m1213a2);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = f5242E;
                boolean z5 = c1571j2.f5602e;
                if (!z5) {
                    c1571j2.f5600c = accelerateInterpolator;
                }
                if (!z5) {
                    c1571j2.f5599b = 250L;
                }
                if (!z5) {
                    c1571j2.f5601d = c1419l;
                }
                this.f5266y = c1571j2;
                c1571j2.m3524b();
                return;
            }
            return;
        }
        if (this.f5265x) {
            return;
        }
        this.f5265x = true;
        C1571j c1571j3 = this.f5266y;
        if (c1571j3 != null) {
            c1571j3.m3523a();
        }
        this.f5251j.setVisibility(0);
        int i3 = this.f5261t;
        C1419L c1419l2 = this.f5246C;
        if (i3 == 0 && (this.f5267z || z2)) {
            this.f5251j.setTranslationY(0.0f);
            float f4 = -this.f5251j.getHeight();
            if (z2) {
                this.f5251j.getLocationInWindow(new int[]{0, 0});
                f4 -= r12[1];
            }
            this.f5251j.setTranslationY(f4);
            C1571j c1571j4 = new C1571j();
            C0529Y m1213a3 = AbstractC0521P.m1213a(this.f5251j);
            m1213a3.m1243e(0.0f);
            View view3 = (View) m1213a3.f1930a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(c0031a != null ? new C0237b(c0031a, view3) : null);
            }
            boolean z6 = c1571j4.f5602e;
            ArrayList arrayList2 = c1571j4.f5598a;
            if (!z6) {
                arrayList2.add(m1213a3);
            }
            if (this.f5262u && view != null) {
                view.setTranslationY(f4);
                C0529Y m1213a4 = AbstractC0521P.m1213a(view);
                m1213a4.m1243e(0.0f);
                if (!c1571j4.f5602e) {
                    arrayList2.add(m1213a4);
                }
            }
            DecelerateInterpolator decelerateInterpolator = f5243F;
            boolean z7 = c1571j4.f5602e;
            if (!z7) {
                c1571j4.f5600c = decelerateInterpolator;
            }
            if (!z7) {
                c1571j4.f5599b = 250L;
            }
            if (!z7) {
                c1571j4.f5601d = c1419l2;
            }
            this.f5266y = c1571j4;
            c1571j4.m3524b();
        } else {
            this.f5251j.setAlpha(1.0f);
            this.f5251j.setTranslationY(0.0f);
            if (this.f5262u && view != null) {
                view.setTranslationY(0.0f);
            }
            c1419l2.mo1244a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f5250i;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            AbstractC0508C.m1141c(actionBarOverlayLayout);
        }
    }

    public C1421N(Dialog dialog) {
        new ArrayList();
        this.f5260s = new ArrayList();
        this.f5261t = 0;
        this.f5262u = true;
        this.f5265x = true;
        this.f5245B = new C1419L(this, 0);
        this.f5246C = new C1419L(this, 1);
        this.f5247D = new C0031a(27, this);
        m3373g0(dialog.getWindow().getDecorView());
    }
}
