package p120h;

import java.util.concurrent.Executor;

/* renamed from: h.o */
/* loaded from: classes.dex */
public final class ExecutorC1436o implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        new Thread(runnable).start();
    }
}
