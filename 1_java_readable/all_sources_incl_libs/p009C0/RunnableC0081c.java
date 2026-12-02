package p009C0;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;
import p055P.AbstractC0521P;
import p081W0.C0840e;
import p086Y.C0919e;

/* renamed from: C0.c */
/* loaded from: classes.dex */
public final class RunnableC0081c implements Runnable {

    /* renamed from: b */
    public final View f343b;

    /* renamed from: c */
    public final boolean f344c;

    /* renamed from: d */
    public final /* synthetic */ SwipeDismissBehavior f345d;

    public RunnableC0081c(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z2) {
        this.f345d = swipeDismissBehavior;
        this.f343b = view;
        this.f344c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0840e c0840e;
        SwipeDismissBehavior swipeDismissBehavior = this.f345d;
        C0919e c0919e = swipeDismissBehavior.f4054a;
        View view = this.f343b;
        if (c0919e != null && c0919e.m1874f()) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            view.postOnAnimation(this);
        } else {
            if (!this.f344c || (c0840e = swipeDismissBehavior.f4055b) == null) {
                return;
            }
            c0840e.m1727a(view);
        }
    }
}
