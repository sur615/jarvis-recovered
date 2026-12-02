package p167t2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: t2.W */
/* loaded from: classes.dex */
public final class C2122W extends AbstractC2125Z {

    /* renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7024g = AtomicIntegerFieldUpdater.newUpdater(C2122W.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* renamed from: f */
    public final InterfaceC2121V f7025f;

    public C2122W(InterfaceC2121V interfaceC2121V) {
        this.f7025f = interfaceC2121V;
    }

    @Override // p167t2.InterfaceC2121V
    /* renamed from: d */
    public final void mo4411d(Throwable th) {
        if (f7024g.compareAndSet(this, 0, 1)) {
            this.f7025f.mo4411d(th);
        }
    }
}
