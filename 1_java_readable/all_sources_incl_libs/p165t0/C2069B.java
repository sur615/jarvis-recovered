package p165t0;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;

/* renamed from: t0.B */
/* loaded from: classes.dex */
public class C2069B extends AbstractC2097x {

    /* renamed from: d */
    public static boolean f6897d = true;

    /* renamed from: e */
    public static boolean f6898e = true;

    /* renamed from: f */
    public static boolean f6899f = true;

    /* renamed from: g */
    public static boolean f6900g = true;

    @Override // p165t0.AbstractC2097x
    /* renamed from: d */
    public void mo4330d(View view, int i) {
        if (Build.VERSION.SDK_INT == 28) {
            super.mo4330d(view, i);
        } else if (f6900g) {
            try {
                AbstractC2068A.m4329a(view, i);
            } catch (NoSuchMethodError unused) {
                f6900g = false;
            }
        }
    }

    /* renamed from: e */
    public void mo4331e(View view, int i, int i3, int i4, int i5) {
        if (f6899f) {
            try {
                AbstractC2099z.m4398a(view, i, i3, i4, i5);
            } catch (NoSuchMethodError unused) {
                f6899f = false;
            }
        }
    }

    /* renamed from: f */
    public void mo4332f(View view, Matrix matrix) {
        if (f6897d) {
            try {
                AbstractC2098y.m4396b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f6897d = false;
            }
        }
    }

    /* renamed from: g */
    public void mo4333g(View view, Matrix matrix) {
        if (f6898e) {
            try {
                AbstractC2098y.m4397c(view, matrix);
            } catch (NoSuchMethodError unused) {
                f6898e = false;
            }
        }
    }
}
