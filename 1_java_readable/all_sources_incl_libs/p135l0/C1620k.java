package p135l0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: l0.k */
/* loaded from: classes.dex */
public final class C1620k extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ AbstractC1623l0 f5780a;

    /* renamed from: b */
    public final /* synthetic */ int f5781b;

    /* renamed from: c */
    public final /* synthetic */ View f5782c;

    /* renamed from: d */
    public final /* synthetic */ int f5783d;

    /* renamed from: e */
    public final /* synthetic */ ViewPropertyAnimator f5784e;

    /* renamed from: f */
    public final /* synthetic */ C1628o f5785f;

    public C1620k(C1628o c1628o, AbstractC1623l0 abstractC1623l0, int i, View view, int i3, ViewPropertyAnimator viewPropertyAnimator) {
        this.f5785f = c1628o;
        this.f5780a = abstractC1623l0;
        this.f5781b = i;
        this.f5782c = view;
        this.f5783d = i3;
        this.f5784e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.f5781b;
        View view = this.f5782c;
        if (i != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f5783d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f5784e.setListener(null);
        C1628o c1628o = this.f5785f;
        AbstractC1623l0 abstractC1623l0 = this.f5780a;
        c1628o.m3559c(abstractC1623l0);
        c1628o.f5843p.remove(abstractC1623l0);
        c1628o.m3690i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f5785f.getClass();
    }
}
