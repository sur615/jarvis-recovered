package p039J2;

import com.sun.jna.Platform;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p015D2.AbstractC0170c;
import p062Q2.C0686h;
import p062Q2.C0689k;
import p062Q2.C0696r;
import p088Y1.AbstractC0928h;
import p088Y1.AbstractC0929i;
import p092a.AbstractC0979a;
import p152p2.C1949a;
import p168u.AbstractC2179e;

/* renamed from: J2.t */
/* loaded from: classes.dex */
public final class C0397t implements Closeable {

    /* renamed from: e */
    public static final Logger f1419e;

    /* renamed from: b */
    public final C0696r f1420b;

    /* renamed from: c */
    public final C0396s f1421c;

    /* renamed from: d */
    public final C0380c f1422d;

    static {
        Logger logger = Logger.getLogger(AbstractC0383f.class.getName());
        AbstractC1547i.m3504d("getLogger(Http2::class.java.name)", logger);
        f1419e = logger;
    }

    public C0397t(C0696r c0696r) {
        AbstractC1547i.m3505e("source", c0696r);
        this.f1420b = c0696r;
        C0396s c0396s = new C0396s(c0696r);
        this.f1421c = c0396s;
        this.f1422d = new C0380c(c0396s);
    }

    /* JADX WARN: Code restructure failed: missing block: B:147:0x023b, code lost:
    
        throw new java.io.IOException(p010C1.AbstractC0087a.m237j(r10, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m823a(boolean z2, C0388k c0388k) {
        int i;
        int i3;
        Object[] array;
        AbstractC1547i.m3505e("handler", c0388k);
        int i4 = 0;
        try {
            this.f1420b.m1524r(9L);
            int m383t = AbstractC0170c.m383t(this.f1420b);
            if (m383t > 16384) {
                throw new IOException(AbstractC0087a.m237j(m383t, "FRAME_SIZE_ERROR: "));
            }
            int m1515f = this.f1420b.m1515f() & 255;
            byte m1515f2 = this.f1420b.m1515f();
            int i5 = m1515f2 & 255;
            int m1519m = this.f1420b.m1519m();
            int i6 = Integer.MAX_VALUE & m1519m;
            Logger logger = f1419e;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(AbstractC0383f.m813a(true, i6, m383t, m1515f, i5));
            }
            if (z2 && m1515f != 4) {
                StringBuilder sb = new StringBuilder("Expected a SETTINGS frame but was ");
                String[] strArr = AbstractC0383f.f1352b;
                sb.append(m1515f < strArr.length ? strArr[m1515f] : AbstractC0170c.m372i("0x%02x", Integer.valueOf(m1515f)));
                throw new IOException(sb.toString());
            }
            switch (m1515f) {
                case 0:
                    m824b(c0388k, m383t, i5, i6);
                    return true;
                case 1:
                    m826g(c0388k, m383t, i5, i6);
                    return true;
                case 2:
                    if (m383t != 5) {
                        throw new IOException(AbstractC0087a.m238k(m383t, "TYPE_PRIORITY length: ", " != 5"));
                    }
                    if (i6 == 0) {
                        throw new IOException("TYPE_PRIORITY streamId == 0");
                    }
                    C0696r c0696r = this.f1420b;
                    c0696r.m1519m();
                    c0696r.m1515f();
                    return true;
                case 3:
                    if (m383t != 4) {
                        throw new IOException(AbstractC0087a.m238k(m383t, "TYPE_RST_STREAM length: ", " != 4"));
                    }
                    if (i6 == 0) {
                        throw new IOException("TYPE_RST_STREAM streamId == 0");
                    }
                    int m1519m2 = this.f1420b.m1519m();
                    int[] m4565b = AbstractC2179e.m4565b(14);
                    int length = m4565b.length;
                    int i7 = 0;
                    while (true) {
                        if (i7 < length) {
                            i = m4565b[i7];
                            if (AbstractC2179e.m4564a(i) != m1519m2) {
                                i7++;
                            }
                        } else {
                            i = 0;
                        }
                    }
                    if (i == 0) {
                        throw new IOException(AbstractC0087a.m237j(m1519m2, "TYPE_RST_STREAM unexpected error code: "));
                    }
                    C0393p c0393p = c0388k.f1364c;
                    c0393p.getClass();
                    if (i6 != 0 && (m1519m & 1) == 0) {
                        i4 = 1;
                    }
                    if (i4 != 0) {
                        c0393p.f1388j.m533c(new C0387j(c0393p.f1382d + '[' + i6 + "] onReset", c0393p, i6, i, 1), 0L);
                    } else {
                        C0401x m816f = c0393p.m816f(i6);
                        if (m816f != null) {
                            m816f.m839j(i);
                        }
                    }
                    return true;
                case 4:
                    if (i6 != 0) {
                        throw new IOException("TYPE_SETTINGS streamId != 0");
                    }
                    if ((m1515f2 & 1) != 0) {
                        if (m383t != 0) {
                            throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                        }
                    } else {
                        if (m383t % 6 != 0) {
                            throw new IOException(AbstractC0087a.m237j(m383t, "TYPE_SETTINGS length % 6 != 0: "));
                        }
                        C0376C c0376c = new C0376C();
                        C1949a m2036Y = AbstractC0979a.m2036Y(AbstractC0979a.m2039b0(0, m383t), 6);
                        int i8 = m2036Y.f6613b;
                        int i9 = m2036Y.f6614c;
                        int i10 = m2036Y.f6615d;
                        if ((i10 > 0 && i8 <= i9) || (i10 < 0 && i9 <= i8)) {
                            while (true) {
                                C0696r c0696r2 = this.f1420b;
                                short m1521o = c0696r2.m1521o();
                                byte[] bArr = AbstractC0170c.f640a;
                                int i11 = m1521o & 65535;
                                int m1519m3 = c0696r2.m1519m();
                                if (i11 != 2) {
                                    if (i11 == 3) {
                                        i11 = 4;
                                    } else if (i11 != 4) {
                                        if (i11 == 5 && (m1519m3 < 16384 || m1519m3 > 16777215)) {
                                        }
                                    } else {
                                        if (m1519m3 < 0) {
                                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                        }
                                        i11 = 7;
                                    }
                                } else if (m1519m3 != 0 && m1519m3 != 1) {
                                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                }
                                c0376c.m801c(i11, m1519m3);
                                if (i8 != i9) {
                                    i8 += i10;
                                }
                            }
                        }
                        C0393p c0393p2 = c0388k.f1364c;
                        c0393p2.f1387i.m533c(new C0386i(AbstractC0087a.m243p(new StringBuilder(), c0393p2.f1382d, " applyAndAckSettings"), c0388k, c0376c, 2), 0L);
                    }
                    return true;
                case 5:
                    m827k(c0388k, m383t, i5, i6);
                    return true;
                case 6:
                    if (m383t != 8) {
                        throw new IOException(AbstractC0087a.m237j(m383t, "TYPE_PING length != 8: "));
                    }
                    if (i6 != 0) {
                        throw new IOException("TYPE_PING streamId != 0");
                    }
                    int m1519m4 = this.f1420b.m1519m();
                    int m1519m5 = this.f1420b.m1519m();
                    if ((m1515f2 & 1) != 0) {
                        C0393p c0393p3 = c0388k.f1364c;
                        synchronized (c0393p3) {
                            try {
                                if (m1519m4 == 1) {
                                    c0393p3.f1392n++;
                                } else if (m1519m4 == 2) {
                                    c0393p3.f1394p++;
                                } else if (m1519m4 == 3) {
                                    c0393p3.notifyAll();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        c0388k.f1364c.f1387i.m533c(new C0387j(AbstractC0087a.m243p(new StringBuilder(), c0388k.f1364c.f1382d, " ping"), c0388k.f1364c, m1519m4, m1519m5, 0), 0L);
                    }
                    return true;
                case Platform.AIX /* 7 */:
                    if (m383t < 8) {
                        throw new IOException(AbstractC0087a.m237j(m383t, "TYPE_GOAWAY length < 8: "));
                    }
                    if (i6 != 0) {
                        throw new IOException("TYPE_GOAWAY streamId != 0");
                    }
                    int m1519m6 = this.f1420b.m1519m();
                    int m1519m7 = this.f1420b.m1519m();
                    int i12 = m383t - 8;
                    int[] m4565b2 = AbstractC2179e.m4565b(14);
                    int length2 = m4565b2.length;
                    int i13 = 0;
                    while (true) {
                        if (i13 < length2) {
                            i3 = m4565b2[i13];
                            if (AbstractC2179e.m4564a(i3) != m1519m7) {
                                i13++;
                            }
                        } else {
                            i3 = 0;
                        }
                    }
                    if (i3 == 0) {
                        throw new IOException(AbstractC0087a.m237j(m1519m7, "TYPE_GOAWAY unexpected error code: "));
                    }
                    C0689k c0689k = C0689k.f2307e;
                    if (i12 > 0) {
                        c0689k = this.f1420b.m1516g(i12);
                    }
                    AbstractC1547i.m3505e("debugData", c0689k);
                    c0689k.mo1489c();
                    C0393p c0393p4 = c0388k.f1364c;
                    synchronized (c0393p4) {
                        array = c0393p4.f1381c.values().toArray(new C0401x[0]);
                        c0393p4.f1385g = true;
                    }
                    C0401x[] c0401xArr = (C0401x[]) array;
                    int length3 = c0401xArr.length;
                    while (i4 < length3) {
                        C0401x c0401x = c0401xArr[i4];
                        if (c0401x.f1434a > m1519m6 && c0401x.m836g()) {
                            c0401x.m839j(8);
                            c0388k.f1364c.m816f(c0401x.f1434a);
                        }
                        i4++;
                    }
                    return true;
                case Platform.ANDROID /* 8 */:
                    if (m383t != 4) {
                        throw new IOException(AbstractC0087a.m237j(m383t, "TYPE_WINDOW_UPDATE length !=4: "));
                    }
                    long m1519m8 = this.f1420b.m1519m() & 2147483647L;
                    if (m1519m8 == 0) {
                        throw new IOException("windowSizeIncrement was 0");
                    }
                    if (i6 == 0) {
                        C0393p c0393p5 = c0388k.f1364c;
                        synchronized (c0393p5) {
                            c0393p5.f1401w += m1519m8;
                            c0393p5.notifyAll();
                        }
                    } else {
                        C0401x m815b = c0388k.f1364c.m815b(i6);
                        if (m815b != null) {
                            synchronized (m815b) {
                                m815b.f1439f += m1519m8;
                                if (m1519m8 > 0) {
                                    m815b.notifyAll();
                                }
                            }
                        }
                    }
                    return true;
                default:
                    this.f1420b.m1525s(m383t);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public final void m824b(C0388k c0388k, int i, int i3, int i4) {
        int i5;
        int i6;
        C0401x c0401x;
        boolean z2;
        boolean z3;
        if (i4 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z4 = (i3 & 1) != 0;
        if ((i3 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        if ((i3 & 8) != 0) {
            byte m1515f = this.f1420b.m1515f();
            byte[] bArr = AbstractC0170c.f640a;
            i6 = m1515f & 255;
            i5 = i;
        } else {
            i5 = i;
            i6 = 0;
        }
        int m822a = AbstractC0395r.m822a(i5, i3, i6);
        C0696r c0696r = this.f1420b;
        c0388k.getClass();
        AbstractC1547i.m3505e("source", c0696r);
        c0388k.f1364c.getClass();
        long j = 0;
        if (i4 != 0 && (i4 & 1) == 0) {
            C0393p c0393p = c0388k.f1364c;
            c0393p.getClass();
            C0686h c0686h = new C0686h();
            long j3 = m822a;
            c0696r.m1524r(j3);
            c0696r.mo623e(c0686h, j3);
            c0393p.f1388j.m533c(new C0389l(c0393p.f1382d + '[' + i4 + "] onData", c0393p, i4, c0686h, m822a, z4), 0L);
        } else {
            C0401x m815b = c0388k.f1364c.m815b(i4);
            if (m815b == null) {
                c0388k.f1364c.m820m(i4, 2);
                long j4 = m822a;
                c0388k.f1364c.m818k(j4);
                c0696r.m1525s(j4);
            } else {
                byte[] bArr2 = AbstractC0170c.f640a;
                C0399v c0399v = m815b.f1442i;
                long j5 = m822a;
                c0399v.getClass();
                long j6 = j5;
                while (true) {
                    if (j6 <= j) {
                        c0401x = m815b;
                        byte[] bArr3 = AbstractC0170c.f640a;
                        c0399v.f1432g.f1435b.m818k(j5);
                        break;
                    }
                    synchronized (c0399v.f1432g) {
                        z2 = c0399v.f1428c;
                        c0401x = m815b;
                        z3 = c0399v.f1430e.f2306c + j6 > c0399v.f1427b;
                    }
                    if (z3) {
                        c0696r.m1525s(j6);
                        c0399v.f1432g.m834e(4);
                        break;
                    }
                    if (z2) {
                        c0696r.m1525s(j6);
                        break;
                    }
                    long mo623e = c0696r.mo623e(c0399v.f1429d, j6);
                    if (mo623e == -1) {
                        throw new EOFException();
                    }
                    j6 -= mo623e;
                    C0401x c0401x2 = c0399v.f1432g;
                    synchronized (c0401x2) {
                        try {
                            if (c0399v.f1431f) {
                                C0686h c0686h2 = c0399v.f1429d;
                                c0686h2.m1479s(c0686h2.f2306c);
                                j = 0;
                            } else {
                                C0686h c0686h3 = c0399v.f1430e;
                                j = 0;
                                boolean z5 = c0686h3.f2306c == 0;
                                c0686h3.m1485y(c0399v.f1429d);
                                if (z5) {
                                    c0401x2.notifyAll();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    m815b = c0401x;
                }
                if (z4) {
                    c0401x.m838i(AbstractC0170c.f641b, true);
                }
            }
        }
        this.f1420b.m1525s(i6);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f1420b.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e4, code lost:
    
        throw new java.io.IOException("Invalid dynamic table size update " + r6.f1333a);
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List m825f(int i, int i3, int i4, int i5) {
        int m806e;
        C0396s c0396s = this.f1421c;
        c0396s.f1417f = i;
        c0396s.f1414c = i;
        c0396s.f1418g = i3;
        c0396s.f1415d = i4;
        c0396s.f1416e = i5;
        while (true) {
            C0380c c0380c = this.f1422d;
            C0696r c0696r = c0380c.f1335c;
            boolean m1513a = c0696r.m1513a();
            ArrayList arrayList = c0380c.f1334b;
            if (m1513a) {
                List m1913E0 = AbstractC0929i.m1913E0(arrayList);
                arrayList.clear();
                return m1913E0;
            }
            byte m1515f = c0696r.m1515f();
            byte[] bArr = AbstractC0170c.f640a;
            int i6 = m1515f & 255;
            if (i6 == 128) {
                throw new IOException("index == 0");
            }
            if ((m1515f & 128) == 128) {
                m806e = c0380c.m806e(i6, 127);
                int i7 = m806e - 1;
                if (i7 >= 0) {
                    C0379b[] c0379bArr = AbstractC0382e.f1349a;
                    if (i7 <= c0379bArr.length - 1) {
                        arrayList.add(c0379bArr[i7]);
                    }
                }
                int length = c0380c.f1337e + 1 + (i7 - AbstractC0382e.f1349a.length);
                if (length < 0) {
                    break;
                }
                C0379b[] c0379bArr2 = c0380c.f1336d;
                if (length >= c0379bArr2.length) {
                    break;
                }
                C0379b c0379b = c0379bArr2[length];
                AbstractC1547i.m3502b(c0379b);
                arrayList.add(c0379b);
            } else if (i6 == 64) {
                C0379b[] c0379bArr3 = AbstractC0382e.f1349a;
                C0689k m805d = c0380c.m805d();
                AbstractC0382e.m812a(m805d);
                c0380c.m804c(new C0379b(m805d, c0380c.m805d()));
            } else if ((m1515f & 64) == 64) {
                c0380c.m804c(new C0379b(c0380c.m803b(c0380c.m806e(i6, 63) - 1), c0380c.m805d()));
            } else if ((m1515f & 32) == 32) {
                int m806e2 = c0380c.m806e(i6, 31);
                c0380c.f1333a = m806e2;
                if (m806e2 < 0 || m806e2 > 4096) {
                    break;
                }
                int i8 = c0380c.f1339g;
                if (m806e2 < i8) {
                    if (m806e2 == 0) {
                        AbstractC0928h.m1903Y(r7, null, 0, c0380c.f1336d.length);
                        c0380c.f1337e = c0380c.f1336d.length - 1;
                        c0380c.f1338f = 0;
                        c0380c.f1339g = 0;
                    } else {
                        c0380c.m802a(i8 - m806e2);
                    }
                }
            } else if (i6 == 16 || i6 == 0) {
                C0379b[] c0379bArr4 = AbstractC0382e.f1349a;
                C0689k m805d2 = c0380c.m805d();
                AbstractC0382e.m812a(m805d2);
                arrayList.add(new C0379b(m805d2, c0380c.m805d()));
            } else {
                arrayList.add(new C0379b(c0380c.m803b(c0380c.m806e(i6, 15) - 1), c0380c.m805d()));
            }
        }
        throw new IOException(AbstractC0087a.m237j(m806e, "Header index too large "));
    }

    /* renamed from: g */
    public final void m826g(C0388k c0388k, int i, int i3, int i4) {
        int i5;
        int i6 = 1;
        if (i4 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z2 = false;
        boolean z3 = (i3 & 1) != 0;
        if ((i3 & 8) != 0) {
            byte m1515f = this.f1420b.m1515f();
            byte[] bArr = AbstractC0170c.f640a;
            i5 = m1515f & 255;
        } else {
            i5 = 0;
        }
        if ((i3 & 32) != 0) {
            C0696r c0696r = this.f1420b;
            c0696r.m1519m();
            c0696r.m1515f();
            byte[] bArr2 = AbstractC0170c.f640a;
            c0388k.getClass();
            i -= 5;
        }
        List m825f = m825f(AbstractC0395r.m822a(i, i3, i5), i5, i3, i4);
        c0388k.getClass();
        c0388k.f1364c.getClass();
        if (i4 != 0 && (i4 & 1) == 0) {
            z2 = true;
        }
        if (z2) {
            C0393p c0393p = c0388k.f1364c;
            c0393p.getClass();
            c0393p.f1388j.m533c(new C0390m(c0393p.f1382d + '[' + i4 + "] onHeaders", c0393p, i4, m825f, z3), 0L);
            return;
        }
        C0393p c0393p2 = c0388k.f1364c;
        synchronized (c0393p2) {
            C0401x m815b = c0393p2.m815b(i4);
            if (m815b != null) {
                m815b.m838i(AbstractC0170c.m385v(m825f), z3);
                return;
            }
            if (c0393p2.f1385g) {
                return;
            }
            if (i4 <= c0393p2.f1383e) {
                return;
            }
            if (i4 % 2 == c0393p2.f1384f % 2) {
                return;
            }
            C0401x c0401x = new C0401x(i4, c0393p2, false, z3, AbstractC0170c.m385v(m825f));
            c0393p2.f1383e = i4;
            c0393p2.f1381c.put(Integer.valueOf(i4), c0401x);
            c0393p2.f1386h.m540e().m533c(new C0386i(c0393p2.f1382d + '[' + i4 + "] onStream", c0393p2, c0401x, i6), 0L);
        }
    }

    /* renamed from: k */
    public final void m827k(C0388k c0388k, int i, int i3, int i4) {
        int i5;
        if (i4 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        if ((i3 & 8) != 0) {
            byte m1515f = this.f1420b.m1515f();
            byte[] bArr = AbstractC0170c.f640a;
            i5 = m1515f & 255;
        } else {
            i5 = 0;
        }
        int m1519m = this.f1420b.m1519m() & Integer.MAX_VALUE;
        List m825f = m825f(AbstractC0395r.m822a(i - 4, i3, i5), i5, i3, i4);
        c0388k.getClass();
        C0393p c0393p = c0388k.f1364c;
        c0393p.getClass();
        synchronized (c0393p) {
            if (c0393p.f1379A.contains(Integer.valueOf(m1519m))) {
                c0393p.m820m(m1519m, 2);
                return;
            }
            c0393p.f1379A.add(Integer.valueOf(m1519m));
            c0393p.f1388j.m533c(new C0390m(c0393p.f1382d + '[' + m1519m + "] onRequest", c0393p, m1519m, m825f), 0L);
        }
    }
}
