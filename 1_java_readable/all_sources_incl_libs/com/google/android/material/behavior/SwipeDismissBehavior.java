package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.WeakHashMap;
import p004B.AbstractC0032b;
import p004B.C0031a;
import p009C0.C0080b;
import p055P.AbstractC0521P;
import p059Q.C0614d;
import p081W0.C0840e;
import p086Y.C0919e;

/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends AbstractC0032b {

    /* renamed from: a */
    public C0919e f4054a;

    /* renamed from: b */
    public C0840e f4055b;

    /* renamed from: c */
    public boolean f4056c;

    /* renamed from: d */
    public boolean f4057d;

    /* renamed from: e */
    public int f4058e = 2;

    /* renamed from: f */
    public float f4059f = 0.0f;

    /* renamed from: g */
    public float f4060g = 0.5f;

    /* renamed from: h */
    public final C0080b f4061h = new C0080b(this);

    @Override // p004B.AbstractC0032b
    /* renamed from: j */
    public boolean mo113j(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z2 = this.f4056c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z2 = coordinatorLayout.m2164o(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f4056c = z2;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f4056c = false;
        }
        if (!z2) {
            return false;
        }
        if (this.f4054a == null) {
            this.f4054a = new C0919e(coordinatorLayout.getContext(), coordinatorLayout, this.f4061h);
        }
        return !this.f4057d && this.f4054a.m1884p(motionEvent);
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: k */
    public final boolean mo114k(CoordinatorLayout coordinatorLayout, View view, int i) {
        int i3 = 1;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            AbstractC0521P.m1221i(view, 1048576);
            AbstractC0521P.m1219g(view, 0);
            if (mo2555v(view)) {
                AbstractC0521P.m1222j(view, C0614d.f2140j, new C0031a(i3, this));
            }
        }
        return false;
    }

    @Override // p004B.AbstractC0032b
    /* renamed from: u */
    public final boolean mo124u(View view, MotionEvent motionEvent) {
        if (this.f4054a == null) {
            return false;
        }
        if (this.f4057d && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f4054a.m1878j(motionEvent);
        return true;
    }

    /* renamed from: v */
    public boolean mo2555v(View view) {
        return true;
    }
}
