package p062Q2;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: Q2.q */
/* loaded from: classes.dex */
public final class C0695q implements InterfaceC0687i {

    /* renamed from: b */
    public final InterfaceC0700v f2324b;

    /* renamed from: c */
    public final C0686h f2325c;

    /* renamed from: d */
    public boolean f2326d;

    public C0695q(InterfaceC0700v interfaceC0700v) {
        AbstractC1547i.m3505e("sink", interfaceC0700v);
        this.f2324b = interfaceC0700v;
        this.f2325c = new C0686h();
    }

    /* renamed from: a */
    public final InterfaceC0687i m1510a() {
        if (this.f2326d) {
            throw new IllegalStateException("closed");
        }
        C0686h c0686h = this.f2325c;
        long j = c0686h.f2306c;
        if (j == 0) {
            j = 0;
        } else {
            C0697s c0697s = c0686h.f2305b;
            AbstractC1547i.m3502b(c0697s);
            C0697s c0697s2 = c0697s.f2336g;
            AbstractC1547i.m3502b(c0697s2);
            if (c0697s2.f2332c < 8192 && c0697s2.f2334e) {
                j -= r6 - c0697s2.f2331b;
            }
        }
        if (j > 0) {
            this.f2324b.mo618d(c0686h, j);
        }
        return this;
    }

    /* renamed from: b */
    public final InterfaceC0687i m1511b(int i) {
        if (this.f2326d) {
            throw new IllegalStateException("closed");
        }
        this.f2325c.m1486z(i);
        m1510a();
        return this;
    }

    @Override // p062Q2.InterfaceC0700v
    /* renamed from: c */
    public final C0704z mo617c() {
        return this.f2324b.mo617c();
    }

    @Override // p062Q2.InterfaceC0700v, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InterfaceC0700v interfaceC0700v = this.f2324b;
        if (this.f2326d) {
            return;
        }
        try {
            C0686h c0686h = this.f2325c;
            long j = c0686h.f2306c;
            if (j > 0) {
                interfaceC0700v.mo618d(c0686h, j);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            interfaceC0700v.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f2326d = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p062Q2.InterfaceC0700v
    /* renamed from: d */
    public final void mo618d(C0686h c0686h, long j) {
        AbstractC1547i.m3505e("source", c0686h);
        if (this.f2326d) {
            throw new IllegalStateException("closed");
        }
        this.f2325c.mo618d(c0686h, j);
        m1510a();
    }

    /* renamed from: f */
    public final InterfaceC0687i m1512f(int i) {
        if (this.f2326d) {
            throw new IllegalStateException("closed");
        }
        this.f2325c.m1459B(i);
        m1510a();
        return this;
    }

    @Override // p062Q2.InterfaceC0700v, java.io.Flushable
    public final void flush() {
        if (this.f2326d) {
            throw new IllegalStateException("closed");
        }
        C0686h c0686h = this.f2325c;
        long j = c0686h.f2306c;
        InterfaceC0700v interfaceC0700v = this.f2324b;
        if (j > 0) {
            interfaceC0700v.mo618d(c0686h, j);
        }
        interfaceC0700v.flush();
    }

    @Override // p062Q2.InterfaceC0687i
    /* renamed from: i */
    public final InterfaceC0687i mo1469i(String str) {
        AbstractC1547i.m3505e("string", str);
        if (this.f2326d) {
            throw new IllegalStateException("closed");
        }
        this.f2325c.m1461D(str);
        m1510a();
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f2326d;
    }

    public final String toString() {
        return "buffer(" + this.f2324b + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        AbstractC1547i.m3505e("source", byteBuffer);
        if (this.f2326d) {
            throw new IllegalStateException("closed");
        }
        int write = this.f2325c.write(byteBuffer);
        m1510a();
        return write;
    }
}
