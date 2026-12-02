package p055P;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: P.F */
/* loaded from: classes.dex */
public abstract class AbstractC0511F {
    /* renamed from: a */
    public static C0574v0 m1168a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        C0574v0 m1338g = C0574v0.m1338g(null, rootWindowInsets);
        C0570t0 c0570t0 = m1338g.f2018a;
        c0570t0.mo1318p(m1338g);
        c0570t0.mo1312d(view.getRootView());
        return m1338g;
    }

    /* renamed from: b */
    public static int m1169b(View view) {
        return view.getScrollIndicators();
    }

    /* renamed from: c */
    public static void m1170c(View view, int i) {
        view.setScrollIndicators(i);
    }

    /* renamed from: d */
    public static void m1171d(View view, int i, int i3) {
        view.setScrollIndicators(i, i3);
    }
}
