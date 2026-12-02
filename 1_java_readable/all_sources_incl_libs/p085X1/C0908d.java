package p085X1;

import java.io.Serializable;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: X1.d */
/* loaded from: classes.dex */
public final class C0908d implements Serializable {

    /* renamed from: b */
    public final Object f3059b;

    /* renamed from: c */
    public final Object f3060c;

    public C0908d(Object obj, Object obj2) {
        this.f3059b = obj;
        this.f3060c = obj2;
    }

    /* renamed from: a */
    public final Object m1860a() {
        return this.f3060c;
    }

    /* renamed from: b */
    public final Object m1861b() {
        return this.f3059b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0908d)) {
            return false;
        }
        C0908d c0908d = (C0908d) obj;
        return AbstractC1547i.m3501a(this.f3059b, c0908d.f3059b) && AbstractC1547i.m3501a(this.f3060c, c0908d.f3060c);
    }

    public final int hashCode() {
        Object obj = this.f3059b;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f3060c;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f3059b + ", " + this.f3060c + ')';
    }
}
