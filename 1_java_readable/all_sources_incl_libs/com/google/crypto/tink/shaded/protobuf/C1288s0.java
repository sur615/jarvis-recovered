package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;

/* renamed from: com.google.crypto.tink.shaded.protobuf.s0 */
/* loaded from: classes.dex */
public final class C1288s0 extends AbstractC0415l {

    /* renamed from: c */
    public final /* synthetic */ int f4567c;

    public /* synthetic */ C1288s0(int i) {
        this.f4567c = i;
    }

    /* renamed from: K0 */
    public static int m2976K0(long j, byte[] bArr, int i, int i3) {
        if (i3 == 0) {
            AbstractC0415l abstractC0415l = AbstractC1292u0.f4575a;
            if (i > -12) {
                return -1;
            }
            return i;
        }
        if (i3 == 1) {
            return AbstractC1292u0.m2980c(i, AbstractC1286r0.m2960g(bArr, j));
        }
        if (i3 == 2) {
            return AbstractC1292u0.m2981d(i, AbstractC1286r0.m2960g(bArr, j), AbstractC1286r0.m2960g(bArr, j + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    @Override // p040K2.AbstractC0415l
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String mo998R(int i, int i3, byte[] bArr) {
        switch (this.f4567c) {
            case 0:
                if ((i | i3 | ((bArr.length - i) - i3)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i3)));
                }
                int i4 = i + i3;
                char[] cArr = new char[i3];
                int i5 = 0;
                while (i < i4) {
                    byte b3 = bArr[i];
                    if (b3 < 0) {
                        while (i < i4) {
                            int i6 = i + 1;
                            byte b4 = bArr[i];
                            if (b4 >= 0) {
                                int i7 = i5 + 1;
                                cArr[i5] = (char) b4;
                                while (i6 < i4) {
                                    byte b5 = bArr[i6];
                                    if (b5 >= 0) {
                                        i6++;
                                        cArr[i7] = (char) b5;
                                        i7++;
                                    } else {
                                        i5 = i7;
                                        i = i6;
                                    }
                                }
                                i5 = i7;
                                i = i6;
                            } else if (b4 < -32) {
                                if (i6 >= i4) {
                                    throw C1231F.m2677b();
                                }
                                i += 2;
                                byte b6 = bArr[i6];
                                int i8 = i5 + 1;
                                if (b4 < -62 || AbstractC0407d.m867W(b6)) {
                                    throw C1231F.m2677b();
                                }
                                cArr[i5] = (char) ((b6 & 63) | ((b4 & 31) << 6));
                                i5 = i8;
                            } else {
                                if (b4 >= -16) {
                                    if (i6 >= i4 - 2) {
                                        throw C1231F.m2677b();
                                    }
                                    byte b7 = bArr[i6];
                                    int i9 = i + 3;
                                    byte b8 = bArr[i + 2];
                                    i += 4;
                                    byte b9 = bArr[i9];
                                    int i10 = i5 + 1;
                                    if (!AbstractC0407d.m867W(b7)) {
                                        if ((((b7 + 112) + (b4 << 28)) >> 30) == 0 && !AbstractC0407d.m867W(b8) && !AbstractC0407d.m867W(b9)) {
                                            int i11 = ((b7 & 63) << 12) | ((b4 & 7) << 18) | ((b8 & 63) << 6) | (b9 & 63);
                                            cArr[i5] = (char) ((i11 >>> 10) + 55232);
                                            cArr[i10] = (char) ((i11 & 1023) + 56320);
                                            i5 += 2;
                                        }
                                    }
                                    throw C1231F.m2677b();
                                }
                                if (i6 >= i4 - 1) {
                                    throw C1231F.m2677b();
                                }
                                int i12 = i + 2;
                                byte b10 = bArr[i6];
                                i += 3;
                                byte b11 = bArr[i12];
                                int i13 = i5 + 1;
                                if (AbstractC0407d.m867W(b10) || ((b4 == -32 && b10 < -96) || ((b4 == -19 && b10 >= -96) || AbstractC0407d.m867W(b11)))) {
                                    throw C1231F.m2677b();
                                }
                                cArr[i5] = (char) (((b10 & 63) << 6) | ((b4 & 15) << 12) | (b11 & 63));
                                i5 = i13;
                            }
                        }
                        return new String(cArr, 0, i5);
                    }
                    i++;
                    cArr[i5] = (char) b3;
                    i5++;
                }
                while (i < i4) {
                }
                return new String(cArr, 0, i5);
            default:
                Charset charset = AbstractC1229D.f4444a;
                String str = new String(bArr, i, i3, charset);
                if (str.contains("�") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i, i3 + i))) {
                    throw C1231F.m2677b();
                }
                return str;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:?, code lost:
    
        return r26 + r3;
     */
    @Override // p040K2.AbstractC0415l
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo999X(String str, byte[] bArr, int i, int i3) {
        int i4;
        int i5;
        char charAt;
        long j;
        String str2;
        String str3;
        int i6;
        char charAt2;
        switch (this.f4567c) {
            case 0:
                int length = str.length();
                int i7 = i3 + i;
                int i8 = 0;
                while (i8 < length && (i5 = i8 + i) < i7 && (charAt = str.charAt(i8)) < 128) {
                    bArr[i5] = (byte) charAt;
                    i8++;
                }
                int i9 = i + i8;
                while (i8 < length) {
                    char charAt3 = str.charAt(i8);
                    if (charAt3 < 128 && i9 < i7) {
                        bArr[i9] = (byte) charAt3;
                        i9++;
                    } else if (charAt3 < 2048 && i9 <= i7 - 2) {
                        int i10 = i9 + 1;
                        bArr[i9] = (byte) ((charAt3 >>> 6) | 960);
                        i9 += 2;
                        bArr[i10] = (byte) ((charAt3 & '?') | 128);
                    } else {
                        if ((charAt3 >= 55296 && 57343 >= charAt3) || i9 > i7 - 3) {
                            if (i9 > i7 - 4) {
                                if (55296 <= charAt3 && charAt3 <= 57343 && ((i4 = i8 + 1) == str.length() || !Character.isSurrogatePair(charAt3, str.charAt(i4)))) {
                                    throw new C1290t0(i8, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt3 + " at index " + i9);
                            }
                            int i11 = i8 + 1;
                            if (i11 != str.length()) {
                                char charAt4 = str.charAt(i11);
                                if (Character.isSurrogatePair(charAt3, charAt4)) {
                                    int codePoint = Character.toCodePoint(charAt3, charAt4);
                                    bArr[i9] = (byte) ((codePoint >>> 18) | 240);
                                    bArr[i9 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i12 = i9 + 3;
                                    bArr[i9 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i9 += 4;
                                    bArr[i12] = (byte) ((codePoint & 63) | 128);
                                    i8 = i11;
                                } else {
                                    i8 = i11;
                                }
                            }
                            throw new C1290t0(i8 - 1, length);
                        }
                        bArr[i9] = (byte) ((charAt3 >>> '\f') | 480);
                        int i13 = i9 + 2;
                        bArr[i9 + 1] = (byte) (((charAt3 >>> 6) & 63) | 128);
                        i9 += 3;
                        bArr[i13] = (byte) ((charAt3 & '?') | 128);
                    }
                    i8++;
                }
                return i9;
            default:
                long j3 = i;
                long j4 = i3 + j3;
                int length2 = str.length();
                String str4 = " at index ";
                String str5 = "Failed writing ";
                if (length2 > i3 || bArr.length - i3 < i) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i + i3));
                }
                int i14 = 0;
                while (true) {
                    j = 1;
                    if (i14 < length2 && (charAt2 = str.charAt(i14)) < 128) {
                        AbstractC1286r0.m2968o(bArr, j3, (byte) charAt2);
                        i14++;
                        j3 = 1 + j3;
                    }
                }
                if (i14 != length2) {
                    while (i14 < length2) {
                        char charAt5 = str.charAt(i14);
                        if (charAt5 < 128 && j3 < j4) {
                            AbstractC1286r0.m2968o(bArr, j3, (byte) charAt5);
                            str3 = str5;
                            j3 += j;
                            str2 = str4;
                        } else if (charAt5 >= 2048 || j3 > j4 - 2) {
                            str2 = str4;
                            str3 = str5;
                            if ((charAt5 >= 55296 && 57343 >= charAt5) || j3 > j4 - 3) {
                                if (j3 > j4 - 4) {
                                    if (55296 <= charAt5 && charAt5 <= 57343 && ((i6 = i14 + 1) == length2 || !Character.isSurrogatePair(charAt5, str.charAt(i6)))) {
                                        throw new C1290t0(i14, length2);
                                    }
                                    throw new ArrayIndexOutOfBoundsException(str3 + charAt5 + str2 + j3);
                                }
                                int i15 = i14 + 1;
                                if (i15 != length2) {
                                    char charAt6 = str.charAt(i15);
                                    if (Character.isSurrogatePair(charAt5, charAt6)) {
                                        int codePoint2 = Character.toCodePoint(charAt5, charAt6);
                                        AbstractC1286r0.m2968o(bArr, j3, (byte) ((codePoint2 >>> 18) | 240));
                                        AbstractC1286r0.m2968o(bArr, j3 + 1, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        long j5 = 3 + j3;
                                        AbstractC1286r0.m2968o(bArr, j3 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        j3 += 4;
                                        AbstractC1286r0.m2968o(bArr, j5, (byte) ((codePoint2 & 63) | 128));
                                        i14 = i15;
                                    } else {
                                        i14 = i15;
                                    }
                                }
                                throw new C1290t0(i14 - 1, length2);
                            }
                            AbstractC1286r0.m2968o(bArr, j3, (byte) ((charAt5 >>> '\f') | 480));
                            long j6 = j3 + 2;
                            AbstractC1286r0.m2968o(bArr, j3 + 1, (byte) (((charAt5 >>> 6) & 63) | 128));
                            j3 += 3;
                            AbstractC1286r0.m2968o(bArr, j6, (byte) ((charAt5 & '?') | 128));
                        } else {
                            str2 = str4;
                            str3 = str5;
                            long j7 = j3 + j;
                            AbstractC1286r0.m2968o(bArr, j3, (byte) ((charAt5 >>> 6) | 960));
                            j3 += 2;
                            AbstractC1286r0.m2968o(bArr, j7, (byte) ((charAt5 & '?') | 128));
                        }
                        i14++;
                        str4 = str2;
                        str5 = str3;
                        j = 1;
                    }
                }
                return (int) j3;
        }
    }

    @Override // p040K2.AbstractC0415l
    /* renamed from: t0 */
    public final int mo1005t0(int i, int i3, byte[] bArr) {
        int i4;
        int i5 = i;
        switch (this.f4567c) {
            case 0:
                break;
            default:
                if ((i5 | i3 | (bArr.length - i3)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i3)));
                }
                long j = i5;
                int i6 = (int) (i3 - j);
                long j3 = 1;
                if (i6 < 16) {
                    i4 = 0;
                } else {
                    int i7 = 8 - (((int) j) & 7);
                    long j4 = j;
                    i4 = 0;
                    while (true) {
                        if (i4 < i7) {
                            long j5 = j4 + 1;
                            if (AbstractC1286r0.m2960g(bArr, j4) >= 0) {
                                i4++;
                                j4 = j5;
                            }
                        } else {
                            while (true) {
                                int i8 = i4 + 8;
                                if (i8 <= i6) {
                                    if ((AbstractC1286r0.f4562c.m2947h(AbstractC1286r0.f4565f + j4, bArr) & (-9187201950435737472L)) == 0) {
                                        j4 += 8;
                                        i4 = i8;
                                    }
                                }
                            }
                            while (true) {
                                if (i4 < i6) {
                                    long j6 = j4 + 1;
                                    if (AbstractC1286r0.m2960g(bArr, j4) >= 0) {
                                        i4++;
                                        j4 = j6;
                                    }
                                } else {
                                    i4 = i6;
                                }
                            }
                        }
                    }
                }
                int i9 = i6 - i4;
                long j7 = j + i4;
                while (true) {
                    byte b3 = 0;
                    while (true) {
                        if (i9 > 0) {
                            long j8 = j7 + j3;
                            b3 = AbstractC1286r0.m2960g(bArr, j7);
                            if (b3 >= 0) {
                                i9--;
                                j7 = j8;
                            } else {
                                j7 = j8;
                            }
                        }
                    }
                    if (i9 == 0) {
                        return 0;
                    }
                    int i10 = i9 - 1;
                    if (b3 < -32) {
                        if (i10 == 0) {
                            return b3;
                        }
                        i9 -= 2;
                        if (b3 >= -62) {
                            long j9 = j7 + j3;
                            if (AbstractC1286r0.m2960g(bArr, j7) <= -65) {
                                j7 = j9;
                                j3 = 1;
                            }
                        }
                    } else if (b3 < -16) {
                        if (i10 < 2) {
                            return m2976K0(j7, bArr, b3, i10);
                        }
                        i9 -= 3;
                        long j10 = j7 + j3;
                        byte m2960g = AbstractC1286r0.m2960g(bArr, j7);
                        if (m2960g <= -65 && ((b3 != -32 || m2960g >= -96) && (b3 != -19 || m2960g < -96))) {
                            j7 += 2;
                            if (AbstractC1286r0.m2960g(bArr, j10) <= -65) {
                                j3 = 1;
                            }
                        }
                    } else {
                        if (i10 < 3) {
                            return m2976K0(j7, bArr, b3, i10);
                        }
                        i9 -= 4;
                        long j11 = j7 + j3;
                        byte m2960g2 = AbstractC1286r0.m2960g(bArr, j7);
                        if (m2960g2 <= -65) {
                            if ((((m2960g2 + 112) + (b3 << 28)) >> 30) == 0) {
                                long j12 = j7 + 2;
                                if (AbstractC1286r0.m2960g(bArr, j11) <= -65) {
                                    j7 += 3;
                                    if (AbstractC1286r0.m2960g(bArr, j12) <= -65) {
                                        j3 = 1;
                                    }
                                }
                            }
                        }
                    }
                }
                return -1;
        }
        while (i5 < i3 && bArr[i5] >= 0) {
            i5++;
        }
        if (i5 >= i3) {
            return 0;
        }
        while (i5 < i3) {
            int i11 = i5 + 1;
            byte b4 = bArr[i5];
            if (b4 < 0) {
                if (b4 < -32) {
                    if (i11 >= i3) {
                        return b4;
                    }
                    if (b4 >= -62) {
                        i5 += 2;
                        if (bArr[i11] > -65) {
                        }
                    }
                    return -1;
                }
                if (b4 < -16) {
                    if (i11 >= i3 - 1) {
                        return AbstractC1292u0.m2978a(i11, i3, bArr);
                    }
                    int i12 = i5 + 2;
                    byte b5 = bArr[i11];
                    if (b5 <= -65 && ((b4 != -32 || b5 >= -96) && (b4 != -19 || b5 < -96))) {
                        i5 += 3;
                        if (bArr[i12] > -65) {
                        }
                    }
                    return -1;
                }
                if (i11 >= i3 - 2) {
                    return AbstractC1292u0.m2978a(i11, i3, bArr);
                }
                int i13 = i5 + 2;
                byte b6 = bArr[i11];
                if (b6 <= -65) {
                    if ((((b6 + 112) + (b4 << 28)) >> 30) == 0) {
                        int i14 = i5 + 3;
                        if (bArr[i13] <= -65) {
                            i5 += 4;
                            if (bArr[i14] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i5 = i11;
        }
        return 0;
    }
}
