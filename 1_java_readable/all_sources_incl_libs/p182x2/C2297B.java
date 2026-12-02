package p182x2;

import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1175i;
import p108d2.InterfaceC1380d;

/* renamed from: x2.B */
/* loaded from: classes.dex */
public final class C2297B implements InterfaceC1170d, InterfaceC1380d {

    /* renamed from: b */
    public final InterfaceC1170d f7678b;

    /* renamed from: c */
    public final InterfaceC1175i f7679c;

    public C2297B(InterfaceC1170d interfaceC1170d, InterfaceC1175i interfaceC1175i) {
        this.f7678b = interfaceC1170d;
        this.f7679c = interfaceC1175i;
    }

    @Override // p108d2.InterfaceC1380d
    public final InterfaceC1380d getCallerFrame() {
        InterfaceC1170d interfaceC1170d = this.f7678b;
        if (interfaceC1170d instanceof InterfaceC1380d) {
            return (InterfaceC1380d) interfaceC1170d;
        }
        return null;
    }

    @Override // p099b2.InterfaceC1170d
    public final InterfaceC1175i getContext() {
        return this.f7679c;
    }

    @Override // p099b2.InterfaceC1170d
    public final void resumeWith(Object obj) {
        this.f7678b.resumeWith(obj);
    }
}
