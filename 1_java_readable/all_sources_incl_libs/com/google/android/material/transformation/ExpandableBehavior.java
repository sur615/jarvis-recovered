package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p004B.AbstractC0032b;
import p055P.AbstractC0521P;

@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends AbstractC0032b {
    public ExpandableBehavior() {
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: f */
    public abstract void mo109f(View view);

    @Override // p004B.AbstractC0032b
    /* renamed from: h */
    public final boolean mo111h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        view2.getClass();
        throw new ClassCastException();
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: k */
    public final boolean mo114k(CoordinatorLayout coordinatorLayout, View view, int i) {
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        if (!view.isLaidOut()) {
            ArrayList m2161j = coordinatorLayout.m2161j(view);
            int size = m2161j.size();
            for (int i3 = 0; i3 < size; i3++) {
                mo109f(view);
            }
        }
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
    }
}
