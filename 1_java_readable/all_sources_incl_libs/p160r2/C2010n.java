package p160r2;

import java.util.Iterator;

/* renamed from: r2.n */
/* loaded from: classes.dex */
public final class C2010n implements InterfaceC2003g, InterfaceC2000d {

    /* renamed from: a */
    public final InterfaceC2003g f6724a;

    public C2010n(InterfaceC2003g interfaceC2003g) {
        this.f6724a = interfaceC2003g;
    }

    @Override // p160r2.InterfaceC2000d
    /* renamed from: a */
    public final InterfaceC2003g mo4227a(int i) {
        return i >= 12 ? C2001e.f6711a : new C2009m(this.f6724a, i, 12);
    }

    @Override // p160r2.InterfaceC2000d
    /* renamed from: b */
    public final InterfaceC2003g mo4228b() {
        return this;
    }

    @Override // p160r2.InterfaceC2003g
    public final Iterator iterator() {
        return new C1998b(this);
    }
}
