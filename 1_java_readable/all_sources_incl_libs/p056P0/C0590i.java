package p056P0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: P0.i */
/* loaded from: classes.dex */
public final class C0590i extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ boolean f2042a;

    /* renamed from: b */
    public final /* synthetic */ int f2043b;

    /* renamed from: c */
    public final /* synthetic */ C0591j f2044c;

    public C0590i(C0591j c0591j, boolean z2, int i) {
        this.f2044c = c0591j;
        this.f2042a = z2;
        this.f2043b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C0591j c0591j = this.f2044c;
        c0591j.f2030b.setTranslationX(0.0f);
        c0591j.m1374a(0.0f, this.f2042a, this.f2043b);
    }
}
