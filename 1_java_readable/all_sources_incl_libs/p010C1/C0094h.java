package p010C1;

import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;

/* renamed from: C1.h */
/* loaded from: classes.dex */
public final class C0094h extends AbstractC0730a {

    /* renamed from: a */
    public final String f366a;

    public C0094h(String str) {
        AbstractC1547i.m3505e("query", str);
        this.f366a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0094h) && AbstractC1547i.m3501a(this.f366a, ((C0094h) obj).f366a);
    }

    public final int hashCode() {
        return this.f366a.hashCode();
    }

    public final String toString() {
        return AbstractC0087a.m243p(new StringBuilder("Forget(query="), this.f366a, ")");
    }
}
