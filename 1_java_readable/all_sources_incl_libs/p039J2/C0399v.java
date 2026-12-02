package p039J2;

import java.io.IOException;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p015D2.AbstractC0170c;
import p062Q2.C0686h;
import p062Q2.C0704z;
import p062Q2.InterfaceC0702x;

/* renamed from: J2.v */
/* loaded from: classes.dex */
public final class C0399v implements InterfaceC0702x {

    /* renamed from: b */
    public final long f1427b;

    /* renamed from: c */
    public boolean f1428c;

    /* renamed from: d */
    public final C0686h f1429d = new C0686h();

    /* renamed from: e */
    public final C0686h f1430e = new C0686h();

    /* renamed from: f */
    public boolean f1431f;

    /* renamed from: g */
    public final /* synthetic */ C0401x f1432g;

    public C0399v(C0401x c0401x, long j, boolean z2) {
        this.f1432g = c0401x;
        this.f1427b = j;
        this.f1428c = z2;
    }

    @Override // p062Q2.InterfaceC0702x
    /* renamed from: c */
    public final C0704z mo622c() {
        return this.f1432g.f1444k;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        C0401x c0401x = this.f1432g;
        synchronized (c0401x) {
            this.f1431f = true;
            C0686h c0686h = this.f1430e;
            j = c0686h.f2306c;
            c0686h.m1479s(j);
            c0401x.notifyAll();
        }
        if (j > 0) {
            byte[] bArr = AbstractC0170c.f640a;
            this.f1432g.f1435b.m818k(j);
        }
        this.f1432g.m830a();
    }

    @Override // p062Q2.InterfaceC0702x
    /* renamed from: e */
    public final long mo623e(C0686h c0686h, long j) {
        int i;
        Throwable th;
        boolean z2;
        long j3;
        AbstractC1547i.m3505e("sink", c0686h);
        do {
            C0401x c0401x = this.f1432g;
            synchronized (c0401x) {
                c0401x.f1444k.m1454i();
                try {
                    synchronized (c0401x) {
                        i = c0401x.f1446m;
                    }
                } finally {
                    c0401x.f1444k.m829l();
                }
            }
            if (i == 0 || this.f1428c) {
                th = null;
            } else {
                th = c0401x.f1447n;
                if (th == null) {
                    synchronized (c0401x) {
                        int i3 = c0401x.f1446m;
                        AbstractC0087a.m251x(i3);
                        th = new C0377D(i3);
                    }
                }
            }
            if (this.f1431f) {
                throw new IOException("stream closed");
            }
            C0686h c0686h2 = this.f1430e;
            long j4 = c0686h2.f2306c;
            z2 = false;
            if (j4 > 0) {
                j3 = c0686h2.mo623e(c0686h, Math.min(8192L, j4));
                long j5 = c0401x.f1436c + j3;
                c0401x.f1436c = j5;
                long j6 = j5 - c0401x.f1437d;
                if (th == null && j6 >= c0401x.f1435b.f1396r.m799a() / 2) {
                    c0401x.f1435b.m821n(c0401x.f1434a, j6);
                    c0401x.f1437d = c0401x.f1436c;
                }
            } else {
                if (!this.f1428c && th == null) {
                    c0401x.m840k();
                    z2 = true;
                }
                j3 = -1;
            }
        } while (z2);
        if (j3 != -1) {
            return j3;
        }
        if (th == null) {
            return -1L;
        }
        throw th;
    }
}
