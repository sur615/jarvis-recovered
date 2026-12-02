package p004B;

import android.graphics.Matrix;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: B.k */
/* loaded from: classes.dex */
public abstract class AbstractC0041k {

    /* renamed from: a */
    public static final ThreadLocal f121a = new ThreadLocal();

    /* renamed from: b */
    public static final ThreadLocal f122b = new ThreadLocal();

    /* renamed from: a */
    public static void m161a(CoordinatorLayout coordinatorLayout, View view, Matrix matrix) {
        Object parent = view.getParent();
        if ((parent instanceof View) && parent != coordinatorLayout) {
            m161a(coordinatorLayout, (View) parent, matrix);
            matrix.preTranslate(-r0.getScrollX(), -r0.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        if (view.getMatrix().isIdentity()) {
            return;
        }
        matrix.preConcat(view.getMatrix());
    }
}
