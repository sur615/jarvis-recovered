package p132k1;

import java.util.Objects;
import p094a1.C0987f;

/* renamed from: k1.b */
/* loaded from: classes.dex */
public final class C1516b {

    /* renamed from: a */
    public final C0987f f5522a;

    /* renamed from: b */
    public final int f5523b;

    /* renamed from: c */
    public final String f5524c;

    /* renamed from: d */
    public final String f5525d;

    public C1516b(C0987f c0987f, int i, String str, String str2) {
        this.f5522a = c0987f;
        this.f5523b = i;
        this.f5524c = str;
        this.f5525d = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1516b)) {
            return false;
        }
        C1516b c1516b = (C1516b) obj;
        return this.f5522a == c1516b.f5522a && this.f5523b == c1516b.f5523b && this.f5524c.equals(c1516b.f5524c) && this.f5525d.equals(c1516b.f5525d);
    }

    public final int hashCode() {
        return Objects.hash(this.f5522a, Integer.valueOf(this.f5523b), this.f5524c, this.f5525d);
    }

    public final String toString() {
        return "(status=" + this.f5522a + ", keyId=" + this.f5523b + ", keyType='" + this.f5524c + "', keyPrefix='" + this.f5525d + "')";
    }
}
