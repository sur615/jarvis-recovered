package com.google.crypto.tink.shaded.protobuf;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.io.ByteArrayInputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import p010C1.AbstractC0087a;
import p102c1.AbstractC1184d;

/* renamed from: com.google.crypto.tink.shaded.protobuf.l */
/* loaded from: classes.dex */
public final class C1273l extends AbstractC1184d {

    /* renamed from: c */
    public final ByteArrayInputStream f4535c;

    /* renamed from: d */
    public final byte[] f4536d;

    /* renamed from: e */
    public int f4537e;

    /* renamed from: f */
    public int f4538f;

    /* renamed from: g */
    public int f4539g;

    /* renamed from: h */
    public int f4540h;

    /* renamed from: i */
    public int f4541i;

    /* renamed from: j */
    public int f4542j = Integer.MAX_VALUE;

    public C1273l(ByteArrayInputStream byteArrayInputStream) {
        Charset charset = AbstractC1229D.f4444a;
        this.f4535c = byteArrayInputStream;
        this.f4536d = new byte[4096];
        this.f4537e = 0;
        this.f4539g = 0;
        this.f4541i = 0;
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: A */
    public final String mo2517A() {
        int m2865J = m2865J();
        int i = this.f4539g;
        int i3 = this.f4537e;
        int i4 = i3 - i;
        byte[] bArr = this.f4536d;
        if (m2865J <= i4 && m2865J > 0) {
            this.f4539g = i + m2865J;
        } else {
            if (m2865J == 0) {
                return GeminiConstants.RELEASE_API_KEY;
            }
            i = 0;
            if (m2865J <= i3) {
                m2869N(m2865J);
                this.f4539g = m2865J;
            } else {
                bArr = m2860E(m2865J);
            }
        }
        return AbstractC1292u0.f4575a.mo998R(i, m2865J, bArr);
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: B */
    public final int mo2518B() {
        if (mo2524g()) {
            this.f4540h = 0;
            return 0;
        }
        int m2865J = m2865J();
        this.f4540h = m2865J;
        if ((m2865J >>> 3) != 0) {
            return m2865J;
        }
        throw C1231F.m2676a();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: C */
    public final int mo2519C() {
        return m2865J();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: D */
    public final long mo2520D() {
        return m2866K();
    }

    /* renamed from: E */
    public final byte[] m2860E(int i) {
        byte[] m2861F = m2861F(i);
        if (m2861F != null) {
            return m2861F;
        }
        int i3 = this.f4539g;
        int i4 = this.f4537e;
        int i5 = i4 - i3;
        this.f4541i += i4;
        this.f4539g = 0;
        this.f4537e = 0;
        ArrayList m2862G = m2862G(i - i5);
        byte[] bArr = new byte[i];
        System.arraycopy(this.f4536d, i3, bArr, 0, i5);
        Iterator it = m2862G.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            System.arraycopy(bArr2, 0, bArr, i5, bArr2.length);
            i5 += bArr2.length;
        }
        return bArr;
    }

    /* renamed from: F */
    public final byte[] m2861F(int i) {
        if (i == 0) {
            return AbstractC1229D.f4445b;
        }
        if (i < 0) {
            throw C1231F.m2680e();
        }
        int i3 = this.f4541i;
        int i4 = this.f4539g;
        int i5 = i3 + i4 + i;
        if (i5 - Integer.MAX_VALUE > 0) {
            throw new C1231F("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i6 = this.f4542j;
        if (i5 > i6) {
            m2870O((i6 - i3) - i4);
            throw C1231F.m2682g();
        }
        int i7 = this.f4537e - i4;
        int i8 = i - i7;
        ByteArrayInputStream byteArrayInputStream = this.f4535c;
        if (i8 >= 4096) {
            try {
                if (i8 > byteArrayInputStream.available()) {
                    return null;
                }
            } catch (C1231F e) {
                e.f4446b = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.f4536d, this.f4539g, bArr, 0, i7);
        this.f4541i += this.f4537e;
        this.f4539g = 0;
        this.f4537e = 0;
        while (i7 < i) {
            try {
                int read = byteArrayInputStream.read(bArr, i7, i - i7);
                if (read == -1) {
                    throw C1231F.m2682g();
                }
                this.f4541i += read;
                i7 += read;
            } catch (C1231F e3) {
                e3.f4446b = true;
                throw e3;
            }
        }
        return bArr;
    }

    /* renamed from: G */
    public final ArrayList m2862G(int i) {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int min = Math.min(i, 4096);
            byte[] bArr = new byte[min];
            int i3 = 0;
            while (i3 < min) {
                int read = this.f4535c.read(bArr, i3, min - i3);
                if (read == -1) {
                    throw C1231F.m2682g();
                }
                this.f4541i += read;
                i3 += read;
            }
            i -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* renamed from: H */
    public final int m2863H() {
        int i = this.f4539g;
        if (this.f4537e - i < 4) {
            m2869N(4);
            i = this.f4539g;
        }
        this.f4539g = i + 4;
        byte[] bArr = this.f4536d;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* renamed from: I */
    public final long m2864I() {
        int i = this.f4539g;
        if (this.f4537e - i < 8) {
            m2869N(8);
            i = this.f4539g;
        }
        this.f4539g = i + 8;
        byte[] bArr = this.f4536d;
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* renamed from: J */
    public final int m2865J() {
        int i;
        int i3 = this.f4539g;
        int i4 = this.f4537e;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.f4536d;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.f4539g = i5;
                return b3;
            }
            if (i4 - i5 >= 9) {
                int i6 = i3 + 2;
                int i7 = (bArr[i5] << 7) ^ b3;
                if (i7 < 0) {
                    i = i7 ^ (-128);
                } else {
                    int i8 = i3 + 3;
                    int i9 = (bArr[i6] << 14) ^ i7;
                    if (i9 >= 0) {
                        i = i9 ^ 16256;
                    } else {
                        int i10 = i3 + 4;
                        int i11 = i9 ^ (bArr[i8] << 21);
                        if (i11 < 0) {
                            i = (-2080896) ^ i11;
                        } else {
                            i8 = i3 + 5;
                            byte b4 = bArr[i10];
                            int i12 = (i11 ^ (b4 << 28)) ^ 266354560;
                            if (b4 < 0) {
                                i10 = i3 + 6;
                                if (bArr[i8] < 0) {
                                    i8 = i3 + 7;
                                    if (bArr[i10] < 0) {
                                        i10 = i3 + 8;
                                        if (bArr[i8] < 0) {
                                            i8 = i3 + 9;
                                            if (bArr[i10] < 0) {
                                                int i13 = i3 + 10;
                                                if (bArr[i8] >= 0) {
                                                    i6 = i13;
                                                    i = i12;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i12;
                            }
                            i = i12;
                        }
                        i6 = i10;
                    }
                    i6 = i8;
                }
                this.f4539g = i6;
                return i;
            }
        }
        return (int) m2867L();
    }

    /* renamed from: K */
    public final long m2866K() {
        long j;
        long j3;
        long j4;
        long j5;
        int i = this.f4539g;
        int i3 = this.f4537e;
        if (i3 != i) {
            int i4 = i + 1;
            byte[] bArr = this.f4536d;
            byte b3 = bArr[i];
            if (b3 >= 0) {
                this.f4539g = i4;
                return b3;
            }
            if (i3 - i4 >= 9) {
                int i5 = i + 2;
                int i6 = (bArr[i4] << 7) ^ b3;
                if (i6 < 0) {
                    j = i6 ^ (-128);
                } else {
                    int i7 = i + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        j = i8 ^ 16256;
                        i5 = i7;
                    } else {
                        int i9 = i + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            j5 = (-2080896) ^ i10;
                        } else {
                            long j6 = i10;
                            i5 = i + 5;
                            long j7 = j6 ^ (bArr[i9] << 28);
                            if (j7 >= 0) {
                                j4 = 266354560;
                            } else {
                                i9 = i + 6;
                                long j8 = j7 ^ (bArr[i5] << 35);
                                if (j8 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    i5 = i + 7;
                                    j7 = j8 ^ (bArr[i9] << 42);
                                    if (j7 >= 0) {
                                        j4 = 4363953127296L;
                                    } else {
                                        i9 = i + 8;
                                        j8 = j7 ^ (bArr[i5] << 49);
                                        if (j8 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i5 = i + 9;
                                            long j9 = (j8 ^ (bArr[i9] << 56)) ^ 71499008037633920L;
                                            if (j9 < 0) {
                                                int i11 = i + 10;
                                                if (bArr[i5] >= 0) {
                                                    i5 = i11;
                                                }
                                            }
                                            j = j9;
                                        }
                                    }
                                }
                                j5 = j3 ^ j8;
                            }
                            j = j4 ^ j7;
                        }
                        i5 = i9;
                        j = j5;
                    }
                }
                this.f4539g = i5;
                return j;
            }
        }
        return m2867L();
    }

    /* renamed from: L */
    public final long m2867L() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.f4539g == this.f4537e) {
                m2869N(1);
            }
            int i3 = this.f4539g;
            this.f4539g = i3 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((this.f4536d[i3] & 128) == 0) {
                return j;
            }
        }
        throw C1231F.m2679d();
    }

    /* renamed from: M */
    public final void m2868M() {
        int i = this.f4537e + this.f4538f;
        this.f4537e = i;
        int i3 = this.f4541i + i;
        int i4 = this.f4542j;
        if (i3 <= i4) {
            this.f4538f = 0;
            return;
        }
        int i5 = i3 - i4;
        this.f4538f = i5;
        this.f4537e = i - i5;
    }

    /* renamed from: N */
    public final void m2869N(int i) {
        if (m2871P(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.f4541i) - this.f4539g) {
            throw C1231F.m2682g();
        }
        throw new C1231F("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* renamed from: O */
    public final void m2870O(int i) {
        int i3 = this.f4537e;
        int i4 = this.f4539g;
        int i5 = i3 - i4;
        if (i <= i5 && i >= 0) {
            this.f4539g = i4 + i;
            return;
        }
        ByteArrayInputStream byteArrayInputStream = this.f4535c;
        if (i < 0) {
            throw C1231F.m2680e();
        }
        int i6 = this.f4541i;
        int i7 = i6 + i4;
        int i8 = i7 + i;
        int i9 = this.f4542j;
        if (i8 > i9) {
            m2870O((i9 - i6) - i4);
            throw C1231F.m2682g();
        }
        this.f4541i = i7;
        this.f4537e = 0;
        this.f4539g = 0;
        while (i5 < i) {
            long j = i - i5;
            try {
                try {
                    long skip = byteArrayInputStream.skip(j);
                    if (skip < 0 || skip > j) {
                        throw new IllegalStateException(byteArrayInputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                    }
                    if (skip == 0) {
                        break;
                    } else {
                        i5 += (int) skip;
                    }
                } catch (C1231F e) {
                    e.f4446b = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.f4541i += i5;
                m2868M();
                throw th;
            }
        }
        this.f4541i += i5;
        m2868M();
        if (i5 >= i) {
            return;
        }
        int i10 = this.f4537e;
        int i11 = i10 - this.f4539g;
        this.f4539g = i10;
        m2869N(1);
        while (true) {
            int i12 = i - i11;
            int i13 = this.f4537e;
            if (i12 <= i13) {
                this.f4539g = i12;
                return;
            } else {
                i11 += i13;
                this.f4539g = i13;
                m2869N(1);
            }
        }
    }

    /* renamed from: P */
    public final boolean m2871P(int i) {
        int i3 = this.f4539g;
        int i4 = i3 + i;
        int i5 = this.f4537e;
        if (i4 <= i5) {
            throw new IllegalStateException(AbstractC0087a.m238k(i, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i6 = this.f4541i;
        if (i > (Integer.MAX_VALUE - i6) - i3 || i6 + i3 + i > this.f4542j) {
            return false;
        }
        byte[] bArr = this.f4536d;
        if (i3 > 0) {
            if (i5 > i3) {
                System.arraycopy(bArr, i3, bArr, 0, i5 - i3);
            }
            this.f4541i += i3;
            this.f4537e -= i3;
            this.f4539g = 0;
        }
        int i7 = this.f4537e;
        int min = Math.min(bArr.length - i7, (Integer.MAX_VALUE - this.f4541i) - i7);
        ByteArrayInputStream byteArrayInputStream = this.f4535c;
        try {
            int read = byteArrayInputStream.read(bArr, i7, min);
            if (read == 0 || read < -1 || read > bArr.length) {
                throw new IllegalStateException(byteArrayInputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
            }
            if (read <= 0) {
                return false;
            }
            this.f4537e += read;
            m2868M();
            if (this.f4537e >= i) {
                return true;
            }
            return m2871P(i);
        } catch (C1231F e) {
            e.f4446b = true;
            throw e;
        }
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: b */
    public final void mo2522b(int i) {
        if (this.f4540h != i) {
            throw new C1231F("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: f */
    public final int mo2523f() {
        return this.f4541i + this.f4539g;
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: g */
    public final boolean mo2524g() {
        return this.f4539g == this.f4537e && !m2871P(1);
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: j */
    public final void mo2525j(int i) {
        this.f4542j = i;
        m2868M();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: l */
    public final int mo2527l(int i) {
        if (i < 0) {
            throw C1231F.m2680e();
        }
        int i3 = this.f4541i + this.f4539g + i;
        int i4 = this.f4542j;
        if (i3 > i4) {
            throw C1231F.m2682g();
        }
        this.f4542j = i3;
        m2868M();
        return i4;
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: m */
    public final boolean mo2528m() {
        return m2866K() != 0;
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: n */
    public final C1267i mo2529n() {
        int m2865J = m2865J();
        int i = this.f4537e;
        int i3 = this.f4539g;
        int i4 = i - i3;
        byte[] bArr = this.f4536d;
        if (m2865J <= i4 && m2865J > 0) {
            C1267i m2849h = AbstractC1269j.m2849h(i3, m2865J, bArr);
            this.f4539g += m2865J;
            return m2849h;
        }
        if (m2865J == 0) {
            return AbstractC1269j.f4524c;
        }
        byte[] m2861F = m2861F(m2865J);
        if (m2861F != null) {
            return AbstractC1269j.m2849h(0, m2861F.length, m2861F);
        }
        int i5 = this.f4539g;
        int i6 = this.f4537e;
        int i7 = i6 - i5;
        this.f4541i += i6;
        this.f4539g = 0;
        this.f4537e = 0;
        ArrayList m2862G = m2862G(m2865J - i7);
        byte[] bArr2 = new byte[m2865J];
        System.arraycopy(bArr, i5, bArr2, 0, i7);
        Iterator it = m2862G.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            System.arraycopy(bArr3, 0, bArr2, i7, bArr3.length);
            i7 += bArr3.length;
        }
        C1267i c1267i = AbstractC1269j.f4524c;
        return new C1267i(bArr2);
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: o */
    public final double mo2530o() {
        return Double.longBitsToDouble(m2864I());
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: p */
    public final int mo2531p() {
        return m2865J();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: q */
    public final int mo2532q() {
        return m2863H();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: r */
    public final long mo2533r() {
        return m2864I();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: s */
    public final float mo2534s() {
        return Float.intBitsToFloat(m2863H());
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: t */
    public final int mo2535t() {
        return m2865J();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: u */
    public final long mo2536u() {
        return m2866K();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: v */
    public final int mo2537v() {
        return m2863H();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: w */
    public final long mo2538w() {
        return m2864I();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: x */
    public final int mo2539x() {
        return AbstractC1184d.m2514d(m2865J());
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: y */
    public final long mo2540y() {
        return AbstractC1184d.m2515e(m2866K());
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: z */
    public final String mo2541z() {
        int m2865J = m2865J();
        byte[] bArr = this.f4536d;
        if (m2865J > 0) {
            int i = this.f4537e;
            int i3 = this.f4539g;
            if (m2865J <= i - i3) {
                String str = new String(bArr, i3, m2865J, AbstractC1229D.f4444a);
                this.f4539g += m2865J;
                return str;
            }
        }
        if (m2865J == 0) {
            return GeminiConstants.RELEASE_API_KEY;
        }
        if (m2865J > this.f4537e) {
            return new String(m2860E(m2865J), AbstractC1229D.f4444a);
        }
        m2869N(m2865J);
        String str2 = new String(bArr, this.f4539g, m2865J, AbstractC1229D.f4444a);
        this.f4539g += m2865J;
        return str2;
    }
}
