package p167t2;

/* renamed from: t2.G */
/* loaded from: classes.dex */
public final class C2107G implements InterfaceC2118S {

    /* renamed from: b */
    public final boolean f7005b;

    public C2107G(boolean z2) {
        this.f7005b = z2;
    }

    @Override // p167t2.InterfaceC2118S
    /* renamed from: b */
    public final boolean mo4412b() {
        return this.f7005b;
    }

    @Override // p167t2.InterfaceC2118S
    /* renamed from: e */
    public final C2143i0 mo4413e() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f7005b ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
