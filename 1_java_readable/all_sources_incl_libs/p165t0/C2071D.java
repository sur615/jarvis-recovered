package p165t0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import p092a.AbstractC0979a;

/* renamed from: t0.D */
/* loaded from: classes.dex */
public final class C2071D extends AnimatorListenerAdapter implements InterfaceC2083j {

    /* renamed from: a */
    public final View f6901a;

    /* renamed from: b */
    public final int f6902b;

    /* renamed from: c */
    public final ViewGroup f6903c;

    /* renamed from: e */
    public boolean f6905e;

    /* renamed from: f */
    public boolean f6906f = false;

    /* renamed from: d */
    public final boolean f6904d = true;

    public C2071D(View view, int i) {
        this.f6901a = view;
        this.f6902b = i;
        this.f6903c = (ViewGroup) view.getParent();
        m4341g(true);
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: a */
    public final void mo4336a(AbstractC2085l abstractC2085l) {
        abstractC2085l.mo4358x(this);
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: c */
    public final void mo4337c(AbstractC2085l abstractC2085l) {
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: d */
    public final void mo4338d() {
        m4341g(false);
        if (this.f6906f) {
            return;
        }
        AbstractC2095v.m4391b(this.f6901a, this.f6902b);
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: e */
    public final void mo4339e() {
        m4341g(true);
        if (this.f6906f) {
            return;
        }
        AbstractC2095v.m4391b(this.f6901a, 0);
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: f */
    public final void mo4340f(AbstractC2085l abstractC2085l) {
    }

    /* renamed from: g */
    public final void m4341g(boolean z2) {
        ViewGroup viewGroup;
        if (!this.f6904d || this.f6905e == z2 || (viewGroup = this.f6903c) == null) {
            return;
        }
        this.f6905e = z2;
        AbstractC0979a.m2037Z(viewGroup, z2);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f6906f = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f6906f) {
            AbstractC2095v.m4391b(this.f6901a, this.f6902b);
            ViewGroup viewGroup = this.f6903c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        m4341g(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z2) {
        if (z2) {
            AbstractC2095v.m4391b(this.f6901a, 0);
            ViewGroup viewGroup = this.f6903c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z2) {
        if (z2) {
            return;
        }
        if (!this.f6906f) {
            AbstractC2095v.m4391b(this.f6901a, this.f6902b);
            ViewGroup viewGroup = this.f6903c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        m4341g(false);
    }
}
