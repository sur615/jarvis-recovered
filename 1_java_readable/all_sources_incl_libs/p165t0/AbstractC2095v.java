package p165t0;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import p141n.C1794Q0;

/* renamed from: t0.v */
/* loaded from: classes.dex */
public abstract class AbstractC2095v {

    /* renamed from: a */
    public static final C2069B f6992a;

    /* renamed from: b */
    public static final C1794Q0 f6993b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f6992a = new C2070C();
        } else {
            f6992a = new C2069B();
        }
        f6993b = new C1794Q0(Float.class, "translationAlpha", 6);
        new C1794Q0(Rect.class, "clipBounds", 7);
    }

    /* renamed from: a */
    public static void m4390a(View view, int i, int i3, int i4, int i5) {
        f6992a.mo4331e(view, i, i3, i4, i5);
    }

    /* renamed from: b */
    public static void m4391b(View view, int i) {
        f6992a.mo4330d(view, i);
    }
}
