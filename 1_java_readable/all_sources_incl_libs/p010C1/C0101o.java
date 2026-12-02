package p010C1;

import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;

/* renamed from: C1.o */
/* loaded from: classes.dex */
public final class C0101o extends AbstractC0730a {

    /* renamed from: a */
    public final String f373a;

    public C0101o(String str) {
        AbstractC1547i.m3505e("query", str);
        this.f373a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0101o) && AbstractC1547i.m3501a(this.f373a, ((C0101o) obj).f373a);
    }

    public final int hashCode() {
        return this.f373a.hashCode();
    }

    public final String toString() {
        return AbstractC0087a.m243p(new StringBuilder("PlayYouTube(query="), this.f373a, ")");
    }
}
