package p062Q2;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: Q2.d */
/* loaded from: classes.dex */
public final class C0682d implements InterfaceC0700v {

    /* renamed from: b */
    public final /* synthetic */ int f2284b = 0;

    /* renamed from: c */
    public final C0701w f2285c;

    /* renamed from: d */
    public final Object f2286d;

    public C0682d(OutputStream outputStream, C0701w c0701w) {
        this.f2286d = outputStream;
        this.f2285c = c0701w;
    }

    @Override // p062Q2.InterfaceC0700v
    /* renamed from: c */
    public final C0704z mo617c() {
        switch (this.f2284b) {
        }
        return this.f2285c;
    }

    @Override // p062Q2.InterfaceC0700v, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f2284b) {
            case 0:
                C0682d c0682d = (C0682d) this.f2286d;
                C0701w c0701w = this.f2285c;
                c0701w.m1454i();
                try {
                    c0682d.close();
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
                ((OutputStream) this.f2286d).close();
                return;
        }
    }

    @Override // p062Q2.InterfaceC0700v
    /* renamed from: d */
    public final void mo618d(C0686h c0686h, long j) {
        switch (this.f2284b) {
            case 0:
                AbstractC0680b.m1450d(c0686h.f2306c, 0L, j);
                while (true) {
                    long j3 = 0;
                    if (j <= 0) {
                        return;
                    }
                    C0697s c0697s = c0686h.f2305b;
                    AbstractC1547i.m3502b(c0697s);
                    while (true) {
                        if (j3 < 65536) {
                            j3 += c0697s.f2332c - c0697s.f2331b;
                            if (j3 >= j) {
                                j3 = j;
                            } else {
                                c0697s = c0697s.f2335f;
                                AbstractC1547i.m3502b(c0697s);
                            }
                        }
                    }
                    C0682d c0682d = (C0682d) this.f2286d;
                    C0701w c0701w = this.f2285c;
                    c0701w.m1454i();
                    try {
                        c0682d.mo618d(c0686h, j3);
                        if (c0701w.m1455j()) {
                            throw c0701w.m1533l(null);
                        }
                        j -= j3;
                    } catch (IOException e) {
                        if (!c0701w.m1455j()) {
                            throw e;
                        }
                        throw c0701w.m1533l(e);
                    } finally {
                        c0701w.m1455j();
                    }
                }
            default:
                AbstractC0680b.m1450d(c0686h.f2306c, 0L, j);
                while (j > 0) {
                    this.f2285c.mo1503f();
                    C0697s c0697s2 = c0686h.f2305b;
                    AbstractC1547i.m3502b(c0697s2);
                    int min = (int) Math.min(j, c0697s2.f2332c - c0697s2.f2331b);
                    ((OutputStream) this.f2286d).write(c0697s2.f2330a, c0697s2.f2331b, min);
                    int i = c0697s2.f2331b + min;
                    c0697s2.f2331b = i;
                    long j4 = min;
                    j -= j4;
                    c0686h.f2306c -= j4;
                    if (i == c0697s2.f2332c) {
                        c0686h.f2305b = c0697s2.m1526a();
                        AbstractC0698t.m1530a(c0697s2);
                    }
                }
                return;
        }
    }

    @Override // p062Q2.InterfaceC0700v, java.io.Flushable
    public final void flush() {
        switch (this.f2284b) {
            case 0:
                C0682d c0682d = (C0682d) this.f2286d;
                C0701w c0701w = this.f2285c;
                c0701w.m1454i();
                try {
                    c0682d.flush();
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
                ((OutputStream) this.f2286d).flush();
                return;
        }
    }

    public final String toString() {
        switch (this.f2284b) {
            case 0:
                return "AsyncTimeout.sink(" + ((C0682d) this.f2286d) + ')';
            default:
                return "sink(" + ((OutputStream) this.f2286d) + ')';
        }
    }

    public C0682d(C0701w c0701w, C0682d c0682d) {
        this.f2285c = c0701w;
        this.f2286d = c0682d;
    }
}
