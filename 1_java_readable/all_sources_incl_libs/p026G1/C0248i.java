package p026G1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* renamed from: G1.i */
/* loaded from: classes.dex */
public final class C0248i {

    /* renamed from: a */
    public final boolean f888a;

    /* renamed from: b */
    public final String f889b;

    /* renamed from: c */
    public final String f890c;

    public C0248i(String str, String str2, boolean z2) {
        this.f888a = z2;
        this.f889b = str;
        this.f890c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0248i)) {
            return false;
        }
        C0248i c0248i = (C0248i) obj;
        return this.f888a == c0248i.f888a && AbstractC1547i.m3501a(this.f889b, c0248i.f889b) && AbstractC1547i.m3501a(this.f890c, c0248i.f890c);
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.f888a) * 31;
        String str = this.f889b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f890c;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayResult(success=");
        sb.append(this.f888a);
        sb.append(", title=");
        sb.append(this.f889b);
        sb.append(", message=");
        return AbstractC0087a.m243p(sb, this.f890c, ")");
    }
}
