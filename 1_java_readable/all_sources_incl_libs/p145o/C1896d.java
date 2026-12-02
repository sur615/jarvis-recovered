package p145o;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p040K2.AbstractC0407d;

/* renamed from: o.d */
/* loaded from: classes.dex */
public final class C1896d extends AbstractC0407d {

    /* renamed from: f */
    public final Object f6525f = new Object();

    /* renamed from: g */
    public final ExecutorService f6526g = Executors.newFixedThreadPool(4, new ThreadFactoryC1894b());

    /* renamed from: h */
    public volatile Handler f6527h;

    /* renamed from: u0 */
    public static Handler m4152u0(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC1895c.m4151a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }
}
