package p062Q2;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p066R2.AbstractC0723a;
import p066R2.AbstractC0724b;
import p088Y1.AbstractC0928h;
import p163s2.AbstractC2040a;

/* renamed from: Q2.h */
/* loaded from: classes.dex */
public final class C0686h implements InterfaceC0688j, InterfaceC0687i, Cloneable, ByteChannel {

    /* renamed from: b */
    public C0697s f2305b;

    /* renamed from: c */
    public long f2306c;

    /* renamed from: A */
    public final void m1458A(long j) {
        if (j == 0) {
            m1486z(48);
            return;
        }
        long j3 = (j >>> 1) | j;
        long j4 = j3 | (j3 >>> 2);
        long j5 = j4 | (j4 >>> 4);
        long j6 = j5 | (j5 >>> 8);
        long j7 = j6 | (j6 >>> 16);
        long j8 = j7 | (j7 >>> 32);
        long j9 = j8 - ((j8 >>> 1) & 6148914691236517205L);
        long j10 = ((j9 >>> 2) & 3689348814741910323L) + (j9 & 3689348814741910323L);
        long j11 = ((j10 >>> 4) + j10) & 1085102592571150095L;
        long j12 = j11 + (j11 >>> 8);
        long j13 = j12 + (j12 >>> 16);
        int i = (int) ((((j13 & 63) + ((j13 >>> 32) & 63)) + 3) / 4);
        C0697s m1481u = m1481u(i);
        int i3 = m1481u.f2332c;
        for (int i4 = (i3 + i) - 1; i4 >= i3; i4--) {
            m1481u.f2330a[i4] = AbstractC0723a.f2407a[(int) (15 & j)];
            j >>>= 4;
        }
        m1481u.f2332c += i;
        this.f2306c += i;
    }

    /* renamed from: B */
    public final void m1459B(int i) {
        C0697s m1481u = m1481u(4);
        int i3 = m1481u.f2332c;
        byte[] bArr = m1481u.f2330a;
        bArr[i3] = (byte) ((i >>> 24) & 255);
        bArr[i3 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i3 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i3 + 3] = (byte) (i & 255);
        m1481u.f2332c = i3 + 4;
        this.f2306c += 4;
    }

    /* renamed from: C */
    public final void m1460C(int i) {
        C0697s m1481u = m1481u(2);
        int i3 = m1481u.f2332c;
        byte[] bArr = m1481u.f2330a;
        bArr[i3] = (byte) ((i >>> 8) & 255);
        bArr[i3 + 1] = (byte) (i & 255);
        m1481u.f2332c = i3 + 2;
        this.f2306c += 2;
    }

    /* renamed from: D */
    public final void m1461D(String str) {
        AbstractC1547i.m3505e("string", str);
        m1462E(str, 0, str.length());
    }

