package androidx.lifecycle;

import java.util.HashMap;

/* renamed from: androidx.lifecycle.e */
/* loaded from: classes.dex */
public final class C1033e implements InterfaceC1053t {

    /* renamed from: b */
    public final /* synthetic */ int f3646b;

    /* renamed from: c */
    public final Object f3647c;

    public /* synthetic */ C1033e(int i, Object obj) {
        this.f3646b = i;
        this.f3647c = obj;
    }

    @Override // androidx.lifecycle.InterfaceC1053t
    /* renamed from: a */
    public final void mo2195a(InterfaceC1055v interfaceC1055v, EnumC1047n enumC1047n) {
        switch (this.f3646b) {
            case 0:
                new HashMap();
                InterfaceC1041i[] interfaceC1041iArr = (InterfaceC1041i[]) this.f3647c;
                if (interfaceC1041iArr.length > 0) {
                    InterfaceC1041i interfaceC1041i = interfaceC1041iArr[0];
                    throw null;
                }
                if (interfaceC1041iArr.length <= 0) {
                    return;
                }
                InterfaceC1041i interfaceC1041i2 = interfaceC1041iArr[0];
                throw null;
            default:
                if (enumC1047n == EnumC1047n.ON_CREATE) {
                    interfaceC1055v.mo2203e().m2246f(this);
                    ((C1024Z) this.f3647c).m2220b();
                    return;
                } else {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC1047n).toString());
                }
        }
    }
}
