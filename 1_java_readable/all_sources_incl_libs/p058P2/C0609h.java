package p058P2;

import android.util.Log;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.Platform;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p015D2.AbstractC0170c;
import p027G2.C0260l;
import p062Q2.AbstractC0698t;
import p062Q2.C0686h;
import p062Q2.C0689k;
import p062Q2.C0696r;
import p062Q2.C0697s;
import p062Q2.InterfaceC0702x;

/* renamed from: P2.h */
/* loaded from: classes.dex */
public final class C0609h implements Closeable {

    /* renamed from: b */
    public final C0696r f2106b;

    /* renamed from: c */
    public final C0607f f2107c;

    /* renamed from: d */
    public final boolean f2108d;

    /* renamed from: e */
    public final boolean f2109e;

    /* renamed from: f */
    public boolean f2110f;

    /* renamed from: g */
    public int f2111g;

    /* renamed from: h */
    public long f2112h;

    /* renamed from: i */
    public boolean f2113i;

    /* renamed from: j */
    public boolean f2114j;

    /* renamed from: k */
    public boolean f2115k;

    /* renamed from: l */
    public final C0686h f2116l;

    /* renamed from: m */
    public final C0686h f2117m;

    /* renamed from: n */
    public C0602a f2118n;

    /* renamed from: o */
    public final byte[] f2119o;

    public C0609h(C0696r c0696r, C0607f c0607f, boolean z2, boolean z3) {
        AbstractC1547i.m3505e("source", c0696r);
        this.f2106b = c0696r;
        this.f2107c = c0607f;
        this.f2108d = z2;
        this.f2109e = z3;
        this.f2116l = new C0686h();
        this.f2117m = new C0686h();
        this.f2119o = null;
    }

