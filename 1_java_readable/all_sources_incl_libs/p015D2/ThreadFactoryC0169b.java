package p015D2;

import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: D2.b */
/* loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC0169b implements ThreadFactory {

    /* renamed from: a */
    public final /* synthetic */ String f638a;

    /* renamed from: b */
    public final /* synthetic */ boolean f639b;

    public /* synthetic */ ThreadFactoryC0169b(String str, boolean z2) {
        this.f638a = str;
        this.f639b = z2;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.f638a;
        AbstractC1547i.m3505e("$name", str);
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(this.f639b);
        return thread;
    }
}
