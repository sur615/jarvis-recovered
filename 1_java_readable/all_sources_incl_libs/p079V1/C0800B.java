package p079V1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p092a.AbstractC0979a;

/* renamed from: V1.B */
/* loaded from: classes.dex */
public final class C0800B extends AbstractC0979a {

    /* renamed from: g */
    public final String f2616g;

    /* renamed from: h */
    public final String f2617h;

    public C0800B(String str, String str2) {
        AbstractC1547i.m3505e("contactName", str);
        this.f2616g = str;
        this.f2617h = str2;
    }

    /* renamed from: e0 */
    public final String m1706e0() {
        return this.f2616g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0800B)) {
            return false;
        }
        C0800B c0800b = (C0800B) obj;
        return AbstractC1547i.m3501a(this.f2616g, c0800b.f2616g) && AbstractC1547i.m3501a(this.f2617h, c0800b.f2617h);
    }

    public final int hashCode() {
        return this.f2617h.hashCode() + (this.f2616g.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RequiresConfirmation(contactName=");
        sb.append(this.f2616g);
        sb.append(", callType=");
        return AbstractC0087a.m243p(sb, this.f2617h, ")");
    }
}
