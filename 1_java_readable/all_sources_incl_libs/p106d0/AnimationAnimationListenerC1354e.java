package p106d0;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import p017E0.RunnableC0181h;

/* renamed from: d0.e */
/* loaded from: classes.dex */
public final class AnimationAnimationListenerC1354e implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ C1348U f4960a;

    /* renamed from: b */
    public final /* synthetic */ ViewGroup f4961b;

    /* renamed from: c */
    public final /* synthetic */ View f4962c;

    /* renamed from: d */
    public final /* synthetic */ C1355f f4963d;

    public AnimationAnimationListenerC1354e(C1348U c1348u, ViewGroup viewGroup, View view, C1355f c1355f) {
        this.f4960a = c1348u;
        this.f4961b = viewGroup;
        this.f4962c = view;
        this.f4963d = c1355f;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.f4961b.post(new RunnableC0181h(5, this));
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f4960a + " has ended.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f4960a + " has reached onAnimationStart.");
        }
    }
}
