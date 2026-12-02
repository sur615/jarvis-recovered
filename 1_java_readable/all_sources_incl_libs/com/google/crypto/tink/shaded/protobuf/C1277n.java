package com.google.crypto.tink.shaded.protobuf;

import java.util.logging.Logger;
import p070S2.AbstractC0730a;

/* renamed from: com.google.crypto.tink.shaded.protobuf.n */
/* loaded from: classes.dex */
public final class C1277n extends AbstractC0730a {

    /* renamed from: e */
    public static final Logger f4549e = Logger.getLogger(C1277n.class.getName());

    /* renamed from: f */
    public static final boolean f4550f = AbstractC1286r0.f4564e;

    /* renamed from: a */
    public C1240O f4551a;

    /* renamed from: b */
    public final byte[] f4552b;

    /* renamed from: c */
    public final int f4553c;

    /* renamed from: d */
    public int f4554d;

    public C1277n(int i, byte[] bArr) {
        if (((bArr.length - i) | i) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i)));
        }
        this.f4552b = bArr;
        this.f4554d = 0;
        this.f4553c = i;
    }

    /* renamed from: U */
    public static int m2898U(int i) {
        return m2916m0(i) + 1;
    }

    /* renamed from: V */
    public static int m2899V(int i, AbstractC1269j abstractC1269j) {
        return m2900W(abstractC1269j) + m2916m0(i);
    }

    /* renamed from: W */
    public static int m2900W(AbstractC1269j abstractC1269j) {
        int size = abstractC1269j.size();
        return m2918o0(size) + size;
    }

    /* renamed from: X */
    public static int m2901X(int i) {
        return m2916m0(i) + 8;
    }

    /* renamed from: Y */
    public static int m2902Y(int i, int i3) {
        return m2908e0(i3) + m2916m0(i);
    }

    /* renamed from: Z */
    public static int m2903Z(int i) {
        return m2916m0(i) + 4;
    }

    /* renamed from: a0 */
    public static int m2904a0(int i) {
        return m2916m0(i) + 8;
    }

    /* renamed from: b0 */
    public static int m2905b0(int i) {
        return m2916m0(i) + 4;
    }

    /* renamed from: c0 */
    public static int m2906c0(int i, AbstractC1251a abstractC1251a, InterfaceC1262f0 interfaceC1262f0) {
        return abstractC1251a.mo2777b(interfaceC1262f0) + (m2916m0(i) * 2);
    }

    /* renamed from: d0 */
    public static int m2907d0(int i, int i3) {
        return m2908e0(i3) + m2916m0(i);
    }

    /* renamed from: e0 */
    public static int m2908e0(int i) {
        if (i >= 0) {
            return m2918o0(i);
        }
        return 10;
    }

    /* renamed from: f0 */
    public static int m2909f0(int i, long j) {
        return m2920q0(j) + m2916m0(i);
    }

    /* renamed from: g0 */
    public static int m2910g0(int i) {
        return m2916m0(i) + 4;
    }

    /* renamed from: h0 */
    public static int m2911h0(int i) {
        return m2916m0(i) + 8;
    }

    /* renamed from: i0 */
    public static int m2912i0(int i, int i3) {
        return m2918o0((i3 >> 31) ^ (i3 << 1)) + m2916m0(i);
    }

    /* renamed from: j0 */
    public static int m2913j0(int i, long j) {
        return m2920q0((j >> 63) ^ (j << 1)) + m2916m0(i);
    }

    /* renamed from: k0 */
    public static int m2914k0(int i, String str) {
        return m2915l0(str) + m2916m0(i);
    }

    /* renamed from: l0 */
    public static int m2915l0(String str) {
        int length;
        try {
            length = AbstractC1292u0.m2979b(str);
        } catch (C1290t0 unused) {
            length = str.getBytes(AbstractC1229D.f4444a).length;
        }
        return m2918o0(length) + length;
    }

    /* renamed from: m0 */
    public static int m2916m0(int i) {
        return m2918o0(i << 3);
    }

    /* renamed from: n0 */
    public static int m2917n0(int i, int i3) {
        return m2918o0(i3) + m2916m0(i);
    }

    /* renamed from: o0 */
    public static int m2918o0(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    /* renamed from: p0 */
    public static int m2919p0(int i, long j) {
        return m2920q0(j) + m2916m0(i);
    }

    /* renamed from: q0 */
    public static int m2920q0(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    /* renamed from: A0 */
    public final void m2921A0(int i, long j) {
        m2930y0(i, 0);
        m2922B0(j);
    }

    /* renamed from: B0 */
    public final void m2922B0(long j) {
        byte[] bArr = this.f4552b;
        boolean z2 = f4550f;
        int i = this.f4553c;
        if (z2 && i - this.f4554d >= 10) {
            while ((j & (-128)) != 0) {
                int i3 = this.f4554d;
                this.f4554d = i3 + 1;
                AbstractC1286r0.m2968o(bArr, i3, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            int i4 = this.f4554d;
            this.f4554d = i4 + 1;
            AbstractC1286r0.m2968o(bArr, i4, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            try {
                int i5 = this.f4554d;
                this.f4554d = i5 + 1;
                bArr[i5] = (byte) ((((int) j) & 127) | 128);
                j >>>= 7;
            } catch (IndexOutOfBoundsException e) {
                throw new C1279o(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f4554d), Integer.valueOf(i), 1), e);
            }
        }
        int i6 = this.f4554d;
        this.f4554d = i6 + 1;
        bArr[i6] = (byte) j;
    }

    /* renamed from: r0 */
    public final void m2923r0(byte b3) {
        try {
            byte[] bArr = this.f4552b;
            int i = this.f4554d;
            this.f4554d = i + 1;
            bArr[i] = b3;
        } catch (IndexOutOfBoundsException e) {
            throw new C1279o(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f4554d), Integer.valueOf(this.f4553c), 1), e);
        }
    }

    /* renamed from: s0 */
    public final void m2924s0(int i, int i3, byte[] bArr) {
        try {
            System.arraycopy(bArr, i, this.f4552b, this.f4554d, i3);
            this.f4554d += i3;
        } catch (IndexOutOfBoundsException e) {
            throw new C1279o(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f4554d), Integer.valueOf(this.f4553c), Integer.valueOf(i3)), e);
        }
    }

    /* renamed from: t0 */
    public final void m2925t0(int i, int i3) {
        m2930y0(i, 5);
        m2926u0(i3);
    }

    /* renamed from: u0 */
    public final void m2926u0(int i) {
        try {
            byte[] bArr = this.f4552b;
            int i3 = this.f4554d;
            int i4 = i3 + 1;
            this.f4554d = i4;
            bArr[i3] = (byte) (i & 255);
            int i5 = i3 + 2;
            this.f4554d = i5;
            bArr[i4] = (byte) ((i >> 8) & 255);
            int i6 = i3 + 3;
            this.f4554d = i6;
            bArr[i5] = (byte) ((i >> 16) & 255);
            this.f4554d = i3 + 4;
            bArr[i6] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new C1279o(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f4554d), Integer.valueOf(this.f4553c), 1), e);
        }
    }

    /* renamed from: v0 */
    public final void m2927v0(int i, long j) {
        m2930y0(i, 1);
        m2928w0(j);
    }

    /* renamed from: w0 */
    public final void m2928w0(long j) {
        try {
            byte[] bArr = this.f4552b;
            int i = this.f4554d;
            int i3 = i + 1;
            this.f4554d = i3;
            bArr[i] = (byte) (((int) j) & 255);
            int i4 = i + 2;
            this.f4554d = i4;
            bArr[i3] = (byte) (((int) (j >> 8)) & 255);
            int i5 = i + 3;
            this.f4554d = i5;
            bArr[i4] = (byte) (((int) (j >> 16)) & 255);
            int i6 = i + 4;
            this.f4554d = i6;
            bArr[i5] = (byte) (((int) (j >> 24)) & 255);
            int i7 = i + 5;
            this.f4554d = i7;
            bArr[i6] = (byte) (((int) (j >> 32)) & 255);
            int i8 = i + 6;
            this.f4554d = i8;
            bArr[i7] = (byte) (((int) (j >> 40)) & 255);
            int i9 = i + 7;
            this.f4554d = i9;
            bArr[i8] = (byte) (((int) (j >> 48)) & 255);
            this.f4554d = i + 8;
            bArr[i9] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new C1279o(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f4554d), Integer.valueOf(this.f4553c), 1), e);
        }
    }

    /* renamed from: x0 */
    public final void m2929x0(int i) {
        if (i >= 0) {
            m2931z0(i);
        } else {
            m2922B0(i);
        }
    }

    /* renamed from: y0 */
    public final void m2930y0(int i, int i3) {
        m2931z0((i << 3) | i3);
    }

    /* renamed from: z0 */
    public final void m2931z0(int i) {
        while (true) {
            int i3 = i & (-128);
            byte[] bArr = this.f4552b;
            if (i3 == 0) {
                int i4 = this.f4554d;
                this.f4554d = i4 + 1;
                bArr[i4] = (byte) i;
                return;
            } else {
                try {
                    int i5 = this.f4554d;
                    this.f4554d = i5 + 1;
                    bArr[i5] = (byte) ((i & 127) | 128);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new C1279o(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f4554d), Integer.valueOf(this.f4553c), 1), e);
                }
            }
            throw new C1279o(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f4554d), Integer.valueOf(this.f4553c), 1), e);
        }
    }
}
