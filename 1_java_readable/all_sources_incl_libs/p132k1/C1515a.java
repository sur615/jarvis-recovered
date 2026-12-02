package p132k1;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: k1.a */
/* loaded from: classes.dex */
public final class C1515a {

    /* renamed from: b */
    public static final C1515a f5520b = new C1515a(Collections.unmodifiableMap(new HashMap()));

    /* renamed from: a */
    public final Map f5521a;

    public C1515a(Map map) {
        this.f5521a = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1515a) {
            return this.f5521a.equals(((C1515a) obj).f5521a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5521a.hashCode();
    }

    public final String toString() {
        return this.f5521a.toString();
    }
}
