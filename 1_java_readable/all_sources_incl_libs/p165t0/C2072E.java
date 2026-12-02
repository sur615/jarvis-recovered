package p165t0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.FrameLayout;
import com.jarvis.assistant.R;

/* renamed from: t0.E */
/* loaded from: classes.dex */
public final class C2072E extends AnimatorListenerAdapter implements InterfaceC2083j {

    /* renamed from: a */
    public final FrameLayout f6907a;

    /* renamed from: b */
    public final View f6908b;

    /* renamed from: c */
    public final View f6909c;

    /* renamed from: d */
    public boolean f6910d = true;

    /* renamed from: e */
    public final /* synthetic */ C2080g f6911e;

    public C2072E(C2080g c2080g, FrameLayout frameLayout, View view, View view2) {
        this.f6911e = c2080g;
        this.f6907a = frameLayout;
        this.f6908b = view;
        this.f6909c = view2;
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: a */
    public final void mo4336a(AbstractC2085l abstractC2085l) {
        abstractC2085l.mo4358x(this);
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: c */
    public final void mo4337c(AbstractC2085l abstractC2085l) {
        if (this.f6910d) {
            m4342g();
        }
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: d */
    public final void mo4338d() {
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: e */
    public final void mo4339e() {
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: f */
    public final void mo4340f(AbstractC2085l abstractC2085l) {
    }

    /* renamed from: g */
    public final void m4342g() {
        this.f6909c.setTag(R.id.save_overlay_view, null);
        this.f6907a.getOverlay().remove(this.f6908b);
        this.f6910d = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        m4342g();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        this.f6907a.getOverlay().remove(this.f6908b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        View view = this.f6908b;
        if (view.getParent() == null) {
            this.f6907a.getOverlay().add(view);
        } else {
            this.f6911e.mo4351c();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z2) {
        if (z2) {
            View view = this.f6909c;
            View view2 = this.f6908b;
            view.setTag(R.id.save_overlay_view, view2);
            this.f6907a.getOverlay().add(view2);
            this.f6910d = true;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z2) {
        if (z2) {
            return;
        }
        m4342g();
    }
}
