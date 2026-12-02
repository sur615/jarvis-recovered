package p039J2;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p015D2.AbstractC0170c;
import p062Q2.C0686h;
import p062Q2.C0695q;
import p088Y1.AbstractC0928h;
import p168u.AbstractC2179e;

/* renamed from: J2.y */
/* loaded from: classes.dex */
public final class C0402y implements Closeable {

    /* renamed from: g */
    public static final Logger f1448g = Logger.getLogger(AbstractC0383f.class.getName());

    /* renamed from: b */
    public final C0695q f1449b;

    /* renamed from: c */
    public final C0686h f1450c;

    /* renamed from: d */
    public int f1451d;

    /* renamed from: e */
    public boolean f1452e;

    /* renamed from: f */
    public final C0381d f1453f;

    public C0402y(C0695q c0695q) {
        AbstractC1547i.m3505e("sink", c0695q);
        this.f1449b = c0695q;
        C0686h c0686h = new C0686h();
        this.f1450c = c0686h;
        this.f1451d = 16384;
        this.f1453f = new C0381d(c0686h);
    }

    /* renamed from: a */
    public final synchronized void m841a(C0376C c0376c) {
        try {
            AbstractC1547i.m3505e("peerSettings", c0376c);
            if (this.f1452e) {
                throw new IOException("closed");
            }
            int i = this.f1451d;
            int i3 = c0376c.f1321a;
            if ((i3 & 32) != 0) {
                i = c0376c.f1322b[5];
            }
            this.f1451d = i;
            if (((i3 & 2) != 0 ? c0376c.f1322b[1] : -1) != -1) {
                C0381d c0381d = this.f1453f;
                int i4 = (i3 & 2) != 0 ? c0376c.f1322b[1] : -1;
                c0381d.getClass();
                int min = Math.min(i4, 16384);
                int i5 = c0381d.f1344e;
                if (i5 != min) {
                    if (min < i5) {
                        c0381d.f1342c = Math.min(c0381d.f1342c, min);
                    }
                    c0381d.f1343d = true;
                    c0381d.f1344e = min;
                    int i6 = c0381d.f1348i;
                    if (min < i6) {
                        if (min == 0) {
                            C0379b[] c0379bArr = c0381d.f1345f;
                            AbstractC0928h.m1903Y(c0379bArr, null, 0, c0379bArr.length);
                            c0381d.f1346g = c0381d.f1345f.length - 1;
                            c0381d.f1347h = 0;
                            c0381d.f1348i = 0;
                        } else {
                            c0381d.m807a(i6 - min);
                        }
                    }
                }
            }
            m843f(0, 0, 4, 1);
            this.f1449b.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b */
    public final synchronized void m842b(boolean z2, int i, C0686h c0686h, int i3) {
        if (this.f1452e) {
            throw new IOException("closed");
        }
        m843f(i, i3, 0, z2 ? 1 : 0);
        if (i3 > 0) {
            AbstractC1547i.m3502b(c0686h);
            this.f1449b.mo618d(c0686h, i3);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f1452e = true;
        this.f1449b.close();
    }

    /* renamed from: f */
    public final void m843f(int i, int i3, int i4, int i5) {
        Level level = Level.FINE;
        Logger logger = f1448g;
        if (logger.isLoggable(level)) {
            logger.fine(AbstractC0383f.m813a(false, i, i3, i4, i5));
        }
        if (i3 > this.f1451d) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f1451d + ": " + i3).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw new IllegalArgumentException(AbstractC0087a.m237j(i, "reserved bit set: ").toString());
        }
        byte[] bArr = AbstractC0170c.f640a;
        C0695q c0695q = this.f1449b;
        AbstractC1547i.m3505e("<this>", c0695q);
        c0695q.m1511b((i3 >>> 16) & 255);
        c0695q.m1511b((i3 >>> 8) & 255);
        c0695q.m1511b(i3 & 255);
        c0695q.m1511b(i4 & 255);
        c0695q.m1511b(i5 & 255);
        c0695q.m1512f(i & Integer.MAX_VALUE);
    }

    public final synchronized void flush() {
        if (this.f1452e) {
            throw new IOException("closed");
        }
        this.f1449b.flush();
    }

    /* renamed from: g */
    public final synchronized void m844g(int i, int i3, byte[] bArr) {
        AbstractC0087a.m252y(i3, "errorCode");
        if (this.f1452e) {
            throw new IOException("closed");
        }
        if (AbstractC2179e.m4564a(i3) == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        m843f(0, bArr.length + 8, 7, 0);
        this.f1449b.m1512f(i);
        this.f1449b.m1512f(AbstractC2179e.m4564a(i3));
        if (bArr.length != 0) {
            C0695q c0695q = this.f1449b;
            if (c0695q.f2326d) {
                throw new IllegalStateException("closed");
            }
            c0695q.f2325c.m1484x(bArr);
            c0695q.m1510a();
        }
        this.f1449b.flush();
    }

    /* renamed from: k */
    public final synchronized void m845k(boolean z2, int i, ArrayList arrayList) {
        if (this.f1452e) {
            throw new IOException("closed");
        }
        this.f1453f.m810d(arrayList);
        long j = this.f1450c.f2306c;
        long min = Math.min(this.f1451d, j);
        int i3 = j == min ? 4 : 0;
        if (z2) {
            i3 |= 1;
        }
        m843f(i, (int) min, 1, i3);
        this.f1449b.mo618d(this.f1450c, min);
        if (j > min) {
            long j3 = j - min;
            while (j3 > 0) {
                long min2 = Math.min(this.f1451d, j3);
                j3 -= min2;
                m843f(i, (int) min2, 9, j3 == 0 ? 4 : 0);
                this.f1449b.mo618d(this.f1450c, min2);
            }
        }
    }

    /* renamed from: l */
    public final synchronized void m846l(int i, int i3, boolean z2) {
        if (this.f1452e) {
            throw new IOException("closed");
        }
        m843f(0, 8, 6, z2 ? 1 : 0);
        this.f1449b.m1512f(i);
        this.f1449b.m1512f(i3);
        this.f1449b.flush();
    }

    /* renamed from: m */
    public final synchronized void m847m(int i, int i3) {
        AbstractC0087a.m252y(i3, "errorCode");
        if (this.f1452e) {
            throw new IOException("closed");
        }
        if (AbstractC2179e.m4564a(i3) == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        m843f(i, 4, 3, 0);
        this.f1449b.m1512f(AbstractC2179e.m4564a(i3));
        this.f1449b.flush();
    }

    /* renamed from: n */
    public final synchronized void m848n(int i, long j) {
        if (this.f1452e) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        m843f(i, 4, 8, 0);
        this.f1449b.m1512f((int) j);
        this.f1449b.flush();
    }
}
