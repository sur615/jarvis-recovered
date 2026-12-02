package p041L;

/* renamed from: L.d */
/* loaded from: classes.dex */
public final class C0421d {

    /* renamed from: a */
    public boolean f1489a;

    /* renamed from: b */
    public InterfaceC0420c f1490b;

    /* renamed from: c */
    public boolean f1491c;

    /* renamed from: a */
    public final void m1016a(InterfaceC0420c interfaceC0420c) {
        synchronized (this) {
            while (this.f1491c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f1490b == interfaceC0420c) {
                return;
            }
            this.f1490b = interfaceC0420c;
            if (this.f1489a) {
                interfaceC0420c.mo97l();
            }
        }
    }
}
