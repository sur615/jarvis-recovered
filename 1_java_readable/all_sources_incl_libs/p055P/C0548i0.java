package p055P;

import android.os.Build;
import android.view.animation.Interpolator;
import p002A1.AbstractC0004a;

/* renamed from: P.i0 */
/* loaded from: classes.dex */
public final class C0548i0 {

    /* renamed from: a */
    public AbstractC0546h0 f1973a;

    public C0548i0(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f1973a = new C0544g0(AbstractC0004a.m21l(i, interpolator, j));
        } else {
            this.f1973a = new C0540e0(i, interpolator, j);
        }
    }
}
