package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* renamed from: com.google.crypto.tink.shaded.protobuf.r0 */
/* loaded from: classes.dex */
public abstract class AbstractC1286r0 {

    /* renamed from: a */
    public static final Unsafe f4560a;

    /* renamed from: b */
    public static final Class f4561b;

    /* renamed from: c */
    public static final AbstractC1284q0 f4562c;

    /* renamed from: d */
    public static final boolean f4563d;

    /* renamed from: e */
    public static final boolean f4564e;

    /* renamed from: f */
    public static final long f4565f;

    /* renamed from: g */
    public static final boolean f4566g;

    static {
        Unsafe m2966m = m2966m();
        f4560a = m2966m;
        f4561b = AbstractC1255c.f4492a;
        boolean m2959f = m2959f(Long.TYPE);
        boolean m2959f2 = m2959f(Integer.TYPE);
        AbstractC1284q0 abstractC1284q0 = null;
        if (m2966m != null) {
            if (!AbstractC1255c.m2784a()) {
                abstractC1284q0 = new C1282p0(m2966m);
            } else if (m2959f) {
                abstractC1284q0 = new C1280o0(m2966m, 1);
            } else if (m2959f2) {
                abstractC1284q0 = new C1280o0(m2966m, 0);
            }
        }
        f4562c = abstractC1284q0;
        f4563d = abstractC1284q0 == null ? false : abstractC1284q0.mo2941s();
        f4564e = abstractC1284q0 == null ? false : abstractC1284q0.mo2943r();
        f4565f = m2956c(byte[].class);
        m2956c(boolean[].class);
        m2957d(boolean[].class);
        m2956c(int[].class);
        m2957d(int[].class);
        m2956c(long[].class);
        m2957d(long[].class);
        m2956c(float[].class);
        m2957d(float[].class);
        m2956c(double[].class);
        m2957d(double[].class);
        m2956c(Object[].class);
        m2957d(Object[].class);
        Field m2958e = m2958e();
        if (m2958e != null && abstractC1284q0 != null) {
            abstractC1284q0.m2949j(m2958e);
        }
        f4566g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* renamed from: a */
    public static void m2954a(Throwable th) {
        Logger.getLogger(AbstractC1286r0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* renamed from: b */
    public static Object m2955b(Class cls) {
        try {
            return f4560a.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: c */
    public static int m2956c(Class cls) {
        if (f4564e) {
            return f4562c.m2944a(cls);
        }
        return -1;
    }

    /* renamed from: d */
    public static void m2957d(Class cls) {
        if (f4564e) {
            f4562c.m2945b(cls);
        }
    }

    /* renamed from: e */
    public static Field m2958e() {
        Field field;
        Field field2;
        if (AbstractC1255c.m2784a()) {
            try {
                field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                field2 = null;
            }
            if (field2 != null) {
                return field2;
            }
        }
        try {
            field = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            field = null;
        }
        if (field == null || field.getType() != Long.TYPE) {
            return null;
        }
        return field;
    }

    /* renamed from: f */
    public static boolean m2959f(Class cls) {
        if (!AbstractC1255c.m2784a()) {
            return false;
        }
        try {
            Class cls2 = f4561b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: g */
    public static byte m2960g(byte[] bArr, long j) {
        return f4562c.mo2934d(f4565f + j, bArr);
    }

    /* renamed from: h */
    public static byte m2961h(long j, Object obj) {
        return (byte) ((f4562c.m2946g((-4) & j, obj) >>> ((int) (((~j) & 3) << 3))) & 255);
    }

    /* renamed from: i */
    public static byte m2962i(long j, Object obj) {
        return (byte) ((f4562c.m2946g((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255);
    }

    /* renamed from: j */
    public static int m2963j(AbstractC1297z abstractC1297z, long j) {
        return f4562c.m2946g(j, abstractC1297z);
    }

    /* renamed from: k */
    public static long m2964k(AbstractC1297z abstractC1297z, long j) {
        return f4562c.m2947h(j, abstractC1297z);
    }

    /* renamed from: l */
    public static Object m2965l(AbstractC1297z abstractC1297z, long j) {
        return f4562c.m2948i(j, abstractC1297z);
    }

    /* renamed from: m */
    public static Unsafe m2966m() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C1278n0());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: n */
    public static void m2967n(Object obj, long j, boolean z2) {
        f4562c.mo2937k(obj, j, z2);
    }

    /* renamed from: o */
    public static void m2968o(byte[] bArr, long j, byte b3) {
        f4562c.mo2938l(bArr, f4565f + j, b3);
    }

    /* renamed from: p */
    public static void m2969p(Object obj, long j, byte b3) {
        long j3 = (-4) & j;
        int m2946g = f4562c.m2946g(j3, obj);
        int i = ((~((int) j)) & 3) << 3;
        m2973t(((255 & b3) << i) | (m2946g & (~(255 << i))), j3, obj);
    }

    /* renamed from: q */
    public static void m2970q(Object obj, long j, byte b3) {
        long j3 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        m2973t(((255 & b3) << i) | (f4562c.m2946g(j3, obj) & (~(255 << i))), j3, obj);
    }

    /* renamed from: r */
    public static void m2971r(Object obj, long j, double d3) {
        f4562c.mo2939m(obj, j, d3);
    }

    /* renamed from: s */
    public static void m2972s(Object obj, long j, float f3) {
        f4562c.mo2940n(obj, j, f3);
    }

    /* renamed from: t */
    public static void m2973t(int i, long j, Object obj) {
        f4562c.m2950o(i, j, obj);
    }

    /* renamed from: u */
    public static void m2974u(Object obj, long j, long j3) {
        f4562c.m2951p(obj, j, j3);
    }

    /* renamed from: v */
    public static void m2975v(long j, Object obj, Object obj2) {
        f4562c.m2952q(j, obj, obj2);
    }
}
