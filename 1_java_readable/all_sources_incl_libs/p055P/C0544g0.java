package p055P;

import android.view.WindowInsetsAnimation;

/* renamed from: P.g0 */
/* loaded from: classes.dex */
public final class C0544g0 extends AbstractC0546h0 {

    /* renamed from: e */
    public final WindowInsetsAnimation f1967e;

    public C0544g0(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.f1967e = windowInsetsAnimation;
    }

    @Override // p055P.AbstractC0546h0
    /* renamed from: a */
    public final long mo1260a() {
        long durationMillis;
        durationMillis = this.f1967e.getDurationMillis();
        return durationMillis;
    }

    @Override // p055P.AbstractC0546h0
    /* renamed from: b */
    public final float mo1261b() {
        float interpolatedFraction;
        interpolatedFraction = this.f1967e.getInterpolatedFraction();
        return interpolatedFraction;
    }

    @Override // p055P.AbstractC0546h0
    /* renamed from: c */
    public final int mo1262c() {
        int typeMask;
        typeMask = this.f1967e.getTypeMask();
        return typeMask;
    }

    @Override // p055P.AbstractC0546h0
    /* renamed from: d */
    public final void mo1263d(float f3) {
        this.f1967e.setFraction(f3);
    }
}
