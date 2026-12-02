package p010C1;

import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;

/* renamed from: C1.C */
/* loaded from: classes.dex */
public final class C0084C extends AbstractC0730a {

    /* renamed from: a */
    public final String f349a;

    /* renamed from: b */
    public final boolean f350b;

    public C0084C(String str, boolean z2) {
        this.f349a = str;
        this.f350b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0084C)) {
            return false;
        }
        C0084C c0084c = (C0084C) obj;
        return AbstractC1547i.m3501a(this.f349a, c0084c.f349a) && this.f350b == c0084c.f350b;
    }

    public final int hashCode() {
        String str = this.f349a;
        return Boolean.hashCode(this.f350b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "WhatsAppDeleteMessage(contact=" + this.f349a + ", forEveryone=" + this.f350b + ")";
    }
}
