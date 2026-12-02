package p051O;

import java.util.Objects;

/* renamed from: O.b */
/* loaded from: classes.dex */
public final class C0482b {

    /* renamed from: a */
    public final Object f1775a;

    /* renamed from: b */
    public final Object f1776b;

    public C0482b(Object obj, Object obj2) {
        this.f1775a = obj;
        this.f1776b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0482b)) {
            return false;
        }
        C0482b c0482b = (C0482b) obj;
        return Objects.equals(c0482b.f1775a, this.f1775a) && Objects.equals(c0482b.f1776b, this.f1776b);
    }

    public final int hashCode() {
        Object obj = this.f1775a;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f1776b;
        return (obj2 != null ? obj2.hashCode() : 0) ^ hashCode;
    }

    public final String toString() {
        return "Pair{" + this.f1775a + " " + this.f1776b + "}";
    }
}
