package p055P;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
import p024G.C0228c;

/* renamed from: P.b0 */
/* loaded from: classes.dex */
public final class C0534b0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ C0548i0 f1935a;

    /* renamed from: b */
    public final /* synthetic */ C0574v0 f1936b;

    /* renamed from: c */
    public final /* synthetic */ C0574v0 f1937c;

    /* renamed from: d */
    public final /* synthetic */ int f1938d;

    /* renamed from: e */
    public final /* synthetic */ View f1939e;

    public C0534b0(C0548i0 c0548i0, C0574v0 c0574v0, C0574v0 c0574v02, int i, View view) {
        this.f1935a = c0548i0;
        this.f1936b = c0574v0;
        this.f1937c = c0574v02;
        this.f1938d = i;
        this.f1939e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f3;
        C0548i0 c0548i0;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        C0548i0 c0548i02 = this.f1935a;
        c0548i02.f1973a.mo1263d(animatedFraction);
        float mo1261b = c0548i02.f1973a.mo1261b();
        PathInterpolator pathInterpolator = C0540e0.f1951e;
        int i = Build.VERSION.SDK_INT;
        C0574v0 c0574v0 = this.f1936b;
        AbstractC0558n0 c0556m0 = i >= 30 ? new C0556m0(c0574v0) : i >= 29 ? new C0554l0(c0574v0) : new C0552k0(c0574v0);
        int i3 = 1;
        while (i3 <= 256) {
            int i4 = this.f1938d & i3;
            C0570t0 c0570t0 = c0574v0.f2018a;
            if (i4 == 0) {
                c0556m0.mo1304c(i3, c0570t0.mo1313f(i3));
                f3 = mo1261b;
                c0548i0 = c0548i02;
            } else {
                C0228c mo1313f = c0570t0.mo1313f(i3);
                C0228c mo1313f2 = this.f1937c.f2018a.mo1313f(i3);
                int i5 = (int) (((mo1313f.f821a - mo1313f2.f821a) * r10) + 0.5d);
                int i6 = (int) (((mo1313f.f822b - mo1313f2.f822b) * r10) + 0.5d);
                f3 = mo1261b;
                int i7 = (int) (((mo1313f.f823c - mo1313f2.f823c) * r10) + 0.5d);
                float f4 = (mo1313f.f824d - mo1313f2.f824d) * (1.0f - mo1261b);
                c0548i0 = c0548i02;
                c0556m0.mo1304c(i3, C0574v0.m1337e(mo1313f, i5, i6, i7, (int) (f4 + 0.5d)));
            }
            i3 <<= 1;
            mo1261b = f3;
            c0548i02 = c0548i0;
        }
        C0540e0.m1255g(this.f1939e, c0556m0.mo1285b(), Collections.singletonList(c0548i02));
    }
}
