package p075U0;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* renamed from: U0.p */
/* loaded from: classes.dex */
public final class C0763p extends AbstractC0765r {

    /* renamed from: h */
    public static final RectF f2534h = new RectF();

    /* renamed from: b */
    public final float f2535b;

    /* renamed from: c */
    public final float f2536c;

    /* renamed from: d */
    public final float f2537d;

    /* renamed from: e */
    public final float f2538e;

    /* renamed from: f */
    public float f2539f;

    /* renamed from: g */
    public float f2540g;

    public C0763p(float f3, float f4, float f5, float f6) {
        this.f2535b = f3;
        this.f2536c = f4;
        this.f2537d = f5;
        this.f2538e = f6;
    }

    @Override // p075U0.AbstractC0765r
    /* renamed from: a */
    public final void mo1661a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f2543a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        RectF rectF = f2534h;
        rectF.set(this.f2535b, this.f2536c, this.f2537d, this.f2538e);
        path.arcTo(rectF, this.f2539f, this.f2540g, false);
        path.transform(matrix);
    }
}
