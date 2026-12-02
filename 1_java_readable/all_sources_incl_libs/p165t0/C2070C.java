package p165t0;

import android.graphics.Matrix;
import android.view.View;

/* renamed from: t0.C */
/* loaded from: classes.dex */
public final class C2070C extends C2069B {
    @Override // p165t0.AbstractC2097x
    /* renamed from: b */
    public final float mo4334b(View view) {
        float transitionAlpha;
        transitionAlpha = view.getTransitionAlpha();
        return transitionAlpha;
    }

    @Override // p165t0.AbstractC2097x
    /* renamed from: c */
    public final void mo4335c(View view, float f3) {
        view.setTransitionAlpha(f3);
    }

    @Override // p165t0.C2069B, p165t0.AbstractC2097x
    /* renamed from: d */
    public final void mo4330d(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // p165t0.C2069B
    /* renamed from: e */
    public final void mo4331e(View view, int i, int i3, int i4, int i5) {
        view.setLeftTopRightBottom(i, i3, i4, i5);
    }

    @Override // p165t0.C2069B
    /* renamed from: f */
    public final void mo4332f(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // p165t0.C2069B
    /* renamed from: g */
    public final void mo4333g(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
