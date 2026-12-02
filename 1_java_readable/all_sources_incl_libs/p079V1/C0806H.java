package p079V1;

import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC1547i;
import p040K2.AbstractC0407d;

/* renamed from: V1.H */
/* loaded from: classes.dex */
public final class C0806H extends AbstractC0407d {

    /* renamed from: f */
    public final String f2626f;

    /* renamed from: g */
    public final ArrayList f2627g;

    public C0806H(String str, ArrayList arrayList) {
        AbstractC1547i.m3505e("name", str);
        this.f2626f = str;
        this.f2627g = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0806H)) {
            return false;
        }
        C0806H c0806h = (C0806H) obj;
        return AbstractC1547i.m3501a(this.f2626f, c0806h.f2626f) && this.f2627g.equals(c0806h.f2627g);
    }

    public final int hashCode() {
        return this.f2627g.hashCode() + (this.f2626f.hashCode() * 31);
    }

    public final String toString() {
        return "MultipleContactsFound(name=" + this.f2626f + ", matches=" + this.f2627g + ")";
    }

    /* renamed from: u0 */
    public final String m1710u0() {
        return this.f2626f;
    }
}
