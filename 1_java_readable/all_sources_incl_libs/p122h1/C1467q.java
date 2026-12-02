package p122h1;

import java.util.Objects;
import p147o1.C1907a;

/* renamed from: h1.q */
/* loaded from: classes.dex */
public final class C1467q {

    /* renamed from: a */
    public final Class f5400a;

    /* renamed from: b */
    public final C1907a f5401b;

    public C1467q(Class cls, C1907a c1907a) {
        this.f5400a = cls;
        this.f5401b = c1907a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1467q)) {
            return false;
        }
        C1467q c1467q = (C1467q) obj;
        return c1467q.f5400a.equals(this.f5400a) && c1467q.f5401b.equals(this.f5401b);
    }

    public final int hashCode() {
        return Objects.hash(this.f5400a, this.f5401b);
    }

    public final String toString() {
        return this.f5400a.getSimpleName() + ", object identifier: " + this.f5401b;
    }
}
