package p178w2;

import p099b2.InterfaceC1170d;
import p167t2.C2138g;
import p182x2.AbstractC2301b;
import p182x2.AbstractC2303d;

/* renamed from: w2.s */
/* loaded from: classes.dex */
public final class C2266s extends AbstractC2303d {

    /* renamed from: a */
    public long f7576a;

    /* renamed from: b */
    public C2138g f7577b;

    @Override // p182x2.AbstractC2303d
    /* renamed from: a */
    public final boolean mo4748a(AbstractC2301b abstractC2301b) {
        C2264q c2264q = (C2264q) abstractC2301b;
        if (this.f7576a >= 0) {
            return false;
        }
        long j = c2264q.f7569i;
        if (j < c2264q.f7570j) {
            c2264q.f7570j = j;
        }
        this.f7576a = j;
        return true;
    }

    @Override // p182x2.AbstractC2303d
    /* renamed from: b */
    public final InterfaceC1170d[] mo4749b(AbstractC2301b abstractC2301b) {
        long j = this.f7576a;
        this.f7576a = -1L;
        this.f7577b = null;
        return ((C2264q) abstractC2301b).m4742s(j);
    }
}
