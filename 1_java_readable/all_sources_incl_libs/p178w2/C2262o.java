package p178w2;

import kotlin.jvm.internal.AbstractC1547i;
import p167t2.C2138g;
import p167t2.InterfaceC2105E;

/* renamed from: w2.o */
/* loaded from: classes.dex */
public final class C2262o implements InterfaceC2105E {

    /* renamed from: b */
    public final C2264q f7554b;

    /* renamed from: c */
    public final long f7555c;

    /* renamed from: d */
    public final Object f7556d;

    /* renamed from: e */
    public final C2138g f7557e;

    public C2262o(C2264q c2264q, long j, Object obj, C2138g c2138g) {
        this.f7554b = c2264q;
        this.f7555c = j;
        this.f7556d = obj;
        this.f7557e = c2138g;
    }

    @Override // p167t2.InterfaceC2105E
    /* renamed from: a */
    public final void mo4410a() {
        C2264q c2264q = this.f7554b;
        synchronized (c2264q) {
            if (this.f7555c < c2264q.m4736m()) {
                return;
            }
            Object[] objArr = c2264q.f7568h;
            AbstractC1547i.m3502b(objArr);
            long j = this.f7555c;
            if (objArr[((int) j) & (objArr.length - 1)] != this) {
                return;
            }
            AbstractC2265r.m4745c(objArr, j, AbstractC2265r.f7573a);
            c2264q.m4732g();
        }
    }
}
