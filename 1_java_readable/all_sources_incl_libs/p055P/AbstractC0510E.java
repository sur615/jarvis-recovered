package p055P;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import com.jarvis.assistant.R;
import p024G.C0228c;

/* renamed from: P.E */
/* loaded from: classes.dex */
public abstract class AbstractC0510E {
    /* renamed from: a */
    public static void m1142a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    /* renamed from: b */
    public static C0574v0 m1143b(View view, C0574v0 c0574v0, Rect rect) {
        WindowInsets m1343f = c0574v0.m1343f();
        if (m1343f != null) {
            return C0574v0.m1338g(view, view.computeSystemWindowInsets(m1343f, rect));
        }
        rect.setEmpty();
        return c0574v0;
    }

    /* renamed from: c */
    public static boolean m1144c(View view, float f3, float f4, boolean z2) {
        return view.dispatchNestedFling(f3, f4, z2);
    }

    /* renamed from: d */
    public static boolean m1145d(View view, float f3, float f4) {
        return view.dispatchNestedPreFling(f3, f4);
    }

    /* renamed from: e */
    public static boolean m1146e(View view, int i, int i3, int[] iArr, int[] iArr2) {
        return view.dispatchNestedPreScroll(i, i3, iArr, iArr2);
    }

    /* renamed from: f */
    public static boolean m1147f(View view, int i, int i3, int i4, int i5, int[] iArr) {
        return view.dispatchNestedScroll(i, i3, i4, i5, iArr);
    }

    /* renamed from: g */
    public static ColorStateList m1148g(View view) {
        return view.getBackgroundTintList();
    }

    /* renamed from: h */
    public static PorterDuff.Mode m1149h(View view) {
        return view.getBackgroundTintMode();
    }

    /* renamed from: i */
    public static float m1150i(View view) {
        return view.getElevation();
    }

    /* renamed from: j */
    public static C0574v0 m1151j(View view) {
        if (!AbstractC0550j0.f1977d || !view.isAttachedToWindow()) {
            return null;
        }
        try {
            Object obj = AbstractC0550j0.f1974a.get(view.getRootView());
            if (obj == null) {
                return null;
            }
            Rect rect = (Rect) AbstractC0550j0.f1975b.get(obj);
            Rect rect2 = (Rect) AbstractC0550j0.f1976c.get(obj);
            if (rect == null || rect2 == null) {
                return null;
            }
            int i = Build.VERSION.SDK_INT;
            AbstractC0558n0 c0556m0 = i >= 30 ? new C0556m0() : i >= 29 ? new C0554l0() : new C0552k0();
            c0556m0.mo1286e(C0228c.m548b(rect.left, rect.top, rect.right, rect.bottom));
            c0556m0.mo1287g(C0228c.m548b(rect2.left, rect2.top, rect2.right, rect2.bottom));
            C0574v0 mo1285b = c0556m0.mo1285b();
            mo1285b.f2018a.mo1318p(mo1285b);
            mo1285b.f2018a.mo1312d(view.getRootView());
            return mo1285b;
        } catch (IllegalAccessException e) {
            Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e.getMessage(), e);
            return null;
        }
    }

    /* renamed from: k */
    public static String m1152k(View view) {
        return view.getTransitionName();
    }

    /* renamed from: l */
    public static float m1153l(View view) {
        return view.getTranslationZ();
    }

    /* renamed from: m */
    public static float m1154m(View view) {
        return view.getZ();
    }

    /* renamed from: n */
    public static boolean m1155n(View view) {
        return view.hasNestedScrollingParent();
    }

    /* renamed from: o */
    public static boolean m1156o(View view) {
        return view.isImportantForAccessibility();
    }

    /* renamed from: p */
    public static boolean m1157p(View view) {
        return view.isNestedScrollingEnabled();
    }

    /* renamed from: q */
    public static void m1158q(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    /* renamed from: r */
    public static void m1159r(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    /* renamed from: s */
    public static void m1160s(View view, float f3) {
        view.setElevation(f3);
    }

    /* renamed from: t */
    public static void m1161t(View view, boolean z2) {
        view.setNestedScrollingEnabled(z2);
    }

    /* renamed from: u */
    public static void m1162u(View view, InterfaceC0561p interfaceC0561p) {
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, interfaceC0561p);
        }
        if (interfaceC0561p == null) {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        } else {
            view.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC0509D(view, interfaceC0561p));
        }
    }

    /* renamed from: v */
    public static void m1163v(View view, String str) {
        view.setTransitionName(str);
    }

    /* renamed from: w */
    public static void m1164w(View view, float f3) {
        view.setTranslationZ(f3);
    }

    /* renamed from: x */
    public static void m1165x(View view, float f3) {
        view.setZ(f3);
    }

    /* renamed from: y */
    public static boolean m1166y(View view, int i) {
        return view.startNestedScroll(i);
    }

    /* renamed from: z */
    public static void m1167z(View view) {
        view.stopNestedScroll();
    }
}
