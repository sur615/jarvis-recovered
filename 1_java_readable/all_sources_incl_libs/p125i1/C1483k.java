package p125i1;

import java.util.Objects;
import p098b1.AbstractC1144c;

/* renamed from: i1.k */
/* loaded from: classes.dex */
public final class C1483k extends AbstractC1144c {

    /* renamed from: b */
    public final int f5442b;

    /* renamed from: c */
    public final int f5443c;

    /* renamed from: d */
    public final C1476d f5444d;

    /* renamed from: e */
    public final C1476d f5445e;

    public C1483k(int i, int i3, C1476d c1476d, C1476d c1476d2) {
        this.f5442b = i;
        this.f5443c = i3;
        this.f5444d = c1476d;
        this.f5445e = c1476d2;
    }

    /* renamed from: b */
    public final int m3457b() {
        C1476d c1476d = C1476d.f5429o;
        int i = this.f5443c;
        C1476d c1476d2 = this.f5444d;
        if (c1476d2 == c1476d) {
            return i;
        }
        if (c1476d2 != C1476d.f5426l && c1476d2 != C1476d.f5427m && c1476d2 != C1476d.f5428n) {
            throw new IllegalStateException("Unknown variant");
        }
        return i + 5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1483k)) {
            return false;
        }
        C1483k c1483k = (C1483k) obj;
        return c1483k.f5442b == this.f5442b && c1483k.m3457b() == m3457b() && c1483k.f5444d == this.f5444d && c1483k.f5445e == this.f5445e;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f5442b), Integer.valueOf(this.f5443c), this.f5444d, this.f5445e);
    }

    public final String toString() {
        return "HMAC Parameters (variant: " + this.f5444d + ", hashType: " + this.f5445e + ", " + this.f5443c + "-byte tags, and " + this.f5442b + "-byte key)";
    }
}
