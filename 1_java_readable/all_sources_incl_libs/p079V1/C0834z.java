package p079V1;

import kotlin.jvm.internal.AbstractC1547i;
import p092a.AbstractC0979a;

/* renamed from: V1.z */
/* loaded from: classes.dex */
public final class C0834z extends AbstractC0979a {

    /* renamed from: g */
    public final String f2674g;

    /* renamed from: h */
    public final int f2675h;

    public C0834z(String str, int i) {
        AbstractC1547i.m3505e("contactName", str);
        this.f2674g = str;
        this.f2675h = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0834z)) {
            return false;
        }
        C0834z c0834z = (C0834z) obj;
        return AbstractC1547i.m3501a(this.f2674g, c0834z.f2674g) && this.f2675h == c0834z.f2675h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2675h) + (this.f2674g.hashCode() * 31);
    }

    public final String toString() {
        return "MultipleAppsFound(contactName=" + this.f2674g + ", count=" + this.f2675h + ")";
    }
}
