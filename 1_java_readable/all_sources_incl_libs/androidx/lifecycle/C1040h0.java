package androidx.lifecycle;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: androidx.lifecycle.h0 */
/* loaded from: classes.dex */
public final class C1040h0 {

    /* renamed from: a */
    public final LinkedHashMap f3656a = new LinkedHashMap();

    /* renamed from: a */
    public final void m2233a() {
        LinkedHashMap linkedHashMap = this.f3656a;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1032d0) it.next()).m2229b();
        }
        linkedHashMap.clear();
    }
}
