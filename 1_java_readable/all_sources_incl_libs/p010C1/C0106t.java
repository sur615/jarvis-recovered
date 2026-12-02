package p010C1;

import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;

/* renamed from: C1.t */
/* loaded from: classes.dex */
public final class C0106t extends AbstractC0730a {

    /* renamed from: a */
    public final String f378a;

    public C0106t(String str) {
        AbstractC1547i.m3505e("text", str);
        this.f378a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0106t) && AbstractC1547i.m3501a(this.f378a, ((C0106t) obj).f378a);
    }

    public final int hashCode() {
        return this.f378a.hashCode();
    }

    public final String toString() {
        return AbstractC0087a.m243p(new StringBuilder("Remember(text="), this.f378a, ")");
    }
}
