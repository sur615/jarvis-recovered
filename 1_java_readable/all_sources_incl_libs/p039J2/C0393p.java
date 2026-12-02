package p039J2;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p015D2.AbstractC0170c;
import p023F2.C0224c;
import p023F2.C0225d;
import p027G2.C0264p;
import p062Q2.C0686h;
import p062Q2.C0695q;
import p062Q2.C0696r;

/* renamed from: J2.p */
/* loaded from: classes.dex */
public final class C0393p implements Closeable {

    /* renamed from: B */
    public static final C0376C f1378B;

    /* renamed from: A */
    public final LinkedHashSet f1379A;

    /* renamed from: b */
    public final AbstractC0385h f1380b;

    /* renamed from: c */
    public final LinkedHashMap f1381c = new LinkedHashMap();

    /* renamed from: d */
    public final String f1382d;

    /* renamed from: e */
    public int f1383e;

    /* renamed from: f */
    public int f1384f;

    /* renamed from: g */
    public boolean f1385g;

    /* renamed from: h */
    public final C0225d f1386h;

    /* renamed from: i */
    public final C0224c f1387i;

    /* renamed from: j */
    public final C0224c f1388j;

    /* renamed from: k */
    public final C0224c f1389k;

    /* renamed from: l */
    public final C0375B f1390l;

    /* renamed from: m */
    public long f1391m;

    /* renamed from: n */
    public long f1392n;

    /* renamed from: o */
    public long f1393o;

    /* renamed from: p */
    public long f1394p;

    /* renamed from: q */
    public long f1395q;

    /* renamed from: r */
    public final C0376C f1396r;

    /* renamed from: s */
    public C0376C f1397s;

    /* renamed from: t */
    public long f1398t;

    /* renamed from: u */
    public long f1399u;

    /* renamed from: v */
    public long f1400v;

    /* renamed from: w */
    public long f1401w;

    /* renamed from: x */
    public final Socket f1402x;

    /* renamed from: y */
    public final C0402y f1403y;

    /* renamed from: z */
    public final C0388k f1404z;

    static {
        C0376C c0376c = new C0376C();
        c0376c.m801c(7, 65535);
        c0376c.m801c(5, 16384);
        f1378B = c0376c;
    }

    public C0393p(C0264p c0264p) {
        this.f1380b = (AbstractC0385h) c0264p.f977g;
        String str = (String) c0264p.f974d;
        if (str == null) {
            AbstractC1547i.m3508h("connectionName");
            throw null;
        }
        this.f1382d = str;
        this.f1384f = 3;
        C0225d c0225d = (C0225d) c0264p.f972b;
        this.f1386h = c0225d;
        C0224c m540e = c0225d.m540e();
        this.f1387i = m540e;
        this.f1388j = c0225d.m540e();
        this.f1389k = c0225d.m540e();
        this.f1390l = C0375B.f1320a;
        C0376C c0376c = new C0376C();
        c0376c.m801c(7, 16777216);
        this.f1396r = c0376c;
        this.f1397s = f1378B;
        this.f1401w = r2.m799a();
        Socket socket = (Socket) c0264p.f973c;
        if (socket == null) {
            AbstractC1547i.m3508h("socket");
            throw null;
        }
        this.f1402x = socket;
        C0695q c0695q = (C0695q) c0264p.f976f;
        if (c0695q == null) {
            AbstractC1547i.m3508h("sink");
            throw null;
        }
        this.f1403y = new C0402y(c0695q);
        C0696r c0696r = (C0696r) c0264p.f975e;
        if (c0696r == null) {
            AbstractC1547i.m3508h("source");
            throw null;
        }
        this.f1404z = new C0388k(this, new C0397t(c0696r));
        this.f1379A = new LinkedHashSet();
        int i = c0264p.f971a;
        if (i != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(i);
            m540e.m533c(new C0391n(str.concat(" ping"), this, nanos, 0), nanos);
        }
    }

    /* renamed from: a */
    public final void m814a(int i, int i3, IOException iOException) {
        int i4;
        Object[] objArr;
        AbstractC0087a.m252y(i, "connectionCode");
        AbstractC0087a.m252y(i3, "streamCode");
        byte[] bArr = AbstractC0170c.f640a;
        try {
            m817g(i);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.f1381c.isEmpty()) {
                objArr = null;
            } else {
                objArr = this.f1381c.values().toArray(new C0401x[0]);
                this.f1381c.clear();
            }
        }
        C0401x[] c0401xArr = (C0401x[]) objArr;
        if (c0401xArr != null) {
            for (C0401x c0401x : c0401xArr) {
                try {
                    c0401x.m832c(i3, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f1403y.close();
        } catch (IOException unused3) {
        }
        try {
            this.f1402x.close();
        } catch (IOException unused4) {
        }
        this.f1387i.m535e();
        this.f1388j.m535e();
        this.f1389k.m535e();
    }

    /* renamed from: b */
    public final synchronized C0401x m815b(int i) {
        return (C0401x) this.f1381c.get(Integer.valueOf(i));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m814a(1, 9, null);
    }

    /* renamed from: f */
    public final synchronized C0401x m816f(int i) {
        C0401x c0401x;
        c0401x = (C0401x) this.f1381c.remove(Integer.valueOf(i));
        notifyAll();
        return c0401x;
    }

    public final void flush() {
        this.f1403y.flush();
    }

    /* renamed from: g */
    public final void m817g(int i) {
        AbstractC0087a.m252y(i, "statusCode");
        synchronized (this.f1403y) {
            synchronized (this) {
                if (this.f1385g) {
                    return;
                }
                this.f1385g = true;
                this.f1403y.m844g(this.f1383e, i, AbstractC0170c.f640a);
            }
        }
    }

    /* renamed from: k */
    public final synchronized void m818k(long j) {
        long j3 = this.f1398t + j;
        this.f1398t = j3;
        long j4 = j3 - this.f1399u;
        if (j4 >= this.f1396r.m799a() / 2) {
            m821n(0, j4);
            this.f1399u += j4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0035, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.f1403y.f1451d);
        r6 = r2;
        r8.f1400v += r6;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m819l(int i, boolean z2, C0686h c0686h, long j) {
        int min;
        long j3;
        if (j == 0) {
            this.f1403y.m842b(z2, i, c0686h, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            long j4 = this.f1400v;
                            long j5 = this.f1401w;
                            if (j4 < j5) {
                                break;
                            } else {
                                if (!this.f1381c.containsKey(Integer.valueOf(i))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            j -= j3;
            this.f1403y.m842b(z2 && j == 0, i, c0686h, min);
        }
    }

    /* renamed from: m */
    public final void m820m(int i, int i3) {
        AbstractC0087a.m252y(i3, "errorCode");
        this.f1387i.m533c(new C0387j(this.f1382d + '[' + i + "] writeSynReset", this, i, i3, 2), 0L);
    }

    /* renamed from: n */
    public final void m821n(int i, long j) {
        this.f1387i.m533c(new C0392o(this.f1382d + '[' + i + "] windowUpdate", this, i, j), 0L);
    }
}
