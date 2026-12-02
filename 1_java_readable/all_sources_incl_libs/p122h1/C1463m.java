package p122h1;

import java.util.Objects;

/* renamed from: h1.m */
/* loaded from: classes.dex */
public final class C1463m {

    /* renamed from: a */
    public final Class f5389a;

    /* renamed from: b */
    public final Class f5390b;

    public C1463m(Class cls, Class cls2) {
        this.f5389a = cls;
        this.f5390b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1463m)) {
            return false;
        }
        C1463m c1463m = (C1463m) obj;
        return c1463m.f5389a.equals(this.f5389a) && c1463m.f5390b.equals(this.f5390b);
    }

    public final int hashCode() {
        return Objects.hash(this.f5389a, this.f5390b);
    }

    public final String toString() {
        return this.f5389a.getSimpleName() + " with primitive type: " + this.f5390b.getSimpleName();
    }
}
