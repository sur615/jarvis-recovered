package p079V1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p092a.AbstractC0979a;

/* renamed from: V1.n */
/* loaded from: classes.dex */
public final class C0822n extends AbstractC0979a {

    /* renamed from: g */
    public final String f2652g;

    public C0822n(String str) {
        AbstractC1547i.m3505e("query", str);
        this.f2652g = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0822n) && AbstractC1547i.m3501a(this.f2652g, ((C0822n) obj).f2652g);
    }

    public final int hashCode() {
        return this.f2652g.hashCode();
    }

    public final String toString() {
        return AbstractC0087a.m243p(new StringBuilder("NoMatch(query="), this.f2652g, ")");
    }
}
