package p135l0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: l0.l */
/* loaded from: classes.dex */
public final class C1622l extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f5793a;

    /* renamed from: b */
    public final /* synthetic */ C1624m f5794b;

    /* renamed from: c */
    public final /* synthetic */ ViewPropertyAnimator f5795c;

    /* renamed from: d */
    public final /* synthetic */ View f5796d;

    /* renamed from: e */
    public final /* synthetic */ C1628o f5797e;

    public /* synthetic */ C1622l(C1628o c1628o, C1624m c1624m, ViewPropertyAnimator viewPropertyAnimator, View view, int i) {
        this.f5793a = i;
        this.f5797e = c1628o;
        this.f5794b = c1624m;
        this.f5795c = viewPropertyAnimator;
        this.f5796d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f5793a) {
            case 0:
                this.f5795c.setListener(null);
                View view = this.f5796d;
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                C1624m c1624m = this.f5794b;
                AbstractC1623l0 abstractC1623l0 = c1624m.f5818a;
                C1628o c1628o = this.f5797e;
                c1628o.m3559c(abstractC1623l0);
                c1628o.f5845r.remove(c1624m.f5818a);
                c1628o.m3690i();
                break;
            default:
                this.f5795c.setListener(null);
                View view2 = this.f5796d;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                C1624m c1624m2 = this.f5794b;
                AbstractC1623l0 abstractC1623l02 = c1624m2.f5819b;
                C1628o c1628o2 = this.f5797e;
                c1628o2.m3559c(abstractC1623l02);
                c1628o2.f5845r.remove(c1624m2.f5819b);
                c1628o2.m3690i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f5793a) {
            case 0:
                AbstractC1623l0 abstractC1623l0 = this.f5794b.f5818a;
                this.f5797e.getClass();
                break;
            default:
                AbstractC1623l0 abstractC1623l02 = this.f5794b.f5819b;
                this.f5797e.getClass();
                break;
        }
    }
}
