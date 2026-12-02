package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;

/* renamed from: com.google.crypto.tink.shaded.protobuf.r */
/* loaded from: classes.dex */
public final class C1285r {

    /* renamed from: a */
    public static volatile C1285r f4558a;

    /* renamed from: b */
    public static final C1285r f4559b;

    static {
        C1285r c1285r = new C1285r();
        Collections.emptyMap();
        f4559b = c1285r;
    }

    /* renamed from: a */
    public static C1285r m2953a() {
        C1285r c1285r = f4558a;
        if (c1285r == null) {
            synchronized (C1285r.class) {
                try {
                    c1285r = f4558a;
                    if (c1285r == null) {
                        Class cls = AbstractC1283q.f4556a;
                        C1285r c1285r2 = null;
                        if (cls != null) {
                            try {
                                c1285r2 = (C1285r) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                            }
                        }
                        if (c1285r2 == null) {
                            c1285r2 = f4559b;
                        }
                        f4558a = c1285r2;
                        c1285r = c1285r2;
                    }
                } finally {
                }
            }
        }
        return c1285r;
    }
}
