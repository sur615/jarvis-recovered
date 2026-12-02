package p066R2;

import kotlin.jvm.internal.AbstractC1547i;
import p062Q2.C0699u;

/* renamed from: R2.b */
/* loaded from: classes.dex */
public abstract class AbstractC0724b {

    /* renamed from: a */
    public static final char[] f2408a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static final int m1550a(char c3) {
        if ('0' <= c3 && c3 < ':') {
            return c3 - '0';
        }
        if ('a' <= c3 && c3 < 'g') {
            return c3 - 'W';
        }
        if ('A' <= c3 && c3 < 'G') {
            return c3 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c3);
    }

    /* renamed from: b */
    public static final int m1551b(C0699u c0699u, int i) {
        int i3;
        AbstractC1547i.m3505e("<this>", c0699u);
        int i4 = i + 1;
        int length = c0699u.f2340f.length;
        int[] iArr = c0699u.f2341g;
        AbstractC1547i.m3505e("<this>", iArr);
        int i5 = length - 1;
        int i6 = 0;
        while (true) {
            if (i6 <= i5) {
                i3 = (i6 + i5) >>> 1;
                int i7 = iArr[i3];
                if (i7 >= i4) {
                    if (i7 <= i4) {
                        break;
                    }
                    i5 = i3 - 1;
                } else {
                    i6 = i3 + 1;
                }
            } else {
                i3 = (-i6) - 1;
                break;
            }
        }
        return i3 >= 0 ? i3 : ~i3;
    }
}
