package p079V1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p040K2.AbstractC0407d;

/* renamed from: V1.D */
/* loaded from: classes.dex */
public final class C0802D extends AbstractC0407d {

    /* renamed from: f */
    public final String f2621f;

    public C0802D(String str) {
        AbstractC1547i.m3505e("name", str);
        this.f2621f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0802D) && AbstractC1547i.m3501a(this.f2621f, ((C0802D) obj).f2621f);
    }

    public final int hashCode() {
        return this.f2621f.hashCode();
    }

    public final String toString() {
        return AbstractC0087a.m243p(new StringBuilder("ContactNotFound(name="), this.f2621f, ")");
    }

    /* renamed from: u0 */
    public final String m1708u0() {
        return this.f2621f;
    }
}
