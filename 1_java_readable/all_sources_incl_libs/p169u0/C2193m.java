package p169u0;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import java.util.ArrayList;
import p020F.C0201d;
import p024G.C0231f;
import p161s.C2012b;

/* renamed from: u0.m */
/* loaded from: classes.dex */
public final class C2193m {

    /* renamed from: p */
    public static final Matrix f7201p = new Matrix();

    /* renamed from: a */
    public final Path f7202a;

    /* renamed from: b */
    public final Path f7203b;

    /* renamed from: c */
    public final Matrix f7204c;

    /* renamed from: d */
    public Paint f7205d;

    /* renamed from: e */
    public Paint f7206e;

    /* renamed from: f */
    public PathMeasure f7207f;

    /* renamed from: g */
    public final C2190j f7208g;

    /* renamed from: h */
    public float f7209h;

    /* renamed from: i */
    public float f7210i;

    /* renamed from: j */
    public float f7211j;

    /* renamed from: k */
    public float f7212k;

    /* renamed from: l */
    public int f7213l;

    /* renamed from: m */
    public String f7214m;

    /* renamed from: n */
    public Boolean f7215n;

    /* renamed from: o */
    public final C2012b f7216o;

    public C2193m() {
        this.f7204c = new Matrix();
        this.f7209h = 0.0f;
        this.f7210i = 0.0f;
        this.f7211j = 0.0f;
        this.f7212k = 0.0f;
        this.f7213l = 255;
        this.f7214m = null;
        this.f7215n = null;
        this.f7216o = new C2012b();
        this.f7208g = new C2190j();
        this.f7202a = new Path();
        this.f7203b = new Path();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e6, code lost:
    
        if (r0.f7182j != 1.0f) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m4574a(C2190j c2190j, Matrix matrix, Canvas canvas, int i, int i3) {
        Matrix matrix2;
        int i4;
        float f3;
        int i5 = 1;
        c2190j.f7187a.set(matrix);
        Matrix matrix3 = c2190j.f7187a;
        matrix3.preConcat(c2190j.f7196j);
        canvas.save();
        ?? r11 = 0;
        int i6 = 0;
        while (true) {
            ArrayList arrayList = c2190j.f7188b;
            if (i6 >= arrayList.size()) {
                canvas.restore();
                return;
            }
            AbstractC2191k abstractC2191k = (AbstractC2191k) arrayList.get(i6);
            if (abstractC2191k instanceof C2190j) {
                m4574a((C2190j) abstractC2191k, matrix3, canvas, i, i3);
                i4 = i5;
                matrix2 = matrix3;
            } else if (abstractC2191k instanceof AbstractC2192l) {
                AbstractC2192l abstractC2192l = (AbstractC2192l) abstractC2191k;
                float f4 = i / this.f7211j;
                float f5 = i3 / this.f7212k;
                float min = Math.min(f4, f5);
                Matrix matrix4 = this.f7204c;
                matrix4.set(matrix3);
                matrix4.postScale(f4, f5);
                float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                matrix3.mapVectors(fArr);
                float hypot = (float) Math.hypot(fArr[r11], fArr[i5]);
                matrix2 = matrix3;
                float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                float f6 = (fArr[r11] * fArr[3]) - (fArr[1] * fArr[2]);
                float max = Math.max(hypot, hypot2);
                float abs = max > 0.0f ? Math.abs(f6) / max : 0.0f;
                if (abs != 0.0f) {
                    Path path = this.f7202a;
                    abstractC2192l.getClass();
                    path.reset();
                    C0231f[] c0231fArr = abstractC2192l.f7198a;
                    if (c0231fArr != null) {
                        C0231f.m553b(c0231fArr, path);
                    }
                    Path path2 = this.f7203b;
                    path2.reset();
                    if (abstractC2192l instanceof C2188h) {
                        path2.setFillType(abstractC2192l.f7200c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                        path2.addPath(path, matrix4);
                        canvas.clipPath(path2);
                    } else {
                        C2189i c2189i = (C2189i) abstractC2192l;
                        float f7 = c2189i.f7181i;
                        float f8 = f7 == 0.0f ? 1.0f : 1.0f;
                        float f9 = c2189i.f7183k;
                        float f10 = (f7 + f9) % f8;
                        float f11 = (c2189i.f7182j + f9) % f8;
                        if (this.f7207f == null) {
                            this.f7207f = new PathMeasure();
                        }
                        this.f7207f.setPath(path, r11);
                        float length = this.f7207f.getLength();
                        float f12 = f10 * length;
                        float f13 = f11 * length;
                        path.reset();
                        if (f12 > f13) {
                            this.f7207f.getSegment(f12, length, path, true);
                            f3 = 0.0f;
                            this.f7207f.getSegment(0.0f, f13, path, true);
                        } else {
                            f3 = 0.0f;
                            this.f7207f.getSegment(f12, f13, path, true);
                        }
                        path.rLineTo(f3, f3);
                        path2.addPath(path, matrix4);
                        C0201d c0201d = c2189i.f7178f;
                        if ((((Shader) c0201d.f727c) == null && c0201d.f726b == 0) ? r11 : true) {
                            if (this.f7206e == null) {
                                Paint paint = new Paint(1);
                                this.f7206e = paint;
                                paint.setStyle(Paint.Style.FILL);
                            }
                            Paint paint2 = this.f7206e;
                            Shader shader = (Shader) c0201d.f727c;
                            if (shader != null) {
                                shader.setLocalMatrix(matrix4);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(c2189i.f7180h * 255.0f));
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(255);
                                int i7 = c0201d.f726b;
                                float f14 = c2189i.f7180h;
                                PorterDuff.Mode mode = C2196p.f7230k;
                                paint2.setColor((i7 & 16777215) | (((int) (Color.alpha(i7) * f14)) << 24));
                            }
                            paint2.setColorFilter(null);
                            path2.setFillType(c2189i.f7200c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            canvas.drawPath(path2, paint2);
                        }
                        C0201d c0201d2 = c2189i.f7176d;
                        if (((Shader) c0201d2.f727c) != null || c0201d2.f726b != 0) {
                            if (this.f7205d == null) {
                                Paint paint3 = new Paint(1);
                                this.f7205d = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.f7205d;
                            Paint.Join join = c2189i.f7185m;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = c2189i.f7184l;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(c2189i.f7186n);
                            Shader shader2 = (Shader) c0201d2.f727c;
                            if (shader2 != null) {
                                shader2.setLocalMatrix(matrix4);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(c2189i.f7179g * 255.0f));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(255);
                                int i8 = c0201d2.f726b;
                                float f15 = c2189i.f7179g;
                                PorterDuff.Mode mode2 = C2196p.f7230k;
                                paint4.setColor((i8 & 16777215) | (((int) (Color.alpha(i8) * f15)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(c2189i.f7177e * abs * min);
                            canvas.drawPath(path2, paint4);
                        }
                    }
                }
                i4 = 1;
            } else {
                matrix2 = matrix3;
                i4 = i5;
            }
            i6 += i4;
            i5 = i4;
            matrix3 = matrix2;
            r11 = 0;
        }
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f7213l;
    }

    public void setAlpha(float f3) {
        setRootAlpha((int) (f3 * 255.0f));
    }

    public void setRootAlpha(int i) {
        this.f7213l = i;
    }

    public C2193m(C2193m c2193m) {
        this.f7204c = new Matrix();
        this.f7209h = 0.0f;
        this.f7210i = 0.0f;
        this.f7211j = 0.0f;
        this.f7212k = 0.0f;
        this.f7213l = 255;
        this.f7214m = null;
        this.f7215n = null;
        C2012b c2012b = new C2012b();
        this.f7216o = c2012b;
        this.f7208g = new C2190j(c2193m.f7208g, c2012b);
        this.f7202a = new Path(c2193m.f7202a);
        this.f7203b = new Path(c2193m.f7203b);
        this.f7209h = c2193m.f7209h;
        this.f7210i = c2193m.f7210i;
        this.f7211j = c2193m.f7211j;
        this.f7212k = c2193m.f7212k;
        this.f7213l = c2193m.f7213l;
        this.f7214m = c2193m.f7214m;
        String str = c2193m.f7214m;
        if (str != null) {
            c2012b.put(str, this);
        }
        this.f7215n = c2193m.f7215n;
    }
}
