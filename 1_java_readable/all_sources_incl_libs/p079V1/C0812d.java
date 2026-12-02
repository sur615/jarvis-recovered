package p079V1;

import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;

/* renamed from: V1.d */
/* loaded from: classes.dex */
public final class C0812d extends AbstractC0730a {

    /* renamed from: a */
    public final String f2640a;

    /* renamed from: b */
    public final List f2641b;

    public C0812d(String str, List list) {
        this.f2640a = str;
        this.f2641b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0812d)) {
            return false;
        }
        C0812d c0812d = (C0812d) obj;
        return AbstractC1547i.m3501a(this.f2640a, c0812d.f2640a) && AbstractC1547i.m3501a(this.f2641b, c0812d.f2641b);
    }

    public final int hashCode() {
        return this.f2641b.hashCode() + (this.f2640a.hashCode() * 31);
    }

    public final String toString() {
        return "MultipleFound(appName=" + this.f2640a + ", matches=" + this.f2641b + ")";
    }
}
