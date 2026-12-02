package p079V1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p070S2.AbstractC0730a;

/* renamed from: V1.e */
/* loaded from: classes.dex */
public final class C0813e extends AbstractC0730a {

    /* renamed from: a */
    public final String f2642a;

    public C0813e(String str) {
        this.f2642a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0813e) && AbstractC1547i.m3501a(this.f2642a, ((C0813e) obj).f2642a);
    }

    public final int hashCode() {
        return this.f2642a.hashCode();
    }

    public final String toString() {
        return AbstractC0087a.m243p(new StringBuilder("NotFound(appName="), this.f2642a, ")");
    }
}
