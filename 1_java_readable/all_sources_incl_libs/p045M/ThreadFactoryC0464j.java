package p045M;

import java.util.concurrent.ThreadFactory;

/* renamed from: M.j */
/* loaded from: classes.dex */
public final class ThreadFactoryC0464j implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new C0463i(runnable);
    }
}
