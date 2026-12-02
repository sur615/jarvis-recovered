package p075U0;

import p040K2.AbstractC0407d;

/* renamed from: U0.i */
/* loaded from: classes.dex */
public final class C0756i extends AbstractC0407d {
    @Override // p040K2.AbstractC0407d
    /* renamed from: E */
    public final void mo899E(C0767t c0767t, float f3, float f4) {
        c0767t.m1665d(f4 * f3, 180.0f, 90.0f);
        float f5 = f4 * 2.0f * f3;
        C0763p c0763p = new C0763p(0.0f, 0.0f, f5, f5);
        c0763p.f2539f = 180.0f;
        c0763p.f2540g = 90.0f;
        c0767t.f2551f.add(c0763p);
        C0761n c0761n = new C0761n(c0763p);
        c0767t.m1662a(180.0f);
        c0767t.f2552g.add(c0761n);
        c0767t.f2549d = 270.0f;
        float f6 = (0.0f + f5) * 0.5f;
        float f7 = (f5 - 0.0f) / 2.0f;
        double d3 = 270.0f;
        c0767t.f2547b = (((float) Math.cos(Math.toRadians(d3))) * f7) + f6;
        c0767t.f2548c = (f7 * ((float) Math.sin(Math.toRadians(d3)))) + f6;
    }
}
