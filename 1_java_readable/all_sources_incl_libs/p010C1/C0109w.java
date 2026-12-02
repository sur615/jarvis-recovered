package p010C1;

import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;

/* renamed from: C1.w */
/* loaded from: classes.dex */
public final class C0109w extends AbstractC0730a {

    /* renamed from: a */
    public final String f381a;

    public C0109w(String str) {
        AbstractC1547i.m3505e("query", str);
        this.f381a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0109w) && AbstractC1547i.m3501a(this.f381a, ((C0109w) obj).f381a);
    }

    public final int hashCode() {
        return this.f381a.hashCode();
    }

    public final String toString() {
        return AbstractC0087a.m243p(new StringBuilder("SearchYouTube(query="), this.f381a, ")");
    }
}
