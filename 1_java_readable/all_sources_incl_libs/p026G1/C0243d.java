package p026G1;

import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* renamed from: G1.d */
/* loaded from: classes.dex */
public final class C0243d {

    /* renamed from: a */
    public final String f874a;

    /* renamed from: b */
    public final String f875b;

    /* renamed from: c */
    public final String f876c;

    public C0243d(String str, String str2, String str3) {
        AbstractC1547i.m3505e("videoId", str);
        AbstractC1547i.m3505e("title", str2);
        this.f874a = str;
        this.f875b = str2;
        this.f876c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0243d)) {
            return false;
        }
        C0243d c0243d = (C0243d) obj;
        return AbstractC1547i.m3501a(this.f874a, c0243d.f874a) && AbstractC1547i.m3501a(this.f875b, c0243d.f875b) && AbstractC1547i.m3501a(this.f876c, c0243d.f876c);
    }

    public final int hashCode() {
        return this.f876c.hashCode() + AbstractC0087a.m234g(this.f875b, this.f874a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoResult(videoId=");
        sb.append(this.f874a);
        sb.append(", title=");
        sb.append(this.f875b);
        sb.append(", channelTitle=");
        return AbstractC0087a.m243p(sb, this.f876c, ")");
    }
}
