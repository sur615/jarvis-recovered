package p062Q2;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: Q2.m */
/* loaded from: classes.dex */
public final class C0691m implements InterfaceC0702x {

    /* renamed from: b */
    public byte f2312b;

    /* renamed from: c */
    public final C0696r f2313c;

    /* renamed from: d */
    public final Inflater f2314d;

    /* renamed from: e */
    public final C0692n f2315e;

    /* renamed from: f */
    public final CRC32 f2316f;

    public C0691m(InterfaceC0702x interfaceC0702x) {
        AbstractC1547i.m3505e("source", interfaceC0702x);
        C0696r c0696r = new C0696r(interfaceC0702x);
        this.f2313c = c0696r;
        Inflater inflater = new Inflater(true);
        this.f2314d = inflater;
        this.f2315e = new C0692n(c0696r, inflater);
        this.f2316f = new CRC32();
    }

    /* renamed from: a */
    public static void m1506a(String str, int i, int i3) {
        if (i3 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i3), Integer.valueOf(i)}, 3)));
        }
    }

    /* renamed from: b */
    public final void m1507b(C0686h c0686h, long j, long j3) {
        C0697s c0697s = c0686h.f2305b;
        AbstractC1547i.m3502b(c0697s);
        while (true) {
            int i = c0697s.f2332c;
            int i3 = c0697s.f2331b;
            if (j < i - i3) {
                break;
            }
            j -= i - i3;
            c0697s = c0697s.f2335f;
            AbstractC1547i.m3502b(c0697s);
        }
        while (j3 > 0) {
            int min = (int) Math.min(c0697s.f2332c - r6, j3);
            this.f2316f.update(c0697s.f2330a, (int) (c0697s.f2331b + j), min);
            j3 -= min;
            c0697s = c0697s.f2335f;
            AbstractC1547i.m3502b(c0697s);
            j = 0;
        }
    }

    @Override // p062Q2.InterfaceC0702x
    /* renamed from: c */
    public final C0704z mo622c() {
        return this.f2313c.f2327b.mo622c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f2315e.close();
    }

    @Override // p062Q2.InterfaceC0702x
    /* renamed from: e */
    public final long mo623e(C0686h c0686h, long j) {
        C0696r c0696r;
        C0686h c0686h2;
        long j3;
        AbstractC1547i.m3505e("sink", c0686h);
        byte b3 = this.f2312b;
        CRC32 crc32 = this.f2316f;
        C0696r c0696r2 = this.f2313c;
        if (b3 == 0) {
            c0696r2.m1524r(10L);
            C0686h c0686h3 = c0696r2.f2328c;
            byte m1465b = c0686h3.m1465b(3L);
            boolean z2 = ((m1465b >> 1) & 1) == 1;
            if (z2) {
                m1507b(c0686h3, 0L, 10L);
            }
            m1506a("ID1ID2", 8075, c0696r2.m1521o());
            c0696r2.m1525s(8L);
            if (((m1465b >> 2) & 1) == 1) {
                c0696r2.m1524r(2L);
                if (z2) {
                    m1507b(c0686h3, 0L, 2L);
                }
                short m1476p = c0686h3.m1476p();
                long j4 = ((short) (((m1476p & 255) << 8) | ((m1476p & 65280) >>> 8))) & 65535;
                c0696r2.m1524r(j4);
                if (z2) {
                    m1507b(c0686h3, 0L, j4);
                    j3 = j4;
                } else {
                    j3 = j4;
                }
                c0696r2.m1525s(j3);
            }
            if (((m1465b >> 3) & 1) == 1) {
                c0686h2 = c0686h3;
                long m1514b = c0696r2.m1514b(0L, Long.MAX_VALUE, (byte) 0);
                if (m1514b == -1) {
                    throw new EOFException();
                }
                if (z2) {
                    c0696r = c0696r2;
                    m1507b(c0686h2, 0L, m1514b + 1);
                } else {
                    c0696r = c0696r2;
                }
                c0696r.m1525s(m1514b + 1);
            } else {
                c0686h2 = c0686h3;
                c0696r = c0696r2;
            }
            if (((m1465b >> 4) & 1) == 1) {
                long m1514b2 = c0696r.m1514b(0L, Long.MAX_VALUE, (byte) 0);
                if (m1514b2 == -1) {
                    throw new EOFException();
                }
                if (z2) {
                    m1507b(c0686h2, 0L, m1514b2 + 1);
                }
                c0696r.m1525s(m1514b2 + 1);
            }
            if (z2) {
                c0696r.m1524r(2L);
                short m1476p2 = c0686h2.m1476p();
                m1506a("FHCRC", (short) (((m1476p2 & 255) << 8) | ((m1476p2 & 65280) >>> 8)), (short) crc32.getValue());
                crc32.reset();
            }
            this.f2312b = (byte) 1;
        } else {
            c0696r = c0696r2;
        }
        if (this.f2312b == 1) {
            long j5 = c0686h.f2306c;
            long mo623e = this.f2315e.mo623e(c0686h, 8192L);
            if (mo623e != -1) {
                m1507b(c0686h, j5, mo623e);
                return mo623e;
            }
            this.f2312b = (byte) 2;
        }
        if (this.f2312b != 2) {
            return -1L;
        }
        m1506a("CRC", c0696r.m1520n(), (int) crc32.getValue());
        m1506a("ISIZE", c0696r.m1520n(), (int) this.f2314d.getBytesWritten());
        this.f2312b = (byte) 3;
        if (c0696r.m1513a()) {
            return -1L;
        }
        throw new IOException("gzip finished without exhausting source");
    }
}
