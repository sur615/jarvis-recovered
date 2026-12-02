package p125i1;

import java.util.Objects;
import p098b1.AbstractC1144c;

/* renamed from: i1.e */
/* loaded from: classes.dex */
public final class C1477e extends AbstractC1144c {

    /* renamed from: b */
    public final int f5432b;

    /* renamed from: c */
    public final int f5433c;

    /* renamed from: d */
    public final C1476d f5434d;

    public C1477e(int i, int i3, C1476d c1476d) {
        this.f5432b = i;
        this.f5433c = i3;
        this.f5434d = c1476d;
    }

    /* renamed from: b */
    public final int m3455b() {
        C1476d c1476d = C1476d.f5420f;
        int i = this.f5433c;
        C1476d c1476d2 = this.f5434d;
        if (c1476d2 == c1476d) {
            return i;
        }
        if (c1476d2 != C1476d.f5417c && c1476d2 != C1476d.f5418d && c1476d2 != C1476d.f5419e) {
            throw new IllegalStateException("Unknown variant");
        }
        return i + 5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1477e)) {
            return false;
        }
        C1477e c1477e = (C1477e) obj;
        return c1477e.f5432b == this.f5432b && c1477e.m3455b() == m3455b() && c1477e.f5434d == this.f5434d;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f5432b), Integer.valueOf(this.f5433c), this.f5434d);
    }

    public final String toString() {
        return "AES-CMAC Parameters (variant: " + this.f5434d + ", " + this.f5433c + "-byte tags, and " + this.f5432b + "-byte key)";
    }
}
