package p079V1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p092a.AbstractC0979a;

/* renamed from: V1.w */
/* loaded from: classes.dex */
public final class C0831w extends AbstractC0979a {

    /* renamed from: g */
    public final String f2671g;

    public C0831w(String str) {
        AbstractC1547i.m3505e("name", str);
        this.f2671g = str;
    }

    /* renamed from: e0 */
    public final String m1725e0() {
        return this.f2671g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0831w) && AbstractC1547i.m3501a(this.f2671g, ((C0831w) obj).f2671g);
    }

    public final int hashCode() {
        return this.f2671g.hashCode();
    }

    public final String toString() {
        return AbstractC0087a.m243p(new StringBuilder("ContactNotFound(name="), this.f2671g, ")");
    }
}
