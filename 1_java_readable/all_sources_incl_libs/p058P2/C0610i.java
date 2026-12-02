package p058P2;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import java.util.zip.Deflater;
import kotlin.jvm.internal.AbstractC1547i;
import p035I2.C0357f;
import p040K2.AbstractC0415l;
import p062Q2.AbstractC0680b;
import p062Q2.C0685g;
import p062Q2.C0686h;
import p062Q2.C0689k;
import p062Q2.C0695q;
import p062Q2.C0697s;
import p070S2.AbstractC0730a;

/* renamed from: P2.i */
/* loaded from: classes.dex */
public final class C0610i implements Closeable {

    /* renamed from: b */
    public final C0695q f2120b;

    /* renamed from: c */
    public final Random f2121c;

    /* renamed from: d */
    public final boolean f2122d;

    /* renamed from: e */
    public final boolean f2123e;

    /* renamed from: f */
    public final long f2124f;

    /* renamed from: g */
    public final C0686h f2125g;

    /* renamed from: h */
    public final C0686h f2126h;

    /* renamed from: i */
    public boolean f2127i;

    /* renamed from: j */
    public C0602a f2128j;

    /* renamed from: k */
    public final byte[] f2129k;

    /* renamed from: l */
    public final C0685g f2130l;

    public C0610i(C0695q c0695q, Random random, boolean z2, boolean z3, long j) {
        AbstractC1547i.m3505e("sink", c0695q);
        this.f2120b = c0695q;
        this.f2121c = random;
        this.f2122d = z2;
        this.f2123e = z3;
        this.f2124f = j;
        this.f2125g = new C0686h();
        this.f2126h = c0695q.f2325c;
        this.f2129k = new byte[4];
        this.f2130l = new C0685g();
    }

    /* renamed from: a */
    public final void m1394a(int i, C0689k c0689k) {
        if (this.f2127i) {
            throw new IOException("closed");
        }
        int mo1489c = c0689k.mo1489c();
        if (mo1489c > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        C0686h c0686h = this.f2126h;
        c0686h.m1486z(i | 128);
        c0686h.m1486z(mo1489c | 128);
        byte[] bArr = this.f2129k;
        AbstractC1547i.m3502b(bArr);
        this.f2121c.nextBytes(bArr);
        c0686h.m1484x(bArr);
        if (mo1489c > 0) {
            long j = c0686h.f2306c;
            c0686h.m1483w(c0689k);
            C0685g c0685g = this.f2130l;
            AbstractC1547i.m3502b(c0685g);
            c0686h.m1467g(c0685g);
            c0685g.m1457b(j);
            AbstractC0415l.m941I0(c0685g, bArr);
            c0685g.close();
        }
        this.f2120b.flush();
    }

    /* renamed from: b */
    public final void m1395b(C0689k c0689k) {
        int i;
        C0610i c0610i = this;
        if (c0610i.f2127i) {
            throw new IOException("closed");
        }
        C0686h c0686h = c0610i.f2125g;
        c0686h.m1483w(c0689k);
        if (!c0610i.f2122d || c0689k.f2308b.length < c0610i.f2124f) {
            i = 129;
        } else {
            C0602a c0602a = c0610i.f2128j;
            if (c0602a == null) {
                c0602a = new C0602a(0, c0610i.f2123e);
                c0610i.f2128j = c0602a;
            }
            C0686h c0686h2 = c0602a.f2068d;
            if (c0686h2.f2306c != 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (c0602a.f2067c) {
                ((Deflater) c0602a.f2069e).reset();
            }
            long j = c0686h.f2306c;
            C0357f c0357f = (C0357f) c0602a.f2070f;
            c0357f.mo618d(c0686h, j);
            c0357f.flush();
            C0689k c0689k2 = AbstractC0603b.f2071a;
            long j3 = c0686h2.f2306c;
            byte[] bArr = c0689k2.f2308b;
            long length = j3 - bArr.length;
            int length2 = bArr.length;
            if (length >= 0 && length2 >= 0 && j3 - length >= length2 && bArr.length >= length2) {
                for (int i3 = 0; i3 < length2; i3++) {
                    if (c0686h2.m1465b(i3 + length) == c0689k2.f2308b[i3]) {
                    }
                }
                long j4 = c0686h2.f2306c - 4;
                C0685g m1467g = c0686h2.m1467g(AbstractC0680b.f2283a);
                try {
                    m1467g.m1456a(j4);
                    AbstractC0730a.m1584l(m1467g, null);
                    c0686h.mo618d(c0686h2, c0686h2.f2306c);
                    i = 193;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC0730a.m1584l(m1467g, th);
                        throw th2;
                    }
                }
            }
            c0686h2.m1486z(0);
            c0686h.mo618d(c0686h2, c0686h2.f2306c);
            i = 193;
        }
        long j5 = c0686h.f2306c;
        C0686h c0686h3 = c0610i.f2126h;
        c0686h3.m1486z(i);
        if (j5 <= 125) {
            c0686h3.m1486z(((int) j5) | 128);
        } else if (j5 <= 65535) {
            c0686h3.m1486z(254);
            c0686h3.m1460C((int) j5);
        } else {
            c0686h3.m1486z(255);
            C0697s m1481u = c0686h3.m1481u(8);
            int i4 = m1481u.f2332c;
            byte[] bArr2 = m1481u.f2330a;
            bArr2[i4] = (byte) ((j5 >>> 56) & 255);
            bArr2[i4 + 1] = (byte) ((j5 >>> 48) & 255);
            bArr2[i4 + 2] = (byte) ((j5 >>> 40) & 255);
            bArr2[i4 + 3] = (byte) ((j5 >>> 32) & 255);
            bArr2[i4 + 4] = (byte) ((j5 >>> 24) & 255);
            bArr2[i4 + 5] = (byte) ((j5 >>> 16) & 255);
            bArr2[i4 + 6] = (byte) ((j5 >>> 8) & 255);
            bArr2[i4 + 7] = (byte) (j5 & 255);
            m1481u.f2332c = i4 + 8;
            c0686h3.f2306c += 8;
            c0610i = this;
        }
        byte[] bArr3 = c0610i.f2129k;
        AbstractC1547i.m3502b(bArr3);
        c0610i.f2121c.nextBytes(bArr3);
        c0686h3.m1484x(bArr3);
        if (j5 > 0) {
            C0685g c0685g = c0610i.f2130l;
            AbstractC1547i.m3502b(c0685g);
            c0686h.m1467g(c0685g);
            c0685g.m1457b(0L);
            AbstractC0415l.m941I0(c0685g, bArr3);
            c0685g.close();
        }
        c0686h3.mo618d(c0686h, j5);
        C0695q c0695q = c0610i.f2120b;
        if (c0695q.f2326d) {
            throw new IllegalStateException("closed");
        }
        C0686h c0686h4 = c0695q.f2325c;
        long j6 = c0686h4.f2306c;
        if (j6 > 0) {
            c0695q.f2324b.mo618d(c0686h4, j6);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C0602a c0602a = this.f2128j;
        if (c0602a != null) {
            c0602a.close();
        }
    }
}
