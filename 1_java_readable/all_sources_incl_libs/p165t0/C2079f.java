package p165t0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.jarvis.assistant.R;

/* renamed from: t0.f */
/* loaded from: classes.dex */
public final class C2079f extends AnimatorListenerAdapter implements InterfaceC2083j {

    /* renamed from: a */
    public final View f6938a;

    /* renamed from: b */
    public boolean f6939b = false;

    public C2079f(View view) {
        this.f6938a = view;
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: a */
    public final void mo4336a(AbstractC2085l abstractC2085l) {
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: b */
    public final void mo4364b(AbstractC2085l abstractC2085l) {
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: c */
    public final void mo4337c(AbstractC2085l abstractC2085l) {
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: d */
    public final void mo4338d() {
        View view = this.f6938a;
        view.setTag(R.id.transition_pause_alpha, Float.valueOf(view.getVisibility() == 0 ? AbstractC2095v.f6992a.mo4334b(view) : 0.0f));
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: e */
    public final void mo4339e() {
        this.f6938a.setTag(R.id.transition_pause_alpha, null);
    }

    @Override // p165t0.InterfaceC2083j
    /* renamed from: f */
    public final void mo4340f(AbstractC2085l abstractC2085l) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        AbstractC2095v.f6992a.mo4335c(this.f6938a, 1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.f6938a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.f6939b = true;
            view.setLayerType(2, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z2) {
        boolean z3 = this.f6939b;
        View view = this.f6938a;
        if (z3) {
            view.setLayerType(0, null);
        }
        if (z2) {
            return;
        }
        C2069B c2069b = AbstractC2095v.f6992a;
        c2069b.mo4335c(view, 1.0f);
        c2069b.getClass();
    }
}
