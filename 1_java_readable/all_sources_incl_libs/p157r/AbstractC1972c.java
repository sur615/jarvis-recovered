package p157r;

import android.graphics.drawable.Drawable;

/* renamed from: r.c */
/* loaded from: classes.dex */
public abstract class AbstractC1972c extends Drawable {

    /* renamed from: a */
    public static final double f6646a = Math.cos(Math.toRadians(45.0d));

    /* renamed from: a */
    public static float m4201a(float f3, float f4, boolean z2) {
        if (!z2) {
            return f3;
        }
        return (float) (((1.0d - f6646a) * f4) + f3);
    }

    /* renamed from: b */
    public static float m4202b(float f3, float f4, boolean z2) {
        if (!z2) {
            return f3 * 1.5f;
        }
        return (float) (((1.0d - f6646a) * f4) + (f3 * 1.5f));
    }
}
