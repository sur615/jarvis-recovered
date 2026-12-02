package p010C1;

import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;

/* renamed from: C1.v */
/* loaded from: classes.dex */
public final class C0108v extends AbstractC0730a {

    /* renamed from: a */
    public final String f380a;

    public C0108v(String str) {
        this.f380a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0108v) && AbstractC1547i.m3501a(this.f380a, ((C0108v) obj).f380a);
    }

    public final int hashCode() {
        return this.f380a.hashCode();
    }

    public final String toString() {
        return AbstractC0087a.m243p(new StringBuilder("SearchWeb(query="), this.f380a, ")");
    }
}
