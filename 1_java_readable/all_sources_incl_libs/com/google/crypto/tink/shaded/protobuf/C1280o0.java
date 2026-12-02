package com.google.crypto.tink.shaded.protobuf;

import sun.misc.Unsafe;

/* renamed from: com.google.crypto.tink.shaded.protobuf.o0 */
/* loaded from: classes.dex */
public final class C1280o0 extends AbstractC1284q0 {

    /* renamed from: b */
    public final /* synthetic */ int f4555b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1280o0(Unsafe unsafe, int i) {
        super(unsafe);
        this.f4555b = i;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: c */
    public final boolean mo2933c(long j, Object obj) {
        switch (this.f4555b) {
            case 0:
                if (AbstractC1286r0.f4566g) {
                    if (AbstractC1286r0.m2961h(j, obj) == 0) {
                    }
                } else if (AbstractC1286r0.m2962i(j, obj) == 0) {
                }
                break;
            default:
                if (AbstractC1286r0.f4566g) {
                    if (AbstractC1286r0.m2961h(j, obj) == 0) {
                    }
                } else if (AbstractC1286r0.m2962i(j, obj) == 0) {
                }
                break;
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: d */
    public final byte mo2934d(long j, Object obj) {
        switch (this.f4555b) {
            case 0:
                if (!AbstractC1286r0.f4566g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!AbstractC1286r0.f4566g) {
                    break;
                } else {
                    break;
                }
        }
        return AbstractC1286r0.m2962i(j, obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: e */
    public final double mo2935e(long j, Object obj) {
        switch (this.f4555b) {
        }
        return Double.longBitsToDouble(m2947h(j, obj));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: f */
    public final float mo2936f(long j, Object obj) {
        switch (this.f4555b) {
        }
        return Float.intBitsToFloat(m2946g(j, obj));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: k */
    public final void mo2937k(Object obj, long j, boolean z2) {
        switch (this.f4555b) {
            case 0:
                if (!AbstractC1286r0.f4566g) {
                    AbstractC1286r0.m2970q(obj, j, z2 ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    AbstractC1286r0.m2969p(obj, j, z2 ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!AbstractC1286r0.f4566g) {
                    AbstractC1286r0.m2970q(obj, j, z2 ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    AbstractC1286r0.m2969p(obj, j, z2 ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: l */
    public final void mo2938l(Object obj, long j, byte b3) {
        switch (this.f4555b) {
            case 0:
                if (!AbstractC1286r0.f4566g) {
                    AbstractC1286r0.m2970q(obj, j, b3);
                    break;
                } else {
                    AbstractC1286r0.m2969p(obj, j, b3);
                    break;
                }
            default:
                if (!AbstractC1286r0.f4566g) {
                    AbstractC1286r0.m2970q(obj, j, b3);
                    break;
                } else {
                    AbstractC1286r0.m2969p(obj, j, b3);
                    break;
                }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: m */
    public final void mo2939m(Object obj, long j, double d3) {
        switch (this.f4555b) {
            case 0:
                m2951p(obj, j, Double.doubleToLongBits(d3));
                break;
            default:
                m2951p(obj, j, Double.doubleToLongBits(d3));
                break;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: n */
    public final void mo2940n(Object obj, long j, float f3) {
        switch (this.f4555b) {
            case 0:
                m2950o(Float.floatToIntBits(f3), j, obj);
                break;
            default:
                m2950o(Float.floatToIntBits(f3), j, obj);
                break;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1284q0
    /* renamed from: s */
    public final boolean mo2941s() {
        switch (this.f4555b) {
        }
        return false;
    }
}
