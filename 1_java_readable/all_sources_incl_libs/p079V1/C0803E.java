package p079V1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p040K2.AbstractC0407d;

/* renamed from: V1.E */
/* loaded from: classes.dex */
public final class C0803E extends AbstractC0407d {

    /* renamed from: f */
    public final String f2622f;

    public C0803E(String str) {
        AbstractC1547i.m3505e("reason", str);
        this.f2622f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0803E) && AbstractC1547i.m3501a(this.f2622f, ((C0803E) obj).f2622f);
    }

    public final int hashCode() {
        return this.f2622f.hashCode();
    }

    public final String toString() {
        return AbstractC0087a.m243p(new StringBuilder("Error(reason="), this.f2622f, ")");
    }

    /* renamed from: u0 */
    public final String m1709u0() {
        return this.f2622f;
    }
}
