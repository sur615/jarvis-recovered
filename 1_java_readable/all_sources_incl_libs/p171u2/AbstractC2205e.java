package p171u2;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;
import p085X1.C0909e;

/* renamed from: u2.e */
/* loaded from: classes.dex */
public abstract class AbstractC2205e {
    private static volatile Choreographer choreographer;

    static {
        Object m1591s;
        try {
            m1591s = new C2204d(m4591a(Looper.getMainLooper()));
        } catch (Throwable th) {
            m1591s = AbstractC0730a.m1591s(th);
        }
        if (m1591s instanceof C0909e) {
            m1591s = null;
        }
    }

    /* renamed from: a */
    public static final Handler m4591a(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            Object invoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
            AbstractC1547i.m3503c("null cannot be cast to non-null type android.os.Handler", invoke);
            return (Handler) invoke;
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (NoSuchMethodException unused) {
            return new Handler(looper);
        }
    }
}
