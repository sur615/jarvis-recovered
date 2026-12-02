package p084X0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import p141n.C1810Z;

/* renamed from: X0.p */
/* loaded from: classes.dex */
public final class C0894p extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f2995a;

    /* renamed from: b */
    public final /* synthetic */ TextView f2996b;

    /* renamed from: c */
    public final /* synthetic */ int f2997c;

    /* renamed from: d */
    public final /* synthetic */ TextView f2998d;

    /* renamed from: e */
    public final /* synthetic */ C0896r f2999e;

    public C0894p(C0896r c0896r, int i, TextView textView, int i3, TextView textView2) {
        this.f2999e = c0896r;
        this.f2995a = i;
        this.f2996b = textView;
        this.f2997c = i3;
        this.f2998d = textView2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C1810Z c1810z;
        int i = this.f2995a;
        C0896r c0896r = this.f2999e;
        c0896r.f3016n = i;
        c0896r.f3014l = null;
        TextView textView = this.f2996b;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.f2997c == 1 && (c1810z = c0896r.f3020r) != null) {
                c1810z.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.f2998d;
        if (textView2 != null) {
            textView2.setTranslationY(0.0f);
            textView2.setAlpha(1.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        TextView textView = this.f2998d;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
        }
    }
}
