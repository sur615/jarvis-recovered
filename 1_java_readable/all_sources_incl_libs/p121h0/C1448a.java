package p121h0;

import kotlin.jvm.internal.AbstractC1547i;
import p099b2.InterfaceC1175i;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: h0.a */
/* loaded from: classes.dex */
public final class C1448a implements AutoCloseable, InterfaceC2164t {

    /* renamed from: b */
    public final InterfaceC1175i f5364b;

    public C1448a(InterfaceC1175i interfaceC1175i) {
        AbstractC1547i.m3505e("coroutineContext", interfaceC1175i);
        this.f5364b = interfaceC1175i;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        AbstractC2168v.m4501d(this.f5364b, null);
    }

    @Override // p167t2.InterfaceC2164t
    /* renamed from: g */
    public final InterfaceC1175i mo2239g() {
        return this.f5364b;
    }
}
