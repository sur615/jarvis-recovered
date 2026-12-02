package p089Z;

import java.util.concurrent.ThreadFactory;

/* renamed from: Z.a */
/* loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC0943a implements ThreadFactory {

    /* renamed from: a */
    public final /* synthetic */ String f3129a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f3129a);
        thread.setPriority(10);
        return thread;
    }
}
