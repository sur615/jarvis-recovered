package p055P;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.jarvis.assistant.R;
import java.util.List;
import p019E2.C0197c;
import p113f0.C1393a;

/* renamed from: P.e0 */
/* loaded from: classes.dex */
public final class C0540e0 extends AbstractC0546h0 {

    /* renamed from: e */
    public static final PathInterpolator f1951e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* renamed from: f */
    public static final C1393a f1952f = new C1393a(0);

    /* renamed from: g */
    public static final DecelerateInterpolator f1953g = new DecelerateInterpolator();

    /* renamed from: e */
    public static void m1253e(View view) {
        C0537d m1258j = m1258j(view);
        if (m1258j != null) {
            ((View) m1258j.f1947f).setTranslationY(0.0f);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m1253e(viewGroup.getChildAt(i));
            }
        }
    }

    /* renamed from: f */
    public static void m1254f(View view, WindowInsets windowInsets, boolean z2) {
        C0537d m1258j = m1258j(view);
        if (m1258j != null) {
            m1258j.f1944c = windowInsets;
            if (!z2) {
                View view2 = (View) m1258j.f1947f;
                int[] iArr = (int[]) m1258j.f1948g;
                view2.getLocationOnScreen(iArr);
                z2 = true;
                m1258j.f1945d = iArr[1];
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m1254f(viewGroup.getChildAt(i), windowInsets, z2);
            }
        }
    }

    /* renamed from: g */
    public static void m1255g(View view, C0574v0 c0574v0, List list) {
        C0537d m1258j = m1258j(view);
        if (m1258j != null) {
            m1258j.m1252a(c0574v0, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m1255g(viewGroup.getChildAt(i), c0574v0, list);
            }
        }
    }

    /* renamed from: h */
    public static void m1256h(View view, C0197c c0197c) {
        C0537d m1258j = m1258j(view);
        if (m1258j != null) {
            View view2 = (View) m1258j.f1947f;
            int[] iArr = (int[]) m1258j.f1948g;
            view2.getLocationOnScreen(iArr);
            int i = m1258j.f1945d - iArr[1];
            m1258j.f1946e = i;
            view2.setTranslationY(i);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                m1256h(viewGroup.getChildAt(i3), c0197c);
            }
        }
    }

    /* renamed from: i */
    public static WindowInsets m1257i(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    /* renamed from: j */
    public static C0537d m1258j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof ViewOnApplyWindowInsetsListenerC0538d0) {
            return ((ViewOnApplyWindowInsetsListenerC0538d0) tag).f1949a;
        }
        return null;
    }
}
