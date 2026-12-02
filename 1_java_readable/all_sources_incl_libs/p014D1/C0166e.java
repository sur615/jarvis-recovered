package p014D1;

import kotlin.jvm.internal.AbstractC1547i;
import p092a.AbstractC0979a;

/* renamed from: D1.e */
/* loaded from: classes.dex */
public final class C0166e extends AbstractC0979a {

    /* renamed from: g */
    public final C0162a f634g;

    public C0166e(C0162a c0162a) {
        AbstractC1547i.m3505e("contact", c0162a);
        this.f634g = c0162a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0166e) && AbstractC1547i.m3501a(this.f634g, ((C0166e) obj).f634g);
    }

    public final int hashCode() {
        return this.f634g.hashCode();
    }

    public final String toString() {
        return "SingleMatch(contact=" + this.f634g + ")";
    }
}
