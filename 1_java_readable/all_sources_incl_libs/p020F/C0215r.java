package p020F;

/* renamed from: F.r */
/* loaded from: classes.dex */
public final class C0215r {

    /* renamed from: k */
    public static final C0215r f754k;

    /* renamed from: a */
    public final float f755a;

    /* renamed from: b */
    public final float f756b;

    /* renamed from: c */
    public final float f757c;

    /* renamed from: d */
    public final float f758d;

    /* renamed from: e */
    public final float f759e;

    /* renamed from: f */
    public final float f760f;

    /* renamed from: g */
    public final float[] f761g;

    /* renamed from: h */
    public final float f762h;

    /* renamed from: i */
    public final float f763i;

    /* renamed from: j */
    public final float f764j;

    static {
        float[] fArr = AbstractC0199b.f719c;
        float m504l = (float) ((AbstractC0199b.m504l() * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = AbstractC0199b.f717a;
        float f3 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f4 = fArr3[0] * f3;
        float f5 = fArr[1];
        float f6 = (fArr3[1] * f5) + f4;
        float f7 = fArr[2];
        float f8 = (fArr3[2] * f7) + f6;
        float[] fArr4 = fArr2[1];
        float f9 = (fArr4[2] * f7) + (fArr4[1] * f5) + (fArr4[0] * f3);
        float[] fArr5 = fArr2[2];
        float f10 = (f7 * fArr5[2]) + (f5 * fArr5[1]) + (f3 * fArr5[0]);
        float f11 = ((double) 1.0f) >= 0.9d ? 0.69f : 0.655f;
        float exp = (1.0f - (((float) Math.exp(((-m504l) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d3 = exp;
        if (d3 > 1.0d) {
            exp = 1.0f;
        } else if (d3 < 0.0d) {
            exp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f8) * exp) + 1.0f) - exp, (((100.0f / f9) * exp) + 1.0f) - exp, (((100.0f / f10) * exp) + 1.0f) - exp};
        float f12 = 1.0f / ((5.0f * m504l) + 1.0f);
        float f13 = f12 * f12 * f12 * f12;
        float f14 = 1.0f - f13;
        float cbrt = (0.1f * f14 * f14 * ((float) Math.cbrt(m504l * 5.0d))) + (f13 * m504l);
        float m504l2 = AbstractC0199b.m504l() / fArr[1];
        double d4 = m504l2;
        float sqrt = ((float) Math.sqrt(d4)) + 1.48f;
        float pow = 0.725f / ((float) Math.pow(d4, 0.2d));
        float[] fArr7 = {(float) Math.pow(((fArr6[0] * cbrt) * f8) / 100.0d, 0.42d), (float) Math.pow(((fArr6[1] * cbrt) * f9) / 100.0d, 0.42d), (float) Math.pow(((fArr6[2] * cbrt) * f10) / 100.0d, 0.42d)};
        float f15 = fArr7[0];
        float f16 = (f15 * 400.0f) / (f15 + 27.13f);
        float f17 = fArr7[1];
        float f18 = (f17 * 400.0f) / (f17 + 27.13f);
        float f19 = fArr7[2];
        float[] fArr8 = {f16, f18, (400.0f * f19) / (f19 + 27.13f)};
        f754k = new C0215r(m504l2, ((fArr8[2] * 0.05f) + (fArr8[0] * 2.0f) + fArr8[1]) * pow, pow, pow, f11, 1.0f, fArr6, cbrt, (float) Math.pow(cbrt, 0.25d), sqrt);
    }

    public C0215r(float f3, float f4, float f5, float f6, float f7, float f8, float[] fArr, float f9, float f10, float f11) {
        this.f760f = f3;
        this.f755a = f4;
        this.f756b = f5;
        this.f757c = f6;
        this.f758d = f7;
        this.f759e = f8;
        this.f761g = fArr;
        this.f762h = f9;
        this.f763i = f10;
        this.f764j = f11;
    }
}
