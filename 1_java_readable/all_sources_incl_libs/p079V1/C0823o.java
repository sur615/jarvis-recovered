package p079V1;

import kotlin.jvm.internal.AbstractC1547i;
import p092a.AbstractC0979a;

/* renamed from: V1.o */
/* loaded from: classes.dex */
public final class C0823o extends AbstractC0979a {

    /* renamed from: g */
    public final C0824p f2653g;

    public C0823o(C0824p c0824p) {
        AbstractC1547i.m3505e("contact", c0824p);
        this.f2653g = c0824p;
    }

    /* renamed from: e0 */
    public final C0824p m1721e0() {
        return this.f2653g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0823o) && AbstractC1547i.m3501a(this.f2653g, ((C0823o) obj).f2653g);
    }

    public final int hashCode() {
        return this.f2653g.hashCode();
    }

    public final String toString() {
        return "Success(contact=" + this.f2653g + ")";
    }
}
