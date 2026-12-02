package com.google.crypto.tink.shaded.protobuf;

import p040K2.AbstractC0415l;

/* renamed from: com.google.crypto.tink.shaded.protobuf.u0 */
/* loaded from: classes.dex */
public abstract class AbstractC1292u0 {

    /* renamed from: a */
    public static final AbstractC0415l f4575a;

    static {
        f4575a = (AbstractC1286r0.f4564e && AbstractC1286r0.f4563d && !AbstractC1255c.m2784a()) ? new C1288s0(1) : new C1288s0(0);
    }

    /* renamed from: a */
    public static int m2978a(int i, int i3, byte[] bArr) {
        byte b3 = bArr[i - 1];
        int i4 = i3 - i;
        if (i4 == 0) {
            if (b3 > -12) {
                b3 = -1;
            }
            return b3;
        }
        if (i4 == 1) {
            return m2980c(b3, bArr[i]);
        }
        if (i4 == 2) {
            return m2981d(b3, bArr[i], bArr[i + 1]);
        }
        throw new AssertionError();
    }

    /* renamed from: b */
    public static int m2979b(String str) {
        int length = str.length();
        int i = 0;
        int i3 = 0;
        while (i3 < length && str.charAt(i3) < 128) {
            i3++;
        }
        int i4 = length;
        while (true) {
            if (i3 >= length) {
                break;
            }
            char charAt = str.charAt(i3);
            if (charAt < 2048) {
                i4 += (127 - charAt) >>> 31;
                i3++;
            } else {
                int length2 = str.length();
                while (i3 < length2) {
                    char charAt2 = str.charAt(i3);
                    if (charAt2 < 2048) {
                        i += (127 - charAt2) >>> 31;
                    } else {
                        i += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(str, i3) < 65536) {
                                throw new C1290t0(i3, length2);
                            }
                            i3++;
                        }
                    }
                    i3++;
                }
                i4 += i;
            }
        }
        if (i4 >= length) {
            return i4;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (i4 + 4294967296L));
    }

    /* renamed from: c */
    public static int m2980c(int i, int i3) {
        if (i > -12 || i3 > -65) {
            return -1;
        }
        return i ^ (i3 << 8);
    }

    /* renamed from: d */
    public static int m2981d(int i, int i3, int i4) {
        if (i > -12 || i3 > -65 || i4 > -65) {
            return -1;
        }
        return (i ^ (i3 << 8)) ^ (i4 << 16);
    }

    /* renamed from: e */
    public static boolean m2982e(int i, int i3, byte[] bArr) {
        return f4575a.mo1005t0(i, i3, bArr) == 0;
    }
}
