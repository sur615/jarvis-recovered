package p102c1;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;

/* renamed from: c1.a */
/* loaded from: classes.dex */
public abstract class AbstractC1181a {

    /* renamed from: a */
    public static final int[] f4014a = m2510c(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});

    /* renamed from: a */
    public static void m2508a(int i, int i3, int i4, int i5, int[] iArr) {
        int i6 = iArr[i] + iArr[i3];
        iArr[i] = i6;
        int i7 = i6 ^ iArr[i5];
        int i8 = (i7 >>> (-16)) | (i7 << 16);
        iArr[i5] = i8;
        int i9 = iArr[i4] + i8;
        iArr[i4] = i9;
        int i10 = iArr[i3] ^ i9;
        int i11 = (i10 >>> (-12)) | (i10 << 12);
        iArr[i3] = i11;
        int i12 = iArr[i] + i11;
        iArr[i] = i12;
        int i13 = iArr[i5] ^ i12;
        int i14 = (i13 >>> (-8)) | (i13 << 8);
        iArr[i5] = i14;
        int i15 = iArr[i4] + i14;
        iArr[i4] = i15;
        int i16 = iArr[i3] ^ i15;
        iArr[i3] = (i16 >>> (-7)) | (i16 << 7);
    }

    /* renamed from: b */
    public static void m2509b(int[] iArr) {
        for (int i = 0; i < 10; i++) {
            m2508a(0, 4, 8, 12, iArr);
            m2508a(1, 5, 9, 13, iArr);
            m2508a(2, 6, 10, 14, iArr);
            m2508a(3, 7, 11, 15, iArr);
            m2508a(0, 5, 10, 15, iArr);
            m2508a(1, 6, 11, 12, iArr);
            m2508a(2, 7, 8, 13, iArr);
            m2508a(3, 4, 9, 14, iArr);
        }
    }

    /* renamed from: c */
    public static int[] m2510c(byte[] bArr) {
        IntBuffer asIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[asIntBuffer.remaining()];
        asIntBuffer.get(iArr);
        return iArr;
    }
}
