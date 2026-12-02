package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* renamed from: com.google.crypto.tink.shaded.protobuf.p0 */
/* loaded from: classes.dex */
public final class C1282p0 extends AbstractC1284q0 {
    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: c */
    public final boolean mo2933c(long j, Object obj) {
        return this.f4557a.getBoolean(obj, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: d */
    public final byte mo2934d(long j, Object obj) {
        return this.f4557a.getByte(obj, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: e */
    public final double mo2935e(long j, Object obj) {
        return this.f4557a.getDouble(obj, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: f */
    public final float mo2936f(long j, Object obj) {
        return this.f4557a.getFloat(obj, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: k */
    public final void mo2937k(Object obj, long j, boolean z2) {
        this.f4557a.putBoolean(obj, j, z2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: l */
    public final void mo2938l(Object obj, long j, byte b3) {
        this.f4557a.putByte(obj, j, b3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: m */
    public final void mo2939m(Object obj, long j, double d3) {
        this.f4557a.putDouble(obj, j, d3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: n */
    public final void mo2940n(Object obj, long j, float f3) {
        this.f4557a.putFloat(obj, j, f3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: r */
    public final boolean mo2943r() {
        if (!super.mo2943r()) {
            return false;
        }
        try {
            Class<?> cls = this.f4557a.getClass();
            Class cls2 = Long.TYPE;
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            AbstractC1286r0.m2954a(th);
            return false;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: s */
    public final boolean mo2941s() {
        Unsafe unsafe = this.f4557a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (AbstractC1286r0.m2958e() != null) {
                    try {
                        Class<?> cls3 = this.f4557a.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th) {
                        AbstractC1286r0.m2954a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                AbstractC1286r0.m2954a(th2);
            }
        }
        return false;
    }
}
