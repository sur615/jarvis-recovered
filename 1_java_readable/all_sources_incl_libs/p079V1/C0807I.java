package p079V1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p040K2.AbstractC0407d;

/* renamed from: V1.I */
/* loaded from: classes.dex */
public final class C0807I extends AbstractC0407d {

    /* renamed from: f */
    public final String f2628f;

    /* renamed from: g */
    public final String f2629g;

    /* renamed from: h */
    public final String f2630h;

    public C0807I(String str, String str2, String str3) {
        AbstractC1547i.m3505e("contactName", str);
        AbstractC1547i.m3505e("phoneNumber", str2);
        AbstractC1547i.m3505e("message", str3);
        this.f2628f = str;
        this.f2629g = str2;
        this.f2630h = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0807I)) {
            return false;
        }
        C0807I c0807i = (C0807I) obj;
        return AbstractC1547i.m3501a(this.f2628f, c0807i.f2628f) && AbstractC1547i.m3501a(this.f2629g, c0807i.f2629g) && AbstractC1547i.m3501a(this.f2630h, c0807i.f2630h);
    }

    public final int hashCode() {
        return this.f2630h.hashCode() + AbstractC0087a.m234g(this.f2629g, this.f2628f.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RequiresConfirmation(contactName=");
        sb.append(this.f2628f);
        sb.append(", phoneNumber=");
        sb.append(this.f2629g);
        sb.append(", message=");
        return AbstractC0087a.m243p(sb, this.f2630h, ")");
    }

    /* renamed from: u0 */
    public final String m1711u0() {
        return this.f2628f;
    }
}
