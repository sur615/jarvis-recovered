package p127j0;

import android.view.Choreographer;

/* renamed from: j0.h */
/* loaded from: classes.dex */
public abstract class AbstractC1505h {
    /* renamed from: a */
    public static void m3492a(final Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: j0.g
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                runnable.run();
            }
        });
    }
}
