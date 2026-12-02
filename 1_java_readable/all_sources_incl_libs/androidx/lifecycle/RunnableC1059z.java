package androidx.lifecycle;

/* renamed from: androidx.lifecycle.z */
/* loaded from: classes.dex */
public final class RunnableC1059z implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ AbstractC1003D f3683b;

    public RunnableC1059z(AbstractC1003D abstractC1003D) {
        this.f3683b = abstractC1003D;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        synchronized (this.f3683b.mDataLock) {
            obj = this.f3683b.mPendingData;
            this.f3683b.mPendingData = AbstractC1003D.NOT_SET;
        }
        this.f3683b.setValue(obj);
    }
}
