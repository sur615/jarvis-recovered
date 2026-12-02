package p055P;

import android.view.View;
import android.view.ViewParent;

/* renamed from: P.X */
/* loaded from: classes.dex */
public abstract class AbstractC0528X {
    /* renamed from: a */
    public static boolean m1232a(ViewParent viewParent, View view, float f3, float f4, boolean z2) {
        return viewParent.onNestedFling(view, f3, f4, z2);
    }

    /* renamed from: b */
    public static boolean m1233b(ViewParent viewParent, View view, float f3, float f4) {
        return viewParent.onNestedPreFling(view, f3, f4);
    }

    /* renamed from: c */
    public static void m1234c(ViewParent viewParent, View view, int i, int i3, int[] iArr) {
        viewParent.onNestedPreScroll(view, i, i3, iArr);
    }

    /* renamed from: d */
    public static void m1235d(ViewParent viewParent, View view, int i, int i3, int i4, int i5) {
        viewParent.onNestedScroll(view, i, i3, i4, i5);
    }

    /* renamed from: e */
    public static void m1236e(ViewParent viewParent, View view, View view2, int i) {
        viewParent.onNestedScrollAccepted(view, view2, i);
    }

    /* renamed from: f */
    public static boolean m1237f(ViewParent viewParent, View view, View view2, int i) {
        return viewParent.onStartNestedScroll(view, view2, i);
    }

    /* renamed from: g */
    public static void m1238g(ViewParent viewParent, View view) {
        viewParent.onStopNestedScroll(view);
    }
}
