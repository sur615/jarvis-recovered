package com.google.android.material.appbar;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p005B0.AbstractC0042a;

/* loaded from: classes.dex */
public class AppBarLayout$BaseBehavior<T> extends AbstractC0042a {

    /* renamed from: b */
    public boolean f4034b;

    /* renamed from: d */
    public int f4036d;

    /* renamed from: f */
    public VelocityTracker f4038f;

    /* renamed from: c */
    public int f4035c = -1;

    /* renamed from: e */
    public int f4037e = -1;

    public AppBarLayout$BaseBehavior() {
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: j */
    public final boolean mo113j(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.f4037e < 0) {
            this.f4037e = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f4034b) {
            int i = this.f4035c;
            if (i == -1 || (findPointerIndex = motionEvent.findPointerIndex(i)) == -1) {
                return false;
            }
            int y3 = (int) motionEvent.getY(findPointerIndex);
            if (Math.abs(y3 - this.f4036d) > this.f4037e) {
                this.f4036d = y3;
                return true;
            }
        }
        if (motionEvent.getActionMasked() != 0) {
            VelocityTracker velocityTracker = this.f4038f;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return false;
        }
        this.f4035c = -1;
        motionEvent.getX();
        motionEvent.getY();
        throw new ClassCastException();
    }

    @Override // p005B0.AbstractC0042a, p004B.AbstractC0032b
    /* renamed from: k */
    public final boolean mo114k(CoordinatorLayout coordinatorLayout, View view, int i) {
        throw new ClassCastException();
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: l */
    public final boolean mo115l(CoordinatorLayout coordinatorLayout, View view, int i, int i3, int i4) {
        throw new ClassCastException();
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: n */
    public final /* synthetic */ void mo117n(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i3, int[] iArr, int i4) {
        throw new ClassCastException();
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: o */
    public final void mo118o(CoordinatorLayout coordinatorLayout, View view, int i, int i3, int i4, int[] iArr) {
        throw new ClassCastException();
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: q */
    public final void mo120q(View view, Parcelable parcelable) {
        throw new ClassCastException();
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: r */
    public final Parcelable mo121r(View view) {
        throw new ClassCastException();
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: s */
    public final boolean mo122s(View view, int i, int i3) {
        throw new ClassCastException();
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: t */
    public final void mo123t(View view, View view2, int i) {
        throw new ClassCastException();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    @Override // p004B.AbstractC0032b
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo124u(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker2 = this.f4038f;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
                this.f4038f.computeCurrentVelocity(1000);
                this.f4038f.getYVelocity(this.f4035c);
                view.getClass();
                throw new ClassCastException();
            }
        } else {
            if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f4035c);
                if (findPointerIndex == -1) {
                    return false;
                }
                this.f4036d = (int) motionEvent.getY(findPointerIndex);
                view.getClass();
                throw new ClassCastException();
            }
            if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i = motionEvent.getActionIndex() != 0 ? 0 : 1;
                    this.f4035c = motionEvent.getPointerId(i);
                    this.f4036d = (int) (motionEvent.getY(i) + 0.5f);
                }
                velocityTracker = this.f4038f;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                return this.f4034b;
            }
        }
        this.f4034b = false;
        this.f4035c = -1;
        VelocityTracker velocityTracker3 = this.f4038f;
        if (velocityTracker3 != null) {
            velocityTracker3.recycle();
            this.f4038f = null;
        }
        velocityTracker = this.f4038f;
        if (velocityTracker != null) {
        }
        return this.f4034b;
    }

    public AppBarLayout$BaseBehavior(Context context, AttributeSet attributeSet) {
    }
}
