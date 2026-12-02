package p106d0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import p010C1.AbstractC0087a;

/* renamed from: d0.d */
/* loaded from: classes.dex */
public final class C1353d extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f4955a;

    /* renamed from: b */
    public final /* synthetic */ View f4956b;

    /* renamed from: c */
    public final /* synthetic */ boolean f4957c;

    /* renamed from: d */
    public final /* synthetic */ C1348U f4958d;

    /* renamed from: e */
    public final /* synthetic */ C1355f f4959e;

    public C1353d(ViewGroup viewGroup, View view, boolean z2, C1348U c1348u, C1355f c1355f) {
        this.f4955a = viewGroup;
        this.f4956b = view;
        this.f4957c = z2;
        this.f4958d = c1348u;
        this.f4959e = c1355f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f4955a;
        View view = this.f4956b;
        viewGroup.endViewTransition(view);
        C1348U c1348u = this.f4958d;
        if (this.f4957c) {
            AbstractC0087a.m228a(view, c1348u.f4913a);
        }
        this.f4959e.m2545d();
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animator from operation " + c1348u + " has ended.");
        }
    }
}
