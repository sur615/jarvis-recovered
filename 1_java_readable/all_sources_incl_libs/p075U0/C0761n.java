package p075U0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import p072T0.C0732a;

/* renamed from: U0.n */
/* loaded from: classes.dex */
public final class C0761n extends AbstractC0766s {

    /* renamed from: c */
    public final C0763p f2530c;

    public C0761n(C0763p c0763p) {
        this.f2530c = c0763p;
    }

    @Override // p075U0.AbstractC0766s
    /* renamed from: a */
    public final void mo1659a(Matrix matrix, C0732a c0732a, int i, Canvas canvas) {
        C0763p c0763p = this.f2530c;
        float f3 = c0763p.f2539f;
        float f4 = c0763p.f2540g;
        RectF rectF = new RectF(c0763p.f2535b, c0763p.f2536c, c0763p.f2537d, c0763p.f2538e);
        c0732a.getClass();
        boolean z2 = f4 < 0.0f;
        Path path = c0732a.f2427g;
        int[] iArr = C0732a.f2419k;
        if (z2) {
            iArr[0] = 0;
            iArr[1] = c0732a.f2426f;
            iArr[2] = c0732a.f2425e;
            iArr[3] = c0732a.f2424d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f3, f4);
            path.close();
            float f5 = -i;
            rectF.inset(f5, f5);
            iArr[0] = 0;
            iArr[1] = c0732a.f2424d;
            iArr[2] = c0732a.f2425e;
            iArr[3] = c0732a.f2426f;
        }
        float width = rectF.width() / 2.0f;
        if (width <= 0.0f) {
            return;
        }
        float f6 = 1.0f - (i / width);
        float[] fArr = C0732a.f2420l;
        fArr[1] = f6;
        fArr[2] = ((1.0f - f6) / 2.0f) + f6;
        RadialGradient radialGradient = new RadialGradient(rectF.centerX(), rectF.centerY(), width, iArr, fArr, Shader.TileMode.CLAMP);
        Paint paint = c0732a.f2422b;
        paint.setShader(radialGradient);
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z2) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, c0732a.f2428h);
        }
        canvas.drawArc(rectF, f3, f4, true, paint);
        canvas.restore();
    }
}
