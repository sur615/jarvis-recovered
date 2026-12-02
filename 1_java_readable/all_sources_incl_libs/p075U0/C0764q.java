package p075U0;

import android.graphics.Matrix;
import android.graphics.Path;

/* renamed from: U0.q */
/* loaded from: classes.dex */
public final class C0764q extends AbstractC0765r {

    /* renamed from: b */
    public float f2541b;

    /* renamed from: c */
    public float f2542c;

    @Override // p075U0.AbstractC0765r
    /* renamed from: a */
    public final void mo1661a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f2543a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f2541b, this.f2542c);
        path.transform(matrix);
    }
}
