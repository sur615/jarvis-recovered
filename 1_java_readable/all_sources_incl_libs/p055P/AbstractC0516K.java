package p055P;

import android.view.View;

/* renamed from: P.K */
/* loaded from: classes.dex */
public abstract class AbstractC0516K {
    /* renamed from: a */
    public static int m1204a(View view) {
        return view.getImportantForContentCapture();
    }

    /* renamed from: b */
    public static CharSequence m1205b(View view) {
        return view.getStateDescription();
    }

    /* renamed from: c */
    public static boolean m1206c(View view) {
        return view.isImportantForContentCapture();
    }

    /* renamed from: d */
    public static void m1207d(View view, int i) {
        view.setImportantForContentCapture(i);
    }

    /* renamed from: e */
    public static void m1208e(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }
}
