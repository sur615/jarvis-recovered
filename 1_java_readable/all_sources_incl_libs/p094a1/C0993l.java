package p094a1;

import java.util.Arrays;
import p092a.AbstractC0979a;

/* renamed from: a1.l */
/* loaded from: classes.dex */
public final class C0993l implements Comparable {

    /* renamed from: b */
    public final byte[] f3252b;

    public C0993l(byte[] bArr) {
        this.f3252b = Arrays.copyOf(bArr, bArr.length);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C0993l c0993l = (C0993l) obj;
        byte[] bArr = this.f3252b;
        int length = bArr.length;
        byte[] bArr2 = c0993l.f3252b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i = 0; i < bArr.length; i++) {
            byte b3 = bArr[i];
            byte b4 = c0993l.f3252b[i];
            if (b3 != b4) {
                return b3 - b4;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0993l) {
            return Arrays.equals(this.f3252b, ((C0993l) obj).f3252b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f3252b);
    }

    public final String toString() {
        return AbstractC0979a.m2057t(this.f3252b);
    }
}
