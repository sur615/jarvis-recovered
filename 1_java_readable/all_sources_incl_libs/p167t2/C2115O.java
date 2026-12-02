package p167t2;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p012D.RunnableC0142c;
import p099b2.InterfaceC1175i;
import p186y2.AbstractC2353c;

/* renamed from: t2.O */
/* loaded from: classes.dex */
public final class C2115O extends AbstractC2114N implements InterfaceC2173y {

    /* renamed from: d */
    public final Executor f7019d;

    public C2115O(Executor executor) {
        Method method;
        this.f7019d = executor;
        Method method2 = AbstractC2353c.f7785a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = AbstractC2353c.f7785a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f7019d;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2115O) && ((C2115O) obj).f7019d == this.f7019d;
    }

    @Override // p167t2.InterfaceC2173y
    /* renamed from: f */
    public final InterfaceC2105E mo4416f(long j, RunnableC2159q0 runnableC2159q0, InterfaceC1175i interfaceC1175i) {
        Executor executor = this.f7019d;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(runnableC2159q0, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                AbstractC2168v.m4501d(interfaceC1175i, cancellationException);
            }
        }
        return scheduledFuture != null ? new C2104D(scheduledFuture) : RunnableC2170w.f7102k.mo4416f(j, runnableC2159q0, interfaceC1175i);
    }

    @Override // p167t2.InterfaceC2173y
    /* renamed from: g */
    public final void mo4417g(long j, C2138g c2138g) {
        Executor executor = this.f7019d;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(new RunnableC0142c(this, 6, c2138g), j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                AbstractC2168v.m4501d(c2138g.f7052f, cancellationException);
            }
        }
        if (scheduledFuture != null) {
            c2138g.m4460u(new C2134e(0, scheduledFuture));
        } else {
            RunnableC2170w.f7102k.mo4417g(j, c2138g);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.f7019d);
    }

    @Override // p167t2.AbstractC2160r
    /* renamed from: k */
    public final void mo81k(InterfaceC1175i interfaceC1175i, Runnable runnable) {
        try {
            this.f7019d.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            AbstractC2168v.m4501d(interfaceC1175i, cancellationException);
            AbstractC2103C.f7001b.mo81k(interfaceC1175i, runnable);
        }
    }

    @Override // p167t2.AbstractC2160r
    public final String toString() {
        return this.f7019d.toString();
    }
}
