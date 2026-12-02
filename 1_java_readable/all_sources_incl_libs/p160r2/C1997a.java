package p160r2;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: r2.a */
/* loaded from: classes.dex */
public final class C1997a implements InterfaceC2003g {

    /* renamed from: a */
    public final AtomicReference f6705a;

    public C1997a(InterfaceC2003g interfaceC2003g) {
        this.f6705a = new AtomicReference(interfaceC2003g);
    }

    @Override // p160r2.InterfaceC2003g
    public final Iterator iterator() {
        InterfaceC2003g interfaceC2003g = (InterfaceC2003g) this.f6705a.getAndSet(null);
        if (interfaceC2003g != null) {
            return interfaceC2003g.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
