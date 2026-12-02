package p161s;

/* renamed from: s.d */
/* loaded from: classes.dex */
public abstract class AbstractC2014d {

    /* renamed from: a */
    public static final int[] f6738a = new int[0];

    /* renamed from: b */
    public static final long[] f6739b = new long[0];

    /* renamed from: c */
    public static final Object[] f6740c = new Object[0];

    /* renamed from: a */
    public static int m4238a(int i, int i3, int[] iArr) {
        int i4 = i - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return ~i5;
    }

    /* renamed from: b */
    public static int m4239b(long[] jArr, int i, long j) {
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j3 = jArr[i5];
            if (j3 < j) {
                i4 = i5 + 1;
            } else {
                if (j3 <= j) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }
}
