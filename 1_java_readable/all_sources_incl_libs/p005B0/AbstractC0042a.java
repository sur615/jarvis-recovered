package p005B0;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.WeakHashMap;
import p004B.AbstractC0032b;
import p055P.AbstractC0521P;

/* renamed from: B0.a */
/* loaded from: classes.dex */
public abstract class AbstractC0042a extends AbstractC0032b {

    /* renamed from: a */
    public C0043b f123a;

    @Override // p004B.AbstractC0032b
    /* renamed from: k */
    public boolean mo114k(CoordinatorLayout coordinatorLayout, View view, int i) {
        mo162v(coordinatorLayout, view, i);
        if (this.f123a == null) {
            this.f123a = new C0043b(view);
        }
        C0043b c0043b = this.f123a;
        View view2 = c0043b.f125c;
        c0043b.f124b = view2.getTop();
        c0043b.f126d = view2.getLeft();
        C0043b c0043b2 = this.f123a;
        View view3 = c0043b2.f125c;
        int top = 0 - (view3.getTop() - c0043b2.f124b);
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        view3.offsetTopAndBottom(top);
        view3.offsetLeftAndRight(0 - (view3.getLeft() - c0043b2.f126d));
        return true;
    }

    /* renamed from: v */
    public void mo162v(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.m2166q(view, i);
    }
}
