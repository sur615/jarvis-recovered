package p009C0;

import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;
import p004B.C0040j;
import p040K2.AbstractC0407d;
import p055P.AbstractC0521P;
import p081W0.AbstractC0844i;
import p081W0.C0840e;

/* renamed from: C0.b */
/* loaded from: classes.dex */
public final class C0080b extends AbstractC0407d {

    /* renamed from: f */
    public int f340f;

    /* renamed from: g */
    public int f341g = -1;

    /* renamed from: h */
    public final /* synthetic */ SwipeDismissBehavior f342h;

    public C0080b(SwipeDismissBehavior swipeDismissBehavior) {
        this.f342h = swipeDismissBehavior;
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: Q */
    public final int mo215Q(View view) {
        return view.getWidth();
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: b0 */
    public final void mo216b0(View view, int i) {
        this.f341g = i;
        this.f340f = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.f342h;
            swipeDismissBehavior.f4057d = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.f4057d = false;
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: c0 */
    public final void mo217c0(int i) {
        C0840e c0840e = this.f342h.f4055b;
        if (c0840e != null) {
            AbstractC0844i abstractC0844i = c0840e.f2683b;
            if (i == 0) {
                C0040j.m126r().m133G(abstractC0844i.f2726v);
            } else if (i == 1 || i == 2) {
                C0040j.m126r().m127A(abstractC0844i.f2726v);
            }
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: d0 */
    public final void mo218d0(View view, int i, int i3) {
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f342h;
        float f3 = width * swipeDismissBehavior.f4059f;
        float width2 = view.getWidth() * swipeDismissBehavior.f4060g;
        float abs = Math.abs(i - this.f340f);
        if (abs <= f3) {
            view.setAlpha(1.0f);
        } else if (abs >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((abs - f3) / (width2 - f3))), 1.0f));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0053, code lost:
    
        if (java.lang.Math.abs(r1) >= java.lang.Math.round(r5 * 0.5f)) goto L27;
     */
    @Override // p040K2.AbstractC0407d
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo219e0(View view, float f3, float f4) {
        int i;
        C0840e c0840e;
        this.f341g = -1;
        int width = view.getWidth();
        boolean z2 = true;
        SwipeDismissBehavior swipeDismissBehavior = this.f342h;
        if (f3 != 0.0f) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            boolean z3 = view.getLayoutDirection() == 1;
            int i3 = swipeDismissBehavior.f4058e;
            if (i3 != 2) {
                if (i3 == 0) {
                    i = this.f340f;
                    z2 = false;
                } else {
                    i = this.f340f;
                    z2 = false;
                }
            }
            if (f3 >= 0.0f) {
                int left = view.getLeft();
                int i4 = this.f340f;
                if (left >= i4) {
                    i = i4 + width;
                }
            }
            i = this.f340f - width;
        } else {
            int left2 = view.getLeft() - this.f340f;
            float width2 = view.getWidth();
            swipeDismissBehavior.getClass();
        }
        if (swipeDismissBehavior.f4054a.m1883o(i, view.getTop())) {
            RunnableC0081c runnableC0081c = new RunnableC0081c(swipeDismissBehavior, view, z2);
            WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
            view.postOnAnimation(runnableC0081c);
        } else {
            if (!z2 || (c0840e = swipeDismissBehavior.f4055b) == null) {
                return;
            }
            c0840e.m1727a(view);
        }
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: i */
    public final int mo220i(View view, int i) {
        int width;
        int width2;
        int width3;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        boolean z2 = view.getLayoutDirection() == 1;
        int i3 = this.f342h.f4058e;
        if (i3 == 0) {
            if (z2) {
                width = this.f340f - view.getWidth();
                width2 = this.f340f;
            } else {
                width = this.f340f;
                width3 = view.getWidth();
                width2 = width3 + width;
            }
        } else if (i3 != 1) {
            width = this.f340f - view.getWidth();
            width2 = view.getWidth() + this.f340f;
        } else if (z2) {
            width = this.f340f;
            width3 = view.getWidth();
            width2 = width3 + width;
        } else {
            width = this.f340f - view.getWidth();
            width2 = this.f340f;
        }
        return Math.min(Math.max(width, i), width2);
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: j */
    public final int mo221j(View view, int i) {
        return view.getTop();
    }

    @Override // p040K2.AbstractC0407d
    /* renamed from: q0 */
    public final boolean mo222q0(View view, int i) {
        int i3 = this.f341g;
        return (i3 == -1 || i3 == i) && this.f342h.mo2555v(view);
    }
}
