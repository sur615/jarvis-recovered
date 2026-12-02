package p122h1;

import java.util.Objects;

/* renamed from: h1.r */
/* loaded from: classes.dex */
public final class C1468r {

    /* renamed from: a */
    public final Class f5402a;

    /* renamed from: b */
    public final Class f5403b;

    public C1468r(Class cls, Class cls2) {
        this.f5402a = cls;
        this.f5403b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1468r)) {
            return false;
        }
        C1468r c1468r = (C1468r) obj;
        return c1468r.f5402a.equals(this.f5402a) && c1468r.f5403b.equals(this.f5403b);
    }

    public final int hashCode() {
        return Objects.hash(this.f5402a, this.f5403b);
    }

    public final String toString() {
        return this.f5402a.getSimpleName() + " with serialization type: " + this.f5403b.getSimpleName();
    }
}
