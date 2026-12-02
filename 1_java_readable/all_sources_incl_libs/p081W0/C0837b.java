package p081W0;

import android.animation.ValueAnimator;
import p113f0.C1393a;

/* renamed from: W0.b */
/* loaded from: classes.dex */
public final class C0837b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ int f2679a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC0844i f2680b;

    public /* synthetic */ C0837b(AbstractC0844i abstractC0844i, int i, byte b3) {
        this.f2679a = i;
        this.f2680b = abstractC0844i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        AbstractC0844i abstractC0844i = this.f2680b;
        switch (this.f2679a) {
            case 0:
                abstractC0844i.f2713i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                abstractC0844i.f2713i.setScaleX(floatValue);
                abstractC0844i.f2713i.setScaleY(floatValue);
                break;
            case 2:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                C1393a c1393a = AbstractC0844i.f2701w;
                abstractC0844i.f2713i.setTranslationY(intValue);
                break;
            default:
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                C1393a c1393a2 = AbstractC0844i.f2701w;
                abstractC0844i.f2713i.setTranslationY(intValue2);
                break;
        }
    }

    public C0837b(AbstractC0844i abstractC0844i, int i) {
        this.f2679a = 2;
        this.f2680b = abstractC0844i;
    }
}
