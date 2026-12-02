package p165t0;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import p164t.AbstractC2059a;

/* renamed from: t0.t */
/* loaded from: classes.dex */
public final class C2093t {

    /* renamed from: b */
    public final View f6990b;

    /* renamed from: a */
    public final HashMap f6989a = new HashMap();

    /* renamed from: c */
    public final ArrayList f6991c = new ArrayList();

    public C2093t(View view) {
        this.f6990b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2093t)) {
            return false;
        }
        C2093t c2093t = (C2093t) obj;
        return this.f6990b == c2093t.f6990b && this.f6989a.equals(c2093t.f6989a);
    }

    public final int hashCode() {
        return this.f6989a.hashCode() + (this.f6990b.hashCode() * 31);
    }

    public final String toString() {
        String m4317a = AbstractC2059a.m4317a(("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f6990b + "\n", "    values:");
        HashMap hashMap = this.f6989a;
        for (String str : hashMap.keySet()) {
            m4317a = m4317a + "    " + str + ": " + hashMap.get(str) + "\n";
        }
        return m4317a;
    }
}
