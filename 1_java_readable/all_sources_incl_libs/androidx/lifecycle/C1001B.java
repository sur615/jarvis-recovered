package androidx.lifecycle;

/* renamed from: androidx.lifecycle.B */
/* loaded from: classes.dex */
public final class C1001B extends AbstractC1002C implements InterfaceC1053t {

    /* renamed from: f */
    public final InterfaceC1055v f3567f;

    /* renamed from: g */
    public final /* synthetic */ AbstractC1003D f3568g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1001B(AbstractC1003D abstractC1003D, InterfaceC1055v interfaceC1055v, InterfaceC1005F interfaceC1005F) {
        super(abstractC1003D, interfaceC1005F);
        this.f3568g = abstractC1003D;
        this.f3567f = interfaceC1055v;
    }

    @Override // androidx.lifecycle.InterfaceC1053t
    /* renamed from: a */
    public final void mo2195a(InterfaceC1055v interfaceC1055v, EnumC1047n enumC1047n) {
        InterfaceC1055v interfaceC1055v2 = this.f3567f;
        EnumC1048o enumC1048o = interfaceC1055v2.mo2203e().f3674d;
        if (enumC1048o == EnumC1048o.f3658b) {
            this.f3568g.removeObserver(this.f3569b);
            return;
        }
        EnumC1048o enumC1048o2 = null;
        while (enumC1048o2 != enumC1048o) {
            m2198b(mo2194e());
            enumC1048o2 = enumC1048o;
            enumC1048o = interfaceC1055v2.mo2203e().f3674d;
        }
    }

    @Override // androidx.lifecycle.AbstractC1002C
    /* renamed from: c */
    public final void mo2196c() {
        this.f3567f.mo2203e().m2246f(this);
    }

    @Override // androidx.lifecycle.AbstractC1002C
    /* renamed from: d */
    public final boolean mo2197d(InterfaceC1055v interfaceC1055v) {
        return this.f3567f == interfaceC1055v;
    }

    @Override // androidx.lifecycle.AbstractC1002C
    /* renamed from: e */
    public final boolean mo2194e() {
        return this.f3567f.mo2203e().f3674d.compareTo(EnumC1048o.f3661e) >= 0;
    }
}
