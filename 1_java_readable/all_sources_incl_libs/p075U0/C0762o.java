package p075U0;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import p072T0.C0732a;

/* renamed from: U0.o */
/* loaded from: classes.dex */
public final class C0762o extends AbstractC0766s {

    /* renamed from: c */
    public final C0764q f2531c;

    /* renamed from: d */
    public final float f2532d;

    /* renamed from: e */
    public final float f2533e;

    public C0762o(C0764q c0764q, float f3, float f4) {
        this.f2531c = c0764q;
        this.f2532d = f3;
        this.f2533e = f4;
    }

    @Override // p075U0.AbstractC0766s
    /* renamed from: a */
    public final void mo1659a(Matrix matrix, C0732a c0732a, int i, Canvas canvas) {
        C0764q c0764q = this.f2531c;
        float f3 = c0764q.f2542c;
        float f4 = this.f2533e;
        float f5 = c0764q.f2541b;
        float f6 = this.f2532d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f3 - f4, f5 - f6), 0.0f);
        Matrix matrix2 = this.f2545a;
        matrix2.set(matrix);
        matrix2.preTranslate(f6, f4);
        matrix2.preRotate(m1660b());
        c0732a.getClass();
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int[] iArr = C0732a.f2417i;
        iArr[0] = c0732a.f2426f;
        iArr[1] = c0732a.f2425e;
        iArr[2] = c0732a.f2424d;
        Paint paint = c0732a.f2423c;
        float f7 = rectF.left;
        paint.setShader(new LinearGradient(f7, rectF.top, f7, rectF.bottom, iArr, C0732a.f2418j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    /* renamed from: b */
    public final float m1660b() {
        C0764q c0764q = this.f2531c;
        return (float) Math.toDegrees(Math.atan((c0764q.f2542c - this.f2533e) / (c0764q.f2541b - this.f2532d)));
    }
}
