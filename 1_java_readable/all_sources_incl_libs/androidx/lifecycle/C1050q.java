package androidx.lifecycle;

import kotlin.jvm.internal.AbstractC1547i;
import p099b2.InterfaceC1175i;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;

/* renamed from: androidx.lifecycle.q */
/* loaded from: classes.dex */
public final class C1050q implements InterfaceC1053t, InterfaceC2164t {

    /* renamed from: b */
    public final C1057x f3666b;

    /* renamed from: c */
    public final InterfaceC1175i f3667c;

    public C1050q(C1057x c1057x, InterfaceC1175i interfaceC1175i) {
        AbstractC1547i.m3505e("coroutineContext", interfaceC1175i);
        this.f3666b = c1057x;
        this.f3667c = interfaceC1175i;
        if (c1057x.f3674d == EnumC1048o.f3658b) {
            AbstractC2168v.m4501d(interfaceC1175i, null);
        }
    }

    @Override // androidx.lifecycle.InterfaceC1053t
    /* renamed from: a */
    public final void mo2195a(InterfaceC1055v interfaceC1055v, EnumC1047n enumC1047n) {
        C1057x c1057x = this.f3666b;
        if (c1057x.f3674d.compareTo(EnumC1048o.f3658b) <= 0) {
            c1057x.m2246f(this);
            AbstractC2168v.m4501d(this.f3667c, null);
        }
    }

    @Override // p167t2.InterfaceC2164t
    /* renamed from: g */
    public final InterfaceC1175i mo2239g() {
        return this.f3667c;
    }
}
