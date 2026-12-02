package p135l0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: l0.v */
/* loaded from: classes.dex */
public final class C1642v extends AnimatorListenerAdapter {

    /* renamed from: a */
    public boolean f5904a = false;

    /* renamed from: b */
    public final /* synthetic */ C1644w f5905b;

    public C1642v(C1644w c1644w) {
        this.f5905b = c1644w;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f5904a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f5904a) {
            this.f5904a = false;
            return;
        }
        C1644w c1644w = this.f5905b;
        if (((Float) c1644w.f5939z.getAnimatedValue()).floatValue() == 0.0f) {
            c1644w.f5912A = 0;
            c1644w.m3712f(0);
        } else {
            c1644w.f5912A = 2;
            c1644w.f5932s.invalidate();
        }
    }
}
