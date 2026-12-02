package p055P;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import p161s.C2012b;
import p165t0.AbstractC2085l;

/* renamed from: P.c0 */
/* loaded from: classes.dex */
public final class C0536c0 extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f1940a = 0;

    /* renamed from: b */
    public final /* synthetic */ Object f1941b;

    /* renamed from: c */
    public final /* synthetic */ Object f1942c;

    public C0536c0(C0548i0 c0548i0, View view) {
        this.f1941b = c0548i0;
        this.f1942c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f1940a) {
            case 0:
                ((C0548i0) this.f1941b).f1973a.mo1263d(1.0f);
                C0540e0.m1253e((View) this.f1942c);
                break;
            default:
                ((C2012b) this.f1941b).remove(animator);
                ((AbstractC2085l) this.f1942c).f6970o.remove(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f1940a) {
            case 1:
                ((AbstractC2085l) this.f1942c).f6970o.add(animator);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public C0536c0(AbstractC2085l abstractC2085l, C2012b c2012b) {
        this.f1942c = abstractC2085l;
        this.f1941b = c2012b;
    }
}
