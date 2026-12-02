package p003A2;

import java.util.concurrent.TimeUnit;
import p186y2.AbstractC2351a;
import p186y2.AbstractC2373w;

/* renamed from: A2.l */
/* loaded from: classes.dex */
public abstract class AbstractC0028l {

    /* renamed from: a */
    public static final String f80a;

    /* renamed from: b */
    public static final long f81b;

    /* renamed from: c */
    public static final int f82c;

    /* renamed from: d */
    public static final int f83d;

    /* renamed from: e */
    public static final long f84e;

    /* renamed from: f */
    public static final C0023g f85f;

    /* renamed from: g */
    public static final C0026j f86g;

    /* renamed from: h */
    public static final C0026j f87h;

    static {
        String str;
        int i = AbstractC2373w.f7823a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f80a = str;
        f81b = AbstractC2351a.m4904j("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i3 = AbstractC2373w.f7823a;
        if (i3 < 2) {
            i3 = 2;
        }
        f82c = AbstractC2351a.m4905k("kotlinx.coroutines.scheduler.core.pool.size", i3, 1, 0, 8);
        f83d = AbstractC2351a.m4905k("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        f84e = TimeUnit.SECONDS.toNanos(AbstractC2351a.m4904j("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f85f = C0023g.f74a;
        f86g = new C0026j(0);
        f87h = new C0026j(1);
    }
}
