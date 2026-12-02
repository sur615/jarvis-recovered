package p007B2;

import java.util.concurrent.atomic.AtomicReferenceArray;
import p099b2.InterfaceC1175i;
import p186y2.AbstractC2371u;

/* renamed from: B2.k */
/* loaded from: classes.dex */
public final class C0077k extends AbstractC2371u {

    /* renamed from: e */
    public final /* synthetic */ AtomicReferenceArray f332e;

    public C0077k(long j, C0077k c0077k, int i) {
        super(j, c0077k, i);
        this.f332e = new AtomicReferenceArray(AbstractC0076j.f331f);
    }

    @Override // p186y2.AbstractC2371u
    /* renamed from: f */
    public final int mo213f() {
        return AbstractC0076j.f331f;
    }

    @Override // p186y2.AbstractC2371u
    /* renamed from: g */
    public final void mo214g(int i, InterfaceC1175i interfaceC1175i) {
        this.f332e.set(i, AbstractC0076j.f330e);
        m4931h();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f7821c + ", hashCode=" + hashCode() + ']';
    }
}
