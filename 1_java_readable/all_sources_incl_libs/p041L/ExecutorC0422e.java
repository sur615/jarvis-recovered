package p041L;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: L.e */
/* loaded from: classes.dex */
public final class ExecutorC0422e implements Executor {

    /* renamed from: b */
    public final /* synthetic */ int f1492b;

    /* renamed from: c */
    public final Handler f1493c;

    public ExecutorC0422e(Handler handler) {
        this.f1492b = 0;
        this.f1493c = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f1492b) {
            case 0:
                runnable.getClass();
                Handler handler = this.f1493c;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            default:
                this.f1493c.post(runnable);
                return;
        }
    }

    public ExecutorC0422e() {
        this.f1492b = 1;
        this.f1493c = new Handler(Looper.getMainLooper());
    }
}
