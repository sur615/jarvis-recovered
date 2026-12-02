package p003A2;

/* renamed from: A2.e */
/* loaded from: classes.dex */
public final class C0021e extends AbstractC0024h {

    /* renamed from: e */
    public static final C0021e f73e;

    static {
        int i = AbstractC0028l.f82c;
        int i3 = AbstractC0028l.f83d;
        long j = AbstractC0028l.f84e;
        String str = AbstractC0028l.f80a;
        C0021e c0021e = new C0021e();
        c0021e.f75d = new ExecutorC0019c(i, i3, j, str);
        f73e = c0021e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // p167t2.AbstractC2160r
    public final String toString() {
        return "Dispatchers.Default";
    }
}
