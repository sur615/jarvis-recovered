package p113f0;

import android.view.animation.Interpolator;

/* renamed from: f0.b */
/* loaded from: classes.dex */
public abstract class AbstractInterpolatorC1394b implements Interpolator {

    /* renamed from: a */
    public final float[] f5093a;

    /* renamed from: b */
    public final float f5094b;

    public AbstractInterpolatorC1394b(float[] fArr) {
        this.f5093a = fArr;
        this.f5094b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f3) {
        if (f3 >= 1.0f) {
            return 1.0f;
        }
        if (f3 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f5093a;
        int min = Math.min((int) ((fArr.length - 1) * f3), fArr.length - 2);
        float f4 = this.f5094b;
        float f5 = (f3 - (min * f4)) / f4;
        float f6 = fArr[min];
        return ((fArr[min + 1] - f6) * f5) + f6;
    }
}
