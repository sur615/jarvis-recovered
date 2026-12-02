package p120h;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.jarvis.assistant.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p016E.AbstractC0172b;
import p024G.C0228c;
import p055P.AbstractC0508C;
import p055P.AbstractC0511F;
import p055P.AbstractC0521P;
import p055P.AbstractC0558n0;
import p055P.C0552k0;
import p055P.C0554l0;
import p055P.C0556m0;
import p055P.C0574v0;
import p055P.InterfaceC0561p;
import p138m.InterfaceC1679x;
import p138m.MenuC1668m;
import p141n.AbstractC1832g1;
import p141n.AbstractC1835h1;
import p141n.InterfaceC1831g0;

/* renamed from: h.r */
/* loaded from: classes.dex */
public final class C1439r implements InterfaceC0561p, InterfaceC1831g0, InterfaceC1679x {

    /* renamed from: b */
    public final /* synthetic */ int f5349b;

    /* renamed from: c */
    public final /* synthetic */ LayoutInflaterFactory2C1409B f5350c;

    public /* synthetic */ C1439r(LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B, int i) {
        this.f5349b = i;
        this.f5350c = layoutInflaterFactory2C1409B;
    }

    @Override // p138m.InterfaceC1679x
    /* renamed from: a */
    public void mo3396a(MenuC1668m menuC1668m, boolean z2) {
        C1408A c1408a;
        switch (this.f5349b) {
            case 2:
                this.f5350c.m3342q(menuC1668m);
                break;
            default:
                MenuC1668m mo3737k = menuC1668m.mo3737k();
                int i = 0;
                boolean z3 = mo3737k != menuC1668m;
                if (z3) {
                    menuC1668m = mo3737k;
                }
                LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = this.f5350c;
                C1408A[] c1408aArr = layoutInflaterFactory2C1409B.f5175M;
                int length = c1408aArr != null ? c1408aArr.length : 0;
                while (true) {
                    if (i >= length) {
                        c1408a = null;
                    } else {
                        c1408a = c1408aArr[i];
                        if (c1408a == null || c1408a.f5151h != menuC1668m) {
                            i++;
                        }
                    }
                }
                if (c1408a != null) {
                    if (!z3) {
                        layoutInflaterFactory2C1409B.m3343r(c1408a, z2);
                        break;
                    } else {
                        layoutInflaterFactory2C1409B.m3341p(c1408a.f5144a, c1408a, mo3737k);
                        layoutInflaterFactory2C1409B.m3343r(c1408a, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // p138m.InterfaceC1679x
    /* renamed from: b */
    public boolean mo3397b(MenuC1668m menuC1668m) {
        Window.Callback callback;
        switch (this.f5349b) {
            case 2:
                Window.Callback callback2 = this.f5350c.f5199m.getCallback();
                if (callback2 != null) {
                    callback2.onMenuOpened(108, menuC1668m);
                    break;
                }
                break;
            default:
                if (menuC1668m == menuC1668m.mo3737k()) {
                    LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = this.f5350c;
                    if (layoutInflaterFactory2C1409B.f5169G && (callback = layoutInflaterFactory2C1409B.f5199m.getCallback()) != null && !layoutInflaterFactory2C1409B.f5180R) {
                        callback.onMenuOpened(108, menuC1668m);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // p055P.InterfaceC0561p
    /* renamed from: f */
    public C0574v0 mo91f(View view, C0574v0 c0574v0) {
        int i;
        boolean z2;
        C0574v0 c0574v02;
        boolean z3;
        int m1342d = c0574v0.m1342d();
        LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B = this.f5350c;
        layoutInflaterFactory2C1409B.getClass();
        int m1342d2 = c0574v0.m1342d();
        ActionBarContextView actionBarContextView = layoutInflaterFactory2C1409B.f5209w;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            i = 0;
            z2 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutInflaterFactory2C1409B.f5209w.getLayoutParams();
            if (layoutInflaterFactory2C1409B.f5209w.isShown()) {
                if (layoutInflaterFactory2C1409B.f5192d0 == null) {
                    layoutInflaterFactory2C1409B.f5192d0 = new Rect();
                    layoutInflaterFactory2C1409B.f5193e0 = new Rect();
                }
                Rect rect = layoutInflaterFactory2C1409B.f5192d0;
                Rect rect2 = layoutInflaterFactory2C1409B.f5193e0;
                rect.set(c0574v0.m1340b(), c0574v0.m1342d(), c0574v0.m1341c(), c0574v0.m1339a());
                ViewGroup viewGroup = layoutInflaterFactory2C1409B.f5164B;
                if (Build.VERSION.SDK_INT >= 29) {
                    boolean z4 = AbstractC1835h1.f6349a;
                    AbstractC1832g1.m4095a(viewGroup, rect, rect2);
                } else {
                    if (!AbstractC1835h1.f6349a) {
                        AbstractC1835h1.f6349a = true;
                        try {
                            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                            AbstractC1835h1.f6350b = declaredMethod;
                            if (!declaredMethod.isAccessible()) {
                                AbstractC1835h1.f6350b.setAccessible(true);
                            }
                        } catch (NoSuchMethodException unused) {
                            Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
                        }
                    }
                    Method method = AbstractC1835h1.f6350b;
                    if (method != null) {
                        try {
                            method.invoke(viewGroup, rect, rect2);
                        } catch (Exception e) {
                            Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                        }
                    }
                }
                int i3 = rect.top;
                int i4 = rect.left;
                int i5 = rect.right;
                ViewGroup viewGroup2 = layoutInflaterFactory2C1409B.f5164B;
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                C0574v0 m1168a = AbstractC0511F.m1168a(viewGroup2);
                int m1340b = m1168a == null ? 0 : m1168a.m1340b();
                int m1341c = m1168a == null ? 0 : m1168a.m1341c();
                if (marginLayoutParams.topMargin == i3 && marginLayoutParams.leftMargin == i4 && marginLayoutParams.rightMargin == i5) {
                    z3 = false;
                } else {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.leftMargin = i4;
                    marginLayoutParams.rightMargin = i5;
                    z3 = true;
                }
                Context context = layoutInflaterFactory2C1409B.f5198l;
                if (i3 <= 0 || layoutInflaterFactory2C1409B.f5166D != null) {
                    View view2 = layoutInflaterFactory2C1409B.f5166D;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i6 = marginLayoutParams2.height;
                        int i7 = marginLayoutParams.topMargin;
                        if (i6 != i7 || marginLayoutParams2.leftMargin != m1340b || marginLayoutParams2.rightMargin != m1341c) {
                            marginLayoutParams2.height = i7;
                            marginLayoutParams2.leftMargin = m1340b;
                            marginLayoutParams2.rightMargin = m1341c;
                            layoutInflaterFactory2C1409B.f5166D.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    layoutInflaterFactory2C1409B.f5166D = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = m1340b;
                    layoutParams.rightMargin = m1341c;
                    layoutInflaterFactory2C1409B.f5164B.addView(layoutInflaterFactory2C1409B.f5166D, -1, layoutParams);
                }
                View view4 = layoutInflaterFactory2C1409B.f5166D;
                r11 = view4 != null;
                if (r11 && view4.getVisibility() != 0) {
                    View view5 = layoutInflaterFactory2C1409B.f5166D;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? AbstractC0172b.m393a(context, R.color.abc_decor_view_status_guard_light) : AbstractC0172b.m393a(context, R.color.abc_decor_view_status_guard));
                }
                if (!layoutInflaterFactory2C1409B.f5171I && r11) {
                    m1342d2 = 0;
                }
                z2 = r11;
                r11 = z3;
                i = 0;
            } else {
                i = 0;
                if (marginLayoutParams.topMargin != 0) {
                    marginLayoutParams.topMargin = 0;
                    z2 = false;
                } else {
                    z2 = false;
                    r11 = false;
                }
            }
            if (r11) {
                layoutInflaterFactory2C1409B.f5209w.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = layoutInflaterFactory2C1409B.f5166D;
        if (view6 != null) {
            view6.setVisibility(z2 ? i : 8);
        }
        if (m1342d != m1342d2) {
            int m1340b2 = c0574v0.m1340b();
            int m1341c2 = c0574v0.m1341c();
            int m1339a = c0574v0.m1339a();
            int i8 = Build.VERSION.SDK_INT;
            AbstractC0558n0 c0556m0 = i8 >= 30 ? new C0556m0(c0574v0) : i8 >= 29 ? new C0554l0(c0574v0) : new C0552k0(c0574v0);
            c0556m0.mo1287g(C0228c.m548b(m1340b2, m1342d2, m1341c2, m1339a));
            c0574v02 = c0556m0.mo1285b();
        } else {
            c0574v02 = c0574v0;
        }
        WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
        WindowInsets m1343f = c0574v02.m1343f();
        if (m1343f == null) {
            return c0574v02;
        }
        WindowInsets m1140b = AbstractC0508C.m1140b(view, m1343f);
        return !m1140b.equals(m1343f) ? C0574v0.m1338g(view, m1140b) : c0574v02;
    }
}
