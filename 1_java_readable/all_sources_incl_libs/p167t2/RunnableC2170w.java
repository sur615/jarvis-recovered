package p167t2;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import p099b2.InterfaceC1175i;

/* renamed from: t2.w */
/* loaded from: classes.dex */
public final class RunnableC2170w extends AbstractC2112L implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: k */
    public static final RunnableC2170w f7102k;

    /* renamed from: l */
    public static final long f7103l;

    static {
        Long l3;
        RunnableC2170w runnableC2170w = new RunnableC2170w();
        f7102k = runnableC2170w;
        runnableC2170w.m4427q(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l3 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l3 = 1000L;
        }
        f7103l = timeUnit.toNanos(l3.longValue());
    }

    /* renamed from: A */
    public final synchronized void m4524A() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            AbstractC2112L.f7012h.set(this, null);
            AbstractC2112L.f7013i.set(this, null);
            notifyAll();
        }
    }

    @Override // p167t2.AbstractC2112L, p167t2.InterfaceC2173y
    /* renamed from: f */
    public final InterfaceC2105E mo4416f(long j, RunnableC2159q0 runnableC2159q0, InterfaceC1175i interfaceC1175i) {
        long j3 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j3 >= 4611686018427387903L) {
            return C2145j0.f7058b;
        }
        long nanoTime = System.nanoTime();
        C2109I c2109i = new C2109I(j3 + nanoTime, runnableC2159q0);
        m4423z(nanoTime, c2109i);
        return c2109i;
    }

    @Override // p167t2.AbstractC2113M
    /* renamed from: p */
    public final Thread mo4426p() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setContextClassLoader(RunnableC2170w.class.getClassLoader());
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean m4422y;
        AbstractC2155o0.f7072a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    if (m4422y) {
                        return;
                    } else {
                        return;
                    }
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long mo4418s = mo4418s();
                    if (mo4418s == Long.MAX_VALUE) {
                        long nanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = f7103l + nanoTime;
                        }
                        long j3 = j - nanoTime;
                        if (j3 <= 0) {
                            _thread = null;
                            m4524A();
                            if (m4422y()) {
                                return;
                            }
                            mo4426p();
                            return;
                        }
                        if (mo4418s > j3) {
                            mo4418s = j3;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (mo4418s > 0) {
                        int i3 = debugStatus;
                        if (i3 == 2 || i3 == 3) {
                            _thread = null;
                            m4524A();
                            if (m4422y()) {
                                return;
                            }
                            mo4426p();
                            return;
                        }
                        LockSupport.parkNanos(this, mo4418s);
                    }
                }
            }
        } finally {
            _thread = null;
            m4524A();
            if (!m4422y()) {
                mo4426p();
            }
        }
    }

    @Override // p167t2.AbstractC2113M
    /* renamed from: u */
    public final void mo4430u(long j, AbstractRunnableC2110J abstractRunnableC2110J) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // p167t2.AbstractC2112L, p167t2.AbstractC2113M
    /* renamed from: v */
    public final void mo4419v() {
        debugStatus = 4;
        super.mo4419v();
    }

    @Override // p167t2.AbstractC2112L
    /* renamed from: w */
    public final void mo4420w(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.mo4420w(runnable);
    }
}
