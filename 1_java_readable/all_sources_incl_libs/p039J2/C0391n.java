package p039J2;

import java.io.IOException;
import java.net.SocketTimeoutException;
import kotlin.jvm.internal.AbstractC1547i;
import p023F2.AbstractC0222a;
import p058P2.C0607f;
import p058P2.C0610i;
import p062Q2.C0689k;

/* renamed from: J2.n */
/* loaded from: classes.dex */
public final class C0391n extends AbstractC0222a {

    /* renamed from: e */
    public final /* synthetic */ int f1372e;

    /* renamed from: f */
    public final /* synthetic */ long f1373f;

    /* renamed from: g */
    public final /* synthetic */ Object f1374g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0391n(String str, Object obj, long j, int i) {
        super(str, true);
        this.f1372e = i;
        this.f1374g = obj;
        this.f1373f = j;
    }

    @Override // p023F2.AbstractC0222a
    /* renamed from: a */
    public final long mo530a() {
        C0393p c0393p;
        boolean z2;
        switch (this.f1372e) {
            case 0:
                synchronized (((C0393p) this.f1374g)) {
                    c0393p = (C0393p) this.f1374g;
                    long j = c0393p.f1392n;
                    long j3 = c0393p.f1391m;
                    if (j < j3) {
                        z2 = true;
                    } else {
                        c0393p.f1391m = j3 + 1;
                        z2 = false;
                    }
                }
                if (z2) {
                    c0393p.m814a(2, 2, null);
                    return -1L;
                }
                try {
                    c0393p.f1403y.m846l(1, 0, false);
                } catch (IOException e) {
                    c0393p.m814a(2, 2, e);
                }
                return this.f1373f;
            default:
                C0607f c0607f = (C0607f) this.f1374g;
                synchronized (c0607f) {
                    try {
                        if (!c0607f.f2097t) {
                            C0610i c0610i = c0607f.f2087j;
                            if (c0610i != null) {
                                int i = c0607f.f2099v ? c0607f.f2098u : -1;
                                c0607f.f2098u++;
                                c0607f.f2099v = true;
                                if (i != -1) {
                                    c0607f.m1386c(new SocketTimeoutException("sent ping but didn't receive pong within " + c0607f.f2080c + "ms (after " + (i - 1) + " successful ping/pongs)"), null);
                                } else {
                                    try {
                                        C0689k c0689k = C0689k.f2307e;
                                        AbstractC1547i.m3505e("payload", c0689k);
                                        c0610i.m1394a(9, c0689k);
                                    } catch (IOException e3) {
                                        c0607f.m1386c(e3, null);
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return this.f1373f;
        }
    }
}
