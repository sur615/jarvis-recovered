package p039J2;

import p015D2.AbstractC0170c;
import p062Q2.C0686h;
import p062Q2.C0704z;
import p062Q2.InterfaceC0700v;

/* renamed from: J2.u */
/* loaded from: classes.dex */
public final class C0398u implements InterfaceC0700v {

    /* renamed from: b */
    public final boolean f1423b;

    /* renamed from: c */
    public final C0686h f1424c = new C0686h();

    /* renamed from: d */
    public boolean f1425d;

    /* renamed from: e */
    public final /* synthetic */ C0401x f1426e;

    public C0398u(C0401x c0401x, boolean z2) {
        this.f1426e = c0401x;
        this.f1423b = z2;
    }

    /* renamed from: a */
    public final void m828a(boolean z2) {
        long min;
        boolean z3;
        C0401x c0401x = this.f1426e;
        synchronized (c0401x) {
            c0401x.f1445l.m1454i();
            while (c0401x.f1438e >= c0401x.f1439f && !this.f1423b && !this.f1425d) {
                try {
                    synchronized (c0401x) {
                        int i = c0401x.f1446m;
                        if (i != 0) {
                            break;
                        } else {
                            c0401x.m840k();
                        }
                    }
                } finally {
                    c0401x.f1445l.m829l();
                }
            }
            c0401x.f1445l.m829l();
            c0401x.m831b();
            min = Math.min(c0401x.f1439f - c0401x.f1438e, this.f1424c.f2306c);
            c0401x.f1438e += min;
            z3 = z2 && min == this.f1424c.f2306c;
        }
        this.f1426e.f1445l.m1454i();
        try {
            C0401x c0401x2 = this.f1426e;
            c0401x2.f1435b.m819l(c0401x2.f1434a, z3, this.f1424c, min);
        } finally {
            c0401x = this.f1426e;
        }
    }

    @Override // p062Q2.InterfaceC0700v
    /* renamed from: c */
    public final C0704z mo617c() {
        return this.f1426e.f1445l;
    }

    @Override // p062Q2.InterfaceC0700v, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z2;
        C0401x c0401x = this.f1426e;
        byte[] bArr = AbstractC0170c.f640a;
        synchronized (c0401x) {
            if (this.f1425d) {
                return;
            }
            synchronized (c0401x) {
                z2 = c0401x.f1446m == 0;
            }
            C0401x c0401x2 = this.f1426e;
            if (!c0401x2.f1443j.f1423b) {
                if (this.f1424c.f2306c > 0) {
                    while (this.f1424c.f2306c > 0) {
                        m828a(true);
                    }
                } else if (z2) {
                    c0401x2.f1435b.m819l(c0401x2.f1434a, true, null, 0L);
                }
            }
            synchronized (this.f1426e) {
                this.f1425d = true;
            }
            this.f1426e.f1435b.flush();
            this.f1426e.m830a();
        }
    }

    @Override // p062Q2.InterfaceC0700v
    /* renamed from: d */
    public final void mo618d(C0686h c0686h, long j) {
        byte[] bArr = AbstractC0170c.f640a;
        C0686h c0686h2 = this.f1424c;
        c0686h2.mo618d(c0686h, j);
        while (c0686h2.f2306c >= 16384) {
            m828a(false);
        }
    }

    @Override // p062Q2.InterfaceC0700v, java.io.Flushable
    public final void flush() {
        C0401x c0401x = this.f1426e;
        byte[] bArr = AbstractC0170c.f640a;
        synchronized (c0401x) {
            c0401x.m831b();
        }
        while (this.f1424c.f2306c > 0) {
            m828a(false);
            this.f1426e.f1435b.flush();
        }
    }
}
