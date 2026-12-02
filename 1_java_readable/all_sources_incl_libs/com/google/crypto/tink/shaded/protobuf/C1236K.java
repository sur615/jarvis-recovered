package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* renamed from: com.google.crypto.tink.shaded.protobuf.K */
/* loaded from: classes.dex */
public final class C1236K extends AbstractC1237L {
    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1237L
    /* renamed from: a */
    public final void mo2688a(long j, Object obj) {
        ((AbstractC1253b) ((InterfaceC1228C) AbstractC1286r0.f4562c.m2948i(j, obj))).f4491b = false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1237L
    /* renamed from: b */
    public final void mo2689b(long j, Object obj, Object obj2) {
        AbstractC1284q0 abstractC1284q0 = AbstractC1286r0.f4562c;
        InterfaceC1228C interfaceC1228C = (InterfaceC1228C) abstractC1284q0.m2948i(j, obj);
        InterfaceC1228C interfaceC1228C2 = (InterfaceC1228C) abstractC1284q0.m2948i(j, obj2);
        int size = interfaceC1228C.size();
        int size2 = interfaceC1228C2.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC1253b) interfaceC1228C).f4491b) {
                interfaceC1228C = interfaceC1228C.mo2673c(size2 + size);
            }
            interfaceC1228C.addAll(interfaceC1228C2);
        }
        if (size > 0) {
            interfaceC1228C2 = interfaceC1228C;
        }
        AbstractC1286r0.m2975v(j, obj, interfaceC1228C2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1237L
    /* renamed from: c */
    public final List mo2690c(long j, Object obj) {
        InterfaceC1228C interfaceC1228C = (InterfaceC1228C) AbstractC1286r0.f4562c.m2948i(j, obj);
        if (((AbstractC1253b) interfaceC1228C).f4491b) {
            return interfaceC1228C;
        }
        int size = interfaceC1228C.size();
        InterfaceC1228C mo2673c = interfaceC1228C.mo2673c(size == 0 ? 10 : size * 2);
        AbstractC1286r0.m2975v(j, obj, mo2673c);
        return mo2673c;
    }
}
