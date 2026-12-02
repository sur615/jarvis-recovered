package p079V1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p092a.AbstractC0979a;

/* renamed from: V1.x */
/* loaded from: classes.dex */
public final class C0832x extends AbstractC0979a {

    /* renamed from: g */
    public final String f2672g;

    public C0832x(String str) {
        AbstractC1547i.m3505e("reason", str);
        this.f2672g = str;
    }

    /* renamed from: e0 */
    public final String m1726e0() {
        return this.f2672g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0832x) && AbstractC1547i.m3501a(this.f2672g, ((C0832x) obj).f2672g);
    }

    public final int hashCode() {
        return this.f2672g.hashCode();
    }

    public final String toString() {
        return AbstractC0087a.m243p(new StringBuilder("Error(reason="), this.f2672g, ")");
    }
}
