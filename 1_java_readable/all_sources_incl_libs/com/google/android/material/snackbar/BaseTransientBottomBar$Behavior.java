package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import p004B.C0031a;
import p004B.C0040j;
import p081W0.AbstractC0843h;
import p081W0.C0841f;

/* loaded from: classes.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {

    /* renamed from: i */
    public final C0031a f4317i;

    public BaseTransientBottomBar$Behavior() {
        C0031a c0031a = new C0031a(18, false);
        this.f4059f = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        this.f4060g = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        this.f4058e = 0;
        this.f4317i = c0031a;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, p004B.AbstractC0032b
    /* renamed from: j */
    public final boolean mo113j(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        C0031a c0031a = this.f4317i;
        c0031a.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                C0040j.m126r().m133G((C0841f) c0031a.f95c);
            }
        } else if (coordinatorLayout.m2164o(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            C0040j.m126r().m127A((C0841f) c0031a.f95c);
        }
        return super.mo113j(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    /* renamed from: v */
    public final boolean mo2555v(View view) {
        this.f4317i.getClass();
        return view instanceof AbstractC0843h;
    }
}
