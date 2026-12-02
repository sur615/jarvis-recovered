package p079V1;

import kotlin.jvm.internal.AbstractC1547i;
import p040K2.AbstractC0407d;

/* renamed from: V1.G */
/* loaded from: classes.dex */
public final class C0805G extends AbstractC0407d {

    /* renamed from: f */
    public final String f2624f;

    /* renamed from: g */
    public final int f2625g;

    public C0805G(String str, int i) {
        AbstractC1547i.m3505e("contactName", str);
        this.f2624f = str;
        this.f2625g = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0805G)) {
            return false;
        }
        C0805G c0805g = (C0805G) obj;
        return AbstractC1547i.m3501a(this.f2624f, c0805g.f2624f) && this.f2625g == c0805g.f2625g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2625g) + (this.f2624f.hashCode() * 31);
    }

    public final String toString() {
        return "MultipleAppsFound(contactName=" + this.f2624f + ", count=" + this.f2625g + ")";
    }
}
