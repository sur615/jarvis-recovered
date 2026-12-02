package p141n;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;
import p056P0.C0585d;

/* renamed from: n.W0 */
/* loaded from: classes.dex */
public abstract class AbstractC1805W0 {
    /* renamed from: a */
    public static OnBackInvokedDispatcher m4069a(View view) {
        return view.findOnBackInvokedDispatcher();
    }

    /* renamed from: b */
    public static OnBackInvokedCallback m4070b(Runnable runnable) {
        Objects.requireNonNull(runnable);
        return new C0585d(3, runnable);
    }

    /* renamed from: c */
    public static void m4071c(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
    }

    /* renamed from: d */
    public static void m4072d(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
