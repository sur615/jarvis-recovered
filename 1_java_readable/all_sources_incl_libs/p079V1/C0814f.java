package p079V1;

import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;

/* renamed from: V1.f */
/* loaded from: classes.dex */
public final class C0814f extends AbstractC0730a {

    /* renamed from: a */
    public final C0810b f2643a;

    public C0814f(C0810b c0810b) {
        AbstractC1547i.m3505e("app", c0810b);
        this.f2643a = c0810b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0814f) && AbstractC1547i.m3501a(this.f2643a, ((C0814f) obj).f2643a);
    }

    public final int hashCode() {
        return this.f2643a.hashCode();
    }

    public final String toString() {
        return "Success(app=" + this.f2643a + ")";
    }
}
