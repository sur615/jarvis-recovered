package p007B2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p085X1.C0914j;
import p089Z.C0958p;
import p099b2.InterfaceC1175i;
import p133k2.InterfaceC1528l;
import p167t2.C2138g;
import p167t2.InterfaceC2136f;
import p167t2.InterfaceC2169v0;
import p186y2.AbstractC2371u;

/* renamed from: B2.c */
/* loaded from: classes.dex */
public final class C0069c implements InterfaceC2136f, InterfaceC2169v0 {

    /* renamed from: b */
    public final C2138g f312b;

    /* renamed from: c */
    public final /* synthetic */ C0070d f313c;

    public C0069c(C0070d c0070d, C2138g c2138g) {
        this.f313c = c0070d;
        this.f312b = c2138g;
    }

    @Override // p167t2.InterfaceC2169v0
    /* renamed from: a */
    public final void mo202a(AbstractC2371u abstractC2371u, int i) {
        this.f312b.mo202a(abstractC2371u, i);
    }

    @Override // p099b2.InterfaceC1170d
    public final InterfaceC1175i getContext() {
        return this.f312b.f7052f;
    }

    @Override // p167t2.InterfaceC2136f
    /* renamed from: h */
    public final void mo203h(Object obj) {
        this.f312b.mo203h(obj);
    }

    @Override // p167t2.InterfaceC2136f
    /* renamed from: i */
    public final C0958p mo204i(Object obj, InterfaceC1528l interfaceC1528l) {
        C0070d c0070d = this.f313c;
        C0068b c0068b = new C0068b(c0070d, 1, this);
        C0958p mo204i = this.f312b.mo204i((C0914j) obj, c0068b);
        if (mo204i != null) {
            C0070d.f314g.set(c0070d, null);
        }
        return mo204i;
    }

    @Override // p167t2.InterfaceC2136f
    /* renamed from: j */
    public final void mo205j(Object obj, InterfaceC1528l interfaceC1528l) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0070d.f314g;
        C0070d c0070d = this.f313c;
        atomicReferenceFieldUpdater.set(c0070d, null);
        C0068b c0068b = new C0068b(c0070d, 0, this);
        this.f312b.mo205j((C0914j) obj, c0068b);
    }

    @Override // p167t2.InterfaceC2136f
    /* renamed from: k */
    public final boolean mo206k(Throwable th) {
        return this.f312b.mo206k(th);
    }

    @Override // p099b2.InterfaceC1170d
    public final void resumeWith(Object obj) {
        this.f312b.resumeWith(obj);
    }
}
