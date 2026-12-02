package p010C1;

import p070S2.AbstractC0730a;

/* renamed from: C1.e */
/* loaded from: classes.dex */
public final class C0091e extends AbstractC0730a {

    /* renamed from: a */
    public final boolean f363a;

    public C0091e(boolean z2) {
        this.f363a = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0091e) && this.f363a == ((C0091e) obj).f363a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f363a);
    }

    public final String toString() {
        return "ConfirmAction(confirmed=" + this.f363a + ")";
    }
}
