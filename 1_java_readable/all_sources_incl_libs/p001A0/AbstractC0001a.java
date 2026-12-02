package p001A0;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import p113f0.C1393a;

/* renamed from: A0.a */
/* loaded from: classes.dex */
public abstract class AbstractC0001a {

    /* renamed from: a */
    public static final LinearInterpolator f2a = new LinearInterpolator();

    /* renamed from: b */
    public static final C1393a f3b = new C1393a(1);

    /* renamed from: c */
    public static final C1393a f4c = new C1393a(0);

    /* renamed from: d */
    public static final C1393a f5d = new C1393a(C1393a.f5092e);

    static {
        new DecelerateInterpolator();
    }

    /* renamed from: a */
    public static float m0a(float f3, float f4, float f5) {
        return ((f4 - f3) * f5) + f3;
    }

    /* renamed from: b */
    public static float m1b(float f3, float f4, float f5, float f6, float f7) {
        return f7 <= f5 ? f3 : f7 >= f6 ? f4 : m0a(f3, f4, (f7 - f5) / (f6 - f5));
    }

    /* renamed from: c */
    public static int m2c(int i, int i3, float f3) {
        return Math.round(f3 * (i3 - i)) + i;
    }
}
