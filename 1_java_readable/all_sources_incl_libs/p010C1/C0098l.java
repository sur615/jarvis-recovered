package p010C1;

import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;

/* renamed from: C1.l */
/* loaded from: classes.dex */
public final class C0098l extends AbstractC0730a {

    /* renamed from: a */
    public final List f370a;

    public C0098l(List list) {
        this.f370a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0098l) && AbstractC1547i.m3501a(this.f370a, ((C0098l) obj).f370a);
    }

    public final int hashCode() {
        return this.f370a.hashCode();
    }

    public final String toString() {
        return "OpenWebUrls(urls=" + this.f370a + ")";
    }
}
