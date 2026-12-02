package p062Q2;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.AbstractC1547i;
import p066R2.AbstractC0723a;
import p066R2.AbstractC0724b;
import p070S2.AbstractC0730a;

/* renamed from: Q2.r */
/* loaded from: classes.dex */
public final class C0696r implements InterfaceC0688j {

    /* renamed from: b */
    public final InterfaceC0702x f2327b;

    /* renamed from: c */
    public final C0686h f2328c;

    /* renamed from: d */
    public boolean f2329d;

    public C0696r(InterfaceC0702x interfaceC0702x) {
        AbstractC1547i.m3505e("source", interfaceC0702x);
        this.f2327b = interfaceC0702x;
        this.f2328c = new C0686h();
    }

    /* renamed from: a */
    public final boolean m1513a() {
        if (this.f2329d) {
            throw new IllegalStateException("closed");
        }
        C0686h c0686h = this.f2328c;
        return c0686h.m1464a() && this.f2327b.mo623e(c0686h, 8192L) == -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0131, code lost:
    
        throw new java.lang.IllegalArgumentException(("size=" + r6.f2306c + " fromIndex=" + r4 + " toIndex=" + r1).toString());
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m1514b(long j, long j3, byte b3) {
        long j4;
        C0697s c0697s;
        C0696r c0696r = this;
        long j5 = j3;
        if (c0696r.f2329d) {
            throw new IllegalStateException("closed");
        }
        long j6 = 0;
        if (0 > j5) {
            throw new IllegalArgumentException(("fromIndex=0 toIndex=" + j5).toString());
        }
        while (true) {
            if (j6 >= j5) {
                j4 = -1;
                break;
            }
            C0686h c0686h = c0696r.f2328c;
            c0686h.getClass();
            long j7 = 0;
            if (0 > j6 || j6 > j5) {
                break;
            }
            long j8 = c0686h.f2306c;
            long j9 = j5 > j8 ? j8 : j5;
            long j10 = -1;
            if (j6 != j9 && (c0697s = c0686h.f2305b) != null) {
                if (j8 - j6 >= j6) {
                    while (true) {
                        long j11 = (c0697s.f2332c - c0697s.f2331b) + j7;
                        if (j11 > j6) {
                            break;
                        }
                        c0697s = c0697s.f2335f;
                        AbstractC1547i.m3502b(c0697s);
                        j7 = j11;
                    }
                    long j12 = j6;
                    while (true) {
                        if (j7 >= j9) {
                            break;
                        }
                        int min = (int) Math.min(c0697s.f2332c, (c0697s.f2331b + j9) - j7);
                        for (int i = (int) ((c0697s.f2331b + j12) - j7); i < min; i++) {
                            if (c0697s.f2330a[i] == b3) {
                                j10 = (i - c0697s.f2331b) + j7;
                                break;
                            }
                        }
                        j12 = (c0697s.f2332c - c0697s.f2331b) + j7;
                        c0697s = c0697s.f2335f;
                        AbstractC1547i.m3502b(c0697s);
                        j7 = j12;
                    }
                } else {
                    while (j8 > j6) {
                        c0697s = c0697s.f2336g;
                        AbstractC1547i.m3502b(c0697s);
                        j8 -= c0697s.f2332c - c0697s.f2331b;
                    }
                    long j13 = j6;
                    while (true) {
                        if (j8 >= j9) {
                            break;
                        }
                        int min2 = (int) Math.min(c0697s.f2332c, (c0697s.f2331b + j9) - j8);
                        for (int i3 = (int) ((c0697s.f2331b + j13) - j8); i3 < min2; i3++) {
                            if (c0697s.f2330a[i3] == b3) {
                                j10 = (i3 - c0697s.f2331b) + j8;
                                break;
                            }
                        }
                        j13 = j8 + (c0697s.f2332c - c0697s.f2331b);
                        c0697s = c0697s.f2335f;
                        AbstractC1547i.m3502b(c0697s);
                        j8 = j13;
                    }
                }
            }
            j4 = -1;
            if (j10 != -1) {
                return j10;
            }
            long j14 = c0686h.f2306c;
            if (j14 >= j3 || this.f2327b.mo623e(c0686h, 8192L) == -1) {
                break;
            }
            j6 = Math.max(j6, j14);
            c0696r = this;
            j5 = j3;
        }
        return j4;
    }

    @Override // p062Q2.InterfaceC0702x
    /* renamed from: c */
    public final C0704z mo622c() {
        return this.f2327b.mo622c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f2329d) {
            return;
        }
        this.f2329d = true;
        this.f2327b.close();
        C0686h c0686h = this.f2328c;
        c0686h.m1479s(c0686h.f2306c);
    }

