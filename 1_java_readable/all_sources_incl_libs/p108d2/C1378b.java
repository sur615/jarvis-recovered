package p108d2;

import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;

/* renamed from: d2.b */
/* loaded from: classes.dex */
public final class C1378b implements InterfaceC1170d {

    /* renamed from: b */
    public static final C1378b f5077b = new C1378b();

    @Override // p099b2.InterfaceC1170d
    public final InterfaceC1175i getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // p099b2.InterfaceC1170d
    public final void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
