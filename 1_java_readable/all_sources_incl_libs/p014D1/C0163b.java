package p014D1;

import java.util.ArrayList;
import p092a.AbstractC0979a;

/* renamed from: D1.b */
/* loaded from: classes.dex */
public final class C0163b extends AbstractC0979a {

    /* renamed from: g */
    public final ArrayList f631g;

    public C0163b(ArrayList arrayList) {
        this.f631g = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0163b) && this.f631g.equals(((C0163b) obj).f631g);
    }

    public final int hashCode() {
        return this.f631g.hashCode();
    }

    public final String toString() {
        return "MultipleMatches(candidates=" + this.f631g + ")";
    }
}
