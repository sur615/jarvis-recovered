package p175v2;

import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: v2.m */
/* loaded from: classes.dex */
public final class C2224m {

    /* renamed from: b */
    public static final C2223l f7319b = new C2223l();

    /* renamed from: a */
    public final Object f7320a;

    public final boolean equals(Object obj) {
        if (obj instanceof C2224m) {
            return AbstractC1547i.m3501a(this.f7320a, ((C2224m) obj).f7320a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f7320a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f7320a;
        if (obj instanceof C2222k) {
            return ((C2222k) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
