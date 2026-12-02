package p186y2;

import java.lang.reflect.Method;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* renamed from: y2.c */
/* loaded from: classes.dex */
public abstract class AbstractC2353c {

    /* renamed from: a */
    public static final Method f7785a;

    static {
        Method method;
        try {
            method = ScheduledThreadPoolExecutor.class.getMethod("setRemoveOnCancelPolicy", Boolean.TYPE);
        } catch (Throwable unused) {
            method = null;
        }
        f7785a = method;
    }
}
