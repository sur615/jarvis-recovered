package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p004B.AbstractC0032b;
import p004B.C0035e;
import p188z0.AbstractC2397a;

/* loaded from: classes.dex */
public class FloatingActionButton$BaseBehavior<T> extends AbstractC0032b {
    public FloatingActionButton$BaseBehavior() {
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: e */
    public final boolean mo108e(View view) {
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

    public FloatingActionButton$BaseBehavior(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2397a.f8077h);
        obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
    }
}
