package p098b1;

import java.util.Objects;

/* renamed from: b1.n */
/* loaded from: classes.dex */
public final class C1155n extends AbstractC1144c {

    /* renamed from: b */
    public final int f3975b;

    /* renamed from: c */
    public final int f3976c;

    /* renamed from: d */
    public final int f3977d;

    /* renamed from: e */
    public final C1151j f3978e;

    public C1155n(int i, int i3, int i4, C1151j c1151j) {
        this.f3975b = i;
        this.f3976c = i3;
        this.f3977d = i4;
        this.f3978e = c1151j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1155n)) {
            return false;
        }
        C1155n c1155n = (C1155n) obj;
        return c1155n.f3975b == this.f3975b && c1155n.f3976c == this.f3976c && c1155n.f3977d == this.f3977d && c1155n.f3978e == this.f3978e;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f3975b), Integer.valueOf(this.f3976c), Integer.valueOf(this.f3977d), this.f3978e);
    }

    public final String toString() {
        return "AesGcm Parameters (variant: " + this.f3978e + ", " + this.f3976c + "-byte IV, " + this.f3977d + "-byte tag, and " + this.f3975b + "-byte key)";
    }
}
