package p120h;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;
import p056P0.AbstractC0584c;
import p056P0.C0585d;

/* renamed from: h.v */
/* loaded from: classes.dex */
public abstract class AbstractC1443v {
    /* renamed from: a */
    public static OnBackInvokedDispatcher m3404a(Activity activity) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
        return onBackInvokedDispatcher;
    }

    /* renamed from: b */
    public static OnBackInvokedCallback m3405b(Object obj, LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B) {
        Objects.requireNonNull(layoutInflaterFactory2C1409B);
        C0585d c0585d = new C0585d(2, layoutInflaterFactory2C1409B);
        AbstractC0584c.m1365f(obj).registerOnBackInvokedCallback(1000000, c0585d);
        return c0585d;
    }

    /* renamed from: c */
    public static void m3406c(Object obj, Object obj2) {
        AbstractC0584c.m1365f(obj).unregisterOnBackInvokedCallback(AbstractC0584c.m1361b(obj2));
    }
}
