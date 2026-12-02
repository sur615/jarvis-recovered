package p167t2;

import p133k2.InterfaceC1528l;

/* renamed from: t2.U */
/* loaded from: classes.dex */
public final class C2120U implements InterfaceC2121V {

    /* renamed from: b */
    public final InterfaceC1528l f7023b;

    public C2120U(InterfaceC1528l interfaceC1528l) {
        this.f7023b = interfaceC1528l;
    }

    @Override // p167t2.InterfaceC2121V
    /* renamed from: d */
    public final void mo4411d(Throwable th) {
        this.f7023b.invoke(th);
    }

    public final String toString() {
        return "InternalCompletionHandler.UserSupplied[" + this.f7023b.getClass().getSimpleName() + '@' + AbstractC2168v.m4508k(this) + ']';
    }
}
