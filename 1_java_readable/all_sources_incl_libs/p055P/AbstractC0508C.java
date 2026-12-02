package p055P;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: P.C */
/* loaded from: classes.dex */
public abstract class AbstractC0508C {
    /* renamed from: a */
    public static WindowInsets m1139a(View view, WindowInsets windowInsets) {
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    /* renamed from: b */
    public static WindowInsets m1140b(View view, WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }

    /* renamed from: c */
    public static void m1141c(View view) {
        view.requestApplyInsets();
    }
}
