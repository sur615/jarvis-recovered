package p062Q2;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: Q2.e */
/* loaded from: classes.dex */
public final class C0683e implements InterfaceC0702x {

    /* renamed from: b */
    public final /* synthetic */ int f2287b;

    /* renamed from: c */
    public final Object f2288c;

    /* renamed from: d */
    public final Object f2289d;

    public /* synthetic */ C0683e(Object obj, int i, Object obj2) {
        this.f2287b = i;
        this.f2288c = obj;
        this.f2289d = obj2;
    }

    @Override // p062Q2.InterfaceC0702x
    /* renamed from: c */
    public final C0704z mo622c() {
        switch (this.f2287b) {
            case 0:
                return (C0701w) this.f2288c;
            default:
                return (C0704z) this.f2289d;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f2287b) {
            case 0:
                C0683e c0683e = (C0683e) this.f2289d;
                C0701w c0701w = (C0701w) this.f2288c;
                c0701w.m1454i();
                try {
                    c0683e.close();
                    if (c0701w.m1455j()) {
                        throw c0701w.m1533l(null);
                    }
                    return;
                } catch (IOException e) {
                    if (!c0701w.m1455j()) {
                        throw e;
                    }
                    throw c0701w.m1533l(e);
                } finally {
                    c0701w.m1455j();
                }
            default:
                ((InputStream) this.f2288c).close();
                return;
        }
    }

    @Override // p062Q2.InterfaceC0702x
    /* renamed from: e */
    public final long mo623e(C0686h c0686h, long j) {
        switch (this.f2287b) {
            case 0:
                AbstractC1547i.m3505e("sink", c0686h);
                C0683e c0683e = (C0683e) this.f2289d;
                C0701w c0701w = (C0701w) this.f2288c;
                c0701w.m1454i();
                try {
                    long mo623e = c0683e.mo623e(c0686h, 8192L);
                    if (c0701w.m1455j()) {
                        throw c0701w.m1533l(null);
                    }
                    return mo623e;
                } catch (IOException e) {
                    if (c0701w.m1455j()) {
                        throw c0701w.m1533l(e);
                    }
                    throw e;
                } finally {
                    c0701w.m1455j();
                }
            default:
                AbstractC1547i.m3505e("sink", c0686h);
                try {
                    ((C0704z) this.f2289d).mo1503f();
                    C0697s m1481u = c0686h.m1481u(1);
                    int read = ((InputStream) this.f2288c).read(m1481u.f2330a, m1481u.f2332c, (int) Math.min(8192L, 8192 - m1481u.f2332c));
                    if (read == -1) {
                        if (m1481u.f2331b == m1481u.f2332c) {
                            c0686h.f2305b = m1481u.m1526a();
                            AbstractC0698t.m1530a(m1481u);
                        }
                        return -1L;
                    }
                    m1481u.f2332c += read;
                    long j3 = read;
                    c0686h.f2306c += j3;
                    return j3;
                } catch (AssertionError e3) {
                    if (AbstractC0680b.m1451e(e3)) {
                        throw new IOException(e3);
                    }
                    throw e3;
                }
        }
    }

    public final String toString() {
        switch (this.f2287b) {
            case 0:
                return "AsyncTimeout.source(" + ((C0683e) this.f2289d) + ')';
            default:
                return "source(" + ((InputStream) this.f2288c) + ')';
        }
    }
}
