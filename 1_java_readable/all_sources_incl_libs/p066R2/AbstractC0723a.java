package p066R2;

import kotlin.jvm.internal.AbstractC1547i;
import p062Q2.C0686h;
import p062Q2.C0694p;
import p062Q2.C0697s;
import p163s2.AbstractC2040a;

/* renamed from: R2.a */
/* loaded from: classes.dex */
public abstract class AbstractC0723a {

    /* renamed from: a */
    public static final byte[] f2407a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(AbstractC2040a.f6851a);
        AbstractC1547i.m3504d("this as java.lang.String).getBytes(charset)", bytes);
        f2407a = bytes;
    }

    /* renamed from: a */
    public static final String m1548a(C0686h c0686h, long j) {
        AbstractC1547i.m3505e("<this>", c0686h);
        if (j > 0) {
            long j3 = j - 1;
            if (c0686h.m1465b(j3) == 13) {
                String m1477q = c0686h.m1477q(j3, AbstractC2040a.f6851a);
                c0686h.m1479s(2L);
                return m1477q;
            }
        }
        String m1477q2 = c0686h.m1477q(j, AbstractC2040a.f6851a);
        c0686h.m1479s(1L);
        return m1477q2;
    }

    /* renamed from: b */
    public static final int m1549b(C0686h c0686h, C0694p c0694p, boolean z2) {
        int i;
        int i3;
        C0697s c0697s;
        byte[] bArr;
        int i4;
        AbstractC1547i.m3505e("<this>", c0686h);
        AbstractC1547i.m3505e("options", c0694p);
        C0697s c0697s2 = c0686h.f2305b;
        int i5 = -2;
        if (c0697s2 == null) {
            return z2 ? -2 : -1;
        }
        int i6 = c0697s2.f2331b;
        int i7 = c0697s2.f2332c;
        byte[] bArr2 = c0697s2.f2330a;
        C0697s c0697s3 = c0697s2;
        int i8 = -1;
        int i9 = 0;
        loop0: while (true) {
            int i10 = i9 + 1;
            int[] iArr = c0694p.f2323c;
            int i11 = iArr[i9];
            int i12 = i9 + 2;
            int i13 = iArr[i10];
            if (i13 != -1) {
                i8 = i13;
            }
            if (c0697s3 == null) {
                break;
            }
            if (i11 >= 0) {
                int i14 = i6 + 1;
                int i15 = bArr2[i6] & 255;
                int i16 = i12 + i11;
                while (i12 != i16) {
                    if (i15 == iArr[i12]) {
                        i = iArr[i12 + i11];
                        if (i14 == i7) {
                            c0697s3 = c0697s3.f2335f;
                            AbstractC1547i.m3502b(c0697s3);
                            i3 = c0697s3.f2331b;
                            i7 = c0697s3.f2332c;
                            bArr2 = c0697s3.f2330a;
                            if (c0697s3 == c0697s2) {
                                c0697s3 = null;
                            }
                        } else {
                            i3 = i14;
                        }
                    } else {
                        i12++;
                    }
                }
                return i8;
            }
            int i17 = (i11 * (-1)) + i12;
            while (true) {
                int i18 = i6 + 1;
                int i19 = i12 + 1;
                if ((bArr2[i6] & 255) != iArr[i12]) {
                    return i8;
                }
                boolean z3 = i19 == i17;
                if (i18 == i7) {
                    AbstractC1547i.m3502b(c0697s3);
                    C0697s c0697s4 = c0697s3.f2335f;
                    AbstractC1547i.m3502b(c0697s4);
                    i4 = c0697s4.f2331b;
                    int i20 = c0697s4.f2332c;
                    bArr = c0697s4.f2330a;
                    if (c0697s4 != c0697s2) {
                        c0697s = c0697s4;
                        i7 = i20;
                    } else {
                        if (!z3) {
                            break loop0;
                        }
                        i7 = i20;
                        c0697s = null;
                    }
                } else {
                    c0697s = c0697s3;
                    bArr = bArr2;
                    i4 = i18;
                }
                if (z3) {
                    i = iArr[i19];
                    i3 = i4;
                    bArr2 = bArr;
                    c0697s3 = c0697s;
                    break;
                }
                i6 = i4;
                bArr2 = bArr;
                c0697s3 = c0697s;
                i12 = i19;
            }
            if (i >= 0) {
                return i;
            }
            i9 = -i;
            i6 = i3;
            i5 = -2;
        }
        return z2 ? i5 : i8;
    }
}
