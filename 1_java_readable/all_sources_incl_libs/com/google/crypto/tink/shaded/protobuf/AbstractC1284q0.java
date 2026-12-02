package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* renamed from: com.google.crypto.tink.shaded.protobuf.q0 */
/* loaded from: classes.dex */
public abstract class AbstractC1284q0 {

    /* renamed from: a */
    public final Unsafe f4557a;

    public AbstractC1284q0(Unsafe unsafe) {
        this.f4557a = unsafe;
    }

    /* renamed from: a */
    public final int m2944a(Class cls) {
        return this.f4557a.arrayBaseOffset(cls);
    }

    /* renamed from: b */
    public final int m2945b(Class cls) {
        return this.f4557a.arrayIndexScale(cls);
    }

    /* renamed from: c */
    public abstract boolean mo2933c(long j, Object obj);

    /* renamed from: d */
    public abstract byte mo2934d(long j, Object obj);

    /* renamed from: e */
    public abstract double mo2935e(long j, Object obj);

    /* renamed from: f */
    public abstract float mo2936f(long j, Object obj);

    /* renamed from: g */
    public final int m2946g(long j, Object obj) {
        return this.f4557a.getInt(obj, j);
    }

    /* renamed from: h */
    public final long m2947h(long j, Object obj) {
        return this.f4557a.getLong(obj, j);
    }

    /* renamed from: i */
    public final Object m2948i(long j, Object obj) {
        return this.f4557a.getObject(obj, j);
    }

    /* renamed from: j */
    public final long m2949j(Field field) {
        return this.f4557a.objectFieldOffset(field);
    }

    /* renamed from: k */
    public abstract void mo2937k(Object obj, long j, boolean z2);

    /* renamed from: l */
    public abstract void mo2938l(Object obj, long j, byte b3);

    /* renamed from: m */
    public abstract void mo2939m(Object obj, long j, double d3);

    /* renamed from: n */
    public abstract void mo2940n(Object obj, long j, float f3);

    /* renamed from: o */
    public final void m2950o(int i, long j, Object obj) {
        this.f4557a.putInt(obj, j, i);
    }

    /* renamed from: p */
    public final void m2951p(Object obj, long j, long j3) {
        this.f4557a.putLong(obj, j, j3);
    }

    /* renamed from: q */
    public final void m2952q(long j, Object obj, Object obj2) {
        this.f4557a.putObject(obj, j, obj2);
    }

    /* renamed from: r */
    public boolean mo2943r() {
        Unsafe unsafe = this.f4557a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th) {
            AbstractC1286r0.m2954a(th);
            return false;
        }
    }

    /* renamed from: s */
    public abstract boolean mo2941s();
}
