package p145o;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: o.b */
/* loaded from: classes.dex */
public final class ThreadFactoryC1894b implements ThreadFactory {

    /* renamed from: a */
    public final AtomicInteger f6524a = new AtomicInteger(0);

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("arch_disk_io_" + this.f6524a.getAndIncrement());
        return thread;
    }
}
