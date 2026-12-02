package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p004B.AbstractC0032b;
import p004B.C0035e;
import p188z0.AbstractC2397a;

/* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior */
/* loaded from: classes.dex */
public class C1216xe6e79f6<T> extends AbstractC0032b {
    public C1216xe6e79f6() {
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: e */
    public final /* synthetic */ boolean mo108e(View view) {
        throw new ClassCastException();
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: g */
    public final void mo110g(C0035e c0035e) {
        if (c0035e.f104h == 0) {
            c0035e.f104h = 80;
        }
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: h */
    public final boolean mo111h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        throw new ClassCastException();
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: k */
    public final boolean mo114k(CoordinatorLayout coordinatorLayout, View view, int i) {
        throw new ClassCastException();
    }

    public C1216xe6e79f6(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2397a.f8076g);
        obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.getBoolean(1, true);
        obtainStyledAttributes.recycle();
    }
}