    @Override // p062Q2.InterfaceC0702x
    /* renamed from: e */
    public final long mo623e(C0686h c0686h, long j) {
        AbstractC1547i.m3505e("sink", c0686h);
        if (j < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (this.f2329d) {
            throw new IllegalStateException("closed");
        }
        C0686h c0686h2 = this.f2328c;
        if (c0686h2.f2306c == 0 && this.f2327b.mo623e(c0686h2, 8192L) == -1) {
            return -1L;
        }
        return c0686h2.mo623e(c0686h, Math.min(j, c0686h2.f2306c));
    }

    /* renamed from: f */
    public final byte m1515f() {
        m1524r(1L);
        return this.f2328c.m1471k();
    }

    /* renamed from: g */
    public final C0689k m1516g(long j) {
        m1524r(j);
        return this.f2328c.m1473m(j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
    
        return -1;
     */
    @Override // p062Q2.InterfaceC0688j
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo1468h(C0694p c0694p) {
        AbstractC1547i.m3505e("options", c0694p);
        if (this.f2329d) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            C0686h c0686h = this.f2328c;
            int m1549b = AbstractC0723a.m1549b(c0686h, c0694p, true);
            if (m1549b != -2) {
                if (m1549b != -1) {
                    c0686h.m1479s(c0694p.f2322b[m1549b].mo1489c());
                    return m1549b;
                }
            } else if (this.f2327b.mo623e(c0686h, 8192L) == -1) {
                break;
            }
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f2329d;
    }

    @Override // p062Q2.InterfaceC0688j
    /* renamed from: j */
    public final String mo1470j(Charset charset) {
        C0686h c0686h = this.f2328c;
        c0686h.m1485y(this.f2327b);
        return c0686h.m1477q(c0686h.f2306c, charset);
    }

    /* renamed from: k */
    public final void m1517k(C0686h c0686h, long j) {
        C0686h c0686h2 = this.f2328c;
        try {
            m1524r(j);
            long j3 = c0686h2.f2306c;
            if (j3 >= j) {
                c0686h.mo618d(c0686h2, j);
            } else {
                c0686h.mo618d(c0686h2, j3);
                throw new EOFException();
            }
        } catch (EOFException e) {
            c0686h.m1485y(c0686h2);
            throw e;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0113, code lost:
    
        r14.f2306c -= r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0119, code lost:
    
        return r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0104  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m1518l() {
        C0686h c0686h;
        long j;
        int i;
        int i3;
        byte m1465b;
        m1524r(1L);
        int i4 = 0;
        while (true) {
            int i5 = i4 + 1;
            boolean m1523q = m1523q(i5);
            c0686h = this.f2328c;
            if (!m1523q) {
                break;
            }
            m1465b = c0686h.m1465b(i4);
            if ((m1465b < 48 || m1465b > 57) && ((m1465b < 97 || m1465b > 102) && (m1465b < 65 || m1465b > 70))) {
                break;
            }
            i4 = i5;
        }
        if (i4 == 0) {
            AbstractC0730a.m1581h(16);
            AbstractC0730a.m1581h(16);
            String num = Integer.toString(m1465b, 16);
            AbstractC1547i.m3504d("toString(this, checkRadix(radix))", num);
            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(num));
        }
        long j3 = 0;
        if (c0686h.f2306c == 0) {
            throw new EOFException();
        }
        long j4 = 0;
        int i6 = 0;
        boolean z2 = false;
        while (true) {
            C0697s c0697s = c0686h.f2305b;
            AbstractC1547i.m3502b(c0697s);
            int i7 = c0697s.f2331b;
            int i8 = c0697s.f2332c;
            int i9 = i6;
            while (i7 < i8) {
                byte b3 = c0697s.f2330a[i7];
                if (b3 >= 48 && b3 <= 57) {
                    i3 = b3 - 48;
                } else if (b3 >= 97 && b3 <= 102) {
                    i3 = b3 - 87;
                } else if (b3 < 65 || b3 > 70) {
                    i = i9;
                    j = 0;
                    if (i == 0) {
                        char[] cArr = AbstractC0724b.f2408a;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b3 >> 4) & 15], cArr[b3 & 15]})));
                    }
                    z2 = true;
                    if (i7 != i8) {
                        c0686h.f2305b = c0697s.m1526a();
                        AbstractC0698t.m1530a(c0697s);
                    } else {
                        c0697s.f2331b = i7;
                    }
                    if (!!z2 || c0686h.f2305b == null) {
                        break;
                    }
                    i6 = i;
                    j3 = j;
                } else {
                    i3 = b3 - 55;
                }
                if ((j4 & (-1152921504606846976L)) != 0) {
                    C0686h c0686h2 = new C0686h();
                    c0686h2.m1458A(j4);
                    c0686h2.m1486z(b3);
                    throw new NumberFormatException("Number too large: ".concat(c0686h2.m1478r()));
                }
                j4 = (j4 << 4) | i3;
                i7++;
                i9++;
                j3 = 0;
            }
            j = j3;
            i = i9;
            if (i7 != i8) {
            }
            if (!z2) {
                break;
            }
            break;
        }
    }

    /* renamed from: m */
    public final int m1519m() {
        m1524r(4L);
        return this.f2328c.m1475o();
    }

    /* renamed from: n */
    public final int m1520n() {
        m1524r(4L);
        int m1475o = this.f2328c.m1475o();
        return ((m1475o & 255) << 24) | (((-16777216) & m1475o) >>> 24) | ((16711680 & m1475o) >>> 8) | ((65280 & m1475o) << 8);
    }

    /* renamed from: o */
    public final short m1521o() {
        m1524r(2L);
        return this.f2328c.m1476p();
    }

    /* renamed from: p */
    public final String m1522p(long j) {
        if (j < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j).toString());
        }
        long j3 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long m1514b = m1514b(0L, j3, (byte) 10);
        C0686h c0686h = this.f2328c;
        if (m1514b != -1) {
            return AbstractC0723a.m1548a(c0686h, m1514b);
        }
        if (j3 < Long.MAX_VALUE && m1523q(j3) && c0686h.m1465b(j3 - 1) == 13 && m1523q(1 + j3) && c0686h.m1465b(j3) == 10) {
            return AbstractC0723a.m1548a(c0686h, j3);
        }
        C0686h c0686h2 = new C0686h();
        long min = Math.min(32, c0686h.f2306c);
        long j4 = 0;
        c0686h.getClass();
        AbstractC1547i.m3505e("out", c0686h2);
        AbstractC0680b.m1450d(c0686h.f2306c, 0L, min);
        if (min != 0) {
            c0686h2.f2306c += min;
            C0697s c0697s = c0686h.f2305b;
            while (true) {
                AbstractC1547i.m3502b(c0697s);
                long j5 = c0697s.f2332c - c0697s.f2331b;
                if (j4 < j5) {
                    break;
                }
                j4 -= j5;
                c0697s = c0697s.f2335f;
            }
            while (min > 0) {
                AbstractC1547i.m3502b(c0697s);
                C0697s m1528c = c0697s.m1528c();
                int i = m1528c.f2331b + ((int) j4);
                m1528c.f2331b = i;
                m1528c.f2332c = Math.min(i + ((int) min), m1528c.f2332c);
                C0697s c0697s2 = c0686h2.f2305b;
                if (c0697s2 == null) {
                    m1528c.f2336g = m1528c;
                    m1528c.f2335f = m1528c;
                    c0686h2.f2305b = m1528c;
                } else {
                    C0697s c0697s3 = c0697s2.f2336g;
                    AbstractC1547i.m3502b(c0697s3);
                    c0697s3.m1527b(m1528c);
                }
                min -= m1528c.f2332c - m1528c.f2331b;
                c0697s = c0697s.f2335f;
                j4 = 0;
            }
        }
        throw new EOFException("\\n not found: limit=" + Math.min(c0686h.f2306c, j) + " content=" + c0686h2.m1473m(c0686h2.f2306c).mo1490d() + (char) 8230);
    }

    /* renamed from: q */
    public final boolean m1523q(long j) {
        C0686h c0686h;
        if (j < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (this.f2329d) {
            throw new IllegalStateException("closed");
        }
        do {
            c0686h = this.f2328c;
            if (c0686h.f2306c >= j) {
                return true;
            }
        } while (this.f2327b.mo623e(c0686h, 8192L) != -1);
        return false;
    }

    /* renamed from: r */
    public final void m1524r(long j) {
        if (!m1523q(j)) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        AbstractC1547i.m3505e("sink", byteBuffer);
        C0686h c0686h = this.f2328c;
        if (c0686h.f2306c == 0 && this.f2327b.mo623e(c0686h, 8192L) == -1) {
            return -1;
        }
        return c0686h.read(byteBuffer);
    }

    /* renamed from: s */
    public final void m1525s(long j) {
        if (this.f2329d) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            C0686h c0686h = this.f2328c;
            if (c0686h.f2306c == 0 && this.f2327b.mo623e(c0686h, 8192L) == -1) {
                throw new EOFException();
            }
            long min = Math.min(j, c0686h.f2306c);
            c0686h.m1479s(min);
            j -= min;
        }
    }

    public final String toString() {
        return "buffer(" + this.f2327b + ')';
    }
}
