package p010C1;

import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;

/* renamed from: C1.n */
/* loaded from: classes.dex */
public final class C0100n extends AbstractC0730a {

    /* renamed from: a */
    public final String f372a;

    public C0100n(String str) {
        this.f372a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0100n) && AbstractC1547i.m3501a(this.f372a, ((C0100n) obj).f372a);
    }

    public final int hashCode() {
        return this.f372a.hashCode();
    }

    public final String toString() {
        return AbstractC0087a.m243p(new StringBuilder("PhoneCall(contactOrNumber="), this.f372a, ")");
    }
}
