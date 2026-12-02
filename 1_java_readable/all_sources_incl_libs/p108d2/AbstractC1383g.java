package p108d2;

import p099b2.C1176j;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;

/* renamed from: d2.g */
/* loaded from: classes.dex */
public abstract class AbstractC1383g extends AbstractC1377a {
    public AbstractC1383g(InterfaceC1170d interfaceC1170d) {
        super(interfaceC1170d);
        if (interfaceC1170d != null && interfaceC1170d.getContext() != C1176j.f4007b) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // p099b2.InterfaceC1170d
    public final InterfaceC1175i getContext() {
        return C1176j.f4007b;
    }
}
