package p035I2;

import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.jvm.internal.AbstractC1547i;
import p015D2.AbstractC0170c;
import p027G2.C0264p;
import p062Q2.AbstractC0680b;
import p062Q2.AbstractC0698t;
import p062Q2.C0686h;
import p062Q2.C0690l;
import p062Q2.C0695q;
import p062Q2.C0697s;
import p062Q2.C0704z;
import p062Q2.InterfaceC0700v;

/* renamed from: I2.f */
/* loaded from: classes.dex */
public final class C0357f implements InterfaceC0700v {

    /* renamed from: b */
    public final /* synthetic */ int f1237b = 0;

    /* renamed from: c */
    public boolean f1238c;

    /* renamed from: d */
    public final Object f1239d;

    /* renamed from: e */
    public final Object f1240e;

    public C0357f(C0686h c0686h, Deflater deflater) {
        this.f1239d = new C0695q(c0686h);
        this.f1240e = deflater;
    }

    /* renamed from: a */
    public void m731a(boolean z2) {
        C0697s m1481u;
        int deflate;
        C0695q c0695q = (C0695q) this.f1239d;
        C0686h c0686h = c0695q.f2325c;
        while (true) {
            m1481u = c0686h.m1481u(1);
            Deflater deflater = (Deflater) this.f1240e;
            byte[] bArr = m1481u.f2330a;
            if (z2) {
                try {
                    int i = m1481u.f2332c;
                    deflate = deflater.deflate(bArr, i, 8192 - i, 2);
                } catch (NullPointerException e) {
                    throw new IOException("Deflater already closed", e);
                }
            } else {
                int i3 = m1481u.f2332c;
                deflate = deflater.deflate(bArr, i3, 8192 - i3);
            }
            if (deflate > 0) {
                m1481u.f2332c += deflate;
                c0686h.f2306c += deflate;
                c0695q.m1510a();
            } else if (deflater.needsInput()) {
                break;
            }
        }
        if (m1481u.f2331b == m1481u.f2332c) {
            c0686h.f2305b = m1481u.m1526a();
            AbstractC0698t.m1530a(m1481u);
        }
    }

    @Override // p062Q2.InterfaceC0700v
    /* renamed from: c */
    public final C0704z mo617c() {
        switch (this.f1237b) {
            case 0:
                return (C0690l) this.f1239d;
            default:
                return ((C0695q) this.f1239d).f2324b.mo617c();
        }
    }

    @Override // p062Q2.InterfaceC0700v, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f1237b) {
            case 0:
                if (this.f1238c) {
                    return;
                }
                this.f1238c = true;
                C0264p c0264p = (C0264p) this.f1240e;
                c0264p.getClass();
                C0690l c0690l = (C0690l) this.f1239d;
                C0704z c0704z = c0690l.f2311e;
                c0690l.f2311e = C0704z.f2343d;
                c0704z.mo1498a();
                c0704z.mo1499b();
                c0264p.f971a = 3;
                return;
            default:
                Deflater deflater = (Deflater) this.f1240e;
                if (this.f1238c) {
                    return;
                }
                try {
                    deflater.finish();
                    m731a(false);
                    th = null;
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    deflater.end();
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    }
                }
                try {
                    ((C0695q) this.f1239d).close();
                } catch (Throwable th3) {
                    if (th == null) {
                        th = th3;
                    }
                }
                this.f1238c = true;
                if (th != null) {
                    throw th;
                }
                return;
        }
    }

    @Override // p062Q2.InterfaceC0700v
    /* renamed from: d */
    public final void mo618d(C0686h c0686h, long j) {
        Object obj = this.f1240e;
        switch (this.f1237b) {
            case 0:
                if (this.f1238c) {
                    throw new IllegalStateException("closed");
                }
                long j3 = c0686h.f2306c;
                byte[] bArr = AbstractC0170c.f640a;
                if (j < 0 || 0 > j3 || j3 < j) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                ((C0695q) ((C0264p) obj).f975e).mo618d(c0686h, j);
                return;
            default:
                AbstractC0680b.m1450d(c0686h.f2306c, 0L, j);
                while (j > 0) {
                    C0697s c0697s = c0686h.f2305b;
                    AbstractC1547i.m3502b(c0697s);
                    int min = (int) Math.min(j, c0697s.f2332c - c0697s.f2331b);
                    ((Deflater) obj).setInput(c0697s.f2330a, c0697s.f2331b, min);
                    m731a(false);
                    long j4 = min;
                    c0686h.f2306c -= j4;
                    int i = c0697s.f2331b + min;
                    c0697s.f2331b = i;
                    if (i == c0697s.f2332c) {
                        c0686h.f2305b = c0697s.m1526a();
                        AbstractC0698t.m1530a(c0697s);
                    }
                    j -= j4;
                }
                return;
        }
    }

    @Override // p062Q2.InterfaceC0700v, java.io.Flushable
    public final void flush() {
        switch (this.f1237b) {
            case 0:
                if (!this.f1238c) {
                    ((C0695q) ((C0264p) this.f1240e).f975e).flush();
                    break;
                }
                break;
            default:
                m731a(true);
                ((C0695q) this.f1239d).flush();
                break;
        }
    }

    public String toString() {
        switch (this.f1237b) {
            case 1:
                return "DeflaterSink(" + ((C0695q) this.f1239d) + ')';
            default:
                return super.toString();
        }
    }

    public C0357f(C0264p c0264p) {
        this.f1240e = c0264p;
        this.f1239d = new C0690l(((C0695q) c0264p.f975e).f2324b.mo617c());
    }
}
