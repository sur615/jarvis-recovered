package p106d0;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import p055P.ViewTreeObserverOnPreDrawListenerC0567s;

/* renamed from: d0.w */
/* loaded from: classes.dex */
public final class RunnableC1372w extends AnimationSet implements Runnable {

    /* renamed from: b */
    public final ViewGroup f5065b;

    /* renamed from: c */
    public final View f5066c;

    /* renamed from: d */
    public boolean f5067d;

    /* renamed from: e */
    public boolean f5068e;

    /* renamed from: f */
    public boolean f5069f;

    public RunnableC1372w(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f5069f = true;
        this.f5065b = viewGroup;
        this.f5066c = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation) {
        this.f5069f = true;
        if (this.f5067d) {
            return !this.f5068e;
        }
        if (!super.getTransformation(j, transformation)) {
            this.f5067d = true;
            ViewTreeObserverOnPreDrawListenerC0567s.m1332a(this.f5065b, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z2 = this.f5067d;
        ViewGroup viewGroup = this.f5065b;
        if (z2 || !this.f5069f) {
            viewGroup.endViewTransition(this.f5066c);
            this.f5068e = true;
        } else {
            this.f5069f = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation, float f3) {
        this.f5069f = true;
        if (this.f5067d) {
            return !this.f5068e;
        }
        if (!super.getTransformation(j, transformation, f3)) {
            this.f5067d = true;
            ViewTreeObserverOnPreDrawListenerC0567s.m1332a(this.f5065b, this);
        }
        return true;
    }
}
