package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.N */
/* loaded from: classes.dex */
public final class C1239N implements InterfaceC1244T {

    /* renamed from: a */
    public InterfaceC1244T[] f4462a;

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1244T
    /* renamed from: a */
    public final boolean mo2693a(Class cls) {
        for (InterfaceC1244T interfaceC1244T : this.f4462a) {
            if (interfaceC1244T.mo2693a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1244T
    /* renamed from: b */
    public final C1260e0 mo2694b(Class cls) {
        for (InterfaceC1244T interfaceC1244T : this.f4462a) {
            if (interfaceC1244T.mo2693a(cls)) {
                return interfaceC1244T.mo2694b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
