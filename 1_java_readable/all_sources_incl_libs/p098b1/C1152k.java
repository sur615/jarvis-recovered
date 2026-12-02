package p098b1;

import java.util.Objects;

/* renamed from: b1.k */
/* loaded from: classes.dex */
public final class C1152k extends AbstractC1144c {

    /* renamed from: b */
    public final int f3967b;

    /* renamed from: c */
    public final int f3968c;

    /* renamed from: d */
    public final int f3969d;

    /* renamed from: e */
    public final C1151j f3970e;

    public C1152k(int i, int i3, int i4, C1151j c1151j) {
        this.f3967b = i;
        this.f3968c = i3;
        this.f3969d = i4;
        this.f3970e = c1151j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1152k)) {
            return false;
        }
        C1152k c1152k = (C1152k) obj;
        return c1152k.f3967b == this.f3967b && c1152k.f3968c == this.f3968c && c1152k.f3969d == this.f3969d && c1152k.f3970e == this.f3970e;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f3967b), Integer.valueOf(this.f3968c), Integer.valueOf(this.f3969d), this.f3970e);
    }

    public final String toString() {
        return "AesEax Parameters (variant: " + this.f3970e + ", " + this.f3968c + "-byte IV, " + this.f3969d + "-byte tag, and " + this.f3967b + "-byte key)";
    }
}
