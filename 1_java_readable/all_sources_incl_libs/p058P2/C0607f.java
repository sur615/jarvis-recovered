package p058P2;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;
import kotlin.jvm.internal.AbstractC1547i;
import p004B.C0031a;
import p011C2.C0136w;
import p011C2.EnumC0134u;
import p011C2.InterfaceC0113A;
import p015D2.AbstractC0170c;
import p023F2.C0224c;
import p023F2.C0225d;
import p027G2.C0253e;
import p027G2.C0258j;
import p027G2.C0260l;
import p034I1.C0338g;
import p039J2.C0391n;
import p047M1.C0470c;
import p062Q2.C0686h;
import p062Q2.C0689k;
import p062Q2.C0692n;
import p075U0.C0752e;
import p092a.AbstractC0979a;
import p164t.AbstractC2059a;

/* renamed from: P2.f */
/* loaded from: classes.dex */
public final class C0607f implements InterfaceC0113A {

    /* renamed from: w */
    public static final List f2077w = AbstractC0979a.m2020C(EnumC0134u.f551d);

    /* renamed from: a */
    public final C0031a f2078a;

    /* renamed from: b */
    public final Random f2079b;

    /* renamed from: c */
    public final long f2080c;

    /* renamed from: d */
    public C0608g f2081d;

    /* renamed from: e */
    public final long f2082e;

    /* renamed from: f */
    public final String f2083f;

    /* renamed from: g */
    public C0258j f2084g;

    /* renamed from: h */
    public C0606e f2085h;

    /* renamed from: i */
    public C0609h f2086i;

    /* renamed from: j */
    public C0610i f2087j;

    /* renamed from: k */
    public final C0224c f2088k;

    /* renamed from: l */
    public String f2089l;

    /* renamed from: m */
    public C0260l f2090m;

    /* renamed from: n */
    public final ArrayDeque f2091n;

    /* renamed from: o */
    public final ArrayDeque f2092o;

    /* renamed from: p */
    public long f2093p;

    /* renamed from: q */
    public boolean f2094q;

    /* renamed from: r */
    public int f2095r;

    /* renamed from: s */
    public String f2096s;

    /* renamed from: t */
    public boolean f2097t;

    /* renamed from: u */
    public int f2098u;

    /* renamed from: v */
    public boolean f2099v;

    public C0607f(C0225d c0225d, C0338g c0338g, C0031a c0031a, Random random, long j, long j3) {
        AbstractC1547i.m3505e("taskRunner", c0225d);
        this.f2078a = c0031a;
        this.f2079b = random;
        this.f2080c = j;
        this.f2081d = null;
        this.f2082e = j3;
        this.f2088k = c0225d.m540e();
        this.f2091n = new ArrayDeque();
        this.f2092o = new ArrayDeque();
        this.f2095r = -1;
        String str = (String) c0338g.f1172d;
        if (!"GET".equals(str)) {
            throw new IllegalArgumentException(AbstractC2059a.m4321e("Request must be GET: ", str).toString());
        }
        C0689k c0689k = C0689k.f2307e;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.f2083f = C0752e.m1605A(bArr).mo1487a();
    }

