package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.c */
/* loaded from: classes.dex */
public abstract class AbstractC1255c {

    /* renamed from: a */
    public static final Class f4492a;

    /* renamed from: b */
    public static final boolean f4493b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f4492a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f4493b = cls2 != null;
    }

    /* renamed from: a */
    public static boolean m2784a() {
        return (f4492a == null || f4493b) ? false : true;
    }
}
