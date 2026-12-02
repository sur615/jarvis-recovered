package p127j0;

import java.util.concurrent.Executor;
import p145o.C1893a;

/* renamed from: j0.c */
/* loaded from: classes.dex */
public final /* synthetic */ class ExecutorC1500c implements Executor {

    /* renamed from: b */
    public final /* synthetic */ int f5494b;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f5494b) {
            case 0:
                runnable.run();
                break;
            default:
                C1893a.m4149u0().f6523f.f6526g.execute(runnable);
                break;
        }
    }
}
