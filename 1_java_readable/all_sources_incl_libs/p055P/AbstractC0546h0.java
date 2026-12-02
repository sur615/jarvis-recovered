package p055P;

import android.view.animation.Interpolator;

/* renamed from: P.h0 */
/* loaded from: classes.dex */
public abstract class AbstractC0546h0 {

    /* renamed from: a */
    public final int f1968a;

    /* renamed from: b */
    public float f1969b;

    /* renamed from: c */
    public final Interpolator f1970c;

    /* renamed from: d */
    public final long f1971d;

    public AbstractC0546h0(int i, Interpolator interpolator, long j) {
        this.f1968a = i;
        this.f1970c = interpolator;
        this.f1971d = j;
    }

    /* renamed from: a */
    public long mo1260a() {
        return this.f1971d;
    }

    /* renamed from: b */
    public float mo1261b() {
        Interpolator interpolator = this.f1970c;
        return interpolator != null ? interpolator.getInterpolation(this.f1969b) : this.f1969b;
    }

    /* renamed from: c */
    public int mo1262c() {
        return this.f1968a;
    }

    /* renamed from: d */
    public void mo1263d(float f3) {
        this.f1969b = f3;
    }
}
