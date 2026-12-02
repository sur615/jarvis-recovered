package p098b1;

import java.util.Objects;

/* renamed from: b1.q */
/* loaded from: classes.dex */
public final class C1158q extends AbstractC1144c {

    /* renamed from: b */
    public final int f3983b;

    /* renamed from: c */
    public final C1151j f3984c;

    public C1158q(int i, C1151j c1151j) {
        this.f3983b = i;
        this.f3984c = c1151j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1158q)) {
            return false;
        }
        C1158q c1158q = (C1158q) obj;
        return c1158q.f3983b == this.f3983b && c1158q.f3984c == this.f3984c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f3983b), this.f3984c);
    }

    public final String toString() {
        return "AesGcmSiv Parameters (variant: " + this.f3984c + ", " + this.f3983b + "-byte key)";
    }
}
