package p062Q2;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: Q2.f */
/* loaded from: classes.dex */
public class C0684f extends C0704z {

    /* renamed from: h */
    public static final ReentrantLock f2290h;

    /* renamed from: i */
    public static final Condition f2291i;

    /* renamed from: j */
    public static final long f2292j;

    /* renamed from: k */
    public static final long f2293k;

    /* renamed from: l */
    public static C0684f f2294l;

    /* renamed from: e */
    public boolean f2295e;

    /* renamed from: f */
    public C0684f f2296f;

    /* renamed from: g */
    public long f2297g;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f2290h = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        AbstractC1547i.m3504d("newCondition(...)", newCondition);
        f2291i = newCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f2292j = millis;
        f2293k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* renamed from: i */
    public final void m1454i() {
        C0684f c0684f;
        long j = this.f2346c;
        boolean z2 = this.f2344a;
        if (j != 0 || z2) {
            ReentrantLock reentrantLock = f2290h;
            reentrantLock.lock();
            try {
                if (this.f2295e) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f2295e = true;
                if (f2294l == null) {
                    f2294l = new C0684f();
                    C0681c c0681c = new C0681c("Okio Watchdog");
                    c0681c.setDaemon(true);
                    c0681c.start();
                }
                long nanoTime = System.nanoTime();
                if (j != 0 && z2) {
                    this.f2297g = Math.min(j, mo1500c() - nanoTime) + nanoTime;
                } else if (j != 0) {
                    this.f2297g = j + nanoTime;
                } else {
                    if (!z2) {
                        throw new AssertionError();
                    }
                    this.f2297g = mo1500c();
                }
                long j3 = this.f2297g - nanoTime;
                C0684f c0684f2 = f2294l;
                AbstractC1547i.m3502b(c0684f2);
                while (true) {
                    c0684f = c0684f2.f2296f;
                    if (c0684f == null || j3 < c0684f.f2297g - nanoTime) {
                        break;
                    } else {
                        c0684f2 = c0684f;
                    }
                }
                this.f2296f = c0684f;
                c0684f2.f2296f = this;
                if (c0684f2 == f2294l) {
                    f2291i.signal();
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    /* renamed from: j */
    public final boolean m1455j() {
        ReentrantLock reentrantLock = f2290h;
        reentrantLock.lock();
        try {
            if (!this.f2295e) {
                return false;
            }
            this.f2295e = false;
            C0684f c0684f = f2294l;
            while (c0684f != null) {
                C0684f c0684f2 = c0684f.f2296f;
                if (c0684f2 == this) {
                    c0684f.f2296f = this.f2296f;
                    this.f2296f = null;
                    return false;
                }
                c0684f = c0684f2;
            }
            reentrantLock.unlock();
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: k */
    public void mo632k() {
    }
}
