package p145o;

import android.os.Looper;
import p040K2.AbstractC0407d;
import p127j0.ExecutorC1500c;

/* renamed from: o.a */
/* loaded from: classes.dex */
public final class C1893a extends AbstractC0407d {

    /* renamed from: g */
    public static volatile C1893a f6521g;

    /* renamed from: h */
    public static final ExecutorC1500c f6522h = new ExecutorC1500c(1);

    /* renamed from: f */
    public final C1896d f6523f = new C1896d();

    /* renamed from: u0 */
    public static C1893a m4149u0() {
        if (f6521g != null) {
            return f6521g;
        }
        synchronized (C1893a.class) {
            try {
                if (f6521g == null) {
                    f6521g = new C1893a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f6521g;
    }

    /* renamed from: v0 */
    public final void m4150v0(Runnable runnable) {
        C1896d c1896d = this.f6523f;
        if (c1896d.f6527h == null) {
            synchronized (c1896d.f6525f) {
                try {
                    if (c1896d.f6527h == null) {
                        c1896d.f6527h = C1896d.m4152u0(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        c1896d.f6527h.post(runnable);
    }
}
