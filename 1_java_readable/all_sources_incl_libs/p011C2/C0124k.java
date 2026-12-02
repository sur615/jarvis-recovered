package p011C2;

import androidx.lifecycle.AbstractC1023Y;
import androidx.lifecycle.InterfaceC1042i0;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p027G2.C0261m;
import p088Y1.AbstractC0931k;
import p088Y1.C0938r;
import p133k2.InterfaceC1517a;
import p150p0.C1925e;
import p150p0.C1928h;
import p150p0.C1929i;

/* renamed from: C2.k */
/* loaded from: classes.dex */
public final class C0124k extends AbstractC1548j implements InterfaceC1517a {

    /* renamed from: b */
    public final /* synthetic */ int f464b;

    /* renamed from: c */
    public final /* synthetic */ Object f465c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0124k(int i, Object obj) {
        super(0);
        this.f464b = i;
        this.f465c = obj;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [k2.a, kotlin.jvm.internal.j] */
    @Override // p133k2.InterfaceC1517a
    public final Object invoke() {
        switch (this.f464b) {
            case 0:
                return (List) this.f465c;
            case 1:
                try {
                    return (List) ((AbstractC1548j) this.f465c).invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return C0938r.f3124b;
                }
            case 2:
                C0125l c0125l = ((C0261m) this.f465c).f952e;
                AbstractC1547i.m3502b(c0125l);
                List<Certificate> m272a = c0125l.m272a();
                ArrayList arrayList = new ArrayList(AbstractC0931k.m1935k0(m272a));
                for (Certificate certificate : m272a) {
                    AbstractC1547i.m3503c("null cannot be cast to non-null type java.security.cert.X509Certificate", certificate);
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
            case 3:
                return AbstractC1023Y.m2216f((InterfaceC1042i0) this.f465c);
            default:
                C1929i c1929i = (C1929i) this.f465c;
                String str = c1929i.f6591c;
                C1925e c1925e = new C1925e();
                c1925e.f6578a = null;
                C1928h c1928h = new C1928h(c1929i.f6590b, c1929i.f6591c, c1925e, c1929i.f6592d);
                c1928h.setWriteAheadLoggingEnabled(c1929i.f6594f);
                return c1928h;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0124k(InterfaceC1517a interfaceC1517a) {
        super(0);
        this.f464b = 1;
        this.f465c = (AbstractC1548j) interfaceC1517a;
    }
}
