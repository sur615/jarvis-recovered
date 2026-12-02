package p017E0;

import android.animation.ValueAnimator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import p075U0.C0754g;
import p135l0.C1644w;

/* renamed from: E0.b */
/* loaded from: classes.dex */
public final class C0175b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ int f647a;

    /* renamed from: b */
    public final /* synthetic */ Object f648b;

    public /* synthetic */ C0175b(int i, Object obj) {
        this.f647a = i;
        this.f648b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f647a) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                C0754g c0754g = ((BottomSheetBehavior) this.f648b).f4101i;
                if (c0754g != null) {
                    c0754g.m1647m(floatValue);
                    break;
                }
                break;
            case 1:
                ((TextInputLayout) this.f648b).f4395w0.m1109k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                int floatValue2 = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                C1644w c1644w = (C1644w) this.f648b;
                c1644w.f5916c.setAlpha(floatValue2);
                c1644w.f5917d.setAlpha(floatValue2);
                c1644w.f5932s.invalidate();
                break;
        }
    }
}
