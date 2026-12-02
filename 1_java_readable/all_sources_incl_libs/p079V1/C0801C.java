package p079V1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p092a.AbstractC0979a;

/* renamed from: V1.C */
/* loaded from: classes.dex */
public final class C0801C extends AbstractC0979a {

    /* renamed from: g */
    public final String f2618g;

    /* renamed from: h */
    public final String f2619h;

    /* renamed from: i */
    public final String f2620i;

    public C0801C(String str, String str2, String str3) {
        AbstractC1547i.m3505e("contactName", str);
        this.f2618g = str;
        this.f2619h = str2;
        this.f2620i = str3;
    }

    /* renamed from: e0 */
    public final String m1707e0() {
        return this.f2618g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0801C)) {
            return false;
        }
        C0801C c0801c = (C0801C) obj;
        return AbstractC1547i.m3501a(this.f2618g, c0801c.f2618g) && AbstractC1547i.m3501a(this.f2619h, c0801c.f2619h) && AbstractC1547i.m3501a(this.f2620i, c0801c.f2620i);
    }

    public final int hashCode() {
        return this.f2620i.hashCode() + AbstractC0087a.m234g(this.f2619h, this.f2618g.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Success(contactName=");
        sb.append(this.f2618g);
        sb.append(", callType=");
        sb.append(this.f2619h);
        sb.append(", appName=");
        return AbstractC0087a.m243p(sb, this.f2620i, ")");
    }
}
