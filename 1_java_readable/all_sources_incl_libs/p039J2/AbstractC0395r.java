package p039J2;

import java.io.IOException;
import p010C1.AbstractC0087a;

/* renamed from: J2.r */
/* loaded from: classes.dex */
public abstract class AbstractC0395r {
    /* renamed from: a */
    public static int m822a(int i, int i3, int i4) {
        if ((i3 & 8) != 0) {
            i--;
        }
        if (i4 <= i) {
            return i - i4;
        }
        throw new IOException(AbstractC0087a.m236i(i4, i, "PROTOCOL_ERROR padding ", " > remaining length "));
    }
}
