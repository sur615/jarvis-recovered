package p081W0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.view.ViewPropertyAnimator;
import com.google.android.material.snackbar.SnackbarContentLayout;

/* renamed from: W0.a */
/* loaded from: classes.dex */
public final class C0836a extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f2677a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC0844i f2678b;

    public /* synthetic */ C0836a(AbstractC0844i abstractC0844i, int i) {
        this.f2677a = i;
        this.f2678b = abstractC0844i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f2677a) {
            case 0:
                this.f2678b.m1732c();
                break;
            case 1:
                this.f2678b.m1733d();
                break;
            case 2:
                this.f2678b.m1732c();
                break;
            default:
                this.f2678b.m1733d();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f2677a) {
            case 1:
                AbstractC0844i abstractC0844i = this.f2678b;
                SnackbarContentLayout snackbarContentLayout = abstractC0844i.f2714j;
                int i = abstractC0844i.f2707c;
                int i3 = abstractC0844i.f2705a;
                int i4 = i - i3;
                snackbarContentLayout.f4318b.setAlpha(0.0f);
                long j = i3;
                ViewPropertyAnimator duration = snackbarContentLayout.f4318b.animate().alpha(1.0f).setDuration(j);
                TimeInterpolator timeInterpolator = snackbarContentLayout.f4320d;
                long j3 = i4;
                duration.setInterpolator(timeInterpolator).setStartDelay(j3).start();
                if (snackbarContentLayout.f4319c.getVisibility() == 0) {
                    snackbarContentLayout.f4319c.setAlpha(0.0f);
                    snackbarContentLayout.f4319c.animate().alpha(1.0f).setDuration(j).setInterpolator(timeInterpolator).setStartDelay(j3).start();
                    break;
                }
                break;
            case 2:
                AbstractC0844i abstractC0844i2 = this.f2678b;
                SnackbarContentLayout snackbarContentLayout2 = abstractC0844i2.f2714j;
                snackbarContentLayout2.f4318b.setAlpha(1.0f);
                ViewPropertyAnimator alpha = snackbarContentLayout2.f4318b.animate().alpha(0.0f);
                long j4 = abstractC0844i2.f2706b;
                ViewPropertyAnimator duration2 = alpha.setDuration(j4);
                TimeInterpolator timeInterpolator2 = snackbarContentLayout2.f4320d;
                long j5 = 0;
                duration2.setInterpolator(timeInterpolator2).setStartDelay(j5).start();
                if (snackbarContentLayout2.f4319c.getVisibility() == 0) {
                    snackbarContentLayout2.f4319c.setAlpha(1.0f);
                    snackbarContentLayout2.f4319c.animate().alpha(0.0f).setDuration(j4).setInterpolator(timeInterpolator2).setStartDelay(j5).start();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ C0836a(AbstractC0844i abstractC0844i, int i, int i3) {
        this.f2677a = i3;
        this.f2678b = abstractC0844i;
    }
}
