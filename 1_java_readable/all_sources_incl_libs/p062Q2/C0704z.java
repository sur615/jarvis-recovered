package p062Q2;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: Q2.z */
/* loaded from: classes.dex */
public class C0704z {

    /* renamed from: d */
    public static final C0703y f2343d = new C0703y();

    /* renamed from: a */
    public boolean f2344a;

    /* renamed from: b */
    public long f2345b;

    /* renamed from: c */
    public long f2346c;

    /* renamed from: a */
    public C0704z mo1498a() {
        this.f2344a = false;
        return this;
    }

    /* renamed from: b */
    public C0704z mo1499b() {
        this.f2346c = 0L;
        return this;
    }

    /* renamed from: c */
    public long mo1500c() {
        if (this.f2344a) {
            return this.f2345b;
        }
        throw new IllegalStateException("No deadline");
    }

    /* renamed from: d */
    public C0704z mo1501d(long j) {
        this.f2344a = true;
        this.f2345b = j;
        return this;
    }

    /* renamed from: e */
    public boolean mo1502e() {
        return this.f2344a;
    }

    /* renamed from: f */
    public void mo1503f() {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f2344a && this.f2345b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* renamed from: g */
    public C0704z mo1504g(long j, TimeUnit timeUnit) {
        AbstractC1547i.m3505e("unit", timeUnit);
        if (j >= 0) {
            this.f2346c = timeUnit.toNanos(j);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j).toString());
    }

    /* renamed from: h */
    public long mo1505h() {
        return this.f2346c;
    }
}
