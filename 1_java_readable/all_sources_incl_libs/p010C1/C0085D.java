package p010C1;

import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;

/* renamed from: C1.D */
/* loaded from: classes.dex */
public final class C0085D extends AbstractC0730a {

    /* renamed from: a */
    public final String f351a;

    /* renamed from: b */
    public final String f352b;

    public C0085D(String str, String str2) {
        AbstractC1547i.m3505e("contact", str);
        AbstractC1547i.m3505e("message", str2);
        this.f351a = str;
        this.f352b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0085D)) {
            return false;
        }
        C0085D c0085d = (C0085D) obj;
        return AbstractC1547i.m3501a(this.f351a, c0085d.f351a) && AbstractC1547i.m3501a(this.f352b, c0085d.f352b);
    }

    public final int hashCode() {
        return this.f352b.hashCode() + (this.f351a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WhatsAppMessage(contact=");
        sb.append(this.f351a);
        sb.append(", message=");
        return AbstractC0087a.m243p(sb, this.f352b, ")");
    }
}
