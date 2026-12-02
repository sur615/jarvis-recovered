package p010C1;

import p070S2.AbstractC0730a;

/* renamed from: C1.g */
/* loaded from: classes.dex */
public final class C0093g extends AbstractC0730a {

    /* renamed from: a */
    public final boolean f365a;

    public C0093g(boolean z2) {
        this.f365a = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0093g) && this.f365a == ((C0093g) obj).f365a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f365a);
    }

    public final String toString() {
        return "Flash(enabled=" + this.f365a + ")";
    }
}
