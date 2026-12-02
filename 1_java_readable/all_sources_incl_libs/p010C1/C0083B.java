package p010C1;

import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;

/* renamed from: C1.B */
/* loaded from: classes.dex */
public final class C0083B extends AbstractC0730a {

    /* renamed from: a */
    public final String f347a;

    /* renamed from: b */
    public final boolean f348b;

    public C0083B(String str, boolean z2) {
        AbstractC1547i.m3505e("contact", str);
        this.f347a = str;
        this.f348b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0083B)) {
            return false;
        }
        C0083B c0083b = (C0083B) obj;
        return AbstractC1547i.m3501a(this.f347a, c0083b.f347a) && this.f348b == c0083b.f348b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f348b) + (this.f347a.hashCode() * 31);
    }

    public final String toString() {
        return "WhatsAppCall(contact=" + this.f347a + ", video=" + this.f348b + ")";
    }
}
