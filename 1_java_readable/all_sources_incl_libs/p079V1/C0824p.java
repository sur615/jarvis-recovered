package p079V1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* renamed from: V1.p */
/* loaded from: classes.dex */
public final class C0824p {

    /* renamed from: a */
    public final String f2654a;

    /* renamed from: b */
    public final String f2655b;

    public C0824p(String str, String str2) {
        AbstractC1547i.m3505e("name", str);
        AbstractC1547i.m3505e("number", str2);
        this.f2654a = str;
        this.f2655b = str2;
    }

    /* renamed from: a */
    public final String m1722a() {
        return this.f2654a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0824p)) {
            return false;
        }
        C0824p c0824p = (C0824p) obj;
        return AbstractC1547i.m3501a(this.f2654a, c0824p.f2654a) && AbstractC1547i.m3501a(this.f2655b, c0824p.f2655b);
    }

    public final int hashCode() {
        return this.f2655b.hashCode() + (this.f2654a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Contact(name=");
        sb.append(this.f2654a);
        sb.append(", number=");
        return AbstractC0087a.m243p(sb, this.f2655b, ")");
    }
}
