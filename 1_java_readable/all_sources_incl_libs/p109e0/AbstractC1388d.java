package p109e0;

import android.util.Log;
import kotlin.jvm.internal.AbstractC1547i;
import p106d0.AbstractComponentCallbacksC1369t;

/* renamed from: e0.d */
/* loaded from: classes.dex */
public abstract class AbstractC1388d {

    /* renamed from: a */
    public static final C1387c f5086a = C1387c.f5085a;

    /* renamed from: a */
    public static C1387c m3304a(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        while (abstractComponentCallbacksC1369t != null) {
            if (abstractComponentCallbacksC1369t.m3291p()) {
                abstractComponentCallbacksC1369t.m3286k();
            }
            abstractComponentCallbacksC1369t = abstractComponentCallbacksC1369t.f5053v;
        }
        return f5086a;
    }

    /* renamed from: b */
    public static void m3305b(C1385a c1385a) {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(c1385a.f5080b.getClass().getName()), c1385a);
        }
    }

    /* renamed from: c */
    public static final void m3306c(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t, String str) {
        AbstractC1547i.m3505e("fragment", abstractComponentCallbacksC1369t);
        AbstractC1547i.m3505e("previousFragmentId", str);
        m3305b(new C1385a(abstractComponentCallbacksC1369t, "Attempting to reuse fragment " + abstractComponentCallbacksC1369t + " with previous ID " + str));
        m3304a(abstractComponentCallbacksC1369t).getClass();
    }
}
