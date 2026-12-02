package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;
import p010C1.AbstractC0087a;

/* renamed from: com.google.crypto.tink.shaded.protobuf.Q */
/* loaded from: classes.dex */
public final class C1242Q {
    /* renamed from: a */
    public static void m2715a(Object obj) {
        AbstractC0087a.m253z(obj);
        throw null;
    }

    /* renamed from: b */
    public static void m2716b(Object obj, Object obj2) {
        C1241P c1241p = (C1241P) obj;
        if (obj2 != null) {
            throw new ClassCastException();
        }
        if (c1241p.isEmpty()) {
            return;
        }
        Iterator it = c1241p.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw null;
        }
    }

    /* renamed from: c */
    public static boolean m2717c(Object obj) {
        return !((C1241P) obj).f4466b;
    }

    /* renamed from: d */
    public static C1241P m2718d(Object obj, Object obj2) {
        C1241P c1241p = (C1241P) obj;
        C1241P c1241p2 = (C1241P) obj2;
        if (!c1241p2.isEmpty()) {
            if (!c1241p.f4466b) {
                c1241p = c1241p.m2714c();
            }
            c1241p.m2713b();
            if (!c1241p2.isEmpty()) {
                c1241p.putAll(c1241p2);
            }
        }
        return c1241p;
    }

    /* renamed from: e */
    public static C1241P m2719e() {
        return C1241P.f4465c.m2714c();
    }

    /* renamed from: f */
    public static void m2720f(Object obj) {
        ((C1241P) obj).f4466b = false;
    }
}
