package p006B1;

import java.util.List;
import p010C1.AbstractC0087a;

/* renamed from: B1.p */
/* loaded from: classes.dex */
public final class C0059p {

    /* renamed from: a */
    public final String f255a;

    /* renamed from: b */
    public final String f256b;

    /* renamed from: c */
    public final int f257c;

    /* renamed from: d */
    public final long f258d;

    /* renamed from: e */
    public final Object f259e;

    public C0059p(String str, String str2, int i, long j, List list) {
        this.f255a = str;
        this.f256b = str2;
        this.f257c = i;
        this.f258d = j;
        this.f259e = list;
    }

    /* renamed from: a */
    public final int m194a() {
        return this.f257c;
    }

    /* renamed from: b */
    public final String m195b() {
        return this.f255a;
    }

    /* renamed from: c */
    public final boolean m196c(C0059p c0059p) {
        if (c0059p == null || !this.f255a.equals(c0059p.f255a)) {
            return false;
        }
        if (this.f258d == c0059p.f258d) {
            return true;
        }
        return this.f257c == c0059p.f257c && this.f259e.equals(c0059p.f259e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0059p)) {
            return false;
        }
        C0059p c0059p = (C0059p) obj;
        return this.f255a.equals(c0059p.f255a) && this.f256b.equals(c0059p.f256b) && this.f257c == c0059p.f257c && this.f258d == c0059p.f258d && this.f259e.equals(c0059p.f259e);
    }

    public final int hashCode() {
        return this.f259e.hashCode() + ((Long.hashCode(this.f258d) + ((Integer.hashCode(this.f257c) + AbstractC0087a.m234g(this.f256b, this.f255a.hashCode() * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ScreenSignature(packageName=" + this.f255a + ", className=" + this.f256b + ", elementCount=" + this.f257c + ", contentHash=" + this.f258d + ", primaryTexts=" + this.f259e + ")";
    }
}
