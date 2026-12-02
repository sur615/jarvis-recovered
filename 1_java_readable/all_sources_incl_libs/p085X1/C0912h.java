package p085X1;

import java.io.Serializable;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: X1.h */
/* loaded from: classes.dex */
public final class C0912h implements Serializable {

    /* renamed from: b */
    public final Object f3065b;

    /* renamed from: c */
    public final Object f3066c;

    /* renamed from: d */
    public final Serializable f3067d;

    public C0912h(Object obj, Object obj2, Serializable serializable) {
        this.f3065b = obj;
        this.f3066c = obj2;
        this.f3067d = serializable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0912h)) {
            return false;
        }
        C0912h c0912h = (C0912h) obj;
        return this.f3065b.equals(c0912h.f3065b) && AbstractC1547i.m3501a(this.f3066c, c0912h.f3066c) && this.f3067d.equals(c0912h.f3067d);
    }

    public final int hashCode() {
        int hashCode = this.f3065b.hashCode() * 31;
        Object obj = this.f3066c;
        return this.f3067d.hashCode() + ((hashCode + (obj == null ? 0 : obj.hashCode())) * 31);
    }

    public final String toString() {
        return "(" + this.f3065b + ", " + this.f3066c + ", " + this.f3067d + ')';
    }
}
