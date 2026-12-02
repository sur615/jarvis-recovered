package p089Z;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p010C1.AbstractC0087a;
import p012D.RunnableC0140a;
import p017E0.C0178e;
import p034I1.C0338g;
import p045M.AbstractC0457c;
import p045M.C0462h;
import p051O.AbstractC0485e;
import p075U0.C0752e;
import p092a.AbstractC0979a;

/* renamed from: Z.r */
/* loaded from: classes.dex */
public final class C0960r implements InterfaceC0951i {

    /* renamed from: b */
    public final Context f3163b;

    /* renamed from: c */
    public final C0338g f3164c;

    /* renamed from: d */
    public final C0752e f3165d;

    /* renamed from: e */
    public final Object f3166e;

    /* renamed from: f */
    public Handler f3167f;

    /* renamed from: g */
    public ThreadPoolExecutor f3168g;

    /* renamed from: h */
    public ThreadPoolExecutor f3169h;

    /* renamed from: i */
    public AbstractC0979a f3170i;

    public C0960r(Context context, C0338g c0338g) {
        C0752e c0752e = C0961s.f3171f;
        this.f3166e = new Object();
        AbstractC0485e.m1095d("Context cannot be null", context);
        this.f3163b = context.getApplicationContext();
        this.f3164c = c0338g;
        this.f3165d = c0752e;
    }

    @Override // p089Z.InterfaceC0951i
    /* renamed from: a */
    public final void mo86a(AbstractC0979a abstractC0979a) {
        synchronized (this.f3166e) {
            this.f3170i = abstractC0979a;
        }
        synchronized (this.f3166e) {
            try {
                if (this.f3170i == null) {
                    return;
                }
                if (this.f3168g == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0943a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f3169h = threadPoolExecutor;
                    this.f3168g = threadPoolExecutor;
                }
                this.f3168g.execute(new RunnableC0140a(11, this));
            } finally {
            }
        }
    }

    /* renamed from: b */
    public final void m1975b() {
        synchronized (this.f3166e) {
            try {
                this.f3170i = null;
                Handler handler = this.f3167f;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f3167f = null;
                ThreadPoolExecutor threadPoolExecutor = this.f3169h;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f3168g = null;
                this.f3169h = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public final C0462h m1976c() {
        try {
            C0752e c0752e = this.f3165d;
            Context context = this.f3163b;
            C0338g c0338g = this.f3164c;
            c0752e.getClass();
            C0178e m1039a = AbstractC0457c.m1039a(context, c0338g);
            int i = m1039a.f653b;
            if (i != 0) {
                throw new RuntimeException(AbstractC0087a.m238k(i, "fetchFonts failed (", ")"));
            }
            C0462h[] c0462hArr = (C0462h[]) m1039a.f654c;
            if (c0462hArr == null || c0462hArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return c0462hArr[0];
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("provider not found", e);
        }
    }
}
