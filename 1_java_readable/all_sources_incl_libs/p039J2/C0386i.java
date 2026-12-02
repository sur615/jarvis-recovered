package p039J2;

import java.io.IOException;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.C1558t;
import p023F2.AbstractC0222a;
import p040K2.C0417n;

/* renamed from: J2.i */
/* loaded from: classes.dex */
public final class C0386i extends AbstractC0222a {

    /* renamed from: e */
    public final /* synthetic */ int f1356e;

    /* renamed from: f */
    public final /* synthetic */ Object f1357f;

    /* renamed from: g */
    public final /* synthetic */ Object f1358g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0386i(String str, Object obj, Object obj2, int i) {
        super(str, true);
        this.f1356e = i;
        this.f1357f = obj;
        this.f1358g = obj2;
    }

    @Override // p023F2.AbstractC0222a
    /* renamed from: a */
    public final long mo530a() {
        long m799a;
        C0401x[] c0401xArr;
        C0401x[] c0401xArr2;
        int i = 0;
        switch (this.f1356e) {
            case 0:
                C0393p c0393p = (C0393p) this.f1357f;
                c0393p.f1380b.mo644a(c0393p, (C0376C) ((C1558t) this.f1358g).f5536b);
                return -1L;
            case 1:
                try {
                    ((C0393p) this.f1357f).f1380b.mo645b((C0401x) this.f1358g);
                    return -1L;
                } catch (IOException e) {
                    C0417n c0417n = C0417n.f1487a;
                    C0417n c0417n2 = C0417n.f1487a;
                    String str = "Http2Connection.Listener failure for " + ((C0393p) this.f1357f).f1382d;
                    c0417n2.getClass();
                    C0417n.m1008i(str, 4, e);
                    try {
                        ((C0401x) this.f1358g).m832c(2, e);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            default:
                C0388k c0388k = (C0388k) this.f1357f;
                C0376C c0376c = (C0376C) this.f1358g;
                c0388k.getClass();
                C1558t c1558t = new C1558t();
                C0393p c0393p2 = c0388k.f1364c;
                synchronized (c0393p2.f1403y) {
                    synchronized (c0393p2) {
                        try {
                            C0376C c0376c2 = c0393p2.f1397s;
                            C0376C c0376c3 = new C0376C();
                            c0376c3.m800b(c0376c2);
                            c0376c3.m800b(c0376c);
                            c1558t.f5536b = c0376c3;
                            m799a = c0376c3.m799a() - c0376c2.m799a();
                            if (m799a != 0 && !c0393p2.f1381c.isEmpty()) {
                                c0401xArr = (C0401x[]) c0393p2.f1381c.values().toArray(new C0401x[0]);
                                c0401xArr2 = c0401xArr;
                                C0376C c0376c4 = (C0376C) c1558t.f5536b;
                                AbstractC1547i.m3505e("<set-?>", c0376c4);
                                c0393p2.f1397s = c0376c4;
                                c0393p2.f1389k.m533c(new C0386i(c0393p2.f1382d + " onSettings", c0393p2, c1558t, i), 0L);
                            }
                            c0401xArr = null;
                            c0401xArr2 = c0401xArr;
                            C0376C c0376c42 = (C0376C) c1558t.f5536b;
                            AbstractC1547i.m3505e("<set-?>", c0376c42);
                            c0393p2.f1397s = c0376c42;
                            c0393p2.f1389k.m533c(new C0386i(c0393p2.f1382d + " onSettings", c0393p2, c1558t, i), 0L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        c0393p2.f1403y.m841a((C0376C) c1558t.f5536b);
                    } catch (IOException e3) {
                        c0393p2.m814a(2, 2, e3);
                    }
                }
                if (c0401xArr2 == null) {
                    return -1L;
                }
                int length = c0401xArr2.length;
                while (i < length) {
                    C0401x c0401x = c0401xArr2[i];
                    synchronized (c0401x) {
                        c0401x.f1439f += m799a;
                        if (m799a > 0) {
                            c0401x.notifyAll();
                        }
                    }
                    i++;
                }
                return -1L;
        }
    }
}