    /* renamed from: E */
    public final void m1462E(String str, int i, int i3) {
        char charAt;
        AbstractC1547i.m3505e("string", str);
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC0087a.m237j(i, "beginIndex < 0: ").toString());
        }
        if (i3 < i) {
            throw new IllegalArgumentException(AbstractC0087a.m236i(i3, i, "endIndex < beginIndex: ", " < ").toString());
        }
        if (i3 > str.length()) {
            StringBuilder m245r = AbstractC0087a.m245r(i3, "endIndex > string.length: ", " > ");
            m245r.append(str.length());
            throw new IllegalArgumentException(m245r.toString().toString());
        }
        while (i < i3) {
            char charAt2 = str.charAt(i);
            if (charAt2 < 128) {
                C0697s m1481u = m1481u(1);
                int i4 = m1481u.f2332c - i;
                int min = Math.min(i3, 8192 - i4);
                int i5 = i + 1;
                byte[] bArr = m1481u.f2330a;
                bArr[i + i4] = (byte) charAt2;
                while (true) {
                    i = i5;
                    if (i >= min || (charAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i5 = i + 1;
                    bArr[i + i4] = (byte) charAt;
                }
                int i6 = m1481u.f2332c;
                int i7 = (i4 + i) - i6;
                m1481u.f2332c = i6 + i7;
                this.f2306c += i7;
            } else {
                if (charAt2 < 2048) {
                    C0697s m1481u2 = m1481u(2);
                    int i8 = m1481u2.f2332c;
                    byte[] bArr2 = m1481u2.f2330a;
                    bArr2[i8] = (byte) ((charAt2 >> 6) | 192);
                    bArr2[i8 + 1] = (byte) ((charAt2 & '?') | 128);
                    m1481u2.f2332c = i8 + 2;
                    this.f2306c += 2;
                } else if (charAt2 < 55296 || charAt2 > 57343) {
                    C0697s m1481u3 = m1481u(3);
                    int i9 = m1481u3.f2332c;
                    byte[] bArr3 = m1481u3.f2330a;
                    bArr3[i9] = (byte) ((charAt2 >> '\f') | 224);
                    bArr3[i9 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                    bArr3[i9 + 2] = (byte) ((charAt2 & '?') | 128);
                    m1481u3.f2332c = i9 + 3;
                    this.f2306c += 3;
                } else {
                    int i10 = i + 1;
                    char charAt3 = i10 < i3 ? str.charAt(i10) : (char) 0;
                    if (charAt2 > 56319 || 56320 > charAt3 || charAt3 >= 57344) {
                        m1486z(63);
                        i = i10;
                    } else {
                        int i11 = (((charAt2 & 1023) << 10) | (charAt3 & 1023)) + 65536;
                        C0697s m1481u4 = m1481u(4);
                        int i12 = m1481u4.f2332c;
                        byte[] bArr4 = m1481u4.f2330a;
                        bArr4[i12] = (byte) ((i11 >> 18) | 240);
                        bArr4[i12 + 1] = (byte) (((i11 >> 12) & 63) | 128);
                        bArr4[i12 + 2] = (byte) (((i11 >> 6) & 63) | 128);
                        bArr4[i12 + 3] = (byte) ((i11 & 63) | 128);
                        m1481u4.f2332c = i12 + 4;
                        this.f2306c += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    /* renamed from: F */
    public final void m1463F(int i) {
        String str;
        int i3 = 0;
        if (i < 128) {
            m1486z(i);
            return;
        }
        if (i < 2048) {
            C0697s m1481u = m1481u(2);
            int i4 = m1481u.f2332c;
            byte[] bArr = m1481u.f2330a;
            bArr[i4] = (byte) ((i >> 6) | 192);
            bArr[1 + i4] = (byte) ((i & 63) | 128);
            m1481u.f2332c = i4 + 2;
            this.f2306c += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            m1486z(63);
            return;
        }
        if (i < 65536) {
            C0697s m1481u2 = m1481u(3);
            int i5 = m1481u2.f2332c;
            byte[] bArr2 = m1481u2.f2330a;
            bArr2[i5] = (byte) ((i >> 12) | 224);
            bArr2[1 + i5] = (byte) (((i >> 6) & 63) | 128);
            bArr2[2 + i5] = (byte) ((i & 63) | 128);
            m1481u2.f2332c = i5 + 3;
            this.f2306c += 3;
            return;
        }
        if (i <= 1114111) {
            C0697s m1481u3 = m1481u(4);
            int i6 = m1481u3.f2332c;
            byte[] bArr3 = m1481u3.f2330a;
            bArr3[i6] = (byte) ((i >> 18) | 240);
            bArr3[1 + i6] = (byte) (((i >> 12) & 63) | 128);
            bArr3[2 + i6] = (byte) (((i >> 6) & 63) | 128);
            bArr3[3 + i6] = (byte) ((i & 63) | 128);
            m1481u3.f2332c = i6 + 4;
            this.f2306c += 4;
            return;
        }
        StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
        if (i != 0) {
            char[] cArr = AbstractC0724b.f2408a;
            char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
            while (i3 < 8 && cArr2[i3] == '0') {
                i3++;
            }
            if (i3 < 0) {
                throw new IndexOutOfBoundsException(AbstractC0087a.m238k(i3, "startIndex: ", ", endIndex: 8, size: 8"));
            }
            if (i3 > 8) {
                throw new IllegalArgumentException(AbstractC0087a.m238k(i3, "startIndex: ", " > endIndex: 8"));
            }
            str = new String(cArr2, i3, 8 - i3);
        } else {
            str = "0";
        }
        sb.append(str);
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: a */
    public final boolean m1464a() {
        return this.f2306c == 0;
    }

    /* renamed from: b */
    public final byte m1465b(long j) {
        AbstractC0680b.m1450d(this.f2306c, j, 1L);
        C0697s c0697s = this.f2305b;
        if (c0697s == null) {
            AbstractC1547i.m3502b(null);
            throw null;
        }
        long j3 = this.f2306c;
        if (j3 - j < j) {
            while (j3 > j) {
                c0697s = c0697s.f2336g;
                AbstractC1547i.m3502b(c0697s);
                j3 -= c0697s.f2332c - c0697s.f2331b;
            }
            return c0697s.f2330a[(int) ((c0697s.f2331b + j) - j3)];
        }
        long j4 = 0;
        while (true) {
            int i = c0697s.f2332c;
            int i3 = c0697s.f2331b;
            long j5 = (i - i3) + j4;
            if (j5 > j) {
                return c0697s.f2330a[(int) ((i3 + j) - j4)];
            }
            c0697s = c0697s.f2335f;
            AbstractC1547i.m3502b(c0697s);
            j4 = j5;
        }
    }

    @Override // p062Q2.InterfaceC0702x
    /* renamed from: c */
    public final C0704z mo622c() {
        return C0704z.f2343d;
    }

    public final Object clone() {
        C0686h c0686h = new C0686h();
        if (this.f2306c != 0) {
            C0697s c0697s = this.f2305b;
            AbstractC1547i.m3502b(c0697s);
            C0697s m1528c = c0697s.m1528c();
            c0686h.f2305b = m1528c;
            m1528c.f2336g = m1528c;
            m1528c.f2335f = m1528c;
            for (C0697s c0697s2 = c0697s.f2335f; c0697s2 != c0697s; c0697s2 = c0697s2.f2335f) {
                C0697s c0697s3 = m1528c.f2336g;
                AbstractC1547i.m3502b(c0697s3);
                AbstractC1547i.m3502b(c0697s2);
                c0697s3.m1527b(c0697s2.m1528c());
            }
            c0686h.f2306c = this.f2306c;
        }
        return c0686h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, p062Q2.InterfaceC0700v
    public final void close() {
    }

    @Override // p062Q2.InterfaceC0700v
    /* renamed from: d */
    public final void mo618d(C0686h c0686h, long j) {
        C0697s m1531b;
        AbstractC1547i.m3505e("source", c0686h);
        if (c0686h == this) {
            throw new IllegalArgumentException("source == this");
        }
        AbstractC0680b.m1450d(c0686h.f2306c, 0L, j);
        while (j > 0) {
            C0697s c0697s = c0686h.f2305b;
            AbstractC1547i.m3502b(c0697s);
            int i = c0697s.f2332c;
            C0697s c0697s2 = c0686h.f2305b;
            AbstractC1547i.m3502b(c0697s2);
            long j3 = i - c0697s2.f2331b;
            int i3 = 0;
            if (j < j3) {
                C0697s c0697s3 = this.f2305b;
                C0697s c0697s4 = c0697s3 != null ? c0697s3.f2336g : null;
                if (c0697s4 != null && c0697s4.f2334e) {
                    if ((c0697s4.f2332c + j) - (c0697s4.f2333d ? 0 : c0697s4.f2331b) <= 8192) {
                        C0697s c0697s5 = c0686h.f2305b;
                        AbstractC1547i.m3502b(c0697s5);
                        c0697s5.m1529d(c0697s4, (int) j);
                        c0686h.f2306c -= j;
                        this.f2306c += j;
                        return;
                    }
                }
                C0697s c0697s6 = c0686h.f2305b;
                AbstractC1547i.m3502b(c0697s6);
                int i4 = (int) j;
                if (i4 <= 0 || i4 > c0697s6.f2332c - c0697s6.f2331b) {
                    throw new IllegalArgumentException("byteCount out of range");
                }
                if (i4 >= 1024) {
                    m1531b = c0697s6.m1528c();
                } else {
                    m1531b = AbstractC0698t.m1531b();
                    int i5 = c0697s6.f2331b;
                    AbstractC0928h.m1900V(0, i5, i5 + i4, c0697s6.f2330a, m1531b.f2330a);
                }
                m1531b.f2332c = m1531b.f2331b + i4;
                c0697s6.f2331b += i4;
                C0697s c0697s7 = c0697s6.f2336g;
                AbstractC1547i.m3502b(c0697s7);
                c0697s7.m1527b(m1531b);
                c0686h.f2305b = m1531b;
            }
            C0697s c0697s8 = c0686h.f2305b;
            AbstractC1547i.m3502b(c0697s8);
            long j4 = c0697s8.f2332c - c0697s8.f2331b;
            c0686h.f2305b = c0697s8.m1526a();
            C0697s c0697s9 = this.f2305b;
            if (c0697s9 == null) {
                this.f2305b = c0697s8;
                c0697s8.f2336g = c0697s8;
                c0697s8.f2335f = c0697s8;
            } else {
                C0697s c0697s10 = c0697s9.f2336g;
                AbstractC1547i.m3502b(c0697s10);
                c0697s10.m1527b(c0697s8);
                C0697s c0697s11 = c0697s8.f2336g;
                if (c0697s11 == c0697s8) {
                    throw new IllegalStateException("cannot compact");
                }
                AbstractC1547i.m3502b(c0697s11);
                if (c0697s11.f2334e) {
                    int i6 = c0697s8.f2332c - c0697s8.f2331b;
                    C0697s c0697s12 = c0697s8.f2336g;
                    AbstractC1547i.m3502b(c0697s12);
                    int i7 = 8192 - c0697s12.f2332c;
                    C0697s c0697s13 = c0697s8.f2336g;
                    AbstractC1547i.m3502b(c0697s13);
                    if (!c0697s13.f2333d) {
                        C0697s c0697s14 = c0697s8.f2336g;
                        AbstractC1547i.m3502b(c0697s14);
                        i3 = c0697s14.f2331b;
                    }
                    if (i6 <= i7 + i3) {
                        C0697s c0697s15 = c0697s8.f2336g;
                        AbstractC1547i.m3502b(c0697s15);
                        c0697s8.m1529d(c0697s15, i6);
                        c0697s8.m1526a();
                        AbstractC0698t.m1530a(c0697s8);
                    }
                }
            }
            c0686h.f2306c -= j4;
            this.f2306c += j4;
            j -= j4;
        }
    }

    @Override // p062Q2.InterfaceC0702x
    /* renamed from: e */
    public final long mo623e(C0686h c0686h, long j) {
        AbstractC1547i.m3505e("sink", c0686h);
        if (j < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        long j3 = this.f2306c;
        if (j3 == 0) {
            return -1L;
        }
        if (j > j3) {
            j = j3;
        }
        c0686h.mo618d(this, j);
        return j;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C0686h) {
                long j = this.f2306c;
                C0686h c0686h = (C0686h) obj;
                if (j == c0686h.f2306c) {
                    if (j != 0) {
                        C0697s c0697s = this.f2305b;
                        AbstractC1547i.m3502b(c0697s);
                        C0697s c0697s2 = c0686h.f2305b;
                        AbstractC1547i.m3502b(c0697s2);
                        int i = c0697s.f2331b;
                        int i3 = c0697s2.f2331b;
                        long j3 = 0;
                        while (j3 < this.f2306c) {
                            long min = Math.min(c0697s.f2332c - i, c0697s2.f2332c - i3);
                            long j4 = 0;
                            while (j4 < min) {
                                int i4 = i + 1;
                                byte b3 = c0697s.f2330a[i];
                                int i5 = i3 + 1;
                                if (b3 == c0697s2.f2330a[i3]) {
                                    j4++;
                                    i3 = i5;
                                    i = i4;
                                }
                            }
                            if (i == c0697s.f2332c) {
                                C0697s c0697s3 = c0697s.f2335f;
                                AbstractC1547i.m3502b(c0697s3);
                                i = c0697s3.f2331b;
                                c0697s = c0697s3;
                            }
                            if (i3 == c0697s2.f2332c) {
                                c0697s2 = c0697s2.f2335f;
                                AbstractC1547i.m3502b(c0697s2);
                                i3 = c0697s2.f2331b;
                            }
                            j3 += min;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: f */
    public final int m1466f(int i, int i3, byte[] bArr) {
        AbstractC1547i.m3505e("sink", bArr);
        AbstractC0680b.m1450d(bArr.length, i, i3);
        C0697s c0697s = this.f2305b;
        if (c0697s == null) {
            return -1;
        }
        int min = Math.min(i3, c0697s.f2332c - c0697s.f2331b);
        int i4 = c0697s.f2331b;
        AbstractC0928h.m1900V(i, i4, i4 + min, c0697s.f2330a, bArr);
        int i5 = c0697s.f2331b + min;
        c0697s.f2331b = i5;
        this.f2306c -= min;
        if (i5 == c0697s.f2332c) {
            this.f2305b = c0697s.m1526a();
            AbstractC0698t.m1530a(c0697s);
        }
        return min;
    }

    @Override // p062Q2.InterfaceC0700v, java.io.Flushable
    public final void flush() {
    }

    /* renamed from: g */
    public final C0685g m1467g(C0685g c0685g) {
        AbstractC1547i.m3505e("unsafeCursor", c0685g);
        byte[] bArr = AbstractC0723a.f2407a;
        if (c0685g == AbstractC0680b.f2283a) {
            c0685g = new C0685g();
        }
        if (c0685g.f2298b != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        c0685g.f2298b = this;
        c0685g.f2299c = true;
        return c0685g;
    }

    @Override // p062Q2.InterfaceC0688j
    /* renamed from: h */
    public final int mo1468h(C0694p c0694p) {
        AbstractC1547i.m3505e("options", c0694p);
        int m1549b = AbstractC0723a.m1549b(this, c0694p, false);
        if (m1549b == -1) {
            return -1;
        }
        m1479s(c0694p.f2322b[m1549b].mo1489c());
        return m1549b;
    }

    public final int hashCode() {
        C0697s c0697s = this.f2305b;
        if (c0697s == null) {
            return 0;
        }
        int i = 1;
        do {
            int i3 = c0697s.f2332c;
            for (int i4 = c0697s.f2331b; i4 < i3; i4++) {
                i = (i * 31) + c0697s.f2330a[i4];
            }
            c0697s = c0697s.f2335f;
            AbstractC1547i.m3502b(c0697s);
        } while (c0697s != this.f2305b);
        return i;
    }

    @Override // p062Q2.InterfaceC0687i
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ InterfaceC0687i mo1469i(String str) {
        m1461D(str);
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // p062Q2.InterfaceC0688j
    /* renamed from: j */
    public final String mo1470j(Charset charset) {
        return m1477q(this.f2306c, charset);
    }

    /* renamed from: k */
    public final byte m1471k() {
        if (this.f2306c == 0) {
            throw new EOFException();
        }
        C0697s c0697s = this.f2305b;
        AbstractC1547i.m3502b(c0697s);
        int i = c0697s.f2331b;
        int i3 = c0697s.f2332c;
        int i4 = i + 1;
        byte b3 = c0697s.f2330a[i];
        this.f2306c--;
        if (i4 == i3) {
            this.f2305b = c0697s.m1526a();
            AbstractC0698t.m1530a(c0697s);
        } else {
            c0697s.f2331b = i4;
        }
        return b3;
    }

    /* renamed from: l */
    public final byte[] m1472l(long j) {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (this.f2306c < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        m1474n(bArr);
        return bArr;
    }

    /* renamed from: m */
    public final C0689k m1473m(long j) {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (this.f2306c < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new C0689k(m1472l(j));
        }
        C0689k m1480t = m1480t((int) j);
        m1479s(j);
        return m1480t;
    }

    /* renamed from: n */
    public final void m1474n(byte[] bArr) {
        AbstractC1547i.m3505e("sink", bArr);
        int i = 0;
        while (i < bArr.length) {
            int m1466f = m1466f(i, bArr.length - i, bArr);
            if (m1466f == -1) {
                throw new EOFException();
            }
            i += m1466f;
        }
    }

    /* renamed from: o */
    public final int m1475o() {
        if (this.f2306c < 4) {
            throw new EOFException();
        }
        C0697s c0697s = this.f2305b;
        AbstractC1547i.m3502b(c0697s);
        int i = c0697s.f2331b;
        int i3 = c0697s.f2332c;
        if (i3 - i < 4) {
            return ((m1471k() & 255) << 24) | ((m1471k() & 255) << 16) | ((m1471k() & 255) << 8) | (m1471k() & 255);
        }
        byte[] bArr = c0697s.f2330a;
        int i4 = i + 3;
        int i5 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i6 = i + 4;
        int i7 = i5 | (bArr[i4] & 255);
        this.f2306c -= 4;
        if (i6 == i3) {
            this.f2305b = c0697s.m1526a();
            AbstractC0698t.m1530a(c0697s);
        } else {
            c0697s.f2331b = i6;
        }
        return i7;
    }

    /* renamed from: p */
    public final short m1476p() {
        if (this.f2306c < 2) {
            throw new EOFException();
        }
        C0697s c0697s = this.f2305b;
        AbstractC1547i.m3502b(c0697s);
        int i = c0697s.f2331b;
        int i3 = c0697s.f2332c;
        if (i3 - i < 2) {
            return (short) (((m1471k() & 255) << 8) | (m1471k() & 255));
        }
        int i4 = i + 1;
        byte[] bArr = c0697s.f2330a;
        int i5 = (bArr[i] & 255) << 8;
        int i6 = i + 2;
        int i7 = (bArr[i4] & 255) | i5;
        this.f2306c -= 2;
        if (i6 == i3) {
            this.f2305b = c0697s.m1526a();
            AbstractC0698t.m1530a(c0697s);
        } else {
            c0697s.f2331b = i6;
        }
        return (short) i7;
    }

    /* renamed from: q */
    public final String m1477q(long j, Charset charset) {
        AbstractC1547i.m3505e("charset", charset);
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (this.f2306c < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return GeminiConstants.RELEASE_API_KEY;
        }
        C0697s c0697s = this.f2305b;
        AbstractC1547i.m3502b(c0697s);
        int i = c0697s.f2331b;
        if (i + j > c0697s.f2332c) {
            return new String(m1472l(j), charset);
        }
        int i3 = (int) j;
        String str = new String(c0697s.f2330a, i, i3, charset);
        int i4 = c0697s.f2331b + i3;
        c0697s.f2331b = i4;
        this.f2306c -= j;
        if (i4 == c0697s.f2332c) {
            this.f2305b = c0697s.m1526a();
            AbstractC0698t.m1530a(c0697s);
        }
        return str;
    }

    /* renamed from: r */
    public final String m1478r() {
        return m1477q(this.f2306c, AbstractC2040a.f6851a);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        AbstractC1547i.m3505e("sink", byteBuffer);
        C0697s c0697s = this.f2305b;
        if (c0697s == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), c0697s.f2332c - c0697s.f2331b);
        byteBuffer.put(c0697s.f2330a, c0697s.f2331b, min);
        int i = c0697s.f2331b + min;
        c0697s.f2331b = i;
        this.f2306c -= min;
        if (i == c0697s.f2332c) {
            this.f2305b = c0697s.m1526a();
            AbstractC0698t.m1530a(c0697s);
        }
        return min;
    }

    /* renamed from: s */
    public final void m1479s(long j) {
        while (j > 0) {
            C0697s c0697s = this.f2305b;
            if (c0697s == null) {
                throw new EOFException();
            }
            int min = (int) Math.min(j, c0697s.f2332c - c0697s.f2331b);
            long j3 = min;
            this.f2306c -= j3;
            j -= j3;
            int i = c0697s.f2331b + min;
            c0697s.f2331b = i;
            if (i == c0697s.f2332c) {
                this.f2305b = c0697s.m1526a();
                AbstractC0698t.m1530a(c0697s);
            }
        }
    }

    /* renamed from: t */
    public final C0689k m1480t(int i) {
        if (i == 0) {
            return C0689k.f2307e;
        }
        AbstractC0680b.m1450d(this.f2306c, 0L, i);
        C0697s c0697s = this.f2305b;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            AbstractC1547i.m3502b(c0697s);
            int i6 = c0697s.f2332c;
            int i7 = c0697s.f2331b;
            if (i6 == i7) {
                throw new AssertionError("s.limit == s.pos");
            }
            i4 += i6 - i7;
            i5++;
            c0697s = c0697s.f2335f;
        }
        byte[][] bArr = new byte[i5][];
        int[] iArr = new int[i5 * 2];
        C0697s c0697s2 = this.f2305b;
        int i8 = 0;
        while (i3 < i) {
            AbstractC1547i.m3502b(c0697s2);
            bArr[i8] = c0697s2.f2330a;
            i3 += c0697s2.f2332c - c0697s2.f2331b;
            iArr[i8] = Math.min(i3, i);
            iArr[i8 + i5] = c0697s2.f2331b;
            c0697s2.f2333d = true;
            i8++;
            c0697s2 = c0697s2.f2335f;
        }
        return new C0699u(bArr, iArr);
    }

    public final String toString() {
        long j = this.f2306c;
        if (j <= 2147483647L) {
            return m1480t((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f2306c).toString());
    }

    /* renamed from: u */
    public final C0697s m1481u(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        C0697s c0697s = this.f2305b;
        if (c0697s == null) {
            C0697s m1531b = AbstractC0698t.m1531b();
            this.f2305b = m1531b;
            m1531b.f2336g = m1531b;
            m1531b.f2335f = m1531b;
            return m1531b;
        }
        C0697s c0697s2 = c0697s.f2336g;
        AbstractC1547i.m3502b(c0697s2);
        if (c0697s2.f2332c + i <= 8192 && c0697s2.f2334e) {
            return c0697s2;
        }
        C0697s m1531b2 = AbstractC0698t.m1531b();
        c0697s2.m1527b(m1531b2);
        return m1531b2;
    }

    /* renamed from: v */
    public final void m1482v(int i, int i3, byte[] bArr) {
        AbstractC1547i.m3505e("source", bArr);
        long j = i3;
        AbstractC0680b.m1450d(bArr.length, i, j);
        int i4 = i3 + i;
        while (i < i4) {
            C0697s m1481u = m1481u(1);
            int min = Math.min(i4 - i, 8192 - m1481u.f2332c);
            int i5 = i + min;
            AbstractC0928h.m1900V(m1481u.f2332c, i, i5, bArr, m1481u.f2330a);
            m1481u.f2332c += min;
            i = i5;
        }
        this.f2306c += j;
    }

    /* renamed from: w */
    public final void m1483w(C0689k c0689k) {
        AbstractC1547i.m3505e("byteString", c0689k);
        c0689k.mo1497k(this, c0689k.mo1489c());
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        AbstractC1547i.m3505e("source", byteBuffer);
        int remaining = byteBuffer.remaining();
        int i = remaining;
        while (i > 0) {
            C0697s m1481u = m1481u(1);
            int min = Math.min(i, 8192 - m1481u.f2332c);
            byteBuffer.get(m1481u.f2330a, m1481u.f2332c, min);
            i -= min;
            m1481u.f2332c += min;
        }
        this.f2306c += remaining;
        return remaining;
    }

    /* renamed from: x */
    public final void m1484x(byte[] bArr) {
        AbstractC1547i.m3505e("source", bArr);
        m1482v(0, bArr.length, bArr);
    }

    /* renamed from: y */
    public final void m1485y(InterfaceC0702x interfaceC0702x) {
        AbstractC1547i.m3505e("source", interfaceC0702x);
        while (interfaceC0702x.mo623e(this, 8192L) != -1) {
        }
    }

    /* renamed from: z */
    public final void m1486z(int i) {
        C0697s m1481u = m1481u(1);
        int i3 = m1481u.f2332c;
        m1481u.f2332c = i3 + 1;
        m1481u.f2330a[i3] = (byte) i;
        this.f2306c++;
    }
}