    /* renamed from: a */
    public final void m1392a() {
        String str;
        short s3;
        C0260l c0260l;
        C0609h c0609h;
        C0610i c0610i;
        long j = this.f2112h;
        if (j > 0) {
            this.f2106b.m1517k(this.f2116l, j);
        }
        switch (this.f2111g) {
            case Platform.ANDROID /* 8 */:
                C0686h c0686h = this.f2116l;
                long j3 = c0686h.f2306c;
                if (j3 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (j3 != 0) {
                    s3 = c0686h.m1476p();
                    str = this.f2116l.m1478r();
                    String m237j = (s3 < 1000 || s3 >= 5000) ? AbstractC0087a.m237j(s3, "Code must be in range [1000,5000): ") : ((1004 > s3 || s3 >= 1007) && (1015 > s3 || s3 >= 3000)) ? null : AbstractC0087a.m238k(s3, "Code ", " is reserved and may not be used.");
                    if (m237j != null) {
                        throw new ProtocolException(m237j);
                    }
                } else {
                    str = GeminiConstants.RELEASE_API_KEY;
                    s3 = 1005;
                }
                C0607f c0607f = this.f2107c;
                if (s3 == -1) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                synchronized (c0607f) {
                    if (c0607f.f2095r != -1) {
                        throw new IllegalStateException("already closed");
                    }
                    c0607f.f2095r = s3;
                    c0607f.f2096s = str;
                    if (c0607f.f2094q && c0607f.f2092o.isEmpty()) {
                        c0260l = c0607f.f2090m;
                        c0607f.f2090m = null;
                        c0609h = c0607f.f2086i;
                        c0607f.f2086i = null;
                        c0610i = c0607f.f2087j;
                        c0607f.f2087j = null;
                        c0607f.f2088k.m535e();
                    } else {
                        c0260l = null;
                        c0609h = null;
                        c0610i = null;
                    }
                }
                try {
                    Log.d("GeminiLiveWebSocket", "WebSocket closing: " + ((int) s3) + " / " + str);
                    c0607f.m1385b(1000, null);
                    if (c0260l != null) {
                        c0607f.f2078a.m102q(c0607f, s3, str);
                    }
                    this.f2110f = true;
                    return;
                } finally {
                    if (c0260l != null) {
                        AbstractC0170c.m366c(c0260l);
                    }
                    if (c0609h != null) {
                        AbstractC0170c.m366c(c0609h);
                    }
                    if (c0610i != null) {
                        AbstractC0170c.m366c(c0610i);
                    }
                }
            case Platform.GNU /* 9 */:
                C0607f c0607f2 = this.f2107c;
                C0686h c0686h2 = this.f2116l;
                C0689k m1473m = c0686h2.m1473m(c0686h2.f2306c);
                synchronized (c0607f2) {
                    try {
                        AbstractC1547i.m3505e("payload", m1473m);
                        if (!c0607f2.f2097t && (!c0607f2.f2094q || !c0607f2.f2092o.isEmpty())) {
                            c0607f2.f2091n.add(m1473m);
                            c0607f2.m1389f();
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case 10:
                C0607f c0607f3 = this.f2107c;
                C0686h c0686h3 = this.f2116l;
                C0689k m1473m2 = c0686h3.m1473m(c0686h3.f2306c);
                synchronized (c0607f3) {
                    AbstractC1547i.m3505e("payload", m1473m2);
                    c0607f3.f2099v = false;
                }
                return;
            default:
                int i = this.f2111g;
                byte[] bArr = AbstractC0170c.f640a;
                String hexString = Integer.toHexString(i);
                AbstractC1547i.m3504d("toHexString(this)", hexString);
                throw new ProtocolException("Unknown control opcode: ".concat(hexString));
        }
    }

    /* renamed from: b */
    public final void m1393b() {
        boolean z2;
        long j;
        C0609h c0609h = this;
        if (c0609h.f2110f) {
            throw new IOException("closed");
        }
        C0696r c0696r = c0609h.f2106b;
        long mo1505h = c0696r.f2327b.mo622c().mo1505h();
        InterfaceC0702x interfaceC0702x = c0696r.f2327b;
        interfaceC0702x.mo622c().mo1499b();
        try {
            byte m1515f = c0696r.m1515f();
            byte[] bArr = AbstractC0170c.f640a;
            interfaceC0702x.mo622c().mo1504g(mo1505h, TimeUnit.NANOSECONDS);
            int i = m1515f & 15;
            c0609h.f2111g = i;
            boolean z3 = (m1515f & 128) != 0;
            c0609h.f2113i = z3;
            boolean z4 = (m1515f & 8) != 0;
            c0609h.f2114j = z4;
            if (z4 && !z3) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z5 = (m1515f & 64) != 0;
            if (i == 1 || i == 2) {
                if (!z5) {
                    z2 = false;
                } else {
                    if (!c0609h.f2108d) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z2 = true;
                }
                c0609h.f2115k = z2;
            } else if (z5) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((m1515f & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((m1515f & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            byte m1515f2 = c0696r.m1515f();
            boolean z6 = (m1515f2 & 128) != 0;
            if (z6) {
                throw new ProtocolException("Server-sent frames must not be masked.");
            }
            long j3 = m1515f2 & Byte.MAX_VALUE;
            c0609h.f2112h = j3;
            C0686h c0686h = c0696r.f2328c;
            if (j3 == 126) {
                c0609h.f2112h = c0696r.m1521o() & 65535;
            } else if (j3 == 127) {
                c0696r.m1524r(8L);
                if (c0686h.f2306c < 8) {
                    throw new EOFException();
                }
                C0697s c0697s = c0686h.f2305b;
                AbstractC1547i.m3502b(c0697s);
                int i3 = c0697s.f2331b;
                int i4 = c0697s.f2332c;
                if (i4 - i3 < 8) {
                    j = ((c0686h.m1475o() & 4294967295L) << 32) | (c0686h.m1475o() & 4294967295L);
                } else {
                    byte[] bArr2 = c0697s.f2330a;
                    int i5 = i3 + 7;
                    long j4 = ((bArr2[2 + i3] & 255) << 40) | ((bArr2[i3] & 255) << 56) | ((bArr2[1 + i3] & 255) << 48) | ((bArr2[i3 + 3] & 255) << 32) | ((bArr2[i3 + 4] & 255) << 24) | ((bArr2[i3 + 5] & 255) << 16) | ((bArr2[i3 + 6] & 255) << 8);
                    int i6 = i3 + 8;
                    j = (bArr2[i5] & 255) | j4;
                    c0686h.f2306c -= 8;
                    if (i6 == i4) {
                        c0686h.f2305b = c0697s.m1526a();
                        AbstractC0698t.m1530a(c0697s);
                    } else {
                        c0697s.f2331b = i6;
                    }
                    c0609h = this;
                }
                c0609h.f2112h = j;
                if (j < 0) {
                    StringBuilder sb = new StringBuilder("Frame length 0x");
                    String hexString = Long.toHexString(c0609h.f2112h);
                    AbstractC1547i.m3504d("toHexString(this)", hexString);
                    sb.append(hexString);
                    sb.append(" > 0x7FFFFFFFFFFFFFFF");
                    throw new ProtocolException(sb.toString());
                }
            }
            if (c0609h.f2114j && c0609h.f2112h > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (!z6) {
                return;
            }
            byte[] bArr3 = c0609h.f2119o;
            AbstractC1547i.m3502b(bArr3);
            try {
                c0696r.m1524r(bArr3.length);
                c0686h.m1474n(bArr3);
            } catch (EOFException e) {
                int i7 = 0;
                while (true) {
                    long j5 = c0686h.f2306c;
                    if (j5 <= 0) {
                        throw e;
                    }
                    int m1466f = c0686h.m1466f(i7, (int) j5, bArr3);
                    if (m1466f == -1) {
                        throw new AssertionError();
                    }
                    i7 += m1466f;
                }
            }
        } catch (Throwable th) {
            interfaceC0702x.mo622c().mo1504g(mo1505h, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C0602a c0602a = this.f2118n;
        if (c0602a != null) {
            c0602a.close();
        }
    }
}
