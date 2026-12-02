package p143n1;

import java.nio.charset.Charset;

/* renamed from: n1.f */
/* loaded from: classes.dex */
public abstract class AbstractC1880f {

    /* renamed from: a */
    public static final Charset f6505a = Charset.forName("UTF-8");

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00e2, code lost:
    
        if (r7 != 4) goto L58;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m4141a(String str) {
        byte[] bytes = str.getBytes(f6505a);
        int length = bytes.length;
        int i = (length * 3) / 4;
        byte[] bArr = new byte[i];
        int[] iArr = AbstractC1879e.f6503c;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i3 < length) {
            if (i4 == 0) {
                while (true) {
                    int i7 = i3 + 4;
                    if (i7 > length || (i5 = (iArr[bytes[i3] & 255] << 18) | (iArr[bytes[i3 + 1] & 255] << 12) | (iArr[bytes[i3 + 2] & 255] << 6) | iArr[bytes[i3 + 3] & 255]) < 0) {
                        break;
                    }
                    bArr[i6 + 2] = (byte) i5;
                    bArr[i6 + 1] = (byte) (i5 >> 8);
                    bArr[i6] = (byte) (i5 >> 16);
                    i6 += 3;
                    i3 = i7;
                }
                if (i3 >= length) {
                    break;
                }
            }
            int i8 = i3 + 1;
            int i9 = iArr[bytes[i3] & 255];
            if (i4 != 0) {
                if (i4 == 1) {
                    if (i9 < 0) {
                        if (i9 != -1) {
                            break;
                        }
                        i3 = i8;
                    }
                    i9 |= i5 << 6;
                } else if (i4 == 2) {
                    if (i9 < 0) {
                        if (i9 != -2) {
                            if (i9 != -1) {
                                break;
                            }
                        } else {
                            bArr[i6] = (byte) (i5 >> 4);
                            i4 = 4;
                            i6++;
                        }
                        i3 = i8;
                    }
                    i9 |= i5 << 6;
                } else if (i4 != 3) {
                    if (i4 != 4) {
                        if (i4 == 5 && i9 != -1) {
                            break;
                        }
                        i3 = i8;
                    } else {
                        if (i9 != -2) {
                            if (i9 != -1) {
                                break;
                            }
                        } else {
                            i4++;
                        }
                        i3 = i8;
                    }
                } else if (i9 >= 0) {
                    i9 |= i5 << 6;
                    bArr[i6 + 2] = (byte) i9;
                    bArr[i6 + 1] = (byte) (i9 >> 8);
                    bArr[i6] = (byte) (i9 >> 16);
                    i6 += 3;
                    i4 = 0;
                } else {
                    if (i9 != -2) {
                        if (i9 != -1) {
                            break;
                        }
                    } else {
                        bArr[i6 + 1] = (byte) (i5 >> 2);
                        bArr[i6] = (byte) (i5 >> 10);
                        i6 += 2;
                        i4 = 5;
                    }
                    i3 = i8;
                }
                i4++;
            } else {
                if (i9 < 0) {
                    if (i9 != -1) {
                        break;
                    }
                    i3 = i8;
                }
                i4++;
            }
            i5 = i9;
            i3 = i8;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                bArr[i6] = (byte) (i5 >> 4);
                i6++;
            } else if (i4 == 3) {
                int i10 = i6 + 1;
                bArr[i6] = (byte) (i5 >> 10);
                i6 += 2;
                bArr[i10] = (byte) (i5 >> 2);
            }
            if (i6 == i) {
                return bArr;
            }
            byte[] bArr2 = new byte[i6];
            System.arraycopy(bArr, 0, bArr2, 0, i6);
            return bArr2;
        }
        throw new IllegalArgumentException("bad base-64");
    }

    /* renamed from: b */
    public static byte[] m4142b(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = AbstractC1879e.f6504d;
        int i = (length / 3) * 4;
        if (length % 3 > 0) {
            i += 4;
        }
        byte[] bArr3 = new byte[i];
        int i3 = 0;
        int i4 = -1;
        int i5 = 0;
        while (true) {
            int i6 = i3 + 3;
            if (i6 > length) {
                break;
            }
            int i7 = (bArr[i3 + 2] & 255) | ((bArr[i3] & 255) << 16) | ((bArr[i3 + 1] & 255) << 8);
            bArr3[i5] = bArr2[(i7 >> 18) & 63];
            bArr3[i5 + 1] = bArr2[(i7 >> 12) & 63];
            bArr3[i5 + 2] = bArr2[(i7 >> 6) & 63];
            bArr3[i5 + 3] = bArr2[i7 & 63];
            int i8 = i5 + 4;
            i4--;
            if (i4 == 0) {
                i5 += 5;
                bArr3[i8] = 10;
                i4 = 19;
            } else {
                i5 = i8;
            }
            i3 = i6;
        }
        if (i3 == length - 1) {
            int i9 = (bArr[i3] & 255) << 4;
            bArr3[i5] = bArr2[(i9 >> 6) & 63];
            bArr3[i5 + 1] = bArr2[i9 & 63];
            bArr3[i5 + 2] = 61;
            bArr3[i5 + 3] = 61;
        } else if (i3 == length - 2) {
            int i10 = ((bArr[i3 + 1] & 255) << 2) | ((bArr[i3] & 255) << 10);
            bArr3[i5] = bArr2[(i10 >> 12) & 63];
            bArr3[i5 + 1] = bArr2[(i10 >> 6) & 63];
            bArr3[i5 + 2] = bArr2[i10 & 63];
            bArr3[i5 + 3] = 61;
        }
        return bArr3;
    }
}
