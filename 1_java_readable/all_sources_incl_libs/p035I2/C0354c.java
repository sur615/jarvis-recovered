package p035I2;

import p027G2.C0264p;
import p062Q2.C0686h;
import p062Q2.C0690l;
import p062Q2.C0695q;
import p062Q2.C0704z;
import p062Q2.InterfaceC0700v;

/* renamed from: I2.c */
/* loaded from: classes.dex */
public final class C0354c implements InterfaceC0700v {

    /* renamed from: b */
    public final C0690l f1228b;

    /* renamed from: c */
    public boolean f1229c;

    /* renamed from: d */
    public final /* synthetic */ C0264p f1230d;

    public C0354c(C0264p c0264p) {
        this.f1230d = c0264p;
        this.f1228b = new C0690l(((C0695q) c0264p.f975e).f2324b.mo617c());
    }

    @Override // p062Q2.InterfaceC0700v
    /* renamed from: c */
    public final C0704z mo617c() {
        return this.f1228b;
    }

    @Override // p062Q2.InterfaceC0700v, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f1229c) {
            return;
        }
        this.f1229c = true;
        ((C0695q) this.f1230d.f975e).mo1469i("0\r\n\r\n");
        C0264p c0264p = this.f1230d;
        C0690l c0690l = this.f1228b;
        c0264p.getClass();
        C0704z c0704z = c0690l.f2311e;
        c0690l.f2311e = C0704z.f2343d;
        c0704z.mo1498a();
        c0704z.mo1499b();
        this.f1230d.f971a = 3;
    }

    @Override // p062Q2.InterfaceC0700v
    /* renamed from: d */
    public final void mo618d(C0686h c0686h, long j) {
        if (this.f1229c) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return;
        }
        C0264p c0264p = this.f1230d;
        C0695q c0695q = (C0695q) c0264p.f975e;
        if (c0695q.f2326d) {
            throw new IllegalStateException("closed");
        }
        c0695q.f2325c.m1458A(j);
        c0695q.m1510a();
        C0695q c0695q2 = (C0695q) c0264p.f975e;
        c0695q2.mo1469i("\r\n");
        c0695q2.mo618d(c0686h, j);
        c0695q2.mo1469i("\r\n");
    }

    @Override // p062Q2.InterfaceC0700v, java.io.Flushable
    public final synchronized void flush() {
        if (this.f1229c) {
            return;
        }
        ((C0695q) this.f1230d.f975e).flush();
    }
}
