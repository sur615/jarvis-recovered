package p120h;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import p020F.RunnableC0211n;

/* renamed from: h.n */
/* loaded from: classes.dex */
public final class ExecutorC1435n implements Executor {

    /* renamed from: b */
    public final Object f5334b = new Object();

    /* renamed from: c */
    public final ArrayDeque f5335c = new ArrayDeque();

    /* renamed from: d */
    public final ExecutorC1436o f5336d;

    /* renamed from: e */
    public Runnable f5337e;

    public ExecutorC1435n(ExecutorC1436o executorC1436o) {
        this.f5336d = executorC1436o;
    }

    /* renamed from: a */
    public final void m3393a() {
        synchronized (this.f5334b) {
            try {
                Runnable runnable = (Runnable) this.f5335c.poll();
                this.f5337e = runnable;
                if (runnable != null) {
                    this.f5336d.execute(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.f5334b) {
            try {
                this.f5335c.add(new RunnableC0211n(this, 7, runnable));
                if (this.f5337e == null) {
                    m3393a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
