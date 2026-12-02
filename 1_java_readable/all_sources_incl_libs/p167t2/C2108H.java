package p167t2;

/* renamed from: t2.H */
/* loaded from: classes.dex */
public final class C2108H extends AbstractRunnableC2110J {

    /* renamed from: d */
    public final C2138g f7006d;

    /* renamed from: e */
    public final /* synthetic */ AbstractC2112L f7007e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2108H(AbstractC2112L abstractC2112L, long j, C2138g c2138g) {
        super(j);
        this.f7007e = abstractC2112L;
        this.f7006d = c2138g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7006d.m4464z(this.f7007e);
    }

    @Override // p167t2.AbstractRunnableC2110J
    public final String toString() {
        return super.toString() + this.f7006d;
    }
}
