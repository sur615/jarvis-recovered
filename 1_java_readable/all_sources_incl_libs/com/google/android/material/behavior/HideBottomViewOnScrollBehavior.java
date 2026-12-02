package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.jarvis.assistant.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p001A0.AbstractC0001a;
import p004B.AbstractC0032b;
import p009C0.C0079a;
import p040K2.AbstractC0407d;

/* loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends AbstractC0032b {

    /* renamed from: b */
    public int f4047b;

    /* renamed from: c */
    public int f4048c;

    /* renamed from: d */
    public TimeInterpolator f4049d;

    /* renamed from: e */
    public TimeInterpolator f4050e;

    /* renamed from: h */
    public ViewPropertyAnimator f4053h;

    /* renamed from: a */
    public final LinkedHashSet f4046a = new LinkedHashSet();

    /* renamed from: f */
    public int f4051f = 0;

    /* renamed from: g */
    public int f4052g = 2;

    public HideBottomViewOnScrollBehavior() {
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: k */
    public boolean mo114k(CoordinatorLayout coordinatorLayout, View view, int i) {
        this.f4051f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f4047b = AbstractC0407d.m876j0(view.getContext(), R.attr.motionDurationLong2, 225);
        this.f4048c = AbstractC0407d.m876j0(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.f4049d = AbstractC0407d.m878k0(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC0001a.f5d);
        this.f4050e = AbstractC0407d.m878k0(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC0001a.f4c);
        return false;
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: o */
    public final void mo118o(CoordinatorLayout coordinatorLayout, View view, int i, int i3, int i4, int[] iArr) {
        LinkedHashSet linkedHashSet = this.f4046a;
        if (i > 0) {
            if (this.f4052g == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f4053h;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f4052g = 1;
            Iterator it = linkedHashSet.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            this.f4053h = view.animate().translationY(this.f4051f).setInterpolator(this.f4050e).setDuration(this.f4048c).setListener(new C0079a(0, this));
            return;
        }
        if (i >= 0 || this.f4052g == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.f4053h;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.f4052g = 2;
        Iterator it2 = linkedHashSet.iterator();
        if (it2.hasNext()) {
            it2.next().getClass();
            throw new ClassCastException();
        }
        this.f4053h = view.animate().translationY(0).setInterpolator(this.f4049d).setDuration(this.f4047b).setListener(new C0079a(0, this));
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: s */
    public boolean mo122s(View view, int i, int i3) {
        return i == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
