package p039J2;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p011C2.C0127n;
import p015D2.AbstractC0170c;

/* renamed from: J2.x */
/* loaded from: classes.dex */
public final class C0401x {

    /* renamed from: a */
    public final int f1434a;

    /* renamed from: b */
    public final C0393p f1435b;

    /* renamed from: c */
    public long f1436c;

    /* renamed from: d */
    public long f1437d;

    /* renamed from: e */
    public long f1438e;

    /* renamed from: f */
    public long f1439f;

    /* renamed from: g */
    public final ArrayDeque f1440g;

    /* renamed from: h */
    public boolean f1441h;

    /* renamed from: i */
    public final C0399v f1442i;

    /* renamed from: j */
    public final C0398u f1443j;

    /* renamed from: k */
    public final C0400w f1444k;

    /* renamed from: l */
    public final C0400w f1445l;

    /* renamed from: m */
    public int f1446m;

    /* renamed from: n */
    public IOException f1447n;

    public C0401x(int i, C0393p c0393p, boolean z2, boolean z3, C0127n c0127n) {
        AbstractC1547i.m3505e("connection", c0393p);
        this.f1434a = i;
        this.f1435b = c0393p;
        this.f1439f = c0393p.f1397s.m799a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f1440g = arrayDeque;
        this.f1442i = new C0399v(this, c0393p.f1396r.m799a(), z3);
        this.f1443j = new C0398u(this, z2);
        this.f1444k = new C0400w(this);
        this.f1445l = new C0400w(this);
        if (c0127n == null) {
            if (!m836g()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (m836g()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(c0127n);
        }
    }

    /* renamed from: a */
    public final void m830a() {
        boolean z2;
        boolean m837h;
        byte[] bArr = AbstractC0170c.f640a;
        synchronized (this) {
            try {
                C0399v c0399v = this.f1442i;
                if (!c0399v.f1428c && c0399v.f1431f) {
                    C0398u c0398u = this.f1443j;
                    if (c0398u.f1423b || c0398u.f1425d) {
                        z2 = true;
                        m837h = m837h();
                    }
                }
                z2 = false;
                m837h = m837h();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            m832c(9, null);
        } else {
            if (m837h) {
                return;
            }
            this.f1435b.m816f(this.f1434a);
        }
    }

    /* renamed from: b */
    public final void m831b() {
        C0398u c0398u = this.f1443j;
        if (c0398u.f1425d) {
            throw new IOException("stream closed");
        }
        if (c0398u.f1423b) {
            throw new IOException("stream finished");
        }
        if (this.f1446m != 0) {
            IOException iOException = this.f1447n;
            if (iOException != null) {
                throw iOException;
            }
            int i = this.f1446m;
            AbstractC0087a.m251x(i);
            throw new C0377D(i);
        }
    }

    /* renamed from: c */
    public final void m832c(int i, IOException iOException) {
        AbstractC0087a.m252y(i, "rstStatusCode");
        if (m833d(i, iOException)) {
            C0393p c0393p = this.f1435b;
            c0393p.getClass();
            AbstractC0087a.m252y(i, "statusCode");
            c0393p.f1403y.m847m(this.f1434a, i);
        }
    }

    /* renamed from: d */
    public final boolean m833d(int i, IOException iOException) {
        byte[] bArr = AbstractC0170c.f640a;
        synchronized (this) {
            if (this.f1446m != 0) {
                return false;
            }
            this.f1446m = i;
            this.f1447n = iOException;
            notifyAll();
            if (this.f1442i.f1428c) {
                if (this.f1443j.f1423b) {
                    return false;
                }
            }
            this.f1435b.m816f(this.f1434a);
            return true;
        }
    }

    /* renamed from: e */
    public final void m834e(int i) {
        AbstractC0087a.m252y(i, "errorCode");
        if (m833d(i, null)) {
            this.f1435b.m820m(this.f1434a, i);
        }
    }

    /* renamed from: f */
    public final C0398u m835f() {
        synchronized (this) {
            if (!this.f1441h && !m836g()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f1443j;
    }

    /* renamed from: g */
    public final boolean m836g() {
        boolean z2 = (this.f1434a & 1) == 1;
        this.f1435b.getClass();
        return true == z2;
    }

    /* renamed from: h */
    public final synchronized boolean m837h() {
        if (this.f1446m != 0) {
            return false;
        }
        C0399v c0399v = this.f1442i;
        if (c0399v.f1428c || c0399v.f1431f) {
            C0398u c0398u = this.f1443j;
            if (c0398u.f1423b || c0398u.f1425d) {
                if (this.f1441h) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021 A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:4:0x0008, B:8:0x0010, B:10:0x0021, B:11:0x0025, B:19:0x0018), top: B:3:0x0008 }] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m838i(C0127n c0127n, boolean z2) {
        boolean m837h;
        AbstractC1547i.m3505e("headers", c0127n);
        byte[] bArr = AbstractC0170c.f640a;
        synchronized (this) {
            try {
                if (this.f1441h && z2) {
                    this.f1442i.getClass();
                    if (z2) {
                        this.f1442i.f1428c = true;
                    }
                    m837h = m837h();
                    notifyAll();
                }
                this.f1441h = true;
                this.f1440g.add(c0127n);
                if (z2) {
                }
                m837h = m837h();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (m837h) {
            return;
        }
        this.f1435b.m816f(this.f1434a);
    }

    /* renamed from: j */
    public final synchronized void m839j(int i) {
        AbstractC0087a.m252y(i, "errorCode");
        if (this.f1446m == 0) {
            this.f1446m = i;
            notifyAll();
        }
    }

    /* renamed from: k */
    public final void m840k() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
