package p084X0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: X0.c */
/* loaded from: classes.dex */
public final class C0881c extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f2931a;

    /* renamed from: b */
    public final /* synthetic */ C0882d f2932b;

    public /* synthetic */ C0881c(C0882d c0882d, int i) {
        this.f2931a = i;
        this.f2932b = c0882d;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f2931a) {
            case 1:
                this.f2932b.f2992b.m1816h(false);
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f2931a) {
            case 0:
                this.f2932b.f2992b.m1816h(true);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
