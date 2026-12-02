package p088Y1;

import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: Y1.u */
/* loaded from: classes.dex */
public final class C0941u {

    /* renamed from: a */
    public final int f3127a;

    /* renamed from: b */
    public final Object f3128b;

    public C0941u(int i, Object obj) {
        this.f3127a = i;
        this.f3128b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0941u)) {
            return false;
        }
        C0941u c0941u = (C0941u) obj;
        return this.f3127a == c0941u.f3127a && AbstractC1547i.m3501a(this.f3128b, c0941u.f3128b);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.f3127a) * 31;
        Object obj = this.f3128b;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f3127a + ", value=" + this.f3128b + ')';
    }
}
