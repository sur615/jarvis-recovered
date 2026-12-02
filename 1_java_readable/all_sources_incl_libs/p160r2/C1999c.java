package p160r2;

import java.util.Iterator;

/* renamed from: r2.c */
/* loaded from: classes.dex */
public final class C1999c implements InterfaceC2003g, InterfaceC2000d {

    /* renamed from: a */
    public final InterfaceC2003g f6709a;

    /* renamed from: b */
    public final int f6710b;

    public C1999c(InterfaceC2003g interfaceC2003g, int i) {
        this.f6709a = interfaceC2003g;
        this.f6710b = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
    }

    @Override // p160r2.InterfaceC2000d
    /* renamed from: a */
    public final InterfaceC2003g mo4227a(int i) {
        int i3 = this.f6710b + i;
        return i3 < 0 ? new C1999c(this, i) : new C1999c(this.f6709a, i3);
    }

    @Override // p160r2.InterfaceC2000d
    /* renamed from: b */
    public final InterfaceC2003g mo4228b() {
        int i = this.f6710b;
        int i3 = i + 12;
        return i3 < 0 ? new C2010n(this) : new C2009m(this.f6709a, i, i3);
    }

    @Override // p160r2.InterfaceC2003g
    public final Iterator iterator() {
        return new C1998b(this);
    }
}
