package p061Q1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* renamed from: Q1.W */
/* loaded from: classes.dex */
public final class C0651W {

    /* renamed from: a */
    public final String f2215a;

    /* renamed from: b */
    public final String f2216b;

    /* renamed from: c */
    public final String f2217c;

    /* renamed from: d */
    public final String f2218d;

    public C0651W(String str, String str2, String str3, String str4) {
        AbstractC1547i.m3505e("kind", str4);
        this.f2215a = str;
        this.f2216b = str2;
        this.f2217c = str3;
        this.f2218d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0651W)) {
            return false;
        }
        C0651W c0651w = (C0651W) obj;
        return AbstractC1547i.m3501a(this.f2215a, c0651w.f2215a) && AbstractC1547i.m3501a(this.f2216b, c0651w.f2216b) && AbstractC1547i.m3501a(this.f2217c, c0651w.f2217c) && AbstractC1547i.m3501a(this.f2218d, c0651w.f2218d);
    }

    public final int hashCode() {
        return this.f2218d.hashCode() + AbstractC0087a.m234g(this.f2217c, AbstractC0087a.m234g(this.f2216b, this.f2215a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeatureNotice(feature=");
        sb.append(this.f2215a);
        sb.append(", title=");
        sb.append(this.f2216b);
        sb.append(", details=");
        sb.append(this.f2217c);
        sb.append(", kind=");
        return AbstractC0087a.m243p(sb, this.f2218d, ")");
    }
}
