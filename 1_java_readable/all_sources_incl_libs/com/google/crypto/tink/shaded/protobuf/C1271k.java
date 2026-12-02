package com.google.crypto.tink.shaded.protobuf;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.Arrays;
import p102c1.AbstractC1184d;

/* renamed from: com.google.crypto.tink.shaded.protobuf.k */
/* loaded from: classes.dex */
public final class C1271k extends AbstractC1184d {

    /* renamed from: c */
    public final byte[] f4527c;

    /* renamed from: d */
    public int f4528d;

    /* renamed from: e */
    public int f4529e;

    /* renamed from: f */
    public int f4530f;

    /* renamed from: g */
    public final int f4531g;

    /* renamed from: h */
    public int f4532h;

    /* renamed from: i */
    public int f4533i = Integer.MAX_VALUE;

    public C1271k(byte[] bArr, int i, int i3, boolean z2) {
        this.f4527c = bArr;
        this.f4528d = i3 + i;
        this.f4530f = i;
        this.f4531g = i;
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: A */
    public final String mo2517A() {
        int m2856G = m2856G();
        if (m2856G > 0) {
            int i = this.f4528d;
            int i3 = this.f4530f;
            if (m2856G <= i - i3) {
                String mo998R = AbstractC1292u0.f4575a.mo998R(i3, m2856G, this.f4527c);
                this.f4530f += m2856G;
                return mo998R;
            }
        }
        if (m2856G == 0) {
            return GeminiConstants.RELEASE_API_KEY;
        }
        if (m2856G <= 0) {
            throw C1231F.m2680e();
        }
        throw C1231F.m2682g();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: B */
    public final int mo2518B() {
        if (mo2524g()) {
            this.f4532h = 0;
            return 0;
        }
        int m2856G = m2856G();
        this.f4532h = m2856G;
        if ((m2856G >>> 3) != 0) {
            return m2856G;
        }
        throw C1231F.m2676a();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: C */
    public final int mo2519C() {
        return m2856G();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: D */
    public final long mo2520D() {
        return m2857H();
    }

    /* renamed from: E */
    public final int m2854E() {
        int i = this.f4530f;
        if (this.f4528d - i < 4) {
            throw C1231F.m2682g();
        }
        this.f4530f = i + 4;
        byte[] bArr = this.f4527c;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* renamed from: F */
    public final long m2855F() {
        int i = this.f4530f;
        if (this.f4528d - i < 8) {
            throw C1231F.m2682g();
        }
        this.f4530f = i + 8;
        byte[] bArr = this.f4527c;
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* renamed from: G */
    public final int m2856G() {
        int i;
        int i3 = this.f4530f;
        int i4 = this.f4528d;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.f4527c;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.f4530f = i5;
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
                this.f4530f = i6;
                return i;
            }
        }
        return (int) m2858I();
    }

    /* renamed from: H */
    public final long m2857H() {
        long j;
        long j3;
        long j4;
        long j5;
        int i = this.f4530f;
        int i3 = this.f4528d;
        if (i3 != i) {
            int i4 = i + 1;
            byte[] bArr = this.f4527c;
            byte b3 = bArr[i];
            if (b3 >= 0) {
                this.f4530f = i4;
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
                this.f4530f = i5;
                return j;
            }
        }
        return m2858I();
    }

    /* renamed from: I */
    public final long m2858I() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i3 = this.f4530f;
            if (i3 == this.f4528d) {
                throw C1231F.m2682g();
            }
            this.f4530f = i3 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((this.f4527c[i3] & 128) == 0) {
                return j;
            }
        }
        throw C1231F.m2679d();
    }

    /* renamed from: J */
    public final void m2859J() {
        int i = this.f4528d + this.f4529e;
        this.f4528d = i;
        int i3 = i - this.f4531g;
        int i4 = this.f4533i;
        if (i3 <= i4) {
            this.f4529e = 0;
            return;
        }
        int i5 = i3 - i4;
        this.f4529e = i5;
        this.f4528d = i - i5;
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: b */
    public final void mo2522b(int i) {
        if (this.f4532h != i) {
            throw new C1231F("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: f */
    public final int mo2523f() {
        return this.f4530f - this.f4531g;
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: g */
    public final boolean mo2524g() {
        return this.f4530f == this.f4528d;
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: j */
    public final void mo2525j(int i) {
        this.f4533i = i;
        m2859J();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: l */
    public final int mo2527l(int i) {
        if (i < 0) {
            throw C1231F.m2680e();
        }
        int mo2523f = mo2523f() + i;
        if (mo2523f < 0) {
            throw C1231F.m2681f();
        }
        int i3 = this.f4533i;
        if (mo2523f > i3) {
            throw C1231F.m2682g();
        }
        this.f4533i = mo2523f;
        m2859J();
        return i3;
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: m */
    public final boolean mo2528m() {
        return m2857H() != 0;
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: n */
    public final C1267i mo2529n() {
        byte[] bArr;
        int m2856G = m2856G();
        byte[] bArr2 = this.f4527c;
        if (m2856G > 0) {
            int i = this.f4528d;
            int i3 = this.f4530f;
            if (m2856G <= i - i3) {
                C1267i m2849h = AbstractC1269j.m2849h(i3, m2856G, bArr2);
                this.f4530f += m2856G;
                return m2849h;
            }
        }
        if (m2856G == 0) {
            return AbstractC1269j.f4524c;
        }
        if (m2856G > 0) {
            int i4 = this.f4528d;
            int i5 = this.f4530f;
            if (m2856G <= i4 - i5) {
                int i6 = m2856G + i5;
                this.f4530f = i6;
                bArr = Arrays.copyOfRange(bArr2, i5, i6);
                C1267i c1267i = AbstractC1269j.f4524c;
                return new C1267i(bArr);
            }
        }
        if (m2856G > 0) {
            throw C1231F.m2682g();
        }
        if (m2856G != 0) {
            throw C1231F.m2680e();
        }
        bArr = AbstractC1229D.f4445b;
        C1267i c1267i2 = AbstractC1269j.f4524c;
        return new C1267i(bArr);
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: o */
    public final double mo2530o() {
        return Double.longBitsToDouble(m2855F());
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: p */
    public final int mo2531p() {
        return m2856G();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: q */
    public final int mo2532q() {
        return m2854E();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: r */
    public final long mo2533r() {
        return m2855F();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: s */
    public final float mo2534s() {
        return Float.intBitsToFloat(m2854E());
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: t */
    public final int mo2535t() {
        return m2856G();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: u */
    public final long mo2536u() {
        return m2857H();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: v */
    public final int mo2537v() {
        return m2854E();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: w */
    public final long mo2538w() {
        return m2855F();
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: x */
    public final int mo2539x() {
        return AbstractC1184d.m2514d(m2856G());
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: y */
    public final long mo2540y() {
        return AbstractC1184d.m2515e(m2857H());
    }

    @Override // p102c1.AbstractC1184d
    /* renamed from: z */
    public final String mo2541z() {
        int m2856G = m2856G();
        if (m2856G > 0) {
            int i = this.f4528d;
            int i3 = this.f4530f;
            if (m2856G <= i - i3) {
                String str = new String(this.f4527c, i3, m2856G, AbstractC1229D.f4444a);
                this.f4530f += m2856G;
                return str;
            }
        }
        if (m2856G == 0) {
            return GeminiConstants.RELEASE_API_KEY;
        }
        if (m2856G < 0) {
            throw C1231F.m2680e();
        }
        throw C1231F.m2682g();
    }
}
