package p170u1;

import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p092a.AbstractC0979a;
import p189z1.C2398a;

/* renamed from: u1.a */
/* loaded from: classes.dex */
public abstract class AbstractC2197a {
    /* renamed from: a */
    public static C2398a m4576a(int i, byte[] bArr) {
        int i3;
        if (i > 0 && (i3 = i / 2) >= 4) {
            int i4 = 0;
            int i5 = 0;
            double d3 = 0.0d;
            double d4 = 0.0d;
            double d5 = 0.0d;
            double d6 = 0.0d;
            int i6 = 0;
            int i7 = 0;
            while (true) {
                if (i4 >= i - 1) {
                    break;
                }
                int i8 = (bArr[i4] & 255) | (bArr[i4 + 1] << 8);
                int i9 = i3;
                d3 += i8 * i8;
                if (i6 > 0) {
                    if ((i8 >= 0 && i5 < 0) || (i8 < 0 && i5 >= 0)) {
                        i7++;
                    }
                    int i10 = i8 - i5;
                    d5 += i10 * i10;
                }
                d6 += (i8 - d6) * 0.17d;
                d4 += d6 * d6;
                i6++;
                i4 += 2;
                i5 = i8;
                i3 = i9;
            }
            int i11 = i3;
            double d7 = i11;
            float m2049l = AbstractC0979a.m2049l((float) (Math.sqrt(d3 / d7) / 3500.0d), 0.0f, 1.0f);
            if (m2049l < 0.015f) {
                return new C2398a(30, m2049l);
            }
            int i12 = i11 - 1;
            float m2049l2 = AbstractC0979a.m2049l((16000 / 2.0f) * (i7 / (i12 < 1 ? 1 : i12)), 80.0f, 3500.0f);
            float m2049l3 = AbstractC0979a.m2049l(((float) (Math.sqrt(d4 / d7) / 2500.0d)) * 1.2f, 0.0f, 1.0f);
            float m2049l4 = AbstractC0979a.m2049l(((float) (Math.sqrt(d5 / (i12 >= 1 ? i12 : 1)) / 3000.0d)) * 1.1f, 0.0f, 1.0f);
            return new C2398a(m2049l, m2049l2, m2049l3, AbstractC0979a.m2049l(((1.3f * m2049l) - (0.4f * m2049l3)) - (0.3f * m2049l4), 0.0f, 1.0f), m2049l4);
        }
        return new C2398a(31, 0.0f);
    }

    /* renamed from: b */
    public static float m4577b(int i, byte[] bArr) {
        int i3;
        if (i <= 0 || (i3 = i / 2) == 0) {
            return 0.0f;
        }
        double d3 = 0.0d;
        for (int i4 = 0; i4 < i - 1; i4 += 2) {
            int i5 = (bArr[i4] & 255) | (bArr[i4 + 1] << 8);
            d3 += i5 * i5;
        }
        return AbstractC0979a.m2049l((float) (Math.sqrt(d3 / i3) / 3500.0d), 0.0f, 1.0f);
    }

    /* renamed from: c */
    public static View m4578c(View view, int i) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View findViewById = viewGroup.getChildAt(i3).findViewById(i);
            if (findViewById != null) {
                return findViewById;
            }
        }
        return null;
    }

    /* renamed from: d */
    public abstract Method mo4579d(Field field, Class cls);

    /* renamed from: e */
    public abstract Constructor mo4580e(Class cls);

    /* renamed from: f */
    public abstract String[] mo4581f(Class cls);

    /* renamed from: g */
    public abstract boolean mo4582g(Class cls);
}
