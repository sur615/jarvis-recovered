package p165t0;

import android.graphics.Matrix;
import android.view.View;

/* renamed from: t0.y */
/* loaded from: classes.dex */
public abstract class AbstractC2098y {
    /* renamed from: a */
    public static void m4395a(View view, Matrix matrix) {
        view.setAnimationMatrix(matrix);
    }

    /* renamed from: b */
    public static void m4396b(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    /* renamed from: c */
    public static void m4397c(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
