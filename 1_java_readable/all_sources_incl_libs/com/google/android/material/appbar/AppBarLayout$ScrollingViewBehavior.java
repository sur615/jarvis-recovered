package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p004B.AbstractC0032b;
import p004B.C0035e;
import p005B0.AbstractC0042a;
import p040K2.AbstractC0415l;
import p055P.AbstractC0521P;
import p188z0.AbstractC2397a;

/* loaded from: classes.dex */
public class AppBarLayout$ScrollingViewBehavior extends AbstractC0042a {

    /* renamed from: b */
    public final int f4039b;

    public AppBarLayout$ScrollingViewBehavior() {
        new Rect();
        new Rect();
    }

    /* renamed from: w */
    public static void m2553w(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
        }
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: f */
    public final void mo109f(View view) {
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: h */
    public boolean mo111h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        AbstractC0032b abstractC0032b = ((C0035e) view2.getLayoutParams()).f97a;
        if (abstractC0032b instanceof AppBarLayout$BaseBehavior) {
            int bottom = view2.getBottom() - view.getTop();
            ((AppBarLayout$BaseBehavior) abstractC0032b).getClass();
            int i = this.f4039b;
            int m968i = bottom - (i == 0 ? 0 : AbstractC0415l.m968i((int) (0.0f * i), 0, i));
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            view.offsetTopAndBottom(m968i);
        }
        return false;
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: l */
    public final boolean mo115l(CoordinatorLayout coordinatorLayout, View view, int i, int i3, int i4) {
        int i5 = view.getLayoutParams().height;
        if (i5 != -1 && i5 != -2) {
            return false;
        }
        m2553w(coordinatorLayout.m2161j(view));
        return false;
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: p */
    public final void mo119p(CoordinatorLayout coordinatorLayout, View view) {
        m2553w(coordinatorLayout.m2161j(view));
    }

    @Override // p005B0.AbstractC0042a
    /* renamed from: v */
    public final void mo162v(CoordinatorLayout coordinatorLayout, View view, int i) {
        m2553w(coordinatorLayout.m2161j(view));
        coordinatorLayout.m2166q(view, i);
    }

    public AppBarLayout$ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        new Rect();
        new Rect();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2397a.f8094y);
        this.f4039b = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
    }
}
