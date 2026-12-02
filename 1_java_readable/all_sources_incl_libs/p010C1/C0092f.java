package p010C1;

import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;

/* renamed from: C1.f */
/* loaded from: classes.dex */
public final class C0092f extends AbstractC0730a {

    /* renamed from: a */
    public final String f364a;

    public C0092f(String str) {
        this.f364a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0092f) && AbstractC1547i.m3501a(this.f364a, ((C0092f) obj).f364a);
    }

    public final int hashCode() {
        return this.f364a.hashCode();
    }

    public final String toString() {
        return AbstractC0087a.m243p(new StringBuilder("DisambiguationChoice(choice="), this.f364a, ")");
    }
}
