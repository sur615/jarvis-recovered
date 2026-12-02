package p063R;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* renamed from: R.a */
/* loaded from: classes.dex */
public abstract class AbstractC0705a {
    /* renamed from: a */
    public static Interpolator m1534a(float f3, float f4) {
        return new PathInterpolator(f3, f4);
    }

    /* renamed from: b */
    public static Interpolator m1535b(float f3, float f4, float f5, float f6) {
        return new PathInterpolator(f3, f4, f5, f6);
    }

    /* renamed from: c */
    public static Interpolator m1536c(Path path) {
        return new PathInterpolator(path);
    }
}
