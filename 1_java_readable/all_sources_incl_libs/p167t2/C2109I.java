package p167t2;

/* renamed from: t2.I */
/* loaded from: classes.dex */
public final class C2109I extends AbstractRunnableC2110J {

    /* renamed from: d */
    public final RunnableC2159q0 f7008d;

    public C2109I(long j, RunnableC2159q0 runnableC2159q0) {
        super(j);
        this.f7008d = runnableC2159q0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7008d.run();
    }

    @Override // p167t2.AbstractRunnableC2110J
    public final String toString() {
        return super.toString() + this.f7008d;
    }
}
