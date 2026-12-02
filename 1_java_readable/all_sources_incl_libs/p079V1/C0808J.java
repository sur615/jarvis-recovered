package p079V1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p040K2.AbstractC0407d;

/* renamed from: V1.J */
/* loaded from: classes.dex */
public final class C0808J extends AbstractC0407d {

    /* renamed from: f */
    public final String f2631f;

    /* renamed from: g */
    public final String f2632g;

    /* renamed from: h */
    public final String f2633h;

    public C0808J(String str, String str2, String str3) {
        AbstractC1547i.m3505e("contactName", str);
        AbstractC1547i.m3505e("phoneNumber", str2);
        this.f2631f = str;
        this.f2632g = str2;
        this.f2633h = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0808J)) {
            return false;
        }
        C0808J c0808j = (C0808J) obj;
        return AbstractC1547i.m3501a(this.f2631f, c0808j.f2631f) && AbstractC1547i.m3501a(this.f2632g, c0808j.f2632g) && AbstractC1547i.m3501a(this.f2633h, c0808j.f2633h);
    }

    public final int hashCode() {
        return this.f2633h.hashCode() + AbstractC0087a.m234g(this.f2632g, this.f2631f.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Success(contactName=");
        sb.append(this.f2631f);
        sb.append(", phoneNumber=");
        sb.append(this.f2632g);
        sb.append(", appName=");
        return AbstractC0087a.m243p(sb, this.f2633h, ")");
    }

    /* renamed from: u0 */
    public final String m1712u0() {
        return this.f2631f;
    }
}
