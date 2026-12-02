package p079V1;

import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p092a.AbstractC0979a;

/* renamed from: V1.m */
/* loaded from: classes.dex */
public final class C0821m extends AbstractC0979a {

    /* renamed from: g */
    public final String f2650g;

    /* renamed from: h */
    public final Object f2651h;

    public C0821m(String str, List list) {
        AbstractC1547i.m3505e("query", str);
        this.f2650g = str;
        this.f2651h = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0821m)) {
            return false;
        }
        C0821m c0821m = (C0821m) obj;
        return AbstractC1547i.m3501a(this.f2650g, c0821m.f2650g) && this.f2651h.equals(c0821m.f2651h);
    }

    public final int hashCode() {
        return this.f2651h.hashCode() + (this.f2650g.hashCode() * 31);
    }

    public final String toString() {
        return "MultipleMatches(query=" + this.f2650g + ", matches=" + this.f2651h + ")";
    }
}
