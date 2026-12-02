package p045M;

import android.os.Process;

/* renamed from: M.i */
/* loaded from: classes.dex */
public final class C0463i extends Thread {

    /* renamed from: b */
    public final int f1723b;

    public C0463i(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f1723b = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f1723b);
        super.run();
    }
}
