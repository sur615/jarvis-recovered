package p079V1;

import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC1547i;
import p092a.AbstractC0979a;

/* renamed from: V1.A */
/* loaded from: classes.dex */
public final class C0799A extends AbstractC0979a {

    /* renamed from: g */
    public final String f2614g;

    /* renamed from: h */
    public final ArrayList f2615h;

    public C0799A(String str, ArrayList arrayList) {
        AbstractC1547i.m3505e("name", str);
        this.f2614g = str;
        this.f2615h = arrayList;
    }

    /* renamed from: e0 */
    public final String m1705e0() {
        return this.f2614g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0799A)) {
            return false;
        }
        C0799A c0799a = (C0799A) obj;
        return AbstractC1547i.m3501a(this.f2614g, c0799a.f2614g) && this.f2615h.equals(c0799a.f2615h);
    }

    public final int hashCode() {
        return this.f2615h.hashCode() + (this.f2614g.hashCode() * 31);
    }

    public final String toString() {
        return "MultipleContactsFound(name=" + this.f2614g + ", matches=" + this.f2615h + ")";
    }
}
