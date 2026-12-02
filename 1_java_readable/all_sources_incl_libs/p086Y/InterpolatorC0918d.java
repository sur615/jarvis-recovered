package p086Y;

import android.view.animation.Interpolator;

/* renamed from: Y.d */
/* loaded from: classes.dex */
public final class InterpolatorC0918d implements Interpolator {

    /* renamed from: a */
    public final /* synthetic */ int f3088a;

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f3) {
        switch (this.f3088a) {
            case 0:
                float f4 = f3 - 1.0f;
                return (f4 * f4 * f4 * f4 * f4) + 1.0f;
            default:
                float f5 = f3 - 1.0f;
                return (f5 * f5 * f5 * f5 * f5) + 1.0f;
        }
    }
}
