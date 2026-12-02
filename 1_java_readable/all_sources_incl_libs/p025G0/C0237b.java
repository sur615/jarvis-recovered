package p025G0;

import android.animation.ValueAnimator;
import android.view.View;
import p004B.C0031a;
import p084X0.C0887i;
import p120h.C1421N;

/* renamed from: G0.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C0237b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ int f842a;

    /* renamed from: b */
    public final /* synthetic */ Object f843b;

    public /* synthetic */ C0237b(int i, Object obj) {
        this.f842a = i;
        this.f843b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f842a) {
            case 0:
                C0239d c0239d = (C0239d) this.f843b;
                c0239d.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c0239d.f855j.setAlpha((int) (255.0f * floatValue));
                c0239d.f869x = floatValue;
                break;
            case 1:
                ((View) ((C1421N) ((C0031a) this.f843b).f95c).f5251j.getParent()).invalidate();
                break;
            default:
                C0887i c0887i = (C0887i) this.f843b;
                c0887i.getClass();
                c0887i.f2994d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }

    public /* synthetic */ C0237b(C0031a c0031a, View view) {
        this.f842a = 1;
        this.f843b = c0031a;
    }
}
