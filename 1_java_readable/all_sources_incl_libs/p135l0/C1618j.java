package p135l0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: l0.j */
/* loaded from: classes.dex */
public final class C1618j extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f5775a = 1;

    /* renamed from: b */
    public final /* synthetic */ AbstractC1623l0 f5776b;

    /* renamed from: c */
    public final /* synthetic */ View f5777c;

    /* renamed from: d */
    public final /* synthetic */ ViewPropertyAnimator f5778d;

    /* renamed from: e */
    public final /* synthetic */ C1628o f5779e;

    public C1618j(C1628o c1628o, AbstractC1623l0 abstractC1623l0, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f5779e = c1628o;
        this.f5776b = abstractC1623l0;
        this.f5778d = viewPropertyAnimator;
        this.f5777c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f5775a) {
            case 1:
                this.f5777c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f5775a) {
            case 0:
                this.f5778d.setListener(null);
                this.f5777c.setAlpha(1.0f);
                C1628o c1628o = this.f5779e;
                AbstractC1623l0 abstractC1623l0 = this.f5776b;
                c1628o.m3559c(abstractC1623l0);
                c1628o.f5844q.remove(abstractC1623l0);
                c1628o.m3690i();
                break;
            default:
                this.f5778d.setListener(null);
                C1628o c1628o2 = this.f5779e;
                AbstractC1623l0 abstractC1623l02 = this.f5776b;
                c1628o2.m3559c(abstractC1623l02);
                c1628o2.f5842o.remove(abstractC1623l02);
                c1628o2.m3690i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f5775a) {
            case 0:
                this.f5779e.getClass();
                break;
            default:
                this.f5779e.getClass();
                break;
        }
    }

    public C1618j(C1628o c1628o, AbstractC1623l0 abstractC1623l0, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f5779e = c1628o;
        this.f5776b = abstractC1623l0;
        this.f5777c = view;
        this.f5778d = viewPropertyAnimator;
    }
}
