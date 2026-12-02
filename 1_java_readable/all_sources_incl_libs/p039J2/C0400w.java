package p039J2;

import java.net.SocketTimeoutException;
import p010C1.AbstractC0087a;
import p023F2.C0223b;
import p062Q2.C0684f;

/* renamed from: J2.w */
/* loaded from: classes.dex */
public final class C0400w extends C0684f {

    /* renamed from: m */
    public final /* synthetic */ C0401x f1433m;

    public C0400w(C0401x c0401x) {
        this.f1433m = c0401x;
    }

    @Override // p062Q2.C0684f
    /* renamed from: k */
    public final void mo632k() {
        this.f1433m.m834e(9);
        C0393p c0393p = this.f1433m.f1435b;
        synchronized (c0393p) {
            long j = c0393p.f1394p;
            long j3 = c0393p.f1393o;
            if (j < j3) {
                return;
            }
            c0393p.f1393o = j3 + 1;
            c0393p.f1395q = System.nanoTime() + 1000000000;
            c0393p.f1387i.m533c(new C0223b(AbstractC0087a.m243p(new StringBuilder(), c0393p.f1382d, " ping"), c0393p, 2), 0L);
        }
    }

    /* renamed from: l */
    public final void m829l() {
        if (m1455j()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
