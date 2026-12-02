package p010C1;

import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;

/* renamed from: C1.k */
/* loaded from: classes.dex */
public final class C0097k extends AbstractC0730a {

    /* renamed from: a */
    public final String f369a;

    public C0097k(String str) {
        AbstractC1547i.m3505e("packageName", str);
        this.f369a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0097k) && AbstractC1547i.m3501a(this.f369a, ((C0097k) obj).f369a);
    }

    public final int hashCode() {
        return this.f369a.hashCode();
    }

    public final String toString() {
        return AbstractC0087a.m243p(new StringBuilder("OpenApp(packageName="), this.f369a, ")");
    }
}
