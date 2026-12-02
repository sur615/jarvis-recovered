package p178w2;

import java.util.concurrent.atomic.AtomicReference;
import p099b2.InterfaceC1170d;
import p182x2.AbstractC2301b;
import p182x2.AbstractC2302c;
import p182x2.AbstractC2303d;

/* renamed from: w2.w */
/* loaded from: classes.dex */
public final class C2270w extends AbstractC2303d {

    /* renamed from: a */
    public final AtomicReference f7588a = new AtomicReference(null);

    @Override // p182x2.AbstractC2303d
    /* renamed from: a */
    public final boolean mo4748a(AbstractC2301b abstractC2301b) {
        AtomicReference atomicReference = this.f7588a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(AbstractC2265r.f7574b);
        return true;
    }

    @Override // p182x2.AbstractC2303d
    /* renamed from: b */
    public final InterfaceC1170d[] mo4749b(AbstractC2301b abstractC2301b) {
        this.f7588a.set(null);
        return AbstractC2302c.f7690a;
    }
}
