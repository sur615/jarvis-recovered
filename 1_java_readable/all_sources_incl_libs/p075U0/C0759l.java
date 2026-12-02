package p075U0;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;
import p004B.C0031a;
import p040K2.AbstractC0407d;

/* renamed from: U0.l */
/* loaded from: classes.dex */
public final class C0759l {

    /* renamed from: a */
    public final C0767t[] f2516a = new C0767t[4];

    /* renamed from: b */
    public final Matrix[] f2517b = new Matrix[4];

    /* renamed from: c */
    public final Matrix[] f2518c = new Matrix[4];

    /* renamed from: d */
    public final PointF f2519d = new PointF();

    /* renamed from: e */
    public final Path f2520e = new Path();

    /* renamed from: f */
    public final Path f2521f = new Path();

    /* renamed from: g */
    public final C0767t f2522g = new C0767t();

    /* renamed from: h */
    public final float[] f2523h = new float[2];

    /* renamed from: i */
    public final float[] f2524i = new float[2];

    /* renamed from: j */
    public final Path f2525j = new Path();

    /* renamed from: k */
    public final Path f2526k = new Path();

    /* renamed from: l */
    public final boolean f2527l = true;

    public C0759l() {
        for (int i = 0; i < 4; i++) {
            this.f2516a[i] = new C0767t();
            this.f2517b[i] = new Matrix();
            this.f2518c[i] = new Matrix();
        }
    }

    /* renamed from: a */
    public final void m1657a(C0757j c0757j, float f3, RectF rectF, C0031a c0031a, Path path) {
        Matrix[] matrixArr;
        Matrix[] matrixArr2;
        C0767t[] c0767tArr;
        int i;
        float[] fArr;
        int i3;
        C0759l c0759l = this;
        path.rewind();
        Path path2 = c0759l.f2520e;
        path2.rewind();
        Path path3 = c0759l.f2521f;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i4 = 0;
        while (true) {
            matrixArr = c0759l.f2518c;
            matrixArr2 = c0759l.f2517b;
            c0767tArr = c0759l.f2516a;
            i = 4;
            fArr = c0759l.f2523h;
            if (i4 >= 4) {
                break;
            }
            InterfaceC0750c interfaceC0750c = i4 != 1 ? i4 != 2 ? i4 != 3 ? c0757j.f2508f : c0757j.f2507e : c0757j.f2510h : c0757j.f2509g;
            AbstractC0407d abstractC0407d = i4 != 1 ? i4 != 2 ? i4 != 3 ? c0757j.f2504b : c0757j.f2503a : c0757j.f2506d : c0757j.f2505c;
            C0767t c0767t = c0767tArr[i4];
            abstractC0407d.getClass();
            abstractC0407d.mo899E(c0767t, f3, interfaceC0750c.mo1604a(rectF));
            int i5 = i4 + 1;
            float f4 = (i5 % 4) * 90;
            matrixArr2[i4].reset();
            PointF pointF = c0759l.f2519d;
            if (i4 == 1) {
                i3 = i5;
                pointF.set(rectF.right, rectF.bottom);
            } else if (i4 == 2) {
                i3 = i5;
                pointF.set(rectF.left, rectF.bottom);
            } else if (i4 != 3) {
                i3 = i5;
                pointF.set(rectF.right, rectF.top);
            } else {
                i3 = i5;
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i4].setTranslate(pointF.x, pointF.y);
            matrixArr2[i4].preRotate(f4);
            C0767t c0767t2 = c0767tArr[i4];
            fArr[0] = c0767t2.f2547b;
            fArr[1] = c0767t2.f2548c;
            matrixArr2[i4].mapPoints(fArr);
            matrixArr[i4].reset();
            matrixArr[i4].setTranslate(fArr[0], fArr[1]);
            matrixArr[i4].preRotate(f4);
            i4 = i3;
        }
        int i6 = 0;
        while (i6 < i) {
            C0767t c0767t3 = c0767tArr[i6];
            c0767t3.getClass();
            fArr[0] = 0.0f;
            fArr[1] = c0767t3.f2546a;
            matrixArr2[i6].mapPoints(fArr);
            if (i6 == 0) {
                path.moveTo(fArr[0], fArr[1]);
            } else {
                path.lineTo(fArr[0], fArr[1]);
            }
            c0767tArr[i6].m1663b(matrixArr2[i6], path);
            if (c0031a != null) {
                C0767t c0767t4 = c0767tArr[i6];
                Matrix matrix = matrixArr2[i6];
                C0754g c0754g = (C0754g) c0031a.f95c;
                BitSet bitSet = c0754g.f2483e;
                c0767t4.getClass();
                bitSet.set(i6, false);
                c0767t4.m1662a(c0767t4.f2550e);
                c0754g.f2481c[i6] = new C0760m(new ArrayList(c0767t4.f2552g), new Matrix(matrix));
            }
            int i7 = i6 + 1;
            int i8 = i7 % 4;
            C0767t c0767t5 = c0767tArr[i6];
            fArr[0] = c0767t5.f2547b;
            fArr[1] = c0767t5.f2548c;
            matrixArr2[i6].mapPoints(fArr);
            C0767t c0767t6 = c0767tArr[i8];
            c0767t6.getClass();
            float[] fArr2 = c0759l.f2524i;
            fArr2[0] = 0.0f;
            fArr2[1] = c0767t6.f2546a;
            matrixArr2[i8].mapPoints(fArr2);
            float max = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            C0767t c0767t7 = c0767tArr[i6];
            fArr[0] = c0767t7.f2547b;
            fArr[1] = c0767t7.f2548c;
            matrixArr2[i6].mapPoints(fArr);
            if (i6 == 1 || i6 == 3) {
                Math.abs(rectF.centerX() - fArr[0]);
            } else {
                Math.abs(rectF.centerY() - fArr[1]);
            }
            C0767t c0767t8 = c0759l.f2522g;
            c0767t8.m1665d(0.0f, 270.0f, 0.0f);
            (i6 != 1 ? i6 != 2 ? i6 != 3 ? c0757j.f2512j : c0757j.f2511i : c0757j.f2514l : c0757j.f2513k).getClass();
            c0767t8.m1664c(max, 0.0f);
            Path path4 = c0759l.f2525j;
            path4.reset();
            c0767t8.m1663b(matrixArr[i6], path4);
            if (c0759l.f2527l && (c0759l.m1658b(path4, i6) || c0759l.m1658b(path4, i8))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr[0] = 0.0f;
                fArr[1] = c0767t8.f2546a;
                matrixArr[i6].mapPoints(fArr);
                path2.moveTo(fArr[0], fArr[1]);
                c0767t8.m1663b(matrixArr[i6], path2);
            } else {
                c0767t8.m1663b(matrixArr[i6], path);
            }
            if (c0031a != null) {
                Matrix matrix2 = matrixArr[i6];
                C0754g c0754g2 = (C0754g) c0031a.f95c;
                c0754g2.f2483e.set(i6 + 4, false);
                c0767t8.m1662a(c0767t8.f2550e);
                c0754g2.f2482d[i6] = new C0760m(new ArrayList(c0767t8.f2552g), new Matrix(matrix2));
            }
            i = 4;
            c0759l = this;
            i6 = i7;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    /* renamed from: b */
    public final boolean m1658b(Path path, int i) {
        Path path2 = this.f2526k;
        path2.reset();
        this.f2516a[i].m1663b(this.f2517b[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }
}
