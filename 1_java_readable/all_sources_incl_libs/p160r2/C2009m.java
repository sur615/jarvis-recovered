package p160r2;

import java.util.Iterator;
import p010C1.AbstractC0087a;

/* renamed from: r2.m */
/* loaded from: classes.dex */
public final class C2009m implements InterfaceC2003g, InterfaceC2000d {

    /* renamed from: a */
    public final InterfaceC2003g f6721a;

    /* renamed from: b */
    public final int f6722b;

    /* renamed from: c */
    public final int f6723c;

    public C2009m(InterfaceC2003g interfaceC2003g, int i, int i3) {
        this.f6721a = interfaceC2003g;
        this.f6722b = i;
        this.f6723c = i3;
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC0087a.m237j(i, "startIndex should be non-negative, but is ").toString());
        }
        if (i3 < 0) {
            throw new IllegalArgumentException(AbstractC0087a.m237j(i3, "endIndex should be non-negative, but is ").toString());
        }
        if (i3 < i) {
            throw new IllegalArgumentException(AbstractC0087a.m236i(i3, i, "endIndex should be not less than startIndex, but was ", " < ").toString());
        }
    }

    @Override // p160r2.InterfaceC2000d
    /* renamed from: a */
    public final InterfaceC2003g mo4227a(int i) {
        int i3 = this.f6723c;
        int i4 = this.f6722b;
        if (i >= i3 - i4) {
            return C2001e.f6711a;
        }
        return new C2009m(this.f6721a, i4 + i, i3);
    }

    @Override // p160r2.InterfaceC2000d
    /* renamed from: b */
    public final InterfaceC2003g mo4228b() {
        int i = this.f6723c;
        int i3 = this.f6722b;
        if (12 >= i - i3) {
            return this;
        }
        return new C2009m(this.f6721a, i3, i3 + 12);
    }

    @Override // p160r2.InterfaceC2003g
    public final Iterator iterator() {
        return new C2002f(this);
    }
}
