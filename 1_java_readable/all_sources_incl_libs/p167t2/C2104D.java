package p167t2;

import java.util.concurrent.ScheduledFuture;

/* renamed from: t2.D */
/* loaded from: classes.dex */
public final class C2104D implements InterfaceC2105E {

    /* renamed from: b */
    public final ScheduledFuture f7002b;

    public C2104D(ScheduledFuture scheduledFuture) {
        this.f7002b = scheduledFuture;
    }

    @Override // p167t2.InterfaceC2105E
    /* renamed from: a */
    public final void mo4410a() {
        this.f7002b.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f7002b + ']';
    }
}
