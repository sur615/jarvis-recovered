package p099b2;

import java.io.Serializable;
import kotlin.jvm.internal.AbstractC1547i;
import p133k2.InterfaceC1532p;

/* renamed from: b2.j */
/* loaded from: classes.dex */
public final class C1176j implements InterfaceC1175i, Serializable {

    /* renamed from: b */
    public static final C1176j f4007b = new C1176j();

    @Override // p099b2.InterfaceC1175i
    public final Object fold(Object obj, InterfaceC1532p interfaceC1532p) {
        return obj;
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1173g get(InterfaceC1174h interfaceC1174h) {
        AbstractC1547i.m3505e("key", interfaceC1174h);
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1175i minusKey(InterfaceC1174h interfaceC1174h) {
        AbstractC1547i.m3505e("key", interfaceC1174h);
        return this;
    }

    @Override // p099b2.InterfaceC1175i
    public final InterfaceC1175i plus(InterfaceC1175i interfaceC1175i) {
        AbstractC1547i.m3505e("context", interfaceC1175i);
        return interfaceC1175i;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }
}
