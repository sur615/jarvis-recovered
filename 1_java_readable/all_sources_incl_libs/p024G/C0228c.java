package p024G;

import android.graphics.Insets;

/* renamed from: G.c */
/* loaded from: classes.dex */
public final class C0228c {

    /* renamed from: e */
    public static final C0228c f820e = new C0228c(0, 0, 0, 0);

    /* renamed from: a */
    public final int f821a;

    /* renamed from: b */
    public final int f822b;

    /* renamed from: c */
    public final int f823c;

    /* renamed from: d */
    public final int f824d;

    public C0228c(int i, int i3, int i4, int i5) {
        this.f821a = i;
        this.f822b = i3;
        this.f823c = i4;
        this.f824d = i5;
    }

    /* renamed from: a */
    public static C0228c m547a(C0228c c0228c, C0228c c0228c2) {
        return m548b(Math.max(c0228c.f821a, c0228c2.f821a), Math.max(c0228c.f822b, c0228c2.f822b), Math.max(c0228c.f823c, c0228c2.f823c), Math.max(c0228c.f824d, c0228c2.f824d));
    }

    /* renamed from: b */
    public static C0228c m548b(int i, int i3, int i4, int i5) {
        return (i == 0 && i3 == 0 && i4 == 0 && i5 == 0) ? f820e : new C0228c(i, i3, i4, i5);
    }

    /* renamed from: c */
    public static C0228c m549c(Insets insets) {
        int i;
        int i3;
        int i4;
        int i5;
        i = insets.left;
        i3 = insets.top;
        i4 = insets.right;
        i5 = insets.bottom;
        return m548b(i, i3, i4, i5);
    }

    /* renamed from: d */
    public final Insets m550d() {
        return AbstractC0227b.m546a(this.f821a, this.f822b, this.f823c, this.f824d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0228c.class != obj.getClass()) {
            return false;
        }
        C0228c c0228c = (C0228c) obj;
        return this.f824d == c0228c.f824d && this.f821a == c0228c.f821a && this.f823c == c0228c.f823c && this.f822b == c0228c.f822b;
    }

    public final int hashCode() {
        return (((((this.f821a * 31) + this.f822b) * 31) + this.f823c) * 31) + this.f824d;
    }

    public final String toString() {
        return "Insets{left=" + this.f821a + ", top=" + this.f822b + ", right=" + this.f823c + ", bottom=" + this.f824d + '}';
    }
}
