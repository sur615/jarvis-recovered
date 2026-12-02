package p024G;

import android.graphics.Color;

/* renamed from: G.a */
/* loaded from: classes.dex */
public abstract class AbstractC0226a {

    /* renamed from: a */
    public static final ThreadLocal f819a = new ThreadLocal();

    /* renamed from: a */
    public static int m541a(double d3, double d4, double d5) {
        double d6 = (((-0.4986d) * d5) + (((-1.5372d) * d4) + (3.2406d * d3))) / 100.0d;
        double d7 = ((0.0415d * d5) + ((1.8758d * d4) + ((-0.9689d) * d3))) / 100.0d;
        double d8 = ((1.057d * d5) + (((-0.204d) * d4) + (0.0557d * d3))) / 100.0d;
        double pow = d6 > 0.0031308d ? (Math.pow(d6, 0.4166666666666667d) * 1.055d) - 0.055d : d6 * 12.92d;
        double pow2 = d7 > 0.0031308d ? (Math.pow(d7, 0.4166666666666667d) * 1.055d) - 0.055d : d7 * 12.92d;
        double pow3 = d8 > 0.0031308d ? (Math.pow(d8, 0.4166666666666667d) * 1.055d) - 0.055d : d8 * 12.92d;
        int round = (int) Math.round(pow * 255.0d);
        int min = round < 0 ? 0 : Math.min(round, 255);
        int round2 = (int) Math.round(pow2 * 255.0d);
        int min2 = round2 < 0 ? 0 : Math.min(round2, 255);
        int round3 = (int) Math.round(pow3 * 255.0d);
        return Color.rgb(min, min2, round3 >= 0 ? Math.min(round3, 255) : 0);
    }

    /* renamed from: b */
    public static int m542b(int i, int i3, float f3) {
        float f4 = 1.0f - f3;
        return Color.argb((int) ((Color.alpha(i3) * f3) + (Color.alpha(i) * f4)), (int) ((Color.red(i3) * f3) + (Color.red(i) * f4)), (int) ((Color.green(i3) * f3) + (Color.green(i) * f4)), (int) ((Color.blue(i3) * f3) + (Color.blue(i) * f4)));
    }

    /* renamed from: c */
    public static int m543c(int i, int i3) {
        int alpha = Color.alpha(i3);
        int alpha2 = Color.alpha(i);
        int i4 = 255 - (((255 - alpha2) * (255 - alpha)) / 255);
        return Color.argb(i4, m544d(Color.red(i), alpha2, Color.red(i3), alpha, i4), m544d(Color.green(i), alpha2, Color.green(i3), alpha, i4), m544d(Color.blue(i), alpha2, Color.blue(i3), alpha, i4));
    }

    /* renamed from: d */
    public static int m544d(int i, int i3, int i4, int i5, int i6) {
        if (i6 == 0) {
            return 0;
        }
        return (((255 - i3) * (i4 * i5)) + ((i * 255) * i3)) / (i6 * 255);
    }

    /* renamed from: e */
    public static int m545e(int i, int i3) {
        if (i3 < 0 || i3 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i & 16777215) | (i3 << 24);
    }
}
