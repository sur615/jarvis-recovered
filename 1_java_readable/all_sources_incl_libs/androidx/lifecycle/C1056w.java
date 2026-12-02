package androidx.lifecycle;

import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: androidx.lifecycle.w */
/* loaded from: classes.dex */
public final class C1056w {

    /* renamed from: a */
    public EnumC1048o f3669a;

    /* renamed from: b */
    public InterfaceC1053t f3670b;

    /* renamed from: a */
    public final void m2240a(InterfaceC1055v interfaceC1055v, EnumC1047n enumC1047n) {
        EnumC1048o m2238a = enumC1047n.m2238a();
        EnumC1048o enumC1048o = this.f3669a;
        AbstractC1547i.m3505e("state1", enumC1048o);
        if (m2238a.compareTo(enumC1048o) < 0) {
            enumC1048o = m2238a;
        }
        this.f3669a = enumC1048o;
        this.f3670b.mo2195a(interfaceC1055v, enumC1047n);
        this.f3669a = m2238a;
    }
}