    /* renamed from: a */
    public final void m1384a(C0136w c0136w, C0253e c0253e) {
        int i = c0136w.f574e;
        if (i != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + i + ' ' + c0136w.f573d + '\'');
        }
        String m297a = C0136w.m297a(c0136w, "Connection");
        if (!"Upgrade".equalsIgnoreCase(m297a)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + m297a + '\'');
        }
        String m297a2 = C0136w.m297a(c0136w, "Upgrade");
        if (!"websocket".equalsIgnoreCase(m297a2)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + m297a2 + '\'');
        }
        String m297a3 = C0136w.m297a(c0136w, "Sec-WebSocket-Accept");
        C0689k c0689k = C0689k.f2307e;
        String mo1487a = C0752e.m1616k(this.f2083f + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").mo1488b("SHA-1").mo1487a();
        if (AbstractC1547i.m3501a(mo1487a, m297a3)) {
            if (c0253e == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + mo1487a + "' but was '" + m297a3 + '\'');
    }

    /* renamed from: b */
    public final boolean m1385b(int i, String str) {
        String str2;
        synchronized (this) {
            C0689k c0689k = null;
            try {
                if (i < 1000 || i >= 5000) {
                    str2 = "Code must be in range [1000,5000): " + i;
                } else if ((1004 > i || i >= 1007) && (1015 > i || i >= 3000)) {
                    str2 = null;
                } else {
                    str2 = "Code " + i + " is reserved and may not be used.";
                }
                if (str2 != null) {
                    throw new IllegalArgumentException(str2.toString());
                }
                if (str != null) {
                    C0689k c0689k2 = C0689k.f2307e;
                    c0689k = C0752e.m1616k(str);
                    if (c0689k.f2308b.length > 123) {
                        throw new IllegalArgumentException("reason.size() > 123: ".concat(str).toString());
                    }
                }
                if (!this.f2097t && !this.f2094q) {
                    this.f2094q = true;
                    this.f2092o.add(new C0604c(i, c0689k));
                    m1389f();
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    /* renamed from: c */
    public final void m1386c(Exception exc, C0136w c0136w) {
        synchronized (this) {
            if (this.f2097t) {
                return;
            }
            this.f2097t = true;
            C0260l c0260l = this.f2090m;
            this.f2090m = null;
            C0609h c0609h = this.f2086i;
            this.f2086i = null;
            C0610i c0610i = this.f2087j;
            this.f2087j = null;
            this.f2088k.m535e();
            try {
                this.f2078a.m103r(this, exc, c0136w);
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
        }
    }

    /* renamed from: d */
    public final void m1387d(String str, C0260l c0260l) {
        AbstractC1547i.m3505e("name", str);
        C0608g c0608g = this.f2081d;
        AbstractC1547i.m3502b(c0608g);
        synchronized (this) {
            try {
                this.f2089l = str;
                this.f2090m = c0260l;
                this.f2087j = new C0610i(c0260l.f947c, this.f2079b, c0608g.f2100a, c0608g.f2102c, this.f2082e);
                this.f2085h = new C0606e(this);
                long j = this.f2080c;
                if (j != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j);
                    this.f2088k.m533c(new C0391n(str.concat(" ping"), this, nanos, 1), nanos);
                }
                if (!this.f2092o.isEmpty()) {
                    m1389f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f2086i = new C0609h(c0260l.f946b, this, c0608g.f2100a, c0608g.f2104e);
    }

    /* renamed from: e */
    public final void m1388e() {
        while (this.f2095r == -1) {
            C0609h c0609h = this.f2086i;
            AbstractC1547i.m3502b(c0609h);
            c0609h.m1393b();
            if (!c0609h.f2114j) {
                int i = c0609h.f2111g;
                if (i != 1 && i != 2) {
                    byte[] bArr = AbstractC0170c.f640a;
                    String hexString = Integer.toHexString(i);
                    AbstractC1547i.m3504d("toHexString(this)", hexString);
                    throw new ProtocolException("Unknown opcode: ".concat(hexString));
                }
                while (!c0609h.f2110f) {
                    long j = c0609h.f2112h;
                    C0686h c0686h = c0609h.f2117m;
                    if (j > 0) {
                        c0609h.f2106b.m1517k(c0686h, j);
                    }
                    if (c0609h.f2113i) {
                        if (c0609h.f2115k) {
                            C0602a c0602a = c0609h.f2118n;
                            if (c0602a == null) {
                                c0602a = new C0602a(1, c0609h.f2109e);
                                c0609h.f2118n = c0602a;
                            }
                            C0686h c0686h2 = c0602a.f2068d;
                            if (c0686h2.f2306c != 0) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            Inflater inflater = (Inflater) c0602a.f2069e;
                            if (c0602a.f2067c) {
                                inflater.reset();
                            }
                            c0686h2.m1485y(c0686h);
                            c0686h2.m1459B(65535);
                            long bytesRead = inflater.getBytesRead() + c0686h2.f2306c;
                            do {
                                ((C0692n) c0602a.f2070f).m1508a(c0686h, Long.MAX_VALUE);
                            } while (inflater.getBytesRead() < bytesRead);
                        }
                        C0031a c0031a = c0609h.f2107c.f2078a;
                        if (i == 1) {
                            C0470c.m1044a((C0470c) c0031a.f95c, c0686h.m1478r());
                        } else {
                            C0689k m1473m = c0686h.m1473m(c0686h.f2306c);
                            AbstractC1547i.m3505e("bytes", m1473m);
                            C0470c.m1044a((C0470c) c0031a.f95c, m1473m.m1496j());
                        }
                    } else {
                        while (!c0609h.f2110f) {
                            c0609h.m1393b();
                            if (!c0609h.f2114j) {
                                break;
                            } else {
                                c0609h.m1392a();
                            }
                        }
                        if (c0609h.f2111g != 0) {
                            int i3 = c0609h.f2111g;
                            byte[] bArr2 = AbstractC0170c.f640a;
                            String hexString2 = Integer.toHexString(i3);
                            AbstractC1547i.m3504d("toHexString(this)", hexString2);
                            throw new ProtocolException("Expected continuation opcode. Got: ".concat(hexString2));
                        }
                    }
                }
                throw new IOException("closed");
            }
            c0609h.m1392a();
        }
    }

    /* renamed from: f */
    public final void m1389f() {
        byte[] bArr = AbstractC0170c.f640a;
        C0606e c0606e = this.f2085h;
        if (c0606e != null) {
            this.f2088k.m533c(c0606e, 0L);
        }
    }

    /* renamed from: g */
    public final boolean m1390g(String str) {
        AbstractC1547i.m3505e("text", str);
        C0689k c0689k = C0689k.f2307e;
        C0689k m1616k = C0752e.m1616k(str);
        synchronized (this) {
            if (!this.f2097t && !this.f2094q) {
                long j = this.f2093p;
                byte[] bArr = m1616k.f2308b;
                if (bArr.length + j > 16777216) {
                    m1385b(1001, null);
                    return false;
                }
                this.f2093p = j + bArr.length;
                this.f2092o.add(new C0605d(m1616k));
                m1389f();
                return true;
            }
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x00d3, code lost:
    
        if (r2 < 3000) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007a A[Catch: all -> 0x0086, TRY_ENTER, TryCatch #0 {all -> 0x0086, blocks: (B:20:0x007a, B:28:0x0089, B:30:0x008d, B:31:0x009a, B:34:0x00a6, B:38:0x00aa, B:39:0x00ab, B:40:0x00ac, B:42:0x00b0, B:52:0x00d5, B:54:0x00f9, B:56:0x0103, B:57:0x0106, B:61:0x0111, B:63:0x0115, B:66:0x012e, B:67:0x0130, B:68:0x0131, B:69:0x013a, B:74:0x00e9, B:75:0x013b, B:76:0x0140, B:33:0x009b, B:60:0x010e), top: B:18:0x0078, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x011f A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0124 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0129 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0089 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:20:0x007a, B:28:0x0089, B:30:0x008d, B:31:0x009a, B:34:0x00a6, B:38:0x00aa, B:39:0x00ab, B:40:0x00ac, B:42:0x00b0, B:52:0x00d5, B:54:0x00f9, B:56:0x0103, B:57:0x0106, B:61:0x0111, B:63:0x0115, B:66:0x012e, B:67:0x0130, B:68:0x0131, B:69:0x013a, B:74:0x00e9, B:75:0x013b, B:76:0x0140, B:33:0x009b, B:60:0x010e), top: B:18:0x0078, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f9 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:20:0x007a, B:28:0x0089, B:30:0x008d, B:31:0x009a, B:34:0x00a6, B:38:0x00aa, B:39:0x00ab, B:40:0x00ac, B:42:0x00b0, B:52:0x00d5, B:54:0x00f9, B:56:0x0103, B:57:0x0106, B:61:0x0111, B:63:0x0115, B:66:0x012e, B:67:0x0130, B:68:0x0131, B:69:0x013a, B:74:0x00e9, B:75:0x013b, B:76:0x0140, B:33:0x009b, B:60:0x010e), top: B:18:0x0078, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0131 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:20:0x007a, B:28:0x0089, B:30:0x008d, B:31:0x009a, B:34:0x00a6, B:38:0x00aa, B:39:0x00ab, B:40:0x00ac, B:42:0x00b0, B:52:0x00d5, B:54:0x00f9, B:56:0x0103, B:57:0x0106, B:61:0x0111, B:63:0x0115, B:66:0x012e, B:67:0x0130, B:68:0x0131, B:69:0x013a, B:74:0x00e9, B:75:0x013b, B:76:0x0140, B:33:0x009b, B:60:0x010e), top: B:18:0x0078, inners: #2, #3 }] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [P2.i] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m1391h() {
        Object obj;
        String str;
        ?? r8;
        int i;
        C0260l c0260l;
        ?? r7;
        synchronized (this) {
            try {
                if (this.f2097t) {
                    return false;
                }
                C0610i c0610i = this.f2087j;
                Object poll = this.f2091n.poll();
                String str2 = null;
                try {
                    if (poll == null) {
                        obj = this.f2092o.poll();
                        if (obj instanceof C0604c) {
                            i = this.f2095r;
                            str = this.f2096s;
                            if (i != -1) {
                                c0260l = this.f2090m;
                                this.f2090m = null;
                                C0609h c0609h = this.f2086i;
                                this.f2086i = null;
                                r8 = this.f2087j;
                                this.f2087j = null;
                                this.f2088k.m535e();
                                r7 = c0609h;
                            } else {
                                ((C0604c) obj).getClass();
                                this.f2088k.m533c(new C0606e(this.f2089l + " cancel", this), TimeUnit.MILLISECONDS.toNanos(60000L));
                                c0260l = null;
                                r7 = 0;
                                r8 = null;
                            }
                            if (poll == null) {
                                AbstractC1547i.m3502b(c0610i);
                                c0610i.m1394a(10, (C0689k) poll);
                            } else if (obj instanceof C0605d) {
                                C0605d c0605d = (C0605d) obj;
                                AbstractC1547i.m3502b(c0610i);
                                c0605d.getClass();
                                c0610i.m1395b(c0605d.f2074a);
                                synchronized (this) {
                                    this.f2093p -= c0605d.f2074a.f2308b.length;
                                }
                            } else {
                                if (!(obj instanceof C0604c)) {
                                    throw new AssertionError();
                                }
                                C0604c c0604c = (C0604c) obj;
                                AbstractC1547i.m3502b(c0610i);
                                int i3 = c0604c.f2072a;
                                C0689k c0689k = c0604c.f2073b;
                                C0689k c0689k2 = C0689k.f2307e;
                                if (i3 >= 1000 && i3 < 5000) {
                                    if (1004 <= i3) {
                                        if (i3 < 1007) {
                                            str2 = "Code " + i3 + " is reserved and may not be used.";
                                            if (str2 != null) {
                                                throw new IllegalArgumentException(str2.toString());
                                            }
                                            C0686h c0686h = new C0686h();
                                            c0686h.m1460C(i3);
                                            if (c0689k != null) {
                                                c0686h.m1483w(c0689k);
                                            }
                                            try {
                                                c0610i.m1394a(8, c0686h.m1473m(c0686h.f2306c));
                                                if (c0260l != null) {
                                                    C0031a c0031a = this.f2078a;
                                                    AbstractC1547i.m3502b(str);
                                                    c0031a.m102q(this, i, str);
                                                }
                                            } finally {
                                                c0610i.f2127i = true;
                                            }
                                        }
                                    }
                                    if (1015 <= i3) {
                                    }
                                    if (str2 != null) {
                                    }
                                }
                                str2 = "Code must be in range [1000,5000): " + i3;
                                if (str2 != null) {
                                }
                            }
                            return true;
                        }
                        if (obj == null) {
                            return false;
                        }
                        str = null;
                    } else {
                        obj = null;
                        str = null;
                    }
                    if (poll == null) {
                    }
                    return true;
                } finally {
                    if (c0260l != null) {
                        AbstractC0170c.m366c(c0260l);
                    }
                    if (r7 != 0) {
                        AbstractC0170c.m366c(r7);
                    }
                    if (r8 != null) {
                        AbstractC0170c.m366c(r8);
                    }
                }
                String str3 = str;
                r8 = str3;
                i = -1;
                c0260l = r8;
                r7 = str3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
